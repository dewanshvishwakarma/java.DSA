package Sliding_window;

public class LC1493_Longest_Subarray_of_1s_AfterDeletingOneElement {
    public static int longestSubarray(int[] a) {
        int n=a.length;
        int i=0;
        int z=0;
        int res=0;
        for(int j=0;j<n;j++){
            if(a[j]==0){
                z++;
            }

            while (z>1){
                if(a[j]==0){
                    z--;
                }
                i++;
            }
            res=Math.max(res,j-i);
        }
return res;
    }

    static void main(String[] args) {
        int[] a={0,1,1,1,0,1,1,0,1};
        int ans=longestSubarray(a);
        System.out.println("the ans is" + ans);
    }
}
