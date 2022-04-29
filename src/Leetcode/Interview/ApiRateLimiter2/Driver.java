package Leetcode.Interview.ApiRateLimiter2;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Driver {
    FixedWindowRateLimiterWindow windowRateLimiterWindow = new FixedWindowRateLimiterWindow(5, new TimeWindow(2, TimeUnit.MILLISECONDS));

    Random random = new Random();
    private class Work {
        public void doWork(String eid) {
            if(windowRateLimiterWindow.check(eid)){
                try {
                    int workId = random.nextInt(100);
                    System.out.println("User eid-"+ eid + "working on "+ workId);
                    Thread.sleep(5000);
                    System.out.println("User eid -" + eid + "work " + workId + " completed" );
                } catch (Exception e){
                    e.printStackTrace();
                }
            } else {
                System.out.println("Not allowed/Rate limited");
            }

        }
    }

    public static void main(String[] args) {
        Driver driver = new Driver();
        driver.test();
    }

    private void test(){
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i=0;i<10;i++){
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    int eid = random.nextInt(10);
                    Work work = new Work();
                    work.doWork("eid"+ eid);
                }
            });
        }

        try {
            Thread.sleep(1000);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

}
