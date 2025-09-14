package com.example.java.basics;

public class MultiThreading {

	public static void main(String[] args) {
		EvenOddPrinter evenOddPrinter = new EvenOddPrinter();
		Thread t1 = new Thread(() -> {
			try {
				evenOddPrinter.printOdd();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		Thread t2 = new Thread(() -> {
			try {
				evenOddPrinter.printEven();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		t1.start();
		t2.start();
	}
}

class EvenOddPrinter {
    int num = 1;
    private final int MAX = 10;
    private final Object lock = new Object();

    public void printEven() throws InterruptedException {
        while (num <=10) {
            synchronized (lock) {
                while (num % 2 != 0) {
                    lock.wait();
                }

                System.out.println("EVEN: " + num);
                num++;
                lock.notify();
            }
        }
    }

    public void printOdd() throws InterruptedException {
        while (num <=10) {
            synchronized (lock) {
                while (num % 2 == 0) {
                    lock.wait();
                }
                System.out.println("ODD: " + num);
                num++;
                lock.notify();
            }
        }
    }
}