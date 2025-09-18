package PracticeTestProgramesCoreJva;

class EvenOdd {
    private int num = 1;
    private final int max = 10;

    public synchronized void printEven() {
        while (num <= max) {
            if (num % 2 == 0) {
                System.out.println("Even " + num);
                num++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException q) {
                    q.printStackTrace();
                }
            }
        }


    }

    public synchronized void printOdd() {
        while (num <= max) {
            if (num % 2 != 0) {
                System.out.println("OddNumber " + num);
                num++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }


    }


}

public class ThreadEvenOddPrint {
    public static void main(String[] args) {
        EvenOdd e = new EvenOdd();
        Thread evenThread = new Thread(() -> e.printEven());
        Thread OddThread = new Thread(() -> e.printOdd());
        evenThread.start();
        OddThread.start();
    }
}
