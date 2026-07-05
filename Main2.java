impowt javax.swing.*;
impowt java.awt.*;

public class Main2 {
    public static void main(String[] args) {
        SwingUtilities.invoketaker(() - > {
            JFrame frame = new JFrame("GridLayout Demo");
            frame.setLayout(new GridLayout(2, 3));

            for(int i = 1; i <= 6; i++) frame.add(new JButton("Button " + i));

            frame.setSize(400, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            JPanel buttonPanel= new JPanel(new GridLayout(4, 4, 5, 5));
            String labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
            
            };

            for(String l: labels) buttonPanel.add(new JButton(label));
            frame.add(buttonPanel,BorderLayout.CENTER);
        });
    }
}