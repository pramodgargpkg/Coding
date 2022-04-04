package Leetcode.StringProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FindAndReplaceIString {
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        StringBuilder sb = new StringBuilder();
        int j = 0;
        Map<Integer, String> sourcesMapping = new HashMap<>();
        Map<Integer, String> targetMapping = new HashMap<>();

        for (int i = 0; i < indices.length; i++) {
            sourcesMapping.put(indices[i], sources[i]);
            targetMapping.put(indices[i], targets[i]);
        }

        Arrays.sort(indices);

        for (int i = 0; i < s.length(); i++) {
            if (j < indices.length && i == indices[j]) {
                String source = sourcesMapping.get(indices[j]);
                String target = targetMapping.get(indices[j]);
                if (s.startsWith(source, i)) {
                    sb.append(target);
                    i = i + source.length() - 1;
                } else {
                    sb.append(s, i, i + source.length());
                    i = i + source.length() - 1;
                }
                j++;
            } else {
                sb.append(s.charAt(i));
            }

        }

        return sb.toString();
    }
}
