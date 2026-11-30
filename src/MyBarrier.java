public class MyBarrier {
    private final int threads;
    private int arrived = 0;

    public MyBarrier(int threads) {
        this.threads = threads;
    }

    public synchronized void await() throws InterruptedException {
        arrived++;

        if (arrived == threads) notifyAll();
        else {
            while (arrived < threads) wait();
        }
    }
}
