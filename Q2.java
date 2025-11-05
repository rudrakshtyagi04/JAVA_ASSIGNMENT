import java.awt.*;
import java.awt.event.*;

class SimpleAWT {
    public static void main(String args[]) {

        Frame f = new Frame("AWT Example");
        f.setSize(300, 200);
        f.setLayout(new FlowLayout());

        Label l = new Label("Enter your name:");
        TextField tf = new TextField(15);
        Button b = new Button("Click Me");

        f.add(l);
        f.add(tf);
        f.add(b);

        // Action listener (button click)
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = tf.getText();
                System.out.println("Hello, " + name);
            }
        });

        f.setVisible(true);
    }
}
