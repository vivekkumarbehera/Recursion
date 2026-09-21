package NumberPrograms;

public class PerfactNumber {
    public static void main(String[] args) {
        System.out.println(Perf(12,12));
    }
   public static boolean Perf(int num , int target){
        int sum = 0;
       for (int i = 0; i <num ; i++) {
           if(sum == target){
               return true;
           }
           sum += i;
       }
       return false;
   }
}
