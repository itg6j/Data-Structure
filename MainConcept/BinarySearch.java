public class test {
    public static boolean binarySearch(int[] data, int target, int low, int high) {
        if (low > high) {
            return false;
        }
        int mid = low + (high - low) / 2;
        if (target == data[mid]) {
            System.out.println("[+] The target is : "+target);
            return true;
        } else if (target < data[mid]) {
            return binarySearch(data, target, low, mid - 1);
        } else {
            return binarySearch(data, target, mid + 1, high);
        }
    }

    public static void main(String[] args) {
        int[] data = {2, 4, 5, 7, 8, 9, 12, 14, 17, 19, 22, 25, 27, 28, 33, 37};
        int target = 100;
        int low = 0;
        int high = data.length - 1;

        try {
            boolean answer = binarySearch(data, target, low, high);
            System.out.println("[+] Answer : " + answer);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[+] Error : " + e);
        }
    }
}
