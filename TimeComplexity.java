public class test{
    public static void main (String[] args){
        long startTime = System.nanoTime();
        int[] data = {3,9,2,7};
        int max = 0;
        for (int i = 0; i<data.length; i++){
            if (data[i]>max){
                max = data[i]; 
            }
        }
        long endTime = System.nanoTime();
        long Time = endTime-startTime;
        double secTime = Time/1000000000.0;
        System.out.println("[+] Time (s) : "+secTime);
        System.out.println("[+] The max number is : "+max);
    }
}
