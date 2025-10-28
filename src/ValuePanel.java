import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ValuePanel extends JPanel implements PropertyChangeListener {

    private final JLabel label = new JLabel("0", SwingConstants.CENTER);

    public ValuePanel(Blackboard blackboard, Color color) {
        setLayout(new BorderLayout());
        setBackground(color);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 48f));
        add(label, BorderLayout.CENTER);
        blackboard.addPropertyChangeListener(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if("value".equals(evt.getPropertyName())) {
            int v = (int) evt.getNewValue();
            label.setText(String.valueOf(v));
        }
    }
}
