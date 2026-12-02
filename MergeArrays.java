class MergeArrays {
    public static void main(String[] args) {

        int a[] = {11, 12, 13};
        int b[] = {14, 15, 16};

        int c[] = new int[a.length + b.length];

        // Copy first array
        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }

        // Copy second array
        for (int i = 0; i < b.length; i++) {
            c[a.length + i] = b[i];
        }

        // Display merged array
        System.out.println("Merged Array:");

        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}