class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer> list=new ArrayList<>();
        for(int num:nums){
            list.add(num);
        }
        int operation=0;
        while(true){
            boolean sorted=true;
            for(int i=0;i<list.size()-1;i++){
                if(list.get(i)>list.get(i+1)){
                    sorted=false;
                    break;
                }
            }
            if(sorted)
            break;
            int minSum=Integer.MAX_VALUE;
            int minIndex=0;
            for(int i=0;i<list.size()-1;i++){
                int sum=list.get(i)+list.get(i+1);
                if(sum<minSum){
                    minSum=sum;
                    minIndex=i;
                }
            }
            list.set(minIndex,minSum);
            list.remove(minIndex+1);
            operation++;
        }
        return operation;
    }
}
