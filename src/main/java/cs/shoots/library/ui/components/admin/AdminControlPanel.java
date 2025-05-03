package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;

public class AdminControlPanel extends AppPanel {

    public void onCreate(AppContext context) {
        final JButton bookCatalog, addSection, removeSection,
                languages, publishers, sales;


        final GroupLayout layout = new GroupLayout(this);

        // Define button texts
        bookCatalog = new AppButton("Books Catalog", () -> context.switchPanel("admin-catalog"));
        addSection = new JButton("Add Section");
        removeSection = new JButton("Remove Section");
        publishers = new JButton("Publishers Menu");
        sales = new JButton("Sales Report");

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup();

        verticalGroup.addGroup(layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(bookCatalog, 10, 20, 50)
                        .addComponent(addSection, 10, 20, 50)
                        .addComponent(removeSection, 10, 20, 50)
                )
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(publishers, 10, 20, 50)
                        .addComponent(sales, 10, 20, 50)
                )
                .addGap(0, 0, Short.MAX_VALUE)
        );

        horizontalGroup.addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                        .addComponent(bookCatalog, 20, 150, 300)
                        .addComponent(addSection, 20, 150, 300)
                        .addComponent(removeSection, 20, 150, 300)
                )
                .addGroup(layout.createSequentialGroup()
                        .addComponent(publishers, 20, 150, 300)
                        .addComponent(sales, 20, 150, 300)
                )
        );

        layout.setHorizontalGroup(horizontalGroup);
        layout.setVerticalGroup(verticalGroup);
        this.setLayout(layout);
    }
}
