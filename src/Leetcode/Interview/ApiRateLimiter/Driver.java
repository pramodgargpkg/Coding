package Leetcode.Interview.ApiRateLimiter;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Driver {
    RateLimiter rateLimiter = new FixedWindowRateLimiterWindow(new TimeWindow(2, TimeUnit.SECONDS), 5);
    Random random = new Random();
    private class Work {

        public void doWork(String eid) {

            if (rateLimiter.check(eid)) {
                try {
                    int workId = random.nextInt(100);
                    System.out.println("doing work "+ workId+ " " + System.currentTimeMillis());
                    Thread.sleep(5000);
                    System.out.println("done work " + workId + " " + System.currentTimeMillis());

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Not allowed/Rate limited");
            }

        }
    }

    public static void main(String[] args) throws InterruptedException {

        Driver driver = new Driver();
        driver.test();

    }

    private void test() {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 15; i++) {

            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    Work work = new Work();
                    work.doWork("eid" + random.nextInt(100));
                }
            });
        }

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
