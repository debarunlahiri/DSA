"""
GENERATIVE AI / LLM CODING QUESTIONS IN PYTHON - interview preparation

Every question has:
    Question  : worded the way an interviewer asks it
    Example   : input and expected result
    Idea      : the reasoning behind it
    Follow-up : the next thing the interviewer may ask, with a short answer

SECTION A : Tokenisation and language models   Q1  - Q4
SECTION B : Retrieval and RAG                  Q5  - Q11
SECTION C : Decoding and sampling              Q12 - Q16
SECTION D : Transformer internals              Q17 - Q22
SECTION E : Building LLM applications          Q23 - Q27
SECTION F : Evaluating generated text          Q28 - Q30

Only the standard library is used and no real model or API is called. Where a
model is needed, a small fake function stands in for it, so the logic around the
model is what you practise.

Works on Python 3.9 or newer.

Run:  python3 GenAiCodingPrep.py
"""

import json
import math
import random
import re
import time
from collections import Counter, OrderedDict, defaultdict


# =============================================================================
# SECTION A : Tokenisation and language models
# =============================================================================

# Q1. Question : Write a simple tokenizer that separates words and punctuation.
#     Example  : "Hello, world!" -> ["hello", ",", "world", "!"]
#     Idea     : A regular expression: a run of word characters, or one symbol.
#     Follow-up: Why do LLMs use sub-word tokens? -> They handle rare and new
#                words with a vocabulary of limited size.
def simple_tokenize(text):
    return re.findall(r"\w+|[^\w\s]", text.lower())


# Q2. Question : Implement Byte Pair Encoding (BPE) training and encoding.
#     Example  : training on "low low lower" learns ("l","o") then ("lo","w")
#     Idea     : Start from characters. Repeatedly merge the most frequent
#                neighbouring pair. To encode, replay the merges in order.
#     Follow-up: Effect of more merges? -> Longer tokens, a bigger vocabulary
#                and shorter sequences.
def merge_pair(symbols, pair):
    """Join every occurrence of the pair into one symbol."""
    merged, i = [], 0
    while i < len(symbols):
        if i + 1 < len(symbols) and (symbols[i], symbols[i + 1]) == pair:
            merged.append(symbols[i] + symbols[i + 1])
            i += 2
        else:
            merged.append(symbols[i])
            i += 1
    return merged


def train_bpe(text, num_merges):
    # Each distinct word is stored once, with the number of times it appears.
    words = {tuple(word): count for word, count in Counter(text.split()).items()}
    merges = []
    for _ in range(num_merges):
        pairs = Counter()
        for symbols, count in words.items():
            for pair in zip(symbols, symbols[1:]):
                pairs[pair] += count
        if not pairs:
            break  # every word is already a single token
        best = max(pairs, key=lambda pair: pairs[pair])
        merges.append(best)
        words = {tuple(merge_pair(list(s), best)): c for s, c in words.items()}
    return merges


def bpe_encode(word, merges):
    symbols = list(word)
    for pair in merges:
        symbols = merge_pair(symbols, pair)
    return symbols


# Q3. Question : Build a bigram language model and predict the next word.
#     Example  : corpus "i like tea . i like coffee . i like tea" ->
#                next word after "like" is "tea"
#     Idea     : Count which word follows which, then pick the most frequent.
#     Follow-up: Limitation? -> It sees only one word of context. Transformers
#                attend to thousands of tokens.
def train_bigram(tokens):
    model = defaultdict(Counter)
    for current, following in zip(tokens, tokens[1:]):
        model[current][following] += 1
    return model


def predict_next(model, word):
    if word not in model:
        return None
    return model[word].most_common(1)[0][0]


# Q4. Question : Calculate the perplexity of a sequence from token
#                probabilities.
#     Example  : [0.25, 0.25, 0.25] -> 4.0
#     Idea     : exp of the average negative log probability. Lower is better.
#     Follow-up: Meaning of 4.0? -> The model is as unsure as if it chose
#                uniformly among 4 tokens at each step.
def perplexity(token_probabilities):
    negative_log = -sum(math.log(p) for p in token_probabilities)
    return math.exp(negative_log / len(token_probabilities))


