package Leetcode.Interview.ApiRateLimiter2;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class RollingWindowRateLimiterWindow implements RateLimiter {

    ConcurrentHashMap<String, LinkedList<Request>> userRequestMap = new ConcurrentHashMap<>();
    ConcurrentHashMap<String,Object> lockMap = new ConcurrentHashMap<>();
    Integer limit;
    TimeWindow timeWindow;

    public RollingWindowRateLimiterWindow(Integer limit, TimeWindow timeWindow) {
        this.limit = limit;
        this.timeWindow = timeWindow;

        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
//        executorService.scheduleAtFixedRate(new CleanerService(eidToRequestMap,timeWindow), 1, 10*timeWindow.timeUnit.toMillis(timeWindow.no), TimeUnit.MILLISECONDS);
    }

    @Override
    public synchronized boolean check(String eid) {
//        lockMap.putIfAbsent(eid,new Object());

            if (!userRequestMap.containsKey(eid)) {
                addUser(eid);
                return true;
            }

            LinkedList<Request> requestLinkedList = userRequestMap.get(eid);
            if (requestLinkedList.size() < limit) {
                requestLinkedList.add(new Request(System.currentTimeMillis(), 1));
                userRequestMap.put(eid, requestLinkedList);
                System.out.println("request added for user " + eid);
                return true;
            }

            for (int i = 0; i < requestLinkedList.size(); i++) {
                if (System.currentTimeMillis() - requestLinkedList.get(i).timestamp > timeWindow.timeUnit.toMillis(timeWindow.no)) {
                    requestLinkedList.remove(i);
                }

                if (requestLinkedList.size() < limit) {
                    requestLinkedList.add(new Request(System.currentTimeMillis(), 1));
                    userRequestMap.put(eid, requestLinkedList);
                    System.out.println("request added for user " + eid);
                    return true;
                }
                return false;
            }
            return false;
    }

    private void addUser(String eid) {
        LinkedList<Request> requestLinkedList = new LinkedList<>();
        requestLinkedList.add(new Request(System.currentTimeMillis(), 1));
        userRequestMap.put(eid, requestLinkedList);
        System.out.println("New user added" + eid);
    }

}
