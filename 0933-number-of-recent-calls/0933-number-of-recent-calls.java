class RecentCounter {
    List<Integer> arr;
    public RecentCounter() {
       arr=new ArrayList<>();
    }
    
    public int ping(int t) {
        arr.add(t);
        int count=0;
        int i=arr.size()-1;
        while(i>=0 && arr.get(i)>=t-3000){
            count++;
            i--;
        }
        return count;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */