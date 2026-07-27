public class arrays {
    int arr[]={10,20,30,40,50};
    int sum=0;
    int sum_of_elements_in_array(){
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        return sum;
    }
    int avarage(){
        int avarage=sum/arr.length;
        return avarage;
    }
    public static void main(String[] args){
        arrays a=new arrays();
        for(int i=0;i<a.arr.length;i++){
            System.out.print(a.arr[i]+" ");
        }
        System.out.println();
        System.out.println("the sum of elemetns in an array:"+a.sum_of_elements_in_array());
        System.out.println("the avarage of elements in a array is:"+a.avarage());

    }
}
