class NumberThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) System.out.print(i + " ");
        System.out.println();
    }
}

class CharTask implements Runnable {
    public void run() {
        for (char c = 'A'; c <= 'E'; c++) System.out.print(c + " ");
        System.out.println();
    }
}

public class Q4b {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new NumberThread();
        Thread t2 = new Thread(new CharTask());

        t1.start();
        t1.join();   // finish numbers first so output matches the expected order
        t2.start();
        t2.join();
    }
}
