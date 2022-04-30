package Leetcode.Interview.ApiRateLimiter2;

import java.util.concurrent.TimeUnit;

public class RateLimitService {
    public static void main(String[] args) {
        RateLimitService rateLimitService = new RateLimitService();
        RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow = new RollingWindowRateLimiterWindow(5, new TimeWindow(2, TimeUnit.MILLISECONDS));
        new RollingWindowTest(rollingWindowRateLimiterWindow,"user1").run();
        new RollingWindowTest(rollingWindowRateLimiterWindow,"user2").run();
    }
}
