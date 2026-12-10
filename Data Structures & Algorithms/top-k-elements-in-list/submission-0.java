class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] res = new int[k];

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];

        for(int num : map.keySet()){
            int freq = map.get(num);

            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(num);
        }

        int index =0;

        for(int i =nums.length ; i>=0 && index<k; i--){
            if(bucket[i]!=null){
                for(int num : bucket[i]){
                    res[index++]=num;

                    if(index==k){
                        break;
                    }
                }
            }
        }

        return res;
    }
}
