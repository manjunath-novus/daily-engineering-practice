
public class CountEvenNumbers {

    public static int countEven(int[] arr) {
        int count = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        System.out.println(countEven(arr1));

        int[] arr2 = {2, 4, 6, 8};
        System.out.println(countEven(arr2));

        int[] arr3 = {1, 3, 5, 7};
        System.out.println(countEven(arr3));
    }
}
