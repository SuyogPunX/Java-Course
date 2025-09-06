public class LinearAndBinarysearch {
    public static void main(String[] args) {
        int nums[] = {5, 7,9,11, 13};
        int target = 11;
        //int result = LinearSearch(nums, target);
        int result = BinarySearch(nums, target,0,nums.length-1);

        if (result != -1) {
            System.out.println("Index value is: " + result);
        } else {
            System.out.println("Not found");
        }
    }

    public static int LinearSearch(int[] nums, int target) {
        for (int i = 0; i <nums.length; i++) {
            if (nums[i] == target) {
                return i; // return the index if target is found
            }
        }
        return -1; // return -1 if target is not found
    }

    public static int BinarySearch(int[] nums, int target,int left,int right) {
       //5,7,9,11,13
       /* int left=0;
       int right=nums.length-1;
       while (left<=right) {
        int mid=(left+right)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]<target){
            left=mid+1;
        }
        else{
            right=mid-1;
        }
 
       }*/
       
       //using recursive
       if(left<=right){
        int mid=(left+right)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]<target){
            return BinarySearch(nums,target,mid+1,right);
        }
        else{
            return BinarySearch(nums,target,left,mid-1);
        }
       }
       
        return -1; 
    }
}
