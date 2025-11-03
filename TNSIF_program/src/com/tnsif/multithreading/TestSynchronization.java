package com.tnsif.multithreading;
//Executor class
public class TestSynchronization {

	public static void main(String[] args) {
      TestSynchronization obj = new TestSynchronization(); // Shared object

      MyThread1 t1 = new MyThread1(obj);
      MyThread2 t2 = new MyThread2(obj);

      t1.start();
      t2.start();
  }

	public void printTable(int i) {
		// TODO Auto-generated method stub
		
	}
}



class Table {
	synchronized  void printTable(int n) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Thread class 1
class MyThread1 extends Thread {
    TestSynchronization t;

    MyThread1(TestSynchronization t) {
        this.t = t;
    }

    public void run() {
        t.printTable(5);
    }
}

// Thread class 2
class MyThread2 extends Thread {
    TestSynchronization t;

    MyThread2(TestSynchronization t) {
        this.t = t;
    }

    public void run() {
        t.printTable(100);
    }
}

