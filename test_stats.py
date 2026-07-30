import unittest

from stats import mean, median, variance


class TestStats(unittest.TestCase):
    def test_mean(self):
        self.assertEqual(mean([1, 2, 3]), 2)

    def test_median_odd_sorted(self):
        self.assertEqual(median([1, 2, 3]), 2)

    def test_median_unsorted(self):
        self.assertEqual(median([3, 1, 2]), 2)

    def test_median_even_unsorted(self):
        self.assertEqual(median([4, 1, 3, 2]), 2.5)

    def test_variance(self):
        self.assertEqual(variance([2, 2, 2]), 0)


if __name__ == "__main__":
    unittest.main()
