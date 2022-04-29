package Leetcode;

import Leetcode.LinkedListProblems.ListNode;
import Leetcode.Nuture.GetTheGroup;

import java.util.Arrays;
import java.util.List;

public class Execute {
    public static void main(String[] args) {

//        System.out.println(new LengthOfLongestSubstring().solution3('abcdabcdef   edefsfd'));
//        System.out.println(new LongestPalindromicSubstring().solution2('aaaaa'));
//        String a='avc';
//        String b='a';
//        System.out.println( ~4);
//        int [][]arr = new int[][]{{1,3},{3,7},{5,7},{7,8}};
//        System.out.println(new SetIntersectionSizeAtLeastTwo().intersectionSizeTwo(arr));
//        new NonOverlappingIntervals().eraseOverlapIntervals(arr);

//        System.out.println(new RottingOranges().orangesRotting(arr));
//        System.out.println(new GenerateParentheses().generateParenthesis(3));
//        ListNode root = null;
//        for (int i = 0; i < arr.length; i++)
//            root = insert(root, arr[i]);
//        System.out.println(new RemoveDuplicatesFromSortedListII().deleteDuplicates(root));

//        int arr[] = new int[]{10,5,2,6};
//        System.out.println(new SubarrayProductLessThanK().numSubarrayProductLessThanK(arr,100));
//        System.out.println(new FindAllAnagramsInAString().findAnagrams(s,p));

//        int arr[] = new int[]{1,2,2};
//        new Subsets().subsets2(arr);
//        int arr[][] = new int[][]{{1,0,0,1},{0,1,1,0},{0,1,1,1},{1,0,1,1}};
//        new NumberOfProvinces().findCircleNum(arr);

//        char arr[][] = new char[][]{{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
//        System.out.println(new WordSearch().exist(arr,'ABCB'));
//        int arr[] = new int[]{726,739,934,116,643,648,473,984,482,85,850,806,146,764,156,66,186,339,985,237,662,552,800,78,617,933,481,652,796,594,151,82,183,241,525,221,951,732,799,483,368,354,776,175,974,187,913,842};
//        System.out.println(new WateringPlantsII().minimumRefill(arr,1439,1207));
//        int arr[] = new int[]{1,2,3,4,5,6};
//        int arr[][] =new  int[][]{{2,1,3},{6,5,4},{7,8,9}};
//        System.out.println(new MinimumFallingPathSum().minFallingPathSum(arr));
//        System.out.println(new WordBreak().wordBreak('leetcode',dict));

//        ListNode root = new ListNode(1);
//        ListNode dummy = insert(root,2);
//        dummy = insert(root,3);
//        dummy = insert(root,4);
//        dummy = insert(root,5);
////        dummy = insert(root,5);
//        new ReorderList().reorderList(root);

//        char arr[][] = new char[][] {{'1','0','1','0','0'},{'1','0','1','1','1'},{'1','1','1','1','1'},{'1','0','0','1','0'}};
//        System.out.println(new MaximalSquare().maximalSquare(arr));
//        System.out.println(new UglyNumberII().nthUglyNumber(10));
//        System.out.println(new LongestPalindromicSubsequence().longestPalindromeSubseq('bbbab'));
//        char arr[][] = new char[][]{{'O','O','O','O','X','X'},{'O','O','O','O','O','O'},{'O','X','O','X','O','O'},{'O','X','O','O','X','O'},{'O','X','O','X','O','O'},{'O','X','O','O','O','O'}};
//        new SurroundedRegions().solve(arr);

//        int arr[] = new int[]{3,1,0};
//        System.out.println(new MaximumNumberOfRemovableCharacters().maximumRemovals("abcacb", "ab",arr));
//        System.out.println(new FindLongestAwesomeSubstring().longestAwesome("3242415"));
//        int arr[][] = new int[][]{{1,2},{2,4},{1,3},{2,3},{2,1}};
//        System.out.println(new BestTimeToBuyAndSellStockIV().maxProfit(2,arr));
//        System.out.println(new CombinationSumIV().combinationSum4(arr,4));
//        System.out.println(new PermutationSequence().getPermutation(4,9));
//        System.out.println(new CourseScheduleIV().checkIfPrerequisite(2,arr,arr));
        int q[] =new int[]{9,3,5};

//        System.out.println(new ConstructTargetArrayWithMultipleSums().isPossible(q));
//        TreeAncestor treeAncestor = new TreeAncestor(7,q);
//        System.out.println(treeAncestor.getKthAncestor(3,1));
//        int arr[][] = new int[][]{{0,2},{4,6},{8,10},{1,9},{1,5},{5,9}};

//        System.out.println(new ConstructTargetArrayWithMultipleSums().isPossible(q));
        int n =3;
        List<String>query = Arrays.asList("Friend","Total");
        List<Integer> friend1 = Arrays.asList(1,2);
        List<Integer> friend2 = Arrays.asList(2,3);
        System.out.println(GetTheGroup.getTheGroups(n,query,friend1,friend2));
//        System.out.println(new SmallestNonNegativeNumber().solution(19));
    }



    static ListNode insert(ListNode root, int val) {
        ListNode temp = new ListNode();
        ListNode ptr;
        temp.val = val;
        temp.next = null;

        if (root == null)
            root = temp;
        else {
            ptr = root;
            while (ptr.next != null)
                ptr = ptr.next;
            ptr.next = temp;
        }
        return root;
    }
}
