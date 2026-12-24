package Recurssion;

public class Recurssion {

    // Simple recursion example
    private static void m1(int i) {
        // Base condition
        if (i > 5) {
            return;
        }

        System.out.println("hi");

        // Recursive call
        m1(i + 1);
    }

    // Sum of all elements in an array
//

    // Sum of alternate elements in an array
    private static int sumAlternate(int[] a, int start, int end) {

        // 1. Base condition
        if (start > end) {
            return 0;
        }
        if (start == end) {
            return a[start];
        }

        // 2. Solve the current problem
        int s = a[start];

        // 3. Recursion: skip one element
        int rest = sumAlternate(a, start + 2, end);

        // 4. Merge the results
        int total = s + rest;
        return total;
    }

    private static int sumAlternateFromBack(int[] a, int start, int end) {

        // 1. Base condition
        if (end < start) {
            return 0;
        }
        if (end == start) {
            return a[end];
        }

        // 2. Solve the current problem
        int s = a[end];

        // 3. Recursion: skip one element from the back
        int rest = sumAlternateFromBack(a, start, end - 2);

        // 4. Merge the results
        return s + rest;
    }

    public static void main(String[] args) {

        int[] a = {-1,0,-3};
        int sum = addAll(a, 0, a.length - 1);
        System.out.println(sum);
        // Call m1()
        //m1(1);

        // Sum of all array elements

        // Sum of alternate array elements (11 + 13 + 15)
        //int alternateResult = sumAlternate(a, 0, a.length - 1);
        // System.out.println("Sum of alternate elements: " + alternateResult);
    }

    private static void addBoth(int[] a, int left, int right) {
        if (left == right) {
            System.out.print(a[left]);
            return;
        }
        if (left > right) {
            return;
        }
        // 1. reducing the problem by one
        int sum = a[left] + a[right];
        System.out.print(sum + ", ");

        addBoth(a, left + 1, right - 1);
    }

    private static int addAll(int[] a, int left, int right) {
        if (left > right) {
            return 0;
        }
        if (left == right) {
            if (a[left] % 2 == 0) {
                return 0;
            }
            System.out.println(a[left]);
            return a[left];
        }
        int sum = 0;
        if (a[left] % 2 == 1 && a[right] % 2 == 1) {
            sum = a[left] + a[right];
            System.out.println(a[left] + "+" + a[right]);
        }

        int rest = addAll(a, left + 1, right - 1);
        return sum + rest;
//    private static boolean areBothOdd(int left, int right){
//        if (left % 2 == 1 && right % 2 == 1){
//            return true;
//        }
//        return false;
//    }
    }

    private static int findPeak(int[] a, int pointer) {
        if (a[pointer] > a[pointer - 1] && a[pointer] > a[pointer + 1]) {
            System.out.println(a[pointer]);
            return a[pointer];
        }

        return findPeak(a, pointer + 1);
    }
}