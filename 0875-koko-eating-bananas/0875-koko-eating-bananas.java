class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int first = 0;
        // if(piles.length==1){
        //     first = piles[0]/h;
        //     if(piles[0]%h!=0) first++;
        //     return first;
        // }
        int j = -1;
        int response = -1;
        for(int i=0;i<piles.length;i++){
            j = Math.max(j, piles[i]);
        }
        int i=1;
        
        while(i<=j){
            int mid = (i+j)/2;
           
            System.out.println(i+"   "+j+"   "+  mid);
            long hoursTaken =timeToEatBanana(piles, mid);
          
            // if(hoursTaken==h) return mid;
            
            if(hoursTaken<=h){
                System.out.println("hii");
                response = mid;
                j = mid-1; 
            }else{    
                i = mid+1;
            }
           
        } return response;
    }
        public long timeToEatBanana(int[] piles, int mid){
            long hourSum = 0;
            
            for(int i=0;i<piles.length;i++){
                hourSum += piles[i]/mid;
                if(piles[i]%mid!=0){
                    hourSum++;
                }
            }
            return hourSum;
        }
    
}

// 2, 3,4,6 ==15
// 1,2,3,4 ==10