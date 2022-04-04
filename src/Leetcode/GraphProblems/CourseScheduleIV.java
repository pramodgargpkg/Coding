//problem - https://leetcode.com/problems/course-schedule-iv/
package Leetcode.GraphProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseScheduleIV {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        Map<Integer, Set<Integer>> courseMap = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            courseMap.put(i, new HashSet<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int c1 = prerequisites[i][0];
            int c2 = prerequisites[i][1];
            Set<Integer> set = courseMap.get(c2);
            set.add(c1);
            set.addAll(courseMap.get(c1));
            courseMap.put(c2, set);
        }

        List<Boolean> ans = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int c1 = queries[i][0];
            int c2 = queries[i][1];
            if (courseMap.get(c2).contains(c1)) {
                ans.add(true);
            } else {
                ans.add(false);
            }
        }


            return ans;
        }
    }
