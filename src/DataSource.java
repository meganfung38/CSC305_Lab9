public class DataSource implements Runnable {

    private final Blackboard blackboard;
    private final String behavior;

    public DataSource(Blackboard blackboard, String behavior) {
        this.blackboard = blackboard;
        this.behavior = behavior;
    }

    @Override
    public void run() {
        int increasing = 0;
        int decreasing = 1000;
        try {
            while (!Thread.currentThread().isInterrupted()) {
                if (behavior.equals("increasing")) {
                    blackboard.set(increasing++);
                } else if (behavior.equals("decreasing")) {
                    blackboard.set(decreasing--);
                } else if (behavior.equals("random")) {
                    blackboard.set((int) (Math.random() * 1000));
                }
                Thread.sleep(100);
            }
        } catch (InterruptedException ie) {

        }
    }
}