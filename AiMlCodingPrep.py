"""
AI / ML CODING QUESTIONS IN PYTHON - interview preparation

Every question has:
    Question  : worded the way an interviewer asks it
    Example   : input and expected result
    Idea      : the reasoning or maths behind it
    Follow-up : the next thing the interviewer may ask, with a short answer

SECTION A : Vectors and activations      Q1  - Q6
SECTION B : Data preprocessing           Q7  - Q12
SECTION C : Model evaluation metrics     Q13 - Q17
SECTION D : Classic ML algorithms        Q18 - Q24
SECTION E : Deep learning building blocks Q25 - Q32

Only the standard library is used, because interviewers usually ask you to
write these "from scratch" without NumPy or scikit-learn.

Inputs are assumed to be valid and non-empty unless a question says
otherwise. Works on Python 3.9 or newer.

Run:  python3 AiMlCodingPrep.py
"""

import math
import random
from collections import Counter, defaultdict


# =============================================================================
# SECTION A : Vectors and activations
# A vector is a list of floats, a matrix is a list of rows.
# =============================================================================

# Q1. Question : Compute the dot product of two vectors.
#     Example  : [1, 2, 3], [4, 5, 6] -> 32
#     Idea     : Multiply element by element, then add.
#     Follow-up: Why is NumPy faster? -> It runs compiled, vectorised loops over
#                contiguous memory instead of interpreting each step.
def dot_product(a, b):
    if len(a) != len(b):
        raise ValueError("vectors must have the same length")
    return sum(x * y for x, y in zip(a, b))


# Q2. Question : Find the cosine similarity of two vectors.
#     Example  : [1, 0], [1, 1] -> 0.7071
#     Idea     : dot(a, b) / (|a| * |b|). It compares direction, not length.
#     Follow-up: When is it equal to the dot product? -> When both vectors are
#                already normalised to length 1.
def cosine_similarity(a, b):
    norm_a = math.sqrt(dot_product(a, a))
    norm_b = math.sqrt(dot_product(b, b))
    if norm_a == 0 or norm_b == 0:
        return 0.0  # a zero vector has no direction
    return dot_product(a, b) / (norm_a * norm_b)


# Q3. Question : Find the Euclidean and Manhattan distance between two points.
#     Example  : [0, 0], [3, 4] -> (5.0, 7)
#     Idea     : Euclidean is the straight line, Manhattan walks along the axes.
#     Follow-up: Which is less sensitive to outliers? -> Manhattan, because it
#                does not square the differences.
def distances(a, b):
    euclidean = math.sqrt(sum((x - y) ** 2 for x, y in zip(a, b)))
    manhattan = sum(abs(x - y) for x, y in zip(a, b))
    return euclidean, manhattan


# Q4. Question : Multiply two matrices without any library.
#     Example  : [[1, 2], [3, 4]] x [[5, 6], [7, 8]] -> [[19, 22], [43, 50]]
#     Idea     : Cell (i, j) is the dot product of row i and column j.
#     Follow-up: Time complexity? -> O(n * m * p) for (n x m) times (m x p).
def matrix_multiply(a, b):
    if len(a[0]) != len(b):
        raise ValueError("columns of a must equal rows of b")
    columns_of_b = list(zip(*b))  # zip(*b) transposes b
    return [[dot_product(row, column) for column in columns_of_b] for row in a]


# Q5. Question : Implement the sigmoid function so that it never overflows.
#     Example  : 0 -> 0.5, -1000 -> 0.0
#     Idea     : 1 / (1 + e^-x). For negative x use the equal form
#                e^x / (1 + e^x), so exp() never gets a large positive input.
#     Follow-up: Its derivative? -> s * (1 - s), at most 0.25, which is one
#                cause of vanishing gradients.
def sigmoid(x):
    if x >= 0:
        return 1.0 / (1.0 + math.exp(-x))
    exp_x = math.exp(x)
    return exp_x / (1.0 + exp_x)


# Q6. Question : Implement softmax in a numerically stable way.
#     Example  : [1, 2, 3] -> [0.090, 0.245, 0.665]
#     Idea     : Subtract the maximum first. The answer is unchanged, but
#                exp() can no longer overflow.
#     Follow-up: Softmax vs sigmoid? -> Softmax is for one-of-many classes,
#                sigmoid for independent yes/no labels.
def softmax(logits):
    largest = max(logits)
    exps = [math.exp(x - largest) for x in logits]
    total = sum(exps)
    return [e / total for e in exps]


