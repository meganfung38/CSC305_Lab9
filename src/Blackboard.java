import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Blackboard extends PropertyChangeSupport {

    private static Blackboard instance;
    private int value;

    public Blackboard() { super(new Object()); }

// DELETED FOR MULTI BLACKBOARD
//    public static synchronized Blackboard getInstance() {
//        if (instance == null) {
//            instance = new Blackboard();
//        }
//        return instance;
//    }

    public int get() { return value; }

    public void set(int v) {
        int old = value;
        if (old != v) {
            value = v;
            firePropertyChange("value", old, v);
        }
    }
}

