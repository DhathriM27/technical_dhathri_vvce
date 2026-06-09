package DAY3.SESSION1;

public class BinarySearch {
    public static int mainEatingspeed(int[] bunches,int h){
        int left=1;
        int right=0;
        for(int b:bunches){
            right=Math.max(right,b);
        }
        int answer=right;
        while(left<right){
            int mid = left+(right-left)/2;//not making integers out of bound
            long totalHours = 0;//calculate the hrs that has been taken in the case speed not the main hrs
            for(int bunch:bunches){
                totalHours= totalHours+(bunch + mid-1)/mid;
                //(a+b-1) - ceil division if the 7/3 ans is 2.33 it takes 3
            }
            if(totalHours<=h)
{  
    answer=mid;
    right=mid-1;

}   else{
    left=mid+1;
    }    
 }
        return answer;
    }
    public static void main(String[] args){
      int[] bunches={3,6,7,11};
      int h =8;
    System.out.println(mainEatingspeed(bunches,h));
     }
    
}
