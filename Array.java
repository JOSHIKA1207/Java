/*public class Array {
    public static void main(String[] args){
        String[] play=new String[3];
    play[0]="hi";
play[1]="saptingala";
play[2]="en panringa";

System.out.println(play[0]);    }
    
}*/
/*class Array{
    public static void main(String[] args){
        String play[]={"hi","kk","ll"};//inga size mention panakudathu bc java gets confuse ;
        System.out.println(play[2]);
    }
}*/
/*import java.util.*;
class Array{
    public static void main(String[] args) {
        int[] arr=new int[3];
        int i;
        Scanner sc=new Scanner(System.in);
        for( i=0;i<arr.length;i++){//length for num//length() for string;
            arr[i]=sc.nextInt();

         
        }
        
         System.out.println(arr[0]+arr[1]+arr[2]);
    }}*/
/*import java.util.*;
class Array{
    public static void main(String[] args) {
        int i;
        Scanner ss=new Scanner(System.in);
        int [] Arr=new int[5];
    for(i=0;i<Arr.length;i++){
        Arr[i]=ss.nextInt();
    }
for( i=0;i<Arr.length;i++){// here <= nu kudutha error varum as it take the last index too;
    System.out.println(Arr[i]);
    
}}}*/

/*public class Array {

    public static void main(String[] args) {
        int [] Arr=new int[]{1,2,3,4,5,6,7,8,9,10};
        for(int i=0;i<10;i++){
            System.out.println(Arr[i]);
        }

    }
}*/
/*import java .util.*;
public class Array{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int a= ss.nextInt();
        int Arr[]=new int[10];
        //{1,2,3,4,5,6,7,8,9,10};
        for(int i=0;i<Arr.length;i++){
            Arr[i]=ss.nextInt();}
            for(int i=0;i<Arr.length;i++){
                int b=a*Arr[i];
                System.out.println(Arr[i]+"*"+a+"="+b);        }
    }
}
*/
/*import java.util.*;
public class Array {

    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        int n=ss.nextInt();
        int Arr[]=new int[n];
        for(int i=0;i<n;i++){
            Arr[i]=ss.nextInt();
            
        }
        for(int i=0;i<n;i++){
            System.out.println(Arr[i]);
            ss.close();
        }
    }
}*/
