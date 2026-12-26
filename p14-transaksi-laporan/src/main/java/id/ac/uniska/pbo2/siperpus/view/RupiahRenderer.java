package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan nilai rupiah pada kolom tabel. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        setHorizontalAlignment(RIGHT);

        if (value instanceof Number angka) {
            setText(Format.rupiah(angka.longValue()));
        } else {
            setText(value == null ? "" : value.toString());
        }

        return this;
    }
}