# =============================================================================
# SECTION B : Data preprocessing
# Rule to remember: learn statistics from the TRAINING data only, then apply
# them to validation and test data. Otherwise information leaks.
# =============================================================================

# Q7. Question : Scale values into the range 0 to 1 (min-max scaling).
#     Example  : [10, 20, 30] -> [0.0, 0.5, 1.0]
#     Idea     : (x - min) / (max - min). A constant column becomes all zeros.
#     Follow-up: Weakness? -> A single outlier squashes all other values.
def min_max_scale(values):
    low, high = min(values), max(values)
    if high == low:
        return [0.0 for _ in values]  # avoid division by zero
    return [(x - low) / (high - low) for x in values]


# Q8. Question : Standardise values to mean 0 and standard deviation 1.
#     Example  : [2, 4, 6] -> [-1.2247, 0.0, 1.2247]
#     Idea     : z = (x - mean) / std.
#     Follow-up: Which models need scaling? -> Distance and gradient based ones
#                (KNN, SVM, neural nets). Trees do not.
def standardize(values):
    mean = sum(values) / len(values)
    variance = sum((x - mean) ** 2 for x in values) / len(values)
    std = math.sqrt(variance)
    if std == 0:
        return [0.0 for _ in values]
    return [(x - mean) / std for x in values]


# Q9. Question : One-hot encode a list of category labels.
#     Example  : ["red", "blue", "red"] -> [[0, 1], [1, 0], [0, 1]]
#     Idea     : One column per category, in sorted order so it is repeatable.
#     Follow-up: Too many categories? -> Use target encoding, hashing or
#                learned embeddings.
def one_hot_encode(labels):
    categories = sorted(set(labels))
    index = {category: i for i, category in enumerate(categories)}
    encoded = []
    for label in labels:
        row = [0] * len(categories)
        row[index[label]] = 1
        encoded.append(row)
    return encoded


# Q10. Question : Replace missing values (None) with the mean of the column.
#      Example  : [1, None, 3] -> [1, 2.0, 3]
#      Idea     : Average the known values only.
#      Follow-up: Skewed data? -> Prefer the median.
def impute_mean(values):
    known = [x for x in values if x is not None]
    if not known:
        raise ValueError("column has no known values")
    mean = sum(known) / len(known)
    return [mean if x is None else x for x in values]


# Q11. Question : Split a dataset into train and test parts.
#      Example  : 10 rows, test_ratio 0.2 -> 8 train rows, 2 test rows
#      Idea     : Shuffle a copy with a fixed seed, then cut it.
#      Follow-up: Imbalanced classes? -> Use a stratified split.
#                 Time series? -> Never shuffle, split by time.
def train_test_split(rows, test_ratio=0.2, seed=42):
    shuffled = list(rows)  # do not modify the caller's list
    random.Random(seed).shuffle(shuffled)
    test_size = int(len(shuffled) * test_ratio)
    return shuffled[test_size:], shuffled[:test_size]


# Q12. Question : Generate the indices for k-fold cross validation.
#      Example  : n = 5, k = 2 -> test folds [0, 1, 2] and [3, 4]
#      Idea     : Each fold is the test set once. The first n % k folds get one
#                 extra item.
#      Follow-up: Why use it? -> A more reliable score than a single split.
def k_fold_indices(n, k):
    start = 0
    for fold in range(k):
        size = n // k + (1 if fold < n % k else 0)
        test = list(range(start, start + size))
        train = list(range(0, start)) + list(range(start + size, n))
        yield train, test
        start += size


# =============================================================================
# SECTION C : Model evaluation metrics
# TP, FP, FN, TN = true/false positives and negatives.
# =============================================================================

# Q13. Question : Build the confusion matrix counts for binary labels.
#      Example  : truth [1,1,0,0], predicted [1,0,1,0] -> (1, 1, 1, 1)
#      Idea     : Count each (truth, prediction) pair.
#      Follow-up: Which error is worse? -> Depends on the problem. In disease
#                 screening a false negative is usually worse.
def confusion_counts(y_true, y_pred):
    pairs = Counter(zip(y_true, y_pred))
    return pairs[(1, 1)], pairs[(0, 1)], pairs[(1, 0)], pairs[(0, 0)]  # TP FP FN TN