# =============================================================================
# SECTION B : Retrieval and RAG (Retrieval Augmented Generation)
# RAG = find relevant text first, then give it to the model with the question.
# =============================================================================

def cosine(a, b):
    """Cosine similarity of two dense vectors, 0 if either one is all zeros."""
    norm = math.sqrt(sum(x * x for x in a)) * math.sqrt(sum(y * y for y in b))
    return sum(x * y for x, y in zip(a, b)) / norm if norm else 0.0


# Q5. Question : Split a long document into overlapping chunks.
#     Example  : words "a b c d e", size 3, overlap 1 -> ["a b c", "c d e"]
#     Idea     : Move forward by (size - overlap). The overlap keeps a sentence
#                that crosses a boundary from losing its context.
#     Follow-up: Better chunking? -> Split on headings, paragraphs or sentences,
#                and measure length in tokens.
def chunk_text(text, size=100, overlap=20):
    if not 0 <= overlap < size:
        raise ValueError("need 0 <= overlap < size")
    words = text.split()
    chunks = []
    for start in range(0, len(words), size - overlap):
        chunks.append(" ".join(words[start:start + size]))
        if start + size >= len(words):
            break  # the last word is already covered
    return chunks


# Q6. Question : Rank documents for a query using TF-IDF.
#     Example  : query "cat" ranks the documents about cats first
#     Idea     : A word matters if it is frequent in this document (TF) and
#                rare across all documents (IDF).
#     Follow-up: Weakness? -> Matches exact words only, so "car" misses
#                "automobile". Embeddings capture meaning.
def tf_idf_rank(query, documents):
    tokenized = [simple_tokenize(d) for d in documents]
    n = len(documents)
    document_frequency = Counter(word for tokens in tokenized for word in set(tokens))

    scores = []
    for index, tokens in enumerate(tokenized):
        counts = Counter(tokens)
        score = 0.0
        for word in simple_tokenize(query):
            if counts[word]:
                tf = counts[word] / len(tokens)
                idf = math.log((1 + n) / (1 + document_frequency[word])) + 1
                score += tf * idf
        scores.append((index, score))
    return sorted(scores, key=lambda item: item[1], reverse=True)


# Q7. Question : Implement BM25 ranking.
#     Example  : the document that uses the query word more, at similar length,
#                ranks higher
#     Idea     : TF-IDF with two fixes: repeated words give diminishing returns
#                (k1), and long documents are penalised (b).
#     Follow-up: Why still use BM25 with embeddings? -> It is strong on names,
#                codes and rare terms. Combining both is "hybrid search".
def bm25_rank(query, documents, k1=1.5, b=0.75):
    tokenized = [simple_tokenize(d) for d in documents]
    n = len(documents)
    average_length = sum(len(t) for t in tokenized) / n
    document_frequency = Counter(word for tokens in tokenized for word in set(tokens))

    scores = []
    for index, tokens in enumerate(tokenized):
        counts = Counter(tokens)
        score = 0.0
        for word in simple_tokenize(query):
            tf = counts[word]
            if not tf:
                continue
            df = document_frequency[word]
            idf = math.log((n - df + 0.5) / (df + 0.5) + 1)
            length_norm = 1 - b + b * len(tokens) / average_length
            score += idf * tf * (k1 + 1) / (tf + k1 * length_norm)
        scores.append((index, score))
    return sorted(scores, key=lambda item: item[1], reverse=True)


