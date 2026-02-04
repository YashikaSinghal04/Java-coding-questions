class Max{
    static int maxElement(int[] arr,int n){
        int max=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6};
int n=arr.length;
int max=maxElement(arr, n);
System.out.println(max);
    }
}