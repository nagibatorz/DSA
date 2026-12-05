class MedianFinder {
    PriorityQueue<Integer> firstHalf;  // Max-Heap (smaller numbers)
    PriorityQueue<Integer> secondHalf; // Min-Heap (larger numbers)

    public MedianFinder() {
        this.firstHalf = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        this.secondHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        // 1. Push element to one of the halves
        if (!firstHalf.isEmpty() && num > firstHalf.peek()) {
            secondHalf.offer(num);
        } else if (!secondHalf.isEmpty() && num < secondHalf.peek()) {
            firstHalf.offer(num);
        } else {
            firstHalf.offer(num);
        }
        
        // 2. Balance the heaps
        int sizeDiff = firstHalf.size() - secondHalf.size();
        if (sizeDiff == 2) { 
            // move from first half
            secondHalf.offer(firstHalf.poll());
        } else if (sizeDiff == -2) { 
            // move from second half
            firstHalf.offer(secondHalf.poll());
        }
    }
    
    public double findMedian() {
        int sizeDiff = firstHalf.size() - secondHalf.size();
        
        if (sizeDiff == 0) {
            // Even number of elements: average of both tops
            return (firstHalf.peek() + secondHalf.peek()) / 2.0;
        } else if (sizeDiff > 0) {
            // firstHalf has the extra element
            return firstHalf.peek();
        } else {
            // secondHalf has the extra element
            return secondHalf.peek();
        }
    }
}