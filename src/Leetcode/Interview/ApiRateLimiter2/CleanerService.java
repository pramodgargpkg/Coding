package Leetcode.Interview.ApiRateLimiter2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

public class CleanerService implements Runnable{
    Map<String,LinkedList<Request>> eidToWindowDetailMap;
    TimeWindow timeWindow;

    public CleanerService(Map<String, LinkedList<Request>> eidToWindowDetailMap, TimeWindow timeWindow) {
        this.eidToWindowDetailMap = eidToWindowDetailMap;
        this.timeWindow = timeWindow;
    }

    @Override
    public void run() {
        Iterator<Map.Entry<String, LinkedList<Request>>> eidToWindowDetailMapIterator = eidToWindowDetailMap.entrySet().iterator();
        while (eidToWindowDetailMapIterator.hasNext()){
            Map.Entry<String, LinkedList<Request>> currentEidDetail = eidToWindowDetailMapIterator.next();
            LinkedList<Request> requestLinkedList = currentEidDetail.getValue();
            for(int i=0;i<requestLinkedList.size();i++){
                if (System.currentTimeMillis() - requestLinkedList.get(i).timestamp > timeWindow.timeUnit.toMillis(timeWindow.no)) {
                    requestLinkedList.remove(i);
                }
                System.out.println("User cleaned " +currentEidDetail.getKey());
                eidToWindowDetailMap.put(currentEidDetail.getKey(),currentEidDetail.getValue());
            }
        }
    }
}
