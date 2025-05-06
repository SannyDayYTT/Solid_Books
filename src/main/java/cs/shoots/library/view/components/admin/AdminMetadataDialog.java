package cs.shoots.library.view.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.utils.interfaces.AppFrame;
import cs.shoots.library.view.components.common.AppButton;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AdminMetadataDialog extends JDialog {
    private final Map<String, Metadata> titleMap = new LinkedHashMap<>();
    private final JList<String> list = new JList<>();

    public AdminMetadataDialog(MetadataType type, String title, String buttonTitle, List<Metadata> items) {
        setTitle(title);
        setSize(320, 200);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setModal(true);

        final JPanel panel = new JPanel();
        final GroupLayout layout = new GroupLayout(panel);

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);

        GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup();


        final JComponent component = createJList(items);
        final AppButton createButton = new AppButton(buttonTitle, () -> createMetadata(type));
        final AppButton deleteButton = new AppButton("Delete", this::deleteMetadata);

        verticalGroup
                .addComponent(component, 100, 100, 100)
                .addGroup(layout.createParallelGroup().addComponent(createButton).addComponent(deleteButton));

        horizontalGroup.addComponent(component, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                        .addComponent(createButton, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(deleteButton, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));


        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);
        panel.setSize(getSize());
        panel.setLayout(layout);
        add(panel);
    }

    private void deleteMetadata() {
        final AppContext context = AppContext.getContext();
        final MetadataController metadataController = context.getController("metadata");
        final int index = list.getSelectedIndex();
        if (index < 0) return;
        final String selectedValue = list.getModel().getElementAt(index);
        final Metadata metadata = titleMap.get(selectedValue);
        if (metadata == null) return;
        try {
            titleMap.remove(selectedValue);
            list.setListData(titleMap.keySet().toArray(new String[0]));
            metadataController.deleteMetadata(metadata);
            AppFrame.showInfo("Metadata deleted successfully.");
        } catch (SQLException e) {
            AppFrame.showError("Unable to delete metadata: " + e.getMessage());
        }
    }


    private void createMetadata(MetadataType type) {
        final String result = JOptionPane.showInputDialog(this, "Create Metadata");
        if (result == null) return;
        final AppContext context = AppContext.getContext();
        final MetadataController metadataController = context.getController("metadata");
        try {
            final Metadata metadata = metadataController.createMetadata(type, result);
            titleMap.put(result, metadata);
            list.setListData(titleMap.keySet().toArray(new String[0]));
            AppFrame.showInfo("Metadata created successfully.");
        } catch (Exception e) {
            AppFrame.showError("Unable to create metadata: " + e.getMessage());
        }
    }

    private void updateMetadataDialog(Metadata metadata) {
        String value = metadata.get();
        final String result = JOptionPane.showInputDialog(this, "Edit Metadata", value);
        if (result == null) return;
        final AppContext context = AppContext.getContext();
        final MetadataController metadataController = context.getController("metadata");
        try {
            titleMap.remove(value);
            metadataController.updateMetadata(result, metadata);
            titleMap.put(result, metadata);
            list.setListData(titleMap.keySet().toArray(new String[0]));
            AppFrame.showInfo("Metadata updated successfully.");
        } catch (SQLException e) {
            AppFrame.showError("Unable to update metadata: " + e.getMessage());
        }
    }

    private JComponent createJList(List<Metadata> items) {

        for (Metadata item : items) {
            titleMap.put(item.get(), item);
        }

        String[] array = titleMap.keySet().toArray(new String[0]);

        list.setListData(array);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                detectDoubleClick(event);
            }
        });

        return new JScrollPane(list);
    }

    private void detectDoubleClick(MouseEvent event) {
        if (event.getClickCount() == 2) {
            //noinspection unchecked
            final JList<String> source = (JList<String>) event.getSource();
            int index = source.locationToIndex(event.getPoint());
            if (index < 0) return;
            String selectedValue = source.getModel().getElementAt(index);
            updateMetadataDialog(titleMap.get(selectedValue));
        }
    }

}
