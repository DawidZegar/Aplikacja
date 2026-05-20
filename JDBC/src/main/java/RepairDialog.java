import javax.swing.*;

public class RepairDialog extends JDialog {

    private JPanel contentPane;
    private JTextField txtSprzet;
    private JTextField txtKoszt;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JLabel label1;
    private JPanel panel2;
    private JLabel label2;

    private boolean confirmed = false;

    private String sprzet;
    private double koszt;

    public RepairDialog() {

        setContentPane(contentPane);
        setModal(true);

        buttonOK.addActionListener(e -> {

            if (txtSprzet.getText().isEmpty() || txtKoszt.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Wypełnij wszystkie pola"
                );

                return;
            }

            try {

                koszt = Double.parseDouble(txtKoszt.getText());
                sprzet = txtSprzet.getText();

                confirmed = true;

                dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Koszt musi być liczbą"
                );

            }

        });

        buttonCancel.addActionListener(e -> {

            confirmed = false;
            dispose();

        });

    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public String getSprzet() {
        return sprzet;
    }

    public double getKoszt() {
        return koszt;
    }
}