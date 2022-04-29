package Leetcode.Interview.ApiRateLimiter2;

import java.util.concurrent.TimeUnit;

public class RateLimitService {
    public static void main(String[] args) {
        RateLimitService rateLimitService = new RateLimitService();
        RollingWindowRateLimiterWindow rollingWindowRateLimiterWindow = new RollingWindowRateLimiterWindow(5, new TimeWindow(2, TimeUnit.MILLISECONDS));
        int n=2;
        for (int i=0;i<n;i++){
            Thread object = new Thread(new RollingWindowTest(rollingWindowRateLimiterWindow,"user"+i));
            object.run();
        }
    }
}