# Q14. Question : Compute accuracy, precision, recall and F1.
#      Example  : truth [1,1,1,0], predicted [1,1,0,0] -> 0.75, 1.0, 0.667, 0.8
#      Idea     : precision = TP/(TP+FP), recall = TP/(TP+FN), F1 is their
#                 harmonic mean.
#      Follow-up: Why is accuracy misleading? -> With 99% negatives, always
#                 predicting "negative" scores 99% and finds nothing.
def classification_report(y_true, y_pred):
    tp, fp, fn, tn = confusion_counts(y_true, y_pred)
    accuracy = (tp + tn) / (tp + fp + fn + tn)
    precision = tp / (tp + fp) if tp + fp else 0.0
    recall = tp / (tp + fn) if tp + fn else 0.0
    f1 = 2 * precision * recall / (precision + recall) if precision + recall else 0.0
    return accuracy, precision, recall, f1


# Q15. Question : Compute ROC AUC without drawing the curve.
#      Example  : truth [0,0,1,1], scores [0.1,0.4,0.35,0.8] -> 0.75
#      Idea     : AUC is the chance that a random positive scores higher than a
#                 random negative. A tie counts as half.
#      Follow-up: Complexity? -> This is O(P * N). Sorting by score and using
#                 ranks gives O(n log n).
def roc_auc(y_true, scores):
    positives = [s for t, s in zip(y_true, scores) if t == 1]
    negatives = [s for t, s in zip(y_true, scores) if t == 0]
    if not positives or not negatives:
        raise ValueError("AUC needs both classes")
    wins = 0.0
    for p in positives:
        for n in negatives:
            if p > n:
                wins += 1.0
            elif p == n:
                wins += 0.5
    return wins / (len(positives) * len(negatives))


# Q16. Question : Compute MSE, MAE and R squared for a regression model.
#      Example  : truth [1,2,3], predicted [1,2,4] -> 0.333, 0.333, 0.5
#      Idea     : R^2 = 1 - (residual error / error of always guessing the mean).
#      Follow-up: Can R^2 be negative? -> Yes, when the model is worse than
#                 guessing the mean.
def regression_metrics(y_true, y_pred):
    n = len(y_true)
    errors = [t - p for t, p in zip(y_true, y_pred)]
    mse = sum(e * e for e in errors) / n
    mae = sum(abs(e) for e in errors) / n
    mean = sum(y_true) / n
    total = sum((t - mean) ** 2 for t in y_true)
    r2 = 1 - (mse * n) / total if total else 0.0
    return mse, mae, r2


# Q17. Question : Compute binary cross-entropy (log loss).
#      Example  : truth [1, 0], probabilities [0.9, 0.1] -> 0.105
#      Idea     : Punishes confident wrong answers heavily. Clip probabilities
#                 so that log(0) never happens.
#      Follow-up: Why not MSE for classification? -> With sigmoid output, MSE
#                 gives very small gradients when the model is confidently wrong.
def binary_cross_entropy(y_true, probabilities, eps=1e-12):
    total = 0.0
    for t, p in zip(y_true, probabilities):
        p = min(max(p, eps), 1 - eps)
        total += t * math.log(p) + (1 - t) * math.log(1 - p)
    return -total / len(y_true)


# =============================================================================
# SECTION D : Classic ML algorithms
# =============================================================================

# Q18. Question : Fit linear regression y = w*x + b using gradient descent.
#      Example  : x [1,2,3,4], y [3,5,7,9] -> w close to 2, b close to 1
#      Idea     : Move w and b against the gradient of the mean squared error.
#      Follow-up: Loss grows instead of shrinking? -> The learning rate is too
#                 high, or the features need scaling.
def linear_regression(xs, ys, learning_rate=0.05, epochs=2000):
    w, b = 0.0, 0.0
    n = len(xs)
    for _ in range(epochs):
        errors = [(w * x + b) - y for x, y in zip(xs, ys)]
        grad_w = 2 / n * sum(e * x for e, x in zip(errors, xs))
        grad_b = 2 / n * sum(errors)
        w -= learning_rate * grad_w
        b -= learning_rate * grad_b
    return w, b


