class BrowserHistory {
     Deque<String> currTabs;
     Deque<String> forwardTabs;
    public BrowserHistory(String homepage) {
        currTabs=new ArrayDeque<>();
        currTabs.push(homepage);
        forwardTabs=new ArrayDeque<>();
    }
    
    public void visit(String url) {
        while(!forwardTabs.isEmpty()){
            forwardTabs.pop();
        }
        currTabs.push(url);
    }
    
    public String back(int steps) {
        while(currTabs.size()>1 && steps>0){
            forwardTabs.push(currTabs.pop());
            steps--;
        }
        return currTabs.peek();
    }
    
    public String forward(int steps) {
        while(!forwardTabs.isEmpty() && steps>0){
            currTabs.push(forwardTabs.pop());
            steps--;
        }
        return currTabs.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */