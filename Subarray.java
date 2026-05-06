class array{
    public static void printSubarray(int numbers[]){
        int ts=0;
    int maxSum=Integer.MIN_VALUE;
    int minSum=Integer.MAX_VALUE;

        for(int i=0; i<numbers.length;i++){
            int start =i;
            for(int j=i; j<numbers.length;j++){
                int end=j;
                int sum=0;
                for(int k=start; k<=end; k++){
                    System.out.print(numbers[k]+" ");
                    sum+=numbers[k];
                }
                System.out.print("="+sum);
                if(sum>maxSum){
                    maxSum=sum;
                }
                if(sum<minSum){
                    minSum=sum;
                }
                ts++;
        
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total subarray="+ts);
        System.out.println("Maxsum subarray sum:"+maxSum);
         System.out.println("Minsum subarray sum:"+minSum);


    }
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10};
        printSubarray(numbers);
    }
}