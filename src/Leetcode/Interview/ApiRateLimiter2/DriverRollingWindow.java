package Leetcode.Interview.ApiRateLimiter2;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class DriverRollingWindow {
    RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow = new RollingWindowRateLimiterWindow(5, new TimeWindow(2, TimeUnit.MILLISECONDS));
    Random random = new Random();
//    static String user;


//    @Override
//    public void run() {
//        WorkRollingWindow workRollingWindow = new WorkRollingWindow();
//        workRollingWindow.doWork(user);
//    }

    private class WorkRollingWindow {
        private void doWork(String eid) {
            if (rollingWindowRateLimiterWindow.check(eid)) {
                try {
                    int workId = random.nextInt(100);
                    System.out.println("User eid-" + eid + "working on " + workId);
                    Thread.sleep(5000);
                    System.out.println("User eid -" + eid + "work " + workId + " completed");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Not allowed/Rate limited");
            }

        }
    }

    public static void main(String[] args) {
        DriverRollingWindow driverRollingWindow = new DriverRollingWindow();
        driverRollingWindow.test("user1");
    }

    private void test(String user) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10; i++) {
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    WorkRollingWindow workRollingWindow = new WorkRollingWindow();
                    workRollingWindow.doWork(user);
                }
            });
        }

//        try {
//            Thread.sleep(1000);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
    }

}
