package DSA;
public class ArrayQuestion {
    // remove even int from array
    public static  int[] removeEven(int[]arry){
        int oddcount=0;
        for(int i=0;i<arry.length;i++){
            if(arry[i]%2!=0){
                oddcount++;
            }
        }
        
        int[] result=new int[oddcount];
        int indx=0;
        for(int i=0;i<arry.length;i++){
            if(arry[i]%2!=0){
                result[indx]=arry[i];
                indx++;
            }
        }
        return result;

    }

    public static void printArray(int[]arry){
        for(int a:arry){
            System.out.print(a);
        }
    }

    //Reversing an array
    public static void reverse(int[]arry,int start,int end){
        while (start<end) {
             int temp=arry[start];
             arry[start]=arry[end];
             arry[end]=temp;
             start++;
             end--;
        }
    }

    //min value in array
    public static void minArry(int[]arry){
        int min=arry[0];
        for(int i=0;i<arry.length;i++){
            if(arry[i]<min){
                min=arry[i];
            }
        }
        System.out.println("min"+min);


    }

    // second max value
    public static void secmax(int[]arry2){
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MAX_VALUE;

        for(int i=0;i<arry2.length;i++){
            if(arry2[i]>max){
                secondmax=max;
                max=arry2[i];
            }
            else if(arry2[i]>secondmax && arry2[i]!=max){
                secondmax=arry2[i];
            }
        }

        System.out.println("max:"+max+" "+"secmax:"+secondmax);
    }
    
    // moving 0 to last without displacing other numbers order
    public static void zero(int[]arry3){
        int j=0;
        for(int i=0;i<arry3.length;i++){
            if(arry3[i]!=0 && arry3[j]==0){
                int temp=arry3[i];
                arry3[i]=arry3[j];
                arry3[j]=temp;
            }
            if(arry3[j]!=0){
                j++;
            }
        }
        printArray(arry3);

    }

    //resizing an array
    public static  int[] resize(int[]arry,int capacity){
        int []temp=new int[capacity];
        for(int i=0;i<arry.length;i++){
            temp[i]=arry[i];
        }
        return temp;
    
    }
    
    //missing num in array
    public static int missnum(int[]array){
        int n=array.length+1;
        int sum=n*(n+1)/2;
        for(int i:array){
            sum=sum-i;
        }
        return sum;

    }

    //palindrom string
    public static boolean palindrom(String word){
        char[] chararray=word.toCharArray();
        int start=0;
        int end=chararray.length-1;
        while (start<end) {
            if(chararray[start]!=chararray[end]){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }


    public static void main(String[] args) {
        int [] arry={2,3,4,7,10,6,5};
        printArray(arry);
        int[]result=removeEven(arry);
        System.out.println();
        printArray(result);
        System.out.println();

        reverse(arry,  0, arry.length-1);
        printArray(arry);
        System.out.println();

        minArry(arry);

        int [] arry2={13,34,2,34,33,1};
        secmax(arry2);
        arry2=resize(arry2, arry2.length*2);
        System.out.println(arry2.length);
        for(int n:arry2){
            System.out.print(n);
        }
        
        System.out.println();
        int[] arry3={8,1,0,2,1,0,2};
        zero(arry3);
                
        //finding missing num in array
        int[]arry4={2,4,1,8,6,3,7};
        System.out.println();
        System.out.println("missing num is "+missnum(arry4));

        //palindrom
        System.out.println(palindrom("madam"));
    
    }
}
