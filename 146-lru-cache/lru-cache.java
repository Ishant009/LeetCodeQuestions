class LRUCache {
    LinkedHashMap<Integer, Integer> map;
    int capacity = 0;
    public LRUCache(int capacity) {
        map = new LinkedHashMap<>(capacity);
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            int temp = map.remove(key);
            map.put(key, temp);
            return temp;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(!map.containsKey(key)){
            if( map.size()>=capacity){
            for(Map.Entry<Integer, Integer> entry : map.entrySet()){
                map.remove(entry.getKey());
                break;
            }
            }
             map.put(key, value);
            
        }else{
            map.remove(key);
            map.put(key, value);
        }
       
        // System.out.println(map);
        return;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */