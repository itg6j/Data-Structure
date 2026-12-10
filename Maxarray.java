public class Maxarray{
    public static void main (String[] args){
        int[] data = {3,9,2,7};
        int max = 0;
        for (int i = 0; i<data.length; i++){
            if (data[i]>max){
                max = data[i]; 
            }
        }
        System.out.println("[+] The max number is : "+max);
    }
}
