public class InsertionSort implements SortingAlgorithm {
        @Override
        public int[] sorty(int[] input) {
            int n = input.length;
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = input[i];
            }

            for (int i = 1; i < n; i++) {
                int key = arr[i];
                int j = i - 1;

                while (j >= 0 && arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                }
                arr[j + 1] = key;
            }
            return arr;
        }
        }