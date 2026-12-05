class MedianFinder {
    PriorityQueue<Integer> firstHalf;
    PriorityQueue<Integer> secondHalf;

    public MedianFinder() {
        this.firstHalf = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        this.secondHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        // push element to one of the halves (always start with firstHalf)
        firstHalf.offer(num);
        
        // move from first half to guarantee secondHalf only holds the larger numbers
        secondHalf.offer(firstHalf.poll());
        
        // move from second half to keep firstHalf size equal or 1 element larger
        if (firstHalf.size() < secondHalf.size()) {
            firstHalf.offer(secondHalf.poll());
        }
    }
    
    public double findMedian() {
        if (firstHalf.size() > secondHalf.size()) {
            return firstHalf.peek(); 
        } else {
            return (firstHalf.peek() + secondHalf.peek()) / 2.0;
        }
    }
}