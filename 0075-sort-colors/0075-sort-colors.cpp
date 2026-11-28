class Solution {
public:
    void sortColors(vector<int>& nums) {
        
        int arr[3] = {0,0,0};

        for(int i=0; i<nums.size(); i++){
            if(nums[i] == 0)
                arr[0]++;
            else if (nums[i] == 1)
                arr[1]++;
            else
                arr[2]++;
        }

        int i=0;
        while(arr[0]--){
            nums[i] = 0;
            i++;
        }

        while(arr[1]--){
            nums[i] = 1;
            i++;
        }

        while(arr[2]--){
            nums[i] = 2;
            i++;
        }
    }
};