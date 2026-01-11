public class LowerBound {
    public static void main(String[] args) {
        int []arr ={1,2,3,4,5,6,7,8,9};
        int target = 5;
        System.out.println(lowerbound(arr,target));
    }
    static int lowerbound(int []arr,int target){
        int start = 0;
        int end = arr.length-1;
        for(int i=0;i<arr.length;i++){
            int mid = start + (end-start)/2;
            if(arr[mid]<target){
                start = mid+1;
            }
            if(arr[mid]>=target)
                
        }
    }
}
