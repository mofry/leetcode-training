public class Easy_level {

    public int removeElement(int[] nums, int val) {

        int k=0;
        int p1=0,p2=nums.length-1;
        int temp=0;
    //Principe : avoir 2 index. 1 au début et l'autre en fin. à chaque fois que p1 tombe sur val le mettre à l,index p2.
    //on s,arrange à ce que p2 sooit toujours à un index différent de val pour pouvoie faire l'échange 
        if (nums.length==0) return 0;  //penser aux listes vides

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
        



    public static void main(String[] argv) {

        Easy_level test =new Easy_level();

        int[] nums={3,2,2,3};

        test.removeElement(nums,3);
    }

}


