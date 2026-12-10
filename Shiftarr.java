public class Shiftarr{
    static int insert(int[] data, int n , int i , int value){
        for(int k = n-1 ; k>=i ; k--){ // start from end && n-1 mean index for arr 
            data[k+1] = data[k];  //move each item one place right 
        }
        data[i] = value;
        return n + 1;
    }
    static int remove(int[] data, int n , int i){
        for (int k = i;k<n-1;k++){ //start from i 
            data[k] = data[k+1]; // move each item one place left
        }
        return n-1;
    }
    static void printArray(int[] data, int n){
        for (int i = 0 ; i<n ; i++){
            System.out.print(data[i]+ " ");
        }
        System.out.println();
    }
    //n : number of element 
    //i : index for value
    //value 
    public static void main(String[] args){
        int[] data = {10,20,30,40,50,60,70,80,90};
        int n = 4;  
        printArray(data,n);
        n = insert(data,n,1,15);
        printArray(data,n);
         n = remove(data,n,1);
        printArray(data,n);
    }
}
