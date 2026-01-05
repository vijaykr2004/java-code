public class Quick {
    static void QuickSort(int []arr,int low,int high){ 
        if(low<high){
            int pivotindex=partittion(arr,low,high);
            QuickSort(arr,low,pivotindex-1);
            QuickSort(arr,pivotindex+1,high);
        }
    }
    static int partittion(int arr[],int low,int high){
        int pivot=arr[high];
        int i=low-1;
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }


        }
        int temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;
        return i+1;
    }

    public static void main(String[] args) {
        int [] arr={5,4,3,9,8,1,2,7,6};
        for (int i : arr) {
            System.out.print(i+" ");
            
        }
        QuickSort(arr,0,arr.length-1);
        System.out.println();
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
}
