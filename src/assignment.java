public class assignment {

    static class Asset {
        String name;
        double returnRate;
        double volatility;

        Asset(String n, double r, double v) {
            name = n;
            returnRate = r;
            volatility = v;
        }
    }

    static void mergeSort(Asset[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);

            Asset[] temp = new Asset[r - l + 1];
            int i = l, j = m + 1, k = 0;

            while (i <= m && j <= r) {
                if (arr[i].returnRate <= arr[j].returnRate)
                    temp[k++] = arr[i++];
                else
                    temp[k++] = arr[j++];
            }

            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];

            System.arraycopy(temp, 0, arr, l, temp.length);
        }
    }

    static int partition(Asset[] arr, int low, int high) {
        Asset pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].returnRate > pivot.returnRate ||
                    (arr[j].returnRate == pivot.returnRate &&
                            arr[j].volatility < pivot.volatility)) {

                i++;
                Asset t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }
        }

        Asset t = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {
        Asset[] arr = {
                new Asset("AAPL", 12, 5),
                new Asset("TSLA", 8, 7),
                new Asset("GOOG", 15, 4)
        };

        mergeSort(arr, 0, arr.length - 1);
        quickSort(arr, 0, arr.length - 1);
    }
}