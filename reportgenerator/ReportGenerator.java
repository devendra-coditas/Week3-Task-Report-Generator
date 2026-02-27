package week3.task.reportgenerator;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ReportGenerator {
	public static void main(String[] args) throws InterruptedException {
		ExecutorService executorService=Executors.newFixedThreadPool(2);
		CountDownLatch latch=new CountDownLatch(8);
		for (int i = 1; i <= 8; i++) {
			Report report=new Report("Report"+i,latch);
			executorService.execute(report);
			
		}
		latch.await();
		executorService.shutdown();
		
		System.out.println("All reports generated. Dashboard is ready.");
	}

}
