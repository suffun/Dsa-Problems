class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count =0;
        for(int i =0; i<n; i++){
            if(arr[i] != 'H') continue;
            if (i > 0 && arr[i - 1] == 'Y') continue;
            if(i+1 < n && arr[i+1] =='.'){
                arr[i+1] = 'Y';
                count++;
            }
            else if(i > 0 && arr[i-1] == '.'){
                arr[i-1] = 'Y';
                count++;
            }
            else{
                return -1;
            }
        }
        return count;

    }
}