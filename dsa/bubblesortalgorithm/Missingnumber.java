package dsa.bubblesortalgorithm;

public class Missingnumber {
    public static void main(String[] args) {
        int [] arr ={1,2,3,4,5,3,2,8}; // 0,1,2,3,4,5,7,8,9
        System.out.println(cyclicsort(arr));

    }



  public  static void swap(int[] arr, int first ,int second){
        int temp = arr[first];
        arr[first]= arr[second];
        arr[second] = temp;
    }
  public  static int cyclicsort(int [] arr){
        int i =0 ;

        while( i<arr.length-1){
            int correct = arr[i] ;
            if ( arr[i]!=arr[correct] && arr[i]< arr.length) {
                swap( arr , i, correct);
            }else{
                i++;
            }

        }
      for (int j = 0; j < arr.length; j++) {
          if(arr[j]!= j){
              return  j ;
          }


      }


      return arr.length ;
  }

}
