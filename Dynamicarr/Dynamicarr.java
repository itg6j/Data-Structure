public class Dynamicarr implements ListADT{
    int[] data = new int[4];
    int size = 0;
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public int get(int i){
        return data[i];
    }
    public int set (int i , int e){
        return data[i] = e;
    }
    public void add(int i , int e){
        if(size == data.length){
            resize();
        }
        for (int k = size-1 ; k>=i ; k--){
            data[k+1] = data[k];
        }
        data[i] = e;
        size ++;
    }
    public void add(int e){
        add(size,e);
    }
    public int remove(int e ){
        if(isEmpty() == true){
            return 0;
        }
        int answer = data[e];
        for (int k = e ; k <size; k++){
            data[k] = data[k+1];
        }
        size--;
        return answer;
    } 
    public void resize(){
        int[] temp = new int[data.length * 2];
        for(int k = 0 ; k < size ; k++){
            temp[k] = data[k];
        }
        data = temp;
    }
    public void print(){
        for(int k = 0 ; k<size ; k++){
            System.out.print(data[k]+" ");
        }
        System.out.println();
    }
}
