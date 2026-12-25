public static void main(String[] args) {
    int a = 10;
    int b = 20;
    System.out.println(twoSum(a, b));

    int c = 30;
    System.out.println(threeSum(a, b, c));
}

private static int twoSum(int a, int b) {
    return a + b;
}

private static int threeSum(int a, int b, int c) {
    return a + b + c;
}