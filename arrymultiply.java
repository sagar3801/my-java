public class arrymultiply {
    public static  void main(String args[]){
        int arr[]={10,20,30,40,50,60,70,80,90,100};
        int mult=1;
        for(int i=0;i<arr.length;i++){
            mult*=arr[i];
        }
        System.out.println(mult);

    } 
}
