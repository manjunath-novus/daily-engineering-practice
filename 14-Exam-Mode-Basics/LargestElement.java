
public class LargestElement {

    public static int findLargest(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 25, 5, 40, 15};
        System.out.println(findLargest(arr1));

        int[] arr2 = {-10, -5, -20, -2};
        System.out.println(findLargest(arr2));

        int[] arr3 = {7};
        System.out.println(findLargest(arr3));
    }
}
