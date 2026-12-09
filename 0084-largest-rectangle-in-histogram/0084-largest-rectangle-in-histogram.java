class Solution {
    public int largestRectangleArea(int[] arr) {

        Stack<Integer> st = new Stack<>();

        int maxArea = 0;

        for(int i = 0; i<= arr.length; i++){
            int currHeight = (i==arr.length) ? 0: arr[i];

            while(!st.isEmpty() && currHeight < arr[st.peek()]){
                int height = arr[st.pop()];
                int left = (!st.isEmpty())? st.peek(): -1;
                int width = i - left - 1;
                maxArea = Math.max(maxArea, width*height);
            }
            st.push(i);
        }

        return maxArea;

        // //Brute Force
        // for(int i = 0; i<arr.length; i++){
        //     int left = i-1;
        //     int right = i+1;

        //     while(left >= 0 && arr[left] >= arr[i]){
        //         left--;
        //     }

        //     while(right < arr.length && arr[right] >= arr[i]){
        //         right++;
        //     }

        //     int width = right-left-1;
        //     maxArea = Math.max(maxArea, arr[i]*width);
        // }


    }
}












//Brute Force
//        int max = 0;

//         if(arr.length ==1){
//             return arr[0];
//         }
       
        
//         for(int i = 0; i<arr.length; i++){
//             int min = arr[i];
//             for(int j = i; j<arr.length; j++){
                
//                 min = Math.min(min, arr[j]);

//                 max = Math.max(max,(min*((j-i)+1)));
//             }
//         }
        
//         return max;




//         int maxArea = 0;
       
//         Stack<Integer> st = new Stack<>();

//         for(int i = 0; i<=arr.length; i++){
//             int curr = 0;

//             if(i == arr.length){
//                 curr = 0;
//             }else{
//                 curr = arr[i];
//             }

//             while(!(st.isEmpty()) && curr < arr[st.peek()]){
//                 int height = arr[st.pop()];
                

//                 int width = st.isEmpty()? i: i-st.peek()-1;
                
//                 maxArea = Math.max(maxArea, height * width);
//             }

//             if(i < arr.length){
//                 st.push(i);
//             }
         
//         }

//         return maxArea;









  // if(!st.isEmpty()){
        //     int curr = 0;

        //     while(!(st.isEmpty()) && curr < arr[st.peek()]){

        //         int height = arr[st.pop()];
        //         if(st.isEmpty()){
        //             j = -1;
        //         }else{
        //             j = st.peek();
        //         }

        //         area = Math.max(area, height*(arr.length-j-1));
        //     }

        // }





        
        // //Brute Force
        // int maxArea = 0;

        // for(int i = 0; i<arr.length; i++){
        //     int left = i;
        //     int right = i;

        //     while(left>0 && arr[left-1] >= arr[i]){
        //         left--;
        //     }

        //     while(right<arr.length-1 && arr[right+1] >= arr[i]){
        //         right++;
        //     }

        //     int weight = right - left +1;
        //     maxArea = Math.max(maxArea, arr[i] * weight);
        // }

        // return maxArea ;