# Q8. Question : Build a small in-memory vector store with top-k search.
#     Example  : the query vector [1, 0] returns the item stored at [0.9, 0.1]
#     Idea     : Store (text, embedding) pairs and compare with cosine.
#     Follow-up: Millions of vectors? -> Use approximate nearest neighbour
#                indexes such as HNSW or IVF, trading a little accuracy for speed.
class VectorStore:
    def __init__(self):
        self.items = []  # list of (text, vector)

    def add(self, text, vector):
        self.items.append((text, vector))

    def search(self, query_vector, k=3):
        scored = [(text, cosine(query_vector, vector)) for text, vector in self.items]
        return sorted(scored, key=lambda item: item[1], reverse=True)[:k]


# Q9. Question : Re-rank results with Maximal Marginal Relevance (MMR).
#     Example  : with two near-identical documents, only one is picked first
#     Idea     : Each pick balances relevance to the query against similarity
#                to what is already picked.
#     Follow-up: What is lambda? -> 1 means pure relevance, 0 pure diversity.
def mmr(query_vector, document_vectors, k=3, lam=0.5):
    selected = []
    remaining = list(range(len(document_vectors)))
    while remaining and len(selected) < k:
        def score(i):
            relevance = cosine(query_vector, document_vectors[i])
            redundancy = max(
                (cosine(document_vectors[i], document_vectors[j]) for j in selected),
                default=0.0,
            )
            return lam * relevance - (1 - lam) * redundancy

        best = max(remaining, key=score)
        selected.append(best)
        remaining.remove(best)
    return selected


# Q10. Question : Merge keyword results and vector results into one ranking.
#      Example  : [["a","b","c"], ["b","c","a"]] -> "b" comes first
#      Idea     : Reciprocal Rank Fusion: add 1 / (k + rank) from every list.
#                 It uses ranks only, so different score scales do not matter.
#      Follow-up: What next? -> Often a cross-encoder re-ranks the top results.
def reciprocal_rank_fusion(rankings, k=60):
    scores = defaultdict(float)
    for ranking in rankings:
        for rank, document_id in enumerate(ranking, start=1):
            scores[document_id] += 1.0 / (k + rank)
    return sorted(scores, key=lambda document_id: scores[document_id], reverse=True)


# Q11. Question : Build a RAG prompt that stays inside a token budget.
#      Example  : chunks are added best first until the budget is used up
#      Idea     : Number the sources so the answer can cite them, and tell the
#                 model what to do when the answer is not there.
#      Follow-up: Reduce hallucination? -> Better retrieval, require citations,
#                 allow "I don't know", and evaluate faithfulness.
def build_rag_prompt(question, chunks, max_tokens=200):
    used, context = 0, []
    for number, chunk in enumerate(chunks, start=1):
        cost = len(chunk.split())  # rough count; use a real tokenizer in production
        if used + cost > max_tokens:
            break
        context.append(f"[{number}] {chunk}")
        used += cost
    return (
        "Answer using only the sources below and cite them like [1].\n"
        "If the sources do not contain the answer, say you do not know.\n\n"
        "Sources:\n" + "\n".join(context) + f"\n\nQuestion: {question}\nAnswer:"
    )


# =============================================================================
# SECTION C : Decoding and sampling
# A model outputs one score (logit) per vocabulary token. Decoding picks one.
# =============================================================================

def softmax(logits, temperature=1.0):
    """Turn scores into probabilities. Subtracting the max avoids overflow."""
    scaled = [x / temperature for x in logits]
    largest = max(scaled)
    exps = [math.exp(x - largest) for x in scaled]
    total = sum(exps)
    return [e / total for e in exps]


# Q12. Question : Pick the next token greedily or with temperature.
#      Example  : logits [1, 5, 2], temperature 0 -> token 1
#      Idea     : Low temperature sharpens the distribution (predictable), high
#                 temperature flattens it (varied).
#      Follow-up: Why handle 0 separately? -> Dividing by zero; it means greedy.
def sample_with_temperature(logits, temperature=1.0, rng: random.Random = random.Random()):
    if temperature == 0:
        return max(range(len(logits)), key=logits.__getitem__)
    probabilities = softmax(logits, temperature)
    return rng.choices(range(len(logits)), weights=probabilities)[0]


