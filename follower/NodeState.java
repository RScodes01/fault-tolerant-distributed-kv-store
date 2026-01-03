package follower;

public class NodeState {
    public static volatile boolean isLeader = false;
    public static volatile int leaderPort = -1;
}
