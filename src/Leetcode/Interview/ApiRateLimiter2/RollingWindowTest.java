package Leetcode.Interview.ApiRateLimiter2;

public class RollingWindowTest implements Runnable {
    RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow;
    String user;

    public RollingWindowTest(RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow, String user) {
        this.rollingWindowRateLimiterWindow = rollingWindowRateLimiterWindow;
        this.user = user;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 65; i++) {
            System.out.println("Thread Name - " + user + ", Time - " + i + ", rate limit: " + hit(user));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("DONE! " + user);
    }

    public boolean hit(String user) {
        return rollingWindowRateLimiterWindow.check(user);
    }
}
