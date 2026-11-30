public class Main {
    public static void main(String[] args) {
        int n = 5;

        MyBarrier barrier = new MyBarrier(n);

        for (int i = 0; i < n; i++) {
            new MyThread(i, barrier).start();
        }
    }
}