# Q13. Question : Implement top-k sampling.
#      Example  : k = 1 is the same as greedy decoding
#      Idea     : Keep the k highest scores and sample among them only.
#      Follow-up: Weakness? -> k is fixed even when the model is very sure.
def top_k_sample(logits, k, temperature=1.0, rng: random.Random = random.Random()):
    top = sorted(range(len(logits)), key=logits.__getitem__, reverse=True)[:k]
    probabilities = softmax([logits[i] for i in top], temperature)
    return rng.choices(top, weights=probabilities)[0]


# Q14. Question : Implement top-p (nucleus) sampling.
#      Example  : probabilities 0.7, 0.2, 0.1 with p = 0.8 keep the first two
#      Idea     : Keep the smallest set of tokens whose total probability
#                 reaches p, so the set size adapts to the model's confidence.
#      Follow-up: Typical values? -> p around 0.9 to 0.95.
def top_p_filter(probabilities, p=0.9):
    order = sorted(range(len(probabilities)), key=probabilities.__getitem__, reverse=True)
    kept, total = [], 0.0
    for i in order:
        kept.append(i)
        total += probabilities[i]
        if total >= p:
            break
    return kept


def top_p_sample(logits, p=0.9, temperature=1.0, rng: random.Random = random.Random()):
    probabilities = softmax(logits, temperature)
    kept = top_p_filter(probabilities, p)
    # choices() accepts unnormalised weights, so no re-scaling is needed.
    return rng.choices(kept, weights=[probabilities[i] for i in kept])[0]


# Q15. Question : Implement beam search.
#      Example  : it can find a better sentence than greedy decoding
#      Idea     : Keep the best "width" partial sequences. Add log probabilities
#                 instead of multiplying probabilities to avoid underflow.
#      Follow-up: Why not used for chat? -> Output becomes dull and repetitive.
#                 It suits translation.
def beam_search(next_probabilities, start, end, width=2, max_length=10):
    beams = [([start], 0.0)]  # (tokens, sum of log probabilities)
    for _ in range(max_length):
        candidates = []
        for tokens, score in beams:
            if tokens[-1] == end:
                candidates.append((tokens, score))  # finished, carry it over
                continue
            for token, probability in next_probabilities(tokens).items():
                if probability > 0:
                    candidates.append((tokens + [token], score + math.log(probability)))
        beams = sorted(candidates, key=lambda c: c[1], reverse=True)[:width]
        if all(tokens[-1] == end for tokens, _ in beams):
            break
    return beams[0][0]


def fake_next_probabilities(tokens):
    """A tiny hand-written "model" used to demonstrate beam search."""
    table = {
        "<s>": {"the": 0.6, "a": 0.4},
        "the": {"dog": 0.5, "cat": 0.5},
        "a": {"dog": 0.9, "cat": 0.1},
        "dog": {"</s>": 1.0},
        "cat": {"</s>": 1.0},
    }
    return table[tokens[-1]]


# Q16. Question : Apply a repetition penalty to the logits.
#      Example  : a token already generated gets a lower score
#      Idea     : Divide positive scores and multiply negative ones, so that
#                 both move downwards.
#      Follow-up: Too strong? -> The model avoids words it needs, like "the".
def repetition_penalty(logits, generated, penalty=1.2):
    adjusted = list(logits)
    for token in set(generated):
        score = adjusted[token]
        adjusted[token] = score / penalty if score > 0 else score * penalty
    return adjusted


# =============================================================================
# SECTION D : Transformer internals
# =============================================================================

