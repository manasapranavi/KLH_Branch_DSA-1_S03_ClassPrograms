class CopyArray {
    public static void main(String[] args) {

        int a[] = {1, 2, 3, 4, 5};
        int b[] = new int[5];

        // Copy elements
        for (int i = 0; i < 5; i++) {
            b[i] = a[i];
        }

        // Display copied array
        System.out.println("Elements of second array:");

        for (int i = 0; i < 5; i++) {
            System.out.println(b[i]);
        }
    }
}