public class minarry {
    public static int minarrys(int arry[] ){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arry.length;i++){
            if(arry[i]<min){
                min = arry[i];

            }
            
        }
        return min;
        
    }
    public static void main(String args[]){
        int arry[]={10,20,2,500};
        System.out.println(minarrys(arry));

    }
}
