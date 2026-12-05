class MedianFinder {
    PriorityQueue<Double> firstHalf;
    PriorityQueue<Double> secondHalf;

    public MedianFinder() {
        this.firstHalf = new PriorityQueue<>((a, b) -> Double.compare(b, a));
        this.secondHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        double dnum = (double) num;
        // push element to one of the halves
        if(!firstHalf.isEmpty() && dnum > firstHalf.peek()){
            secondHalf.offer(dnum);
        } else if(!secondHalf.isEmpty() && dnum < secondHalf.peek()){
            firstHalf.offer(dnum);
        } else{
            firstHalf.offer(dnum);
        }
        int sizeDiff = firstHalf.size() - secondHalf.size();
        if(sizeDiff == 2){ // move from first half
            secondHalf.offer(firstHalf.poll());
        } else if(sizeDiff == -2){ // move from second half
            firstHalf.offer(secondHalf.poll());
        }
    }
    
    public double findMedian() {
        int n = firstHalf.size() + secondHalf.size();
        double med;
        if(n % 2 == 0){
            med = (firstHalf.peek() + secondHalf.peek()) / 2.0;
        } else{
           if(firstHalf.size() > secondHalf.size()){
            med = firstHalf.peek();
           } else{
            med = secondHalf.peek();
           }
        }
        return med;
    }
}