# Q19. Question : Train logistic regression with L2 regularisation.
#      Example  : points below 2.5 are class 0, above are class 1
#      Idea     : A linear score passed through sigmoid. The gradient of log
#                 loss is simply (prediction - truth) * input.
#      Follow-up: What does L2 do? -> Shrinks weights to reduce overfitting.
#                 L1 can make weights exactly zero (feature selection).
def logistic_regression(rows, labels, learning_rate=0.1, epochs=1000, l2=0.001):
    weights = [0.0] * len(rows[0])
    bias = 0.0
    n = len(rows)
    for _ in range(epochs):
        grad_w = [0.0] * len(weights)
        grad_b = 0.0
        for row, label in zip(rows, labels):
            error = sigmoid(dot_product(weights, row) + bias) - label
            for j, value in enumerate(row):
                grad_w[j] += error * value
            grad_b += error
        # The bias is normally not regularised.
        weights = [w - learning_rate * (g / n + l2 * w) for w, g in zip(weights, grad_w)]
        bias -= learning_rate * grad_b / n
    return weights, bias


def logistic_predict(weights, bias, row, threshold=0.5):
    return 1 if sigmoid(dot_product(weights, row) + bias) >= threshold else 0


# Q20. Question : Implement k-nearest neighbours classification.
#      Example  : query near the "A" cluster -> "A"
#      Idea     : Take the k closest training points and let them vote.
#      Follow-up: Effect of k? -> Small k overfits, large k underfits.
def knn_predict(train_rows, train_labels, query, k=3):
    by_distance = sorted(
        zip(train_rows, train_labels),
        key=lambda pair: math.dist(pair[0], query),
    )
    votes = Counter(label for _, label in by_distance[:k])
    return votes.most_common(1)[0][0]


# Q21. Question : Implement k-means clustering.
#      Example  : points around (1,1) and (8,8) with k = 2 -> two clear groups
#      Idea     : Repeat: assign each point to the nearest centre, then move
#                 each centre to the mean of its points. Stop when stable.
#      Follow-up: How to choose k? -> Elbow method or silhouette score.
#                 Bad starting centres? -> Use k-means++.
def k_means(points, k, max_iterations=100, seed=1):
    centres = random.Random(seed).sample(points, k)
    assignment = []
    for _ in range(max_iterations):
        new_assignment = [
            min(range(k), key=lambda c: math.dist(point, centres[c]))
            for point in points
        ]
        if new_assignment == assignment:
            break  # nothing changed, so the algorithm has converged
        assignment = new_assignment
        for c in range(k):
            members = [p for p, a in zip(points, assignment) if a == c]
            if members:  # keep the old centre if a cluster became empty
                centres[c] = [sum(axis) / len(members) for axis in zip(*members)]
    return centres, assignment


# Q22. Question : Build a Naive Bayes text classifier.
#      Example  : trained on spam and ham, "free money" -> "spam"
#      Idea     : Pick the class with the highest log P(class) plus the sum of
#                 log P(word | class). Add-one smoothing handles unseen pairs.
#      Follow-up: Why "naive"? -> It assumes words are independent given the
#                 class, which is rarely true but works well in practice.
def train_naive_bayes(documents, labels):
    class_counts = Counter(labels)
    word_counts = defaultdict(Counter)
    vocabulary = set()
    for text, label in zip(documents, labels):
        words = text.lower().split()
        word_counts[label].update(words)
        vocabulary.update(words)
    return class_counts, word_counts, vocabulary


def naive_bayes_predict(model, text):
    class_counts, word_counts, vocabulary = model
    total_documents = sum(class_counts.values())
    scores = {}
    for label, count in class_counts.items():
        score = math.log(count / total_documents)
        total_words = sum(word_counts[label].values())
        for word in text.lower().split():
            if word in vocabulary:  # ignore words never seen in training
                score += math.log(
                    (word_counts[label][word] + 1) / (total_words + len(vocabulary))
                )
        scores[label] = score
    return max(scores, key=lambda label: scores[label])


