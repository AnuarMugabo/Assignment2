public class ShellSort implements SortingAlgorithm {

        @Override

        public int[] sorty ( int[] input){
        int n = input.length;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input[i];
        }

        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
        return arr;
    }
    }


