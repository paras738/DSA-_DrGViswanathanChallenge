class Solution {
    public int[] rearrangeArray(int[] nums) {
         int i=0;
         int j=0;
         int k=0;

         int res[]= new int[nums.length];

        while(i<nums.length && j<nums.length)
        {

            if(nums[i]>0 && nums.length>1)
            {
                if(nums[j]<0)
                {
                    res[k]=nums[i];
                    res[k+1]=nums[j];
                    k=k+2;
                   
                    i++;
                    j++;
                    continue;
                } 
            }

            if(nums[i]<0 && nums.length>1)
            {
                    i++;
            }

            if(nums[j]>0 && nums.length>1)
            {
                    j++;
            }

             
            
             
             
             
           
             

            
        } 
        
    
  return res;}
}