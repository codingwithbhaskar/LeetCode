class MyStack {
    private Queue<Integer> q;

    public MyStack() {
        // Use ArrayDeque instead of new Queue<>()
        q = new ArrayDeque<>();
    }
    
    public void push(int x) {
        q.offer(x);
        int size = q.size();
        // Move all previous elements behind the newly added element
        for (int i = 0; i < size - 1; i++) {
            q.offer(q.poll());
        }
    }
    
    public int pop() {
        return q.poll();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */