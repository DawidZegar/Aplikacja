import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MainWindow {

    private JPanel mainPanel;
    private JTable table1;
    private JButton btnAdd;

    private DefaultTableModel model;

    public MainWindow() {

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Sprzęt");
        model.addColumn("Koszt");

        table1.setModel(model);

        refreshTable();

        btnAdd.addActionListener(e -> {

            RepairDialog dialog = new RepairDialog();

            dialog.pack();
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);

            if(dialog.isConfirmed()) {

                insertData(
                        dialog.getSprzet(),
                        dialog.getKoszt()
                );

                refreshTable();
            }

        });

    }

    private void refreshTable() {

        model.setRowCount(0);

        try(
                Connection conn = DbConnector.connect();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM zgloszenia")
        ) {

            while(rs.next()) {

                model.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("sprzet"),
                        rs.getDouble("koszt_naprawy")
                });

            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void insertData(String sprzet, double koszt) {

        try(
                Connection conn = DbConnector.connect();
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO zgloszenia(sprzet, koszt_naprawy) VALUES(?, ?)"
                )
        ) {

            ps.setString(1, sprzet);
            ps.setDouble(2, koszt);

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}