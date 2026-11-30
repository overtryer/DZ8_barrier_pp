public class MyThread extends Thread {
    private int num;
    private MyBarrier barrier;

    public MyThread(int num, MyBarrier barrier) {
        this.barrier = barrier;
        this.num = num;
    }

    @Override
    public void run() {
        System.out.println("thread " + num + " start working");

        try {
            Thread.sleep((long) (Math.random() * 2000));
            System.out.println("thread " + num + " approached the barrier");
            barrier.await();
            System.out.println("thread" + num + " passed the barrier");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
