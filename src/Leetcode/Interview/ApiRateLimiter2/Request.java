package Leetcode.Interview.ApiRateLimiter2;

public class Request {

    long timestamp;
    int count;

    public Request(long timestamp, int count) {
        this.timestamp = timestamp;
        this.count = count;
    }
}
