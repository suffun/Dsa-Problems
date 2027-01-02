class Solution {
    public int secondHighest(String s) {
        StringBuilder sb = new StringBuilder();
    
        for(char ch :  s.toCharArray()){
            if (ch >= '0' && ch <= '9') sb.append(ch);
        }
        int largest = -1;
        int secLargest = -1;
        for(int i =0;i <sb.length();i++){
            int ele = sb.charAt(i) - '0';
            if(ele > largest){
                secLargest  = largest;
                largest = ele;
            }
            else if(ele < largest && ele > secLargest) secLargest = ele;
        }
        return secLargest;
    }
}