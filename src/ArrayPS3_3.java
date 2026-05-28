public class ArrayPS3_3 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        shiftArray(arr, 2);
    }

    public static void shiftArray(int[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

}