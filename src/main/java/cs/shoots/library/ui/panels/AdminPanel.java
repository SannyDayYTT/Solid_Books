package cs.shoots.library.ui.panels;

import javax.swing.*;


public class AdminPanel extends JPanel {

    public AdminPanel() {
        final JButton updateBooks, addSections, checkInventory,
                addBooks, removeSection, checkSales, removeBooks,
                searchBooks, generateReport;

        //final AppContext context = AppContext.getContext();
        final GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);

        // Define button texts
        updateBooks = new JButton("Update Books");
        addSections = new JButton("Add Section");
        checkInventory = new JButton("Check Inventory");
        addBooks = new JButton("Add Books");
        removeSection = new JButton("Remove Section");
        checkSales = new JButton("Check Sales");
        removeBooks = new JButton("Remove Books");
        searchBooks = new JButton("Search Books");
        generateReport = new JButton("Generate Report");


        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        GroupLayout.SequentialGroup vGroup = layout.createSequentialGroup();
        GroupLayout.ParallelGroup hGroup = layout.createParallelGroup();

        hGroup.addGroup(layout.createParallelGroup().
                addComponent(updateBooks).
                addComponent(addSections).
                addComponent(checkInventory));

        hGroup.addGroup(layout.createParallelGroup().
                addComponent(addBooks).
                addComponent(removeSection).
                addComponent(checkSales));

        hGroup.addGroup(layout.createParallelGroup().
                addComponent(removeBooks).
                addComponent(searchBooks).
                addComponent(generateReport));
        layout.setHorizontalGroup(hGroup);

        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).
                addComponent(updateBooks).
                addComponent(addBooks).
                addComponent(removeBooks));

        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).
                addComponent(addSections).
                addComponent(removeSection).
                addComponent(searchBooks));

        vGroup.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE).
                addComponent(checkInventory).
                addComponent(checkSales).
                addComponent(generateReport));

        layout.setVerticalGroup(vGroup);
    }
}
