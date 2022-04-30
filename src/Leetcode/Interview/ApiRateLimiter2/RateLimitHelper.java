package Leetcode.Interview.ApiRateLimiter2;

import java.time.Instant;

public class RateLimitHelper extends Thread{
    RollingWindowRateLimiterWindow rateLimit;

    public RateLimitHelper(String user, RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow) {
        super(user);
        this.rateLimit = rollingWindowRateLimiterWindow;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread Name - " + getName() + ", Time - " + i + ", rate limit: " + hit(getName(), Instant.now()));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("DONE! " + getName());
    }

    public boolean hit(String user, Instant ts) {
        return rateLimit.check(user);
    }

}
