class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        n=len(nums)
        left=[0 for _ in range(n)]
        right=[0 for _ in range(n)]

        count=0
        for i in range(n):
            left[i]=count
            
            if i==0:
                count+=1
            else:
                if nums[i-1]<=nums[i]:
                    count+=1
                else:
                    count=1
        
        count=0

        for i in range(n-1,-1,-1):
            right[i]=count
            if i==n-1:
                count+=1
            else:
                if nums[i]<=nums[i+1]:
                    count+=1
                else:
                    count=1
    
        ans=0
        for i in range(n): # taking ith element as changable
            if i==0:
                ans=max(ans,1+right[0])
            elif i==n-1:
                ans=max(ans,1+left[n-1])
            else:
                if nums[i+1]>=nums[i-1]:
                    ans=max(ans,1+left[i]+right[i])
                else:
                    ans=max(ans,1+left[i],1+right[i])
        return ans




            
            

        