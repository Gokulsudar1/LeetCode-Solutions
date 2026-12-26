class Solution {
    public int candy(int[] arr) {
        int c[] = new int[arr.length];
        for(int i=0;i<c.length;i++){
            c[i] = 1;
        }
        for(int i=1;i<arr.length;i++){
            if(arr[i] > arr[i-1]){
                c[i] = c[i-1]+1;
            }
        }
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i] > arr[i+1]){
                c[i] = Math.max(c[i],c[i+1]+1);
            }
        }
        int sum = 0;
        for(int i=0;i<c.length;i++){
            sum+=c[i];
        }
        return sum;
    }
}