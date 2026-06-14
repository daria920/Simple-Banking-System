import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

class ContBancar {
    private String titular;
    private double sold;

    private List<String> istoric;

    public ContBancar(String titular) {
        this.titular = titular;
        this.sold = 0.0;

        this.istoric = new ArrayList<>();
        this.istoric.add(" Cont creat. Sold: 0.0 RON");
    }

    public void depune(double suma) {
        sold += suma;
        istoric.add(" Depunere: +" + suma + " RON");
    }

    public boolean retrage(double suma) {
        if (suma <= sold) {
            sold -= suma;
            istoric.add(" Retragere: -" + suma + " RON");
            return true;
        }
        istoric.add("Fonduri insuficiente!");
        return false;
    }

    public double getSold() {
        return sold;
    }

    public String getTitular() {
        return titular;
    }

    public String extrageExtrasDeCont() {
        StringBuilder extras = new StringBuilder();
        for (String tranzactie : istoric) {
            extras.append(tranzactie).append("\n");
        }
        return extras.toString();
    }
}

public class Banca {
    private JPanel mainPanel;
    private JTextField txtTitular;
    private JTextField txtSuma;
    private JButton btnCreareCont;
    private JButton btnDepunere;
    private JButton btnRetragere;
    private JLabel lblSold;

    private JTextArea txtIstoric;

    private ContBancar contulMeu = null;

    public Banca() {

        btnCreareCont.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nume = txtTitular.getText();
                if (nume.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel, "Introdu un nume pentru titular!");
                    return;
                }

                contulMeu = new ContBancar(nume);

                lblSold.setText("Sold: " + contulMeu.getSold() + " RON");

                JOptionPane.showMessageDialog(mainPanel, "Cont creat cu succes");
                txtTitular.setEnabled(false);
                btnCreareCont.setEnabled(false);
            }
        });

        btnDepunere.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contulMeu == null) {
                    JOptionPane.showMessageDialog(mainPanel, "Creează un cont mai întâi!");
                    return;
                }

                try {
                    double suma = Double.parseDouble(txtSuma.getText());
                    if (suma <= 0) {
                        JOptionPane.showMessageDialog(mainPanel, "Suma trebuie să fie mai mare decat 0!");
                        return;
                    }

                    contulMeu.depune(suma);
                    lblSold.setText("Sold: " + contulMeu.getSold() + " RON");

                    txtIstoric.setText(contulMeu.extrageExtrasDeCont());

                    txtSuma.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Introdu o sumă validă!");
                }
            }
        });

        btnRetragere.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (contulMeu == null) {
                    JOptionPane.showMessageDialog(mainPanel, "Creează un cont mai întâi!");
                    return;
                }

                try {
                    double suma = Double.parseDouble(txtSuma.getText());
                    if (suma <= 0) {
                        JOptionPane.showMessageDialog(mainPanel, "Suma trebuie să fie mai mare decat 0!");
                        return;
                    }

                    boolean succes = contulMeu.retrage(suma);

                    if (succes) {
                        lblSold.setText("Sold: " + contulMeu.getSold() + " RON");
                        txtSuma.setText("");
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "Fonduri insuficiente!");
                    }

                    txtIstoric.setText(contulMeu.extrageExtrasDeCont());

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainPanel, "Introdu o sumă validă!");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Banca");
        frame.setContentPane(new Banca().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 550);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}