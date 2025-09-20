public class arrymultiply1 {
    public static void main(String args[]){
        int arry[]={2,3};
        int mult=1;
        for(int x:arry){
            mult*=x;
            System.out.println(x);
        }
        System.out.println(mult);
    }
}
