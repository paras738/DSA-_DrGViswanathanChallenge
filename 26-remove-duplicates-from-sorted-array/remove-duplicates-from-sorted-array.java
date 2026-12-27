class Solution {
    public int removeDuplicates(int[] arr) {
        
       
       int i=0;
       int j=1;
       int k=0;
       while(j<arr.length)
       {
         if(arr[i]!=arr[j])
         {
            
            i++;
            arr[i]=arr[j];
            
            
           
            j++;
            k++;
         }

         else
         { 

             j++;
              
            
         }
       }
       
 return k+1;}
}