# Q23. Question : Find the best split of one numeric feature using Gini impurity.
#      Example  : values [1,2,8,9], labels [0,0,1,1] -> threshold 5.0, gini 0.0
#      Idea     : Try the midpoint between neighbouring values and keep the one
#                 with the lowest weighted impurity. This is how a tree node is
#                 chosen.
#      Follow-up: Random forest vs boosting? -> A forest trains trees in
#                 parallel to cut variance, boosting trains them one after
#                 another to cut bias.
def gini(labels):
    n = len(labels)
    return 1.0 - sum((count / n) ** 2 for count in Counter(labels).values())


def best_split(values, labels):
    best_threshold, best_score = None, float("inf")
    distinct = sorted(set(values))
    for low, high in zip(distinct, distinct[1:]):
        threshold = (low + high) / 2
        left = [l for v, l in zip(values, labels) if v <= threshold]
        right = [l for v, l in zip(values, labels) if v > threshold]
        score = (len(left) * gini(left) + len(right) * gini(right)) / len(values)
        if score < best_score:
            best_threshold, best_score = threshold, score
    return best_threshold, best_score


# Q24. Question : Find the first principal component of a dataset (PCA).
#      Example  : points on the line y = x -> direction [0.707, 0.707]
#      Idea     : Centre the data, build the covariance matrix, then use power
#                 iteration to find its dominant eigenvector.
#      Follow-up: Why centre first? -> Otherwise the first component mostly
#                 points at the mean, not along the spread.
def first_principal_component(rows, iterations=100):
    n, d = len(rows), len(rows[0])
    means = [sum(column) / n for column in zip(*rows)]
    centred = [[value - means[j] for j, value in enumerate(row)] for row in rows]
    covariance = [
        [sum(row[i] * row[j] for row in centred) / (n - 1) for j in range(d)]
        for i in range(d)
    ]
    vector = [1.0] * d
    for _ in range(iterations):
        vector = [dot_product(row, vector) for row in covariance]
        norm = math.sqrt(dot_product(vector, vector))
        if norm == 0:
            break  # no variance in the data
        vector = [v / norm for v in vector]
    return vector


# =============================================================================
# SECTION E : Deep learning building blocks
# =============================================================================

# Q25. Question : Implement ReLU and Leaky ReLU.
#      Example  : -2 -> 0 and -0.02, 3 -> 3 and 3
#      Idea     : ReLU drops negatives. Leaky ReLU keeps a small slope.
#      Follow-up: "Dying ReLU"? -> A neuron stuck on negative inputs gets zero
#                 gradient and stops learning. Leaky ReLU avoids it.
def relu(x):
    return max(0.0, x)


def leaky_relu(x, alpha=0.01):
    return x if x > 0 else alpha * x


# Q26. Question : Train a perceptron to learn the AND gate.
#      Example  : (1,1) -> 1, everything else -> 0
#      Idea     : Change the weights only when the prediction is wrong.
#      Follow-up: Can it learn XOR? -> No, XOR is not linearly separable.
def train_perceptron(rows, labels, learning_rate=0.1, epochs=50):
    weights, bias = [0.0] * len(rows[0]), 0.0
    for _ in range(epochs):
        for row, label in zip(rows, labels):
            prediction = 1 if dot_product(weights, row) + bias > 0 else 0
            error = label - prediction
            weights = [w + learning_rate * error * x for w, x in zip(weights, row)]
            bias += learning_rate * error
    return weights, bias


# Q27. Question : Write a neural network with one hidden layer and
#                 backpropagation that solves XOR.
#      Example  : outputs close to 0, 1, 1, 0
#      Idea     : Forward pass, then apply the chain rule from the output layer
#                 back to the hidden layer.
#      Follow-up: Why random initial weights? -> With equal weights all hidden
#                 neurons would learn the same thing.
def train_xor(hidden=4, learning_rate=0.5, epochs=5000, seed=3):
    rng = random.Random(seed)
    data = [([0, 0], 0), ([0, 1], 1), ([1, 0], 1), ([1, 1], 0)]
    w_hidden = [[rng.uniform(-1, 1) for _ in range(2)] for _ in range(hidden)]
    b_hidden = [rng.uniform(-1, 1) for _ in range(hidden)]
    w_out = [rng.uniform(-1, 1) for _ in range(hidden)]
    b_out = rng.uniform(-1, 1)

    def forward(x):
        h = [sigmoid(dot_product(w, x) + b) for w, b in zip(w_hidden, b_hidden)]
        return h, sigmoid(dot_product(w_out, h) + b_out)

    for _ in range(epochs):
        for x, target in data:
            h, output = forward(x)
            # Output error signal (sigmoid + cross-entropy simplifies to this).
            delta_out = output - target
            # Hidden error signals, computed BEFORE w_out is changed.
            delta_hidden = [delta_out * w_out[i] * h[i] * (1 - h[i]) for i in range(hidden)]
            for i in range(hidden):
                w_out[i] -= learning_rate * delta_out * h[i]
                for j in range(2):
                    w_hidden[i][j] -= learning_rate * delta_hidden[i] * x[j]
                b_hidden[i] -= learning_rate * delta_hidden[i]
            b_out -= learning_rate * delta_out

    return [forward(x)[1] for x, _ in data]


# Q28. Question : Implement a 2D convolution with stride and no padding.
#      Example  : 3x3 image, 2x2 kernel -> 2x2 feature map
#      Idea     : Slide the kernel and take the sum of element-wise products.
#      Follow-up: Output size? -> (input + 2*padding - kernel) // stride + 1
def convolve_2d(image, kernel, stride=1):
    k_rows, k_cols = len(kernel), len(kernel[0])
    out_rows = (len(image) - k_rows) // stride + 1
    out_cols = (len(image[0]) - k_cols) // stride + 1
    return [
        [
            sum(
                image[r * stride + i][c * stride + j] * kernel[i][j]
                for i in range(k_rows)
                for j in range(k_cols)
            )
            for c in range(out_cols)
        ]
        for r in range(out_rows)
    ]


# Q29. Question : Implement max pooling.
#      Example  : [[1,3],[4,2]] with size 2 -> [[4]]
#      Idea     : Keep the strongest value of each window.
#      Follow-up: Learnable parameters? -> None.
def max_pool_2d(image, size=2, stride=2):
    out_rows = (len(image) - size) // stride + 1
    out_cols = (len(image[0]) - size) // stride + 1
    return [
        [
            max(
                image[r * stride + i][c * stride + j]
                for i in range(size)
                for j in range(size)
            )
            for c in range(out_cols)
        ]
        for r in range(out_rows)
    ]


# Q30. Question : Implement dropout.
#      Example  : rate 0.5 -> about half become 0, the rest are doubled
#      Idea     : "Inverted dropout" scales during training, so inference needs
#                 no change.
#      Follow-up: At inference? -> Dropout is switched off.
def dropout(values, rate=0.5, training=True, rng=None):
    if not training or rate == 0:
        return list(values)
    if not 0 <= rate < 1:
        raise ValueError("rate must be in [0, 1)")
    rng = rng or random.Random()
    keep = 1 - rate
    return [v / keep if rng.random() < keep else 0.0 for v in values]


# Q31. Question : Implement the forward pass of batch normalisation for one
#                 feature.
#      Example  : [1, 2, 3] -> [-1.2247, 0.0, 1.2247]
#      Idea     : Standardise over the batch, then apply a learned scale (gamma)
#                 and shift (beta).
#      Follow-up: BatchNorm vs LayerNorm? -> BatchNorm normalises across the
#                 batch, LayerNorm across the features of one sample. Transformers
#                 use LayerNorm (or RMSNorm).
def batch_norm(batch, gamma=1.0, beta=0.0, eps=1e-8):
    mean = sum(batch) / len(batch)
    variance = sum((x - mean) ** 2 for x in batch) / len(batch)
    return [gamma * (x - mean) / math.sqrt(variance + eps) + beta for x in batch]


