class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = 0;
        int j = 0;
        

        while(i<m){
            if(n != 0 && m != 0 && nums1[i] > nums2[j]){
                int k = nums1[i];
                nums1[i] = nums2[j];
                nums2[j] = k;
            }
            i++;
        }

        j = 0;
        i = m;
        while(i<m+n){
           nums1[i] = nums2[j];
           i++;
           j++;
        }

        Arrays.sort(nums1);
 
    }   
}

















//  int k = (m+n)-1;
//         int j = n-1;
//         int i = m-1;

//         while(i>=0 && j>=0){
//             if(nums1[i] < nums2[j]){
               
//                 nums1[k] = nums2[j];      

//                 j--;
//                 k--;
//             }else{
                
//                 nums1[k] = nums1[i];
//                 i--;
//                 k--;
//             }
           
//         }

//          while (j >= 0) {
//             nums1[k] = nums2[j];

//             j--;
//             k--;
//         }





    //    int i = m-1;
    //    int j = n-1;
    //    int k = (m+n)-1;

    //    while(i>=0 && j>=0){
    //     if(nums1[i] > nums2[j]){

    //         nums1[k] = nums1[i];
    //         k--;
    //         i--;
    //     }
    //     else{
    //         nums1[k] = nums2[j];
    //         k--;
    //         j--;
    //     }
    //    }

    //    while(j>=0){
    //         nums1[k] = nums2[j];
    //         k--;
    //         j--;
    //     }


















//  int i = m-1;
//         int j = n-1;

//         int k = m+n-1;

//         while(j>=0){
//              if((i>=0) && nums1[i] > nums2[j]){
//                 nums1[k] = nums1[i];
//                 i--;
//              }else{
//                 nums1[k] = nums2[j];
//                 j--;
//              }
//              t--;
//         }