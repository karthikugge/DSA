class Solution {
    public int[] replaceElements(int[] arr) {
        int i=0;

        for( i =0;i<arr.length-1;i++){
            int max = arr[i+1];
            for(int j = i+1;j<arr.length;j++){
                if(max<arr[j]){
                    max = arr[j];
                }
                
            }
            
            arr[i]=max;
           
            

        }
        arr[i] = -1;
        return arr;
        
    }
}