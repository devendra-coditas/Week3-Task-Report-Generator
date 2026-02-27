package week3.task.reportgenerator;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class Report implements Runnable {
	private String name;
	private CountDownLatch latch;
	public Report(String name,CountDownLatch latch) {
		super();
		this.name = name;
		this.latch=latch;
	}

	@Override
	public void run() {
		
		System.out.println("Report Started: "+name);
		System.out.println("Thread: "+Thread.currentThread().getName());
		int delay =ThreadLocalRandom.current().nextInt(2000, 4001);
		try {
			Thread.sleep(delay);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Report Completed: "+name+" ("+delay+" ms)");
		latch.countDown();
	}
}
