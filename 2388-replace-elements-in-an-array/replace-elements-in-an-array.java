class Solution {
    public int[] arrayChange(int[] arr, int[][] opr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0; i<arr.length; i++){
            map.put(arr[i],i);
        }
        for(int[] ele : opr){
            int oldVal = ele[0];
            int newVal = ele[1];

            int idx = map.get(oldVal);
            arr[idx] = newVal;
            map.remove(oldVal);
            map.put(newVal,idx);
        }
        return arr;
    }
}