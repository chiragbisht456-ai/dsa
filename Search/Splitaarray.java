package Search;
// the number of parts that can be divided
/*
the minimum number of partition is 1
the maximum number of participation is  N its divided into the 4 ways the maximum will be the answer
min ans is the  max value of the array
max ans is the sum of all the array
 so these two will becOME  the upper limit and the lower limit
  10 32
  = mid = 21
  7 +2 + 5 = 14
  8,10 = 18
  if( pieces<m)

 */
public class Splitaarray {
    public static void main(String[] args) {
int [] arr ={7,2,5,8,10};
        System.out.println(splitarray(arr , 2));
    }
 public static int splitarray(int[] nums , int m ){
        int start = 0;
        int end = 0;
        for (int i = 0 ; i<nums.length ; i++){
            start = Math.max(start, nums[i]);
            end += nums[i];

        }
        while ( start<end){
            // try middle as a potential answer
            int mid = start + (end -start )/2;
            // so you can only divide this into the 2 pieces only
           int sum =0;
           int pieces = 1;
            for (int num = 0; num <nums.length ; num++) {
                if(sum + nums[num] >mid ){
                    // you cannot add this subarray , make new one
                    // so you can add this num to a subarray , then sum = num
                    sum = nums[num];
                    pieces ++ ;

                }else{
                    sum+= nums[num];
                }
                
            }

            if (pieces > m)//when the pieces are more than it indicate that the the max sum can be more
            {
                start = mid +1;
            }else{
                end = mid;
            }
        }
        return  end;
 }


}
// so here is a full splitting theory
/*
 so sappose we are taking a number {7,2,5,8,10 }

 so we have to split tis array in such a way that   it can split it into 2 pieces only


  from that pieces we have to identify   +++++++++.....            THE MAXIMUM no that can be formed by using the all the numvber

  so for the fact we know that the number will propably lie between the the lowest higest number and  the sum f all the number


                    {10 , 32}   ---->>>> we will use the binary search to find it
              10+ 32/2 =       21
              so the number should be less than the 21
              so the counting will be from the start = 10 to the end = 32
              7+2+5   , 8,10   k =2 ( means the number can be reduced )
              now take it form the  start = 10 to mid = 10 +21 = 31/2 = 15
              7+2 , 5+8 , 10  so the pieces is more than we have to  that means that the  number can be more
             start = mid +1   , end = 21
             16 +21 =  37 =  18    2 pieces mekarega   end = 18

             mid      17                   haa  --->
                                        14X













 */






























