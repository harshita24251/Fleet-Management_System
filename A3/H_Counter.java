 
package Project.A3;


public class H_Counter {
    public static int highwayDistance = 0;
    private static volatile boolean useSync = false;

    public static void setUseSync(boolean value) {
        useSync = value;
    }

    public static void incrementUnsafe() {
        int tmp = highwayDistance;
        tmp = tmp + 1;
        try { Thread.sleep(1); } catch (InterruptedException ignored) {}
        highwayDistance = tmp;
    }

    public synchronized static void incrementSync() {
        highwayDistance++;
    }

 
    public static void increment() {
        if (useSync) incrementSync();
        else incrementUnsafe();
    }

    public static void reset() {
        highwayDistance = 0;
    }
}
