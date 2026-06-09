import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VENTANA {
    private JPanel panel;
    private JTextArea textArea1;
    private JButton btnInOrden;
    Arbol equipo=new Arbol();
    public VENTANA() {
        btnInOrden.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                equipo.predefinir();
                textArea1.setText(equipo.inOrden());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("VENTANA");
        frame.setContentPane(new VENTANA().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}
