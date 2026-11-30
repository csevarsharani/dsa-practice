package practice;

public class removeDuplicate {
    public static int remove(int arr[]){
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[i]<arr[j]){
                int temp=arr[i+1];
                arr[i+1]=arr[j];
                arr[j]=temp;
                i++;

            }
        }
        return i+1;
    }
    public static void main(String[]args){
        int arr[]={0,1,1,1,2,2,3,4,4};
        int sizeOfNewArr=remove(arr);
        System.out.println(sizeOfNewArr);
    }
    
}
