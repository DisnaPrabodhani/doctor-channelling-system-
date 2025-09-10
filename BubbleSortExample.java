public class BubbleSortExample {
    public void bubbleSort(int[] ages) {
        int n = ages.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ages[j] > ages[j + 1]) {
                    int temp = ages[j];
                    ages[j] = ages[j + 1];
                    ages[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] ages = {34, 12, 24, 9, 5};
        BubbleSortExample sorter = new BubbleSortExample();
        sorter.bubbleSort(ages);
        for (int age : ages) {
            System.out.print(age + " ");
        }
    }
}