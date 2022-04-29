package Leetcode.Interview.ApiRateLimiter2;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FixedWindowRateLimiterWindow implements RateLimiter{
    Integer limit;
    TimeWindow timeWindow;

    @Override
    public boolean check(String eid) {
        lockMap.putIfAbsent(eid,new Object());

        synchronized (lockMap.get(eid)) {
            if (!eidToWindowDetailMap.contains(eid)){
                WindowDetail windowDetail = new WindowDetail();
                windowDetail.timeStamp=System.currentTimeMillis();
                windowDetail.count=1;
                eidToWindowDetailMap.putIfAbsent(eid,windowDetail);
                return true;
            } else {
                WindowDetail windowDetail = eidToWindowDetailMap.get(eid);
                if (System.currentTimeMillis()-windowDetail.timeStamp>timeWindow.timeUnit.toMillis(timeWindow.no)){
                    windowDetail.count=1;
                    windowDetail.timeStamp=System.currentTimeMillis();
                    eidToWindowDetailMap.putIfAbsent(eid,windowDetail);
                    return true;
                } else {
                    if (windowDetail.count<limit){
                        windowDetail.count++;
                        eidToWindowDetailMap.put(eid,windowDetail);
                        return true;
                    } else {
                        return false;
                    }
                }
            }
        }


    }

    private static class WindowDetail {
        long timeStamp;
        Integer count;
    }

    ConcurrentHashMap<String, WindowDetail> eidToWindowDetailMap;
    ConcurrentHashMap<String, Object> lockMap;

    public FixedWindowRateLimiterWindow(Integer limit, TimeWindow timeWindow) {
        this.limit = limit;
        this.timeWindow = timeWindow;
        eidToWindowDetailMap = new ConcurrentHashMap<>();
        lockMap = new ConcurrentHashMap<>();

        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
        executorService.scheduleAtFixedRate(new Cleaner(), 1, timeWindow.timeUnit.toMillis(10 * timeWindow.no), TimeUnit.MILLISECONDS);

    }


    private class Cleaner implements Runnable {

        @Override
        public void run() {
            Iterator<Map.Entry<String,WindowDetail>> eidToWindowDetailMapIterator = eidToWindowDetailMap.entrySet().iterator();
            while (eidToWindowDetailMapIterator.hasNext()){
                Map.Entry<String,WindowDetail> currentEidDetail = eidToWindowDetailMapIterator.next();
                if (System.currentTimeMillis()-currentEidDetail.getValue().timeStamp> timeWindow.timeUnit.toMillis(timeWindow.no)){
                    eidToWindowDetailMapIterator.remove();
                    lockMap.remove(currentEidDetail.getKey());

                }
            }
        }
    }
}
