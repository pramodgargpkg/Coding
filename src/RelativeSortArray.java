import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//space  -  O(arr[2].length)
//time - O(nlogn)
public class RelativeSortArray {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        //hasmap<Integer,Integer> - map <arr2[i],0>
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr2.length; i++) {
            map.put(arr2[i], 0);
        }

        List<Integer> remainingElements = new ArrayList<>();

        for (int i = 0; i < arr1.length; i++) {
            if (!map.containsKey(arr1[i])) {
                remainingElements.add(arr1[i]);
            } else {
                map.put(arr1[i], map.get(arr1[i]) + 1);
            }
        }


        int j = 0; //traversing array1
        Collections.sort(remainingElements);
        for (int i = 0; i < arr2.length; i++) {
            int k = 0;
            while (k < map.get(arr2[i])) {
                arr1[j] = arr2[i];
                k++;
                j++;
            }
        }

        for (int i = 0; i < remainingElements.size(); i++) {
            arr1[j] = remainingElements.get(i);
            j++;
        }

        return arr1;


    }
}
