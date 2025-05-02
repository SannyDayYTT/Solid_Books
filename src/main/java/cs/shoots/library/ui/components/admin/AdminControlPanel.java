package cs.shoots.library.ui.components.admin;

import javax.swing.*;

public class AdminControlPanel extends JPanel {

    public AdminControlPanel() {
        final JButton modifyBooks, addSections, checkInventory,
                addBooks, removeSection, checkSales, removeBooks,
                searchBooks, generateReport;

        // Separating Lines
        final JSeparator line = new JSeparator();
        final JSeparator line2 = new JSeparator();

        final GroupLayout layout = new GroupLayout(this);

        // Define button texts
        modifyBooks = new JButton("Modify Books");
        addSections = new JButton("Add Section");
        checkInventory = new JButton("Check Inventory");
        addBooks = new JButton("Add Books");
        removeSection = new JButton("Remove Section");
        searchBooks = new JButton("Search Books");


        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        GroupLayout.SequentialGroup vGroup = layout.createSequentialGroup();
        GroupLayout.ParallelGroup hGroup = layout.createParallelGroup();

        vGroup.addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(modifyBooks, 10, 20, 50)
                        .addComponent(addSections, 10, 20, 50)
                        .addComponent(checkInventory, 10, 20, 50)
                )
                .addComponent(line)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(addBooks, 10, 20, 50)
                        .addComponent(removeSection, 10, 20, 50)
                        .addComponent(searchBooks, 10, 20, 50)
                )
                .addComponent(line2)
        );

        hGroup.addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                        .addComponent(modifyBooks, 20, 150, 300)
                        .addComponent(addSections, 20, 150, 300)
                        .addComponent(checkInventory, 20, 150, 300)
                )
                .addComponent(line)
                .addGroup(layout.createSequentialGroup()
                        .addComponent(addBooks, 20, 150, 300)
                        .addComponent(removeSection, 20, 150, 300)
                        .addComponent(searchBooks, 20, 150, 300)
                )
                .addComponent(line2)
        );

        layout.setHorizontalGroup(hGroup);
        layout.setVerticalGroup(vGroup);
        this.setLayout(layout);
    }
}
