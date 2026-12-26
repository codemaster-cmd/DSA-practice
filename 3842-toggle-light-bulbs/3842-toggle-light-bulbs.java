class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer , Boolean> map = new HashMap<>();

        for(int num : bulbs){
            map.put(num , false);
        }

        for(int num : bulbs){
            if(map.get(num) == false){
                map.put(num , true);
            }else{
                map.put(num , false);
            }
        }

        List<Integer> result = new ArrayList<>();

        for(int key : map.keySet()){
            if(map.get(key) == true){
                result.add(key);
            }
        }

        Collections.sort(result);


        return result;

        
    }
}