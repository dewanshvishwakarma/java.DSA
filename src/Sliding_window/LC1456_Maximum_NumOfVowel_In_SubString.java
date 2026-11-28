package Sliding_window;

public class LC1456_Maximum_NumOfVowel_In_SubString {

    public static boolean isVowel(char ch){
        return (ch=='A' || ch=='E' ||ch=='I' ||ch=='O' ||ch=='U' ||ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u');
    }

    public static int maxVowels(String s, int k){
        int len=s.length();

        int count=0;
        int mv=0;

        for(int i=0;i<k;i++){
            char c=s.charAt(i);
            if(isVowel(c)){
                count++;
            }
        }
        mv=count;

        for (int i=k;i<len;i++){

            if(isVowel(s.charAt(i))){
                count++;
            }
            if (isVowel(s.charAt(i-k))){
                count--;
            }

            mv=Math.max(count,mv);

            if (mv==k){
                return k;
            }
        }
        return mv;
    }

    public static void main(String[] args){
        String s="abciiidef";
        int k=3;
        int ans=maxVowels(s,k);
        System.out.println(ans);
    }
}
