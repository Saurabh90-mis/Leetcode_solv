class Solution {
    public int[] twoSum(int[] numbers, int target) {
         int st=0,end=numbers.length-1;
       int arr[]=new int[2];
       while(st < end){
            if(numbers[st]+numbers[end]==target){
               arr[0]=st+1;
               arr[1]=end+1;
               break;
            }
            if(numbers[st]+numbers[end] > target){
                end--;
            }else{
                st++;
            }
       }
       return arr;
    }
}