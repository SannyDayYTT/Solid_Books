package cs.shoots.library.ui.components.common;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppDialog<T> extends JDialog {


    public AppDialog(String title, List<T> items, boolean singleSelection, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        setTitle(title);
        setSize(300, 200);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setModal(true);

        final JPanel panel = new JPanel();
        final JButton okButton = new JButton("OK");
        final Map<String, T> titleMap = new HashMap<>();

        for (T item : items) {
            titleMap.put(itemBuilder.buildTitle(item), item);
        }

        final JList<String> list = new JList<>(titleMap.keySet().toArray(new String[0]));
        list.setSelectionMode(singleSelection ? ListSelectionModel.SINGLE_SELECTION : ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // Set the preferred size of the list
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.setLayout(new BorderLayout());
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(okButton, BorderLayout.SOUTH);

        okButton.addActionListener(e -> {
            List<String> selectedValues = list.getSelectedValuesList();
//            if (selectedValues.isEmpty()) {
//                JOptionPane.showMessageDialog(AppDialog.this, "Please select at least one item.", "Warning", JOptionPane.WARNING_MESSAGE);
//                return;
//            }

            final List<T> selectedItems = selectedValues.stream().map(titleMap::get).toList();
            itemAction.onClick(selectedItems);
            AppDialog.this.dispose();
        });

        add(panel);


    }

    public static <T> void showDialog(String title, List<T> items, boolean singleSelection, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        AppDialog<T> dialog = new AppDialog<>(title, items, singleSelection, itemBuilder, itemAction);
        dialog.setVisible(true);
    }

    public static void showDialog(String title, List<String> items, boolean singleSelection, DialogItemAction<String> itemAction) {
        AppDialog<String> dialog = new AppDialog<>(title, items, singleSelection, item -> item, itemAction);
        dialog.setVisible(true);
    }

    public interface DialogItemBuilder<T> {
        String buildTitle(T item);
    }

    public interface DialogItemAction<T> {

        void onClick(List<T> item);
    }

}