# Q17. Question : Implement scaled dot-product attention with a causal mask.
#      Example  : the first token can attend only to itself
#      Idea     : weights = softmax(Q . K / sqrt(d)), output = weights . V.
#                 The causal mask hides future positions.
#      Follow-up: Why divide by sqrt(d)? -> Large dot products push softmax into
#                 a region with tiny gradients.
#      Follow-up: Complexity? -> O(n^2 * d) for n tokens.
def attention(queries, keys, values, causal=False):
    d = len(keys[0])
    outputs, all_weights = [], []
    for i, query in enumerate(queries):
        # With a causal mask, position i sees only positions 0..i.
        visible = i + 1 if causal else len(keys)
        scores = [
            sum(q * k for q, k in zip(query, keys[j])) / math.sqrt(d)
            for j in range(visible)
        ]
        # Hidden positions get weight 0.
        weights = softmax(scores) + [0.0] * (len(keys) - visible)
        all_weights.append(weights)
        outputs.append([
            sum(w * value[dim] for w, value in zip(weights, values))
            for dim in range(len(values[0]))
        ])
    return outputs, all_weights


# Q18. Question : Implement multi-head self-attention (without learned weights).
#      Example  : dimension 4 with 2 heads -> each head works on 2 numbers
#      Idea     : Split the vector into parts, attend in each part, then join.
#                 A real model also multiplies by learned Wq, Wk, Wv and Wo.
#      Follow-up: Why many heads? -> Each can learn a different relationship.
def multi_head_attention(x, num_heads, causal=True):
    d = len(x[0])
    if d % num_heads:
        raise ValueError("dimension must be divisible by the number of heads")
    size = d // num_heads
    heads = []
    for h in range(num_heads):
        part = [row[h * size:(h + 1) * size] for row in x]
        output, _ = attention(part, part, part, causal)
        heads.append(output)
    # Concatenate the heads position by position.
    return [[v for head in heads for v in head[i]] for i in range(len(x))]


