// class FrontMiddleBackQueue {
//     Deque<Integer> front ;
//     Deque<Integer> back ;
//     public FrontMiddleBackQueue() {
//         front = new ArrayDeque<>();
//         back = new ArrayDeque<>();
//     }
    
//     // Keep front.size() <= back.size() <= front.size() + 1
//     private void rebalance()
//     {
//         if(front.size() > back.size())
//             back.addFirst(front.removeLast());
        
//         else if(back.size() > front.size()+1)
//             front.addLast(back.removeFirst());
//     }

//     public void pushFront(int val) {
//         front.addFirst(val);
//         rebalance();
//     }
    
//     public void pushMiddle(int val) {
//         front.addLast(val);
//         rebalance();
//     }
    
//     public void pushBack(int val) {
//         back.addLast(val);
//         rebalance();
//     }
    
//     public int popFront() {
//         if(back.isEmpty())
//             return -1;
//         int val = front.isEmpty() ? back.removeFirst() : front.removeFirst();
//         rebalance();
//         return val;
//     }
    
//     public int popMiddle() {
//         if(back.isEmpty())
//             return -1;
//         int val=(front.size()==back.size() ? front.removeLast() : back.removeFirst());
//         rebalance();
//         return val;
//     }
    
//     public int popBack() {
//         if (back.isEmpty()) 
//             return -1;
//         int val = back.removeLast();
//         rebalance();
//         return val;
//     }
// }

//Array List Aproach
class FrontMiddleBackQueue {
    private final List<Integer> q;
    public FrontMiddleBackQueue() {
        q = new ArrayList<>();
    }
    public void pushFront(int val) {
        q.addFirst(val);
    }

    public void pushMiddle(int val) {
        q.add(q.size() / 2, val);
    }

    public void pushBack(int val) {
        q.addLast(val);
    }

    public int popFront() {
        return q.isEmpty() ? -1 : q.removeFirst();
    }

    public int popMiddle() {
        return q.isEmpty() ? -1 : q.remove((q.size() - 1) / 2);
    }

    public int popBack() {
        return q.isEmpty() ? -1 : q.removeLast();
    }
}


/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */