package Leetcode.Interview.ApiRateLimiter2;


import java.util.concurrent.TimeUnit;

public class RateLimiterService {
    public static void main(String[] args) {
        RateLimiterService rateLimiterService = new RateLimiterService();
        RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow = new RollingWindowRateLimiterWindow(5, new TimeWindow(2, TimeUnit.MILLISECONDS));
        new RateLimitHelper("UserA", rollingWindowRateLimiterWindow).start();
        new RateLimitHelper("userB", rollingWindowRateLimiterWindow).start();
    }
}
