public class Upperbound {
    public static void main(String[] args) {
        int []arr ={1,3,5,6};
        int target = 7; 
        System.out.println(UBound(arr,target));
    }
    static int UBound(int []arr,int target){
        int start =0;
        int end = arr.length-1;
        int mid = (start+end)/2;;
        for(int i=0;i<arr.length;i++){
            mid = (start+end)/2;
            if(arr[arr.length-1]<target){
                return arr.length;
            }
            if(arr[mid]<target){
                start = mid+1;
            }
            if(arr[mid]==target){
                return mid;
            }
            if(arr[mid]>target){
                end=mid;
            }
        }
        return mid;
    }
}
