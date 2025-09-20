public class maxarry {
    public static void main(String args[]){
        int max=Integer.MIN_VALUE;
        int arry[]={10,1000,50,30,60};
        for(int i=0;i<arry.length;i++){
            if(arry[i]>max){
                max=arry[i];
                
            }
        }
        System.out.println(max);

    }
}
