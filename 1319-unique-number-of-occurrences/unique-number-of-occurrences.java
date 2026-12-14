
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        int[] count = new int[n];
        int[] freq = new int[n];
        int k = 0;

        for(int i=0;i<n;i++){
            boolean found = false;

            for(int j=0;j<k;j++){
                if(arr[i] == count[j]){
                    found = true;
                    break;
                }
            }

            if(!found){
                count[k] = arr[i];
                k++;
            }
        }

        for(int i=0;i<k;i++){
            for(int j=0;j<n;j++){
                if(count[i] == arr[j]){
                    freq[i]++;
                }
            }
        }

        for(int i=0;i<k;i++){
            for(int j=i+1;j<k;j++){
                if(freq[i] == freq[j]){
                    return false;
                }
            }
        }

        return true;
    }
}