# Q32. Question : Implement the Adam optimiser and minimise f(x) = (x - 3)^2.
#      Example  : start at 0 -> ends close to 3
#      Idea     : Keep running averages of the gradient (momentum) and of its
#                 square (per-parameter step size), with bias correction.
#      Follow-up: AdamW? -> It applies weight decay separately from the gradient.
def adam_minimise(start=0.0, learning_rate=0.1, steps=500,
                  beta1=0.9, beta2=0.999, eps=1e-8):
    x, m, v = start, 0.0, 0.0
    for t in range(1, steps + 1):
        gradient = 2 * (x - 3)
        m = beta1 * m + (1 - beta1) * gradient
        v = beta2 * v + (1 - beta2) * gradient ** 2
        m_hat = m / (1 - beta1 ** t)  # correct the bias towards zero
        v_hat = v / (1 - beta2 ** t)
        x -= learning_rate * m_hat / (math.sqrt(v_hat) + eps)
    return x


# =============================================================================
# Demonstration
# =============================================================================

def main():
    print("Q1  dot product        :", dot_product([1, 2, 3], [4, 5, 6]))
    print("Q2  cosine similarity  :", round(cosine_similarity([1, 0], [1, 1]), 4))
    print("Q3  distances          :", distances([0, 0], [3, 4]))
    print("Q4  matrix multiply    :", matrix_multiply([[1, 2], [3, 4]], [[5, 6], [7, 8]]))
    print("Q5  sigmoid            :", sigmoid(0), sigmoid(-1000))
    print("Q6  softmax            :", [round(p, 3) for p in softmax([1, 2, 3])])

    print("Q7  min-max            :", min_max_scale([10, 20, 30]))
    print("Q8  standardise        :", [round(z, 4) for z in standardize([2, 4, 6])])
    print("Q9  one-hot            :", one_hot_encode(["red", "blue", "red"]))
    print("Q10 impute             :", impute_mean([1, None, 3]))
    print("Q11 train/test         :", train_test_split(range(10)))
    print("Q12 k-fold             :", list(k_fold_indices(5, 2)))

    print("Q13 confusion          :", confusion_counts([1, 1, 0, 0], [1, 0, 1, 0]))
    print("Q14 report             :", classification_report([1, 1, 1, 0], [1, 1, 0, 0]))
    print("Q15 ROC AUC            :", roc_auc([0, 0, 1, 1], [0.1, 0.4, 0.35, 0.8]))
    print("Q16 regression metrics :", regression_metrics([1, 2, 3], [1, 2, 4]))
    print("Q17 cross entropy      :", round(binary_cross_entropy([1, 0], [0.9, 0.1]), 3))

    print("Q18 linear regression  :", linear_regression([1, 2, 3, 4], [3, 5, 7, 9]))

    weights, bias = logistic_regression([[0], [1], [4], [5]], [0, 0, 1, 1])
    print("Q19 logistic           :", [logistic_predict(weights, bias, [x]) for x in (0.5, 4.5)])

    rows = [[1, 1], [1, 2], [8, 8], [9, 8]]
    print("Q20 KNN                :", knn_predict(rows, ["A", "A", "B", "B"], [2, 1]))
    print("Q21 k-means            :", k_means(rows, 2))

    model = train_naive_bayes(
        ["win free money now", "free prize money", "meeting at noon", "lunch with team"],
        ["spam", "spam", "ham", "ham"],
    )
    print("Q22 naive bayes        :", naive_bayes_predict(model, "free money"))
    print("Q23 best split         :", best_split([1, 2, 8, 9], [0, 0, 1, 1]))
    print("Q24 PCA                :", first_principal_component([[1, 1], [2, 2], [3, 3]]))

    print("Q25 ReLU               :", relu(-2), leaky_relu(-2), relu(3))
    gate = [[0, 0], [0, 1], [1, 0], [1, 1]]
    weights, bias = train_perceptron(gate, [0, 0, 0, 1])
    print("Q26 perceptron AND     :",
          [1 if dot_product(weights, x) + bias > 0 else 0 for x in gate])
    print("Q27 XOR network        :", [round(p, 3) for p in train_xor()])
    print("Q28 convolution        :",
          convolve_2d([[1, 2, 3], [4, 5, 6], [7, 8, 9]], [[1, 0], [0, -1]]))
    print("Q29 max pool           :", max_pool_2d([[1, 3], [4, 2]]))
    print("Q30 dropout            :", dropout([1, 2, 3, 4], rng=random.Random(0)))
    print("Q31 batch norm         :", [round(z, 4) for z in batch_norm([1, 2, 3])])
    print("Q32 Adam               :", round(adam_minimise(), 3))


if __name__ == "__main__":
    main()
