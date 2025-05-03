package cs.shoots.library.ui.components.common;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AppDialog<T> extends JDialog {


    public AppDialog(String title, List<T> items, boolean singleSelection, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        this(title, items, singleSelection, null, itemBuilder, itemAction);
    }

    public AppDialog(String title, List<T> items, boolean singleSelection, List<T> selected, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        setTitle(title);
        setSize(300, 200);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setModal(true);

        final JPanel panel = new JPanel();
        final JButton okButton = new JButton("OK");
        final Map<String, T> titleMap = new LinkedHashMap<>();

        for (T item : items) {
            titleMap.put(itemBuilder.buildTitle(item), item);
        }

        String[] array = titleMap.keySet().toArray(new String[0]);

        final JList<String> list = new JList<>(array);
        list.setSelectionMode(singleSelection ? ListSelectionModel.SINGLE_SELECTION : ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        if (selected != null) {
            final int[] selectedIndices = new int[selected.size()];
            for (int i = 0; i < selected.size(); i++) {
                selectedIndices[i] = items.indexOf(selected.get(i));
            }
            list.setSelectedIndices(selectedIndices);
        }


        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setLayout(new BorderLayout());
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(okButton, BorderLayout.SOUTH);

        okButton.addActionListener(e -> {
            List<String> selectedValues = list.getSelectedValuesList();
            final List<T> selectedItems = selectedValues.stream().map(titleMap::get).toList();
            itemAction.onClick(selectedItems);
            AppDialog.this.dispose();
        });

        add(panel);


    }

    public static <T> void showDialog(String title, List<T> items, List<T> selected, boolean singleSelection, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        AppDialog<T> dialog = new AppDialog<>(title, items, singleSelection, selected, itemBuilder, itemAction);
        dialog.setVisible(true);
    }

    public static <T> void showDialog(String title, List<T> items, boolean singleSelection, DialogItemBuilder<T> itemBuilder, DialogItemAction<T> itemAction) {
        showDialog(title, items, null, singleSelection, itemBuilder, itemAction);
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
