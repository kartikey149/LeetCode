class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==0){
                arr[bulbs.get(i)]=1;
            }
            else{
                arr[bulbs.get(i)]=0;
                // System.out.println(arr[bulbs.get(i)]);
            }
        }
        List<Integer> ls=new ArrayList<>();
        Set<Integer> s=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==1){
                System.out.println(arr[bulbs.get(i)]);
                // ls.add(bulbs.get(i));
                s.add(bulbs.get(i));
            }
            
        }
        for(Integer i:s){
            ls.add(i);
        }
        Collections.sort(ls);
        return ls;
    }
}