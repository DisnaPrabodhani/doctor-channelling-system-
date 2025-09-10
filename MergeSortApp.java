public class MergeSortApp {
    public void mergeSort(int[] ages, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(ages, left, mid);
            mergeSort(ages, mid + 1, right);
            merge(ages, left, mid, right);
        }
    }

    private void merge(int[] ages, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (ages[i] <= ages[j]) {
                temp[k++] = ages[i++];
            } else {
                temp[k++] = ages[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = ages[i++];
        }

        while (j <= right) {
            temp[k++] = ages[j++];
        }

        for (i = left, k = 0; i <= right; i++, k++) {
            ages[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        int[] ages = {64, 34, 25, 12, 22, 11, 90};
        MergeSortApp sorter = new MergeSortApp();
        sorter.mergeSort(ages, 0, ages.length - 1);

        for (int age : ages) {
            System.out.print(age + " ");
        }
    }
}