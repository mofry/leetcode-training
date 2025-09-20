#include <stdio.h>
#include <stdlib.h>





/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* twoSum(int* nums, int numsSize, int target, int* returnSize) {
    
    int cmp=0;

    //nums= malloc(sizeof(int)*numsSize);
    
    if (!numsSize || !returnSize) return NULL;
   

    for (int i=0;i<numsSize;i++){

        for (int j=0;j<numsSize;j++){

            if (j!=i){
                if (nums[i]+nums[j]==target){
                    returnSize[cmp]=i;
                    returnSize[cmp+1]=j;
                    cmp=cmp+2;
                    *returnSize=*returnSize+2;
                }
            }
        }
    }
    return returnSize;

}



void merge(int* nums1, int nums1Size, int m, int* nums2, int nums2Size, int n) {

   //cuirseurs
   int i1=m-1,i2=n-1;
   int k=m+n-1;

   while (i1>=0 && i2>=0){



    if (nums2[i2]>nums1[i1]){
        nums1[k]=nums2[i2];
        i2--;
        k--;
    }

    else if (nums2[i2]<nums1[i1]){
        nums1[k]=nums1[i1];
        i1--;
        k--;
    }

    else{
        nums1[k]=nums1[i1];
        nums1[k-1]=nums1[i1];
        i1--;
        i2--;
        k-=2;
    }



   }

   if (i2>=0){
    for (int i=0;i<=i2;i++){
        nums1[i]=nums2[i];
    }
   }
    
}

//mercredi 06/08/25

int removeElement(int* nums, int numsSize, int val) {


    int end = numsSize-1;
    int start=0;
    int cmp=0;
    while (end!=start){

        printf("start : %d\n",start);
        printf("end : %d\n",end);


        while(nums[end]==val){
            nums[end]='_';
            end--;

        }
        if (nums[start]==val){

            nums[start]=nums[end];
            nums[end]=val;

        }
       
        start++;
         

    }

    for(int i=0;nums[i]!=val;i++){
        cmp++;
    }


    return cmp;
    

    



    
}






int main(){
    int *nums = malloc(4 * sizeof(int));
    nums[0] = 3;
    nums[1] = 2;
    nums[2] = 2;
    nums[3] = 3;

   // nums[3] = 15;
    /*int *returnSize=NULL;
    int *result=twoSum(nums,4,6,returnSize);
    printf("%d %d\n",result[0],result[1]);
    free(nums);
    free(returnSize);*/
    int k=removeElement(nums,3,2);
    printf("k= %d",k);
    return 0;
}