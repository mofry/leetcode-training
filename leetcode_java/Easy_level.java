public class Solution {

    public int removeElement(int[] nums, int val) {

        int k=0;
        int p1=0,p2=nums.length-1;
        int temp=0;

        if (nums.length==0) return 0;

        while (p1!=p2) {
            if (nums[p1]==val) {

                

                while(nums[p2]==val && p1!=p2) {
                    p2--;
                }

                temp=nums[p1];
                nums[p1]=nums[p2];
                nums[p2]=temp;
                



            }
            if (p1!=p2) p1++;
            

            //System.out.println(p1);

            
        }

    
        for(int j : nums) {
            if (j!=val) k++;
        }
        for(int i : nums) {

            System.out.println(i + "");
        }
        System.out.println("nbre_elt_!=_val = "+k +" "+ p1);

        return k;
    }
        
}
