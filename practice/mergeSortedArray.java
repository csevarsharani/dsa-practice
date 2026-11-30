package practice;

public class mergeSortedArray {
    public static void merge(int arr1[],int arr2[],int m,int n){
        int i=m-1,j=n-1,x=m+n-1;
        while(i>=0 && j>=0){
            if(arr1[i]<arr2[j]){
                arr1[x]=arr2[j];
                x--;
                j--;

            }
            else{
                arr1[x]=arr1[i];
                x--;i--;
            }
        }
        while(j>=0){
            arr1[x]=arr2[j];
            j--;x--;
        }

    }
    public static void main(String[]args){
        int arr1[]={1,2,3,0,0,0};
        int arr2[]={2,5,6};
        int m=3,n=3;
        merge(arr1,arr2,m,n);
        for(int i=0;i<6;i++){
            System.out.print(arr1[i]+" ");
        }

    }
}
