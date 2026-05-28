public class ArrayPS4_1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1};
        System.out.println(isPalindrome(arr));
    }

    public static boolean isPalindrome(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != reversed[i]) {return false;}
        }
        return true;
        
    }

}
