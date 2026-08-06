public class StopWatch {
    private long startTime;
    private long endTime;

    //Constructor
    public StopWatch(){
    startTime = System.currentTimeMillis();
    }
    //Getter
    public long getStartTime() {
        return startTime;
    }
    public long getEndTime() {
        return endTime;
    }
    //Phương thức start() để reset startTime về thời gian hiện tại của hệ thống.
    public void start() {
        startTime = System.currentTimeMillis();
    }
    //Phương thức stop() để thiết đặt endTime về thời gian hiện tại của hệ thống.
    public void stop() {
        endTime = System.currentTimeMillis();
    }
    public long getElapsedTime() {
        return endTime - startTime;
    }
}
