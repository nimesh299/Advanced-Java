package advancedjavalab;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Lab5StudentView extends JFrame {

    public Lab5StudentView(String title, List<Object[]> rows) {
        super(title);
        setSize(800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"ID", "Name", "Address", "Contact", "Faculty", "Level", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        rows.forEach(model::addRow);

        add(new JScrollPane(new JTable(model)));
        setLocationRelativeTo(null);
    }
}