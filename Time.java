public class test{
    public static void main(String args[]){
        long str = System.nanoTime();
        for (int i = 0;i<100;i++){
        }
        long end = System.nanoTime();
        double second = (end-str)/1000000000.0;
        System.out.print("[+] The time is : "+second);
    }
}
