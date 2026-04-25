https://codeforces.com/problemset/problem/318/A

Examples
InputCopy
10 3
OutputCopy
5
InputCopy
7 7
OutputCopy
6

class Main {
    public static void main(String[] args) {
        System.out.println(getNumber(7, 4));
    }

    static int getNumber(int n, int k) {
        int oddCount = (n + 1) / 2;

        if (k <= oddCount) {
            return 2 * k - 1;  // kth odd
        } else {
            return 2 * (k - oddCount); // kth even
        }
    }
}