# Q19. Question : Generate sinusoidal positional encodings.
#      Example  : position 0 -> [0, 1, 0, 1, ...]
#      Idea     : Attention alone ignores word order, so add a position signal
#                 made of sine and cosine waves of different frequencies.
#      Follow-up: Modern choice? -> Rotary embeddings (RoPE).
def positional_encoding(length, d_model):
    table = []
    for position in range(length):
        row = []
        for i in range(d_model):
            angle = position / 10000 ** (2 * (i // 2) / d_model)
            row.append(math.sin(angle) if i % 2 == 0 else math.cos(angle))
        table.append(row)
    return table


# Q20. Question : Implement layer normalisation and RMSNorm.
#      Example  : [1, 2, 3] -> layer norm gives [-1.22, 0, 1.22]
#      Idea     : Normalise the features of one token. RMSNorm skips the mean.
#      Follow-up: Pre-norm vs post-norm? -> Pre-norm trains deep stacks more
#                 stably and is the common choice today.
def layer_norm(vector, eps=1e-8):
    mean = sum(vector) / len(vector)
    variance = sum((v - mean) ** 2 for v in vector) / len(vector)
    return [(v - mean) / math.sqrt(variance + eps) for v in vector]


def rms_norm(vector, eps=1e-8):
    rms = math.sqrt(sum(v * v for v in vector) / len(vector) + eps)
    return [v / rms for v in vector]


# Q21. Question : Show how a KV cache speeds up generation.
#      Example  : each new token computes one attention row, not the whole table
#      Idea     : Keys and values of earlier tokens never change, so store them.
#      Follow-up: Cost? -> Memory that grows with sequence length and batch size.
class KVCache:
    def __init__(self):
        self.keys = []
        self.values = []

    def step(self, query, key, value):
        """Add one token and return its attention output."""
        self.keys.append(key)
        self.values.append(value)
        output, _ = attention([query], self.keys, self.values)
        return output[0]


# Q22. Question : Explain LoRA in code.
#      Example  : W = 4096 x 4096 has 16.7M numbers; rank 8 adds only 65,536
#      Idea     : Freeze W and train two thin matrices A and B:
#                 W_new = W + (alpha / rank) * B . A
#      Follow-up: LoRA vs RAG? -> LoRA changes behaviour or style, RAG supplies
#                 facts that can be updated at any time.
def lora_weights(w, a, b, alpha=1.0):
    rank = len(a)  # a is (rank x inputs), b is (outputs x rank)
    scale = alpha / rank
    return [
        [
            w[i][j] + scale * sum(b[i][r] * a[r][j] for r in range(rank))
            for j in range(len(w[0]))
        ]
        for i in range(len(w))
    ]


def lora_parameter_count(inputs, outputs, rank):
    return rank * (inputs + outputs)


# =============================================================================
# SECTION E : Building LLM applications
# =============================================================================

# Q23. Question : Keep a chat history inside the context window.
#      Example  : old messages are dropped, the system message stays
#      Idea     : Walk from the newest message backwards until the budget is full.
#      Follow-up: Keep old facts too? -> Summarise older turns or store them in
#                 a memory that is searched when needed.
def trim_history(messages, max_tokens):
    def cost(message):
        return len(message["content"].split())  # rough token count

    system = [m for m in messages if m["role"] == "system"]
    remaining = max_tokens - sum(cost(m) for m in system)
    kept = []
    for message in reversed([m for m in messages if m["role"] != "system"]):
        if cost(message) > remaining:
            break  # stop here, so the history has no gaps
        kept.append(message)
        remaining -= cost(message)
    return system + kept[::-1]


# Q24. Question : Extract JSON from a model reply that has extra text around it.
#      Example  : 'Sure! {"name": "Asha"} Done.' -> {"name": "Asha"}
#      Idea     : Try to decode at each "{" until one parses.
#      Follow-up: More reliable? -> Use structured output or tool calling, and
#                 always validate the fields.
def extract_json(reply):
    decoder = json.JSONDecoder()
    for match in re.finditer(r"\{", reply):
        try:
            value, _ = decoder.raw_decode(reply, match.start())
            return value
        except json.JSONDecodeError:
            continue  # not valid from here, try the next brace
    return None


# Q25. Question : Retry a failing API call with exponential backoff.
#      Example  : waits of about 1s, 2s, 4s
#      Idea     : Double the wait each time and add random jitter, so many
#                 clients do not retry at the same moment.
#      Follow-up: Retry everything? -> No. Retry rate limits, timeouts and
#                 server errors, not bad requests.
def retry_with_backoff(call, attempts=4, base_delay=1.0, sleep=time.sleep):
    for attempt in range(attempts):
        try:
            return call()
        except (TimeoutError, ConnectionError):
            if attempt == attempts - 1:
                raise  # out of attempts, let the caller see the error
            sleep(base_delay * 2 ** attempt * (1 + random.random() * 0.1))


# Q26. Question : Build a semantic cache for LLM answers.
#      Example  : a nearly identical question returns the stored answer
#      Idea     : Compare embeddings, not exact strings. Evict the least
#                 recently used entry when full.
#      Follow-up: Risk? -> A low threshold returns the wrong answer for a
#                 similar-looking question.
class SemanticCache:
    def __init__(self, threshold=0.95, capacity=100):
        self.threshold = threshold
        self.capacity = capacity
        self.entries = OrderedDict()  # question -> (vector, answer)

    def get(self, vector):
        best_key, best_score = None, self.threshold
        for key, (stored, _) in self.entries.items():
            score = cosine(vector, stored)
            if score >= best_score:
                best_key, best_score = key, score
        if best_key is None:
            return None
        self.entries.move_to_end(best_key)  # mark as recently used
        return self.entries[best_key][1]

    def put(self, question, vector, answer):
        self.entries[question] = (vector, answer)
        self.entries.move_to_end(question)
        if len(self.entries) > self.capacity:
            self.entries.popitem(last=False)  # drop the oldest


# Q27. Question : Write an agent loop that lets a model call tools.
#      Example  : "What is 6 times 7?" -> calls multiply -> "The answer is 42"
#      Idea     : Ask the model. If it wants a tool, run it, add the result to
#                 the history and ask again. Stop on a final answer or a limit.
#      Follow-up: Safety? -> Allow only listed tools, validate arguments, limit
#                 steps, and ask a human before risky actions. Treat tool output
#                 as data, because it may contain prompt injection.
def run_agent(model, tools, question, max_steps=5):
    history = [{"role": "user", "content": question}]
    for _ in range(max_steps):
        action = model(history)
        if "answer" in action:
            return action["answer"]
        tool = tools.get(action["tool"])
        if tool is None:
            result = f"error: unknown tool {action['tool']}"
        else:
            try:
                result = tool(**action["arguments"])
            except Exception as error:  # report it so the model can recover
                result = f"error: {error}"
        history.append({"role": "tool", "content": str(result)})
    return "Stopped: step limit reached"


def fake_model(history):
    """Stands in for an LLM: asks for a tool once, then answers."""
    if history[-1]["role"] == "user":
        return {"tool": "multiply", "arguments": {"a": 6, "b": 7}}
    return {"answer": f"The answer is {history[-1]['content']}"}


# =============================================================================
# SECTION F : Evaluating generated text
# =============================================================================

# Q28. Question : Compute recall@k and mean reciprocal rank for a retriever.
#      Example  : relevant "b" at position 2 -> recall@3 = 1.0, MRR = 0.5
#      Idea     : Recall@k asks "did we find them?", MRR asks "how high?".
#      Follow-up: Why test retrieval alone? -> If the right text is not
#                 retrieved, the generator cannot answer correctly.
def recall_at_k(retrieved, relevant, k):
    if not relevant:
        return 0.0
    return len(set(retrieved[:k]) & set(relevant)) / len(set(relevant))


def mean_reciprocal_rank(all_retrieved, all_relevant):
    total = 0.0
    for retrieved, relevant in zip(all_retrieved, all_relevant):
        for rank, document_id in enumerate(retrieved, start=1):
            if document_id in relevant:
                total += 1.0 / rank
                break  # only the first hit counts
    return total / len(all_retrieved)


# Q29. Question : Compute ROUGE-L using the longest common subsequence.
#      Example  : "the cat sat" vs "the cat sat down" -> F1 about 0.857
#      Idea     : Dynamic programming finds the longest sequence of words that
#                 appears in both, in the same order.
#      Follow-up: Limitation? -> It compares words, not meaning or truth.
def rouge_l(candidate, reference):
    c, r = simple_tokenize(candidate), simple_tokenize(reference)
    previous = [0] * (len(r) + 1)  # one DP row is enough
    for word in c:
        current = [0]
        for j, other in enumerate(r, start=1):
            if word == other:
                current.append(previous[j - 1] + 1)
            else:
                current.append(max(previous[j], current[j - 1]))
        previous = current
    lcs = previous[-1]
    if lcs == 0:
        return 0.0
    precision, recall = lcs / len(c), lcs / len(r)
    return 2 * precision * recall / (precision + recall)


# Q30. Question : Detect answers that are not supported by the context.
#      Example  : words missing from the context lower the support score
#      Idea     : A cheap first filter: the share of answer words that occur in
#                 the context.
#      Follow-up: Better method? -> Use an NLI model or an LLM judge to check
#                 each claim. Word overlap cannot catch a reversed meaning.
def support_score(answer, context):
    answer_words = [w for w in simple_tokenize(answer) if w.isalnum()]
    if not answer_words:
        return 0.0
    context_words = set(simple_tokenize(context))
    return sum(w in context_words for w in answer_words) / len(answer_words)


# =============================================================================
# Demonstration
# =============================================================================

def main():
    rng = random.Random(7)

    print("Q1  tokenize           :", simple_tokenize("Hello, world!"))
    merges = train_bpe("low low lower", 2)
    print("Q2  BPE                :", merges, bpe_encode("lowest", merges))
    bigram = train_bigram("i like tea . i like coffee . i like tea".split())
    print("Q3  next word          :", predict_next(bigram, "like"))
    print("Q4  perplexity         :", round(perplexity([0.25, 0.25, 0.25]), 3))

    print("Q5  chunks             :", chunk_text("a b c d e", size=3, overlap=1))
    documents = [
        "the cat sat on the mat",
        "dogs chase the ball",
        "a cat and another cat",
    ]
    print("Q6  TF-IDF             :", tf_idf_rank("cat", documents))
    print("Q7  BM25               :", bm25_rank("cat", documents))
    store = VectorStore()
    store.add("near", [0.9, 0.1])
    store.add("far", [0.0, 1.0])
    print("Q8  vector search      :", store.search([1, 0], k=1))
    print("Q9  MMR                :", mmr([1, 0], [[1, 0.1], [1, 0.11], [0.5, 1]], k=2))
    print("Q10 rank fusion        :",
          reciprocal_rank_fusion([["a", "b", "c"], ["b", "c", "a"]]))
    print("Q11 RAG prompt         :")
    print(build_rag_prompt("Where did the cat sit?", documents))

    print("Q12 temperature        :", sample_with_temperature([1, 5, 2], 0))
    print("Q13 top-k              :", top_k_sample([1, 5, 2], k=2, rng=rng))
    print("Q14 top-p              :", top_p_filter([0.7, 0.2, 0.1], 0.8),
          top_p_sample([1, 5, 2], rng=rng))
    print("Q15 beam search        :",
          beam_search(fake_next_probabilities, "<s>", "</s>"))
    print("Q16 repetition penalty :", repetition_penalty([2.0, -1.0, 3.0], [0, 1]))

    x = [[1.0, 0.0, 1.0, 0.0], [0.0, 1.0, 0.0, 1.0], [1.0, 1.0, 0.0, 0.0]]
    _, weights = attention(x, x, x, causal=True)
    print("Q17 attention weights  :", weights)
    print("Q18 multi-head         :", multi_head_attention(x, num_heads=2))
    print("Q19 positions          :", positional_encoding(2, 4))
    print("Q20 norms              :", layer_norm([1, 2, 3]), rms_norm([1, 2, 3]))
    cache = KVCache()
    outputs = [cache.step(token, token, token) for token in x]
    print("Q21 KV cache           :", outputs[-1])
    print("Q22 LoRA               :",
          lora_weights([[1, 0], [0, 1]], [[1, 1]], [[1], [2]]),
          lora_parameter_count(4096, 4096, 8))

    messages = [
        {"role": "system", "content": "be brief"},
        {"role": "user", "content": "one two three four five"},
        {"role": "assistant", "content": "six seven"},
        {"role": "user", "content": "eight nine"},
    ]
    print("Q23 trimmed history    :", trim_history(messages, max_tokens=7))
    print("Q24 extract JSON       :", extract_json('Sure! {"name": "Asha"} Done.'))

    failures = iter([TimeoutError(), TimeoutError()])

    def flaky_call():
        error = next(failures, None)
        if error:
            raise error
        return "ok"

    # A do-nothing sleep keeps the demonstration instant.
    print("Q25 retry              :",
          retry_with_backoff(flaky_call, sleep=lambda seconds: None))

    answers = SemanticCache()
    answers.put("What is RAG?", [1.0, 0.0], "Retrieval Augmented Generation")
    print("Q26 semantic cache     :", answers.get([0.99, 0.01]))
    print("Q27 agent              :",
          run_agent(fake_model, {"multiply": lambda a, b: a * b}, "What is 6 times 7?"))

    print("Q28 retrieval metrics  :",
          recall_at_k(["a", "b", "c"], ["b"], 3),
          mean_reciprocal_rank([["a", "b", "c"]], [["b"]]))
    print("Q29 ROUGE-L            :", round(rouge_l("the cat sat", "the cat sat down"), 3))
    print("Q30 support score      :",
          support_score("The cat sat on the sofa", documents[0]))


if __name__ == "__main__":
    main()
