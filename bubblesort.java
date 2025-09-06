public class bubblesort {
    public static void main(String[] args) {
        int nums[]={6,7,2,8,9,4};
        int size=nums.length;
        int temp=0;
        int minIndex=-1;

        // for(int i=0;i<size;i++){
        //     for(int j=0;j<size-i-1;j++){
        //         if(nums[j]>nums[j+1]){
        //             temp=nums[j];
        //             nums[j]=nums[j+1];
        //             nums[j+1]=temp;
        //         }

        //     }

        // }
        //selection sort
        for(int i=0;i<size-1;i++){
            minIndex=i;
            for(int j=i+1;j<size;j++){
                if(nums[minIndex]>nums[j]){
                    minIndex=j;
                }

            }
            temp=nums[minIndex];
            nums[minIndex]=nums[i];
            nums[i]=temp;

         System.out.println();   
        for(int n:nums){
            System.out.print(n+" ");
        }
        }
        System.out.println();
        for(int n:nums){
            System.out.print(n+" ");
        }

            // insertion sorting
        System.out.println();
        int arr[]={5,6,2,3,1};
        for(int i=1;i<arr.length;i++ ){
            int key=arr[i];
            int j=i-1;

            while (j>=0 && arr[j]>key) {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }

        for(int num:arr){
            System.out.print(num+" ");
        }

    }
    
}
