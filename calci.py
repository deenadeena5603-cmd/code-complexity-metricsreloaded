"""Fibonacci sequence generator used for Radon complexity, MI, and Halstead benchmarks."""


def fibonacci(n: int) -> list[int]:
    """Generate the first n Fibonacci numbers."""
    sequence = [0, 1]
    for i in range(2, n):
        next_num = sequence[i - 1] + sequence[i - 2]
        sequence.append(next_num)
    return sequence[:n]


if __name__ == "__main__":
    n = 10
    fib_sequence = fibonacci(n)
    print("The first", n, "Fibonacci numbers are:")
    for num in fib_sequence:
        print(num)
