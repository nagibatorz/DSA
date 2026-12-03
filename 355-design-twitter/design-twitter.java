// Posting tweets is only ever sequential in the context of the problem
class Twitter {
    // user => users followed
    Map<Integer, Set<Integer>> following;
    
    // user => tweets
    Map<Integer, List<int[]>> userTweets;

    // state tracking 
    int time;

    public Twitter() {
        this.following = new HashMap<>();
        this.userTweets = new HashMap<>();
        this.time = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        userTweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{time++, tweetId});
    }
    
    // Merge lists starting from most recent values
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        List<Integer> res = new ArrayList<>();
        following.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);
        // Prepopulate the heap with most recent from each user
        for(int followeeId : following.get(userId)){
            // only parse users that have active tweets
            if(userTweets.containsKey(followeeId)){
                List<int[]> tweets = userTweets.get(followeeId);
                int idx = tweets.size() - 1;
                int[] mostRecent = tweets.get(idx);
                pq.offer(new int[]{mostRecent[0], mostRecent[1], followeeId, idx - 1});
            }
        }

        // fetch 10 most recent posts from user that userId follows
        while (res.size() < 10 && !pq.isEmpty()){
            int[] tweetEntry = pq.poll();
            int time = tweetEntry[0], id = tweetEntry[1], followeeId = tweetEntry[2], idx = tweetEntry[3];
            res.add(tweetEntry[1]);

            // check if idx is valid index
            if(idx >= 0){
                int[] mostRecent = userTweets.get(followeeId).get(idx);
                pq.offer(new int[]{mostRecent[0], mostRecent[1], followeeId, idx - 1});
            }
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    // hash set allows instant look up
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId)){
            following.get(followerId).remove(followeeId);
        }
    }
}