package cs.shoots.library.ui.components.cart;

import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.common.AppIcon;

import javax.swing.*;
import java.awt.*;

public class CartTile extends JLabel {

    private final IBook book;

    public CartTile(IBook book) {
        this.book = book;
        setPreferredSize(new Dimension(0, 80));
        final GroupLayout layout = new GroupLayout(this);

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);

        final GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup();
        final AppIcon deleteIcon = new AppIcon("garbage.png", 32, 32);

        buildRightSide(layout, horizontalGroup, verticalGroup);
        horizontalGroup.addGap(0, 0, Short.MAX_VALUE);
        horizontalGroup.addComponent(deleteIcon, 32, 32, 32);
        verticalGroup.addComponent(deleteIcon, GroupLayout.Alignment.CENTER, 32, 32, 32);


        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);

        setLayout(layout);
    }


    private void buildRightSide(GroupLayout layout, GroupLayout.SequentialGroup horizontalGroup, GroupLayout.ParallelGroup verticalGroup) {
        final GroupLayout.SequentialGroup rightHorizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup rightVerticalGroup = layout.createParallelGroup();
        final GroupLayout.SequentialGroup verticalInformationGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup horizontalInformationGroup = layout.createParallelGroup();

        final AppIcon icon = new AppIcon("book64.png", 48, 64);
        final JLabel title = new JLabel(book.getTitle());
        final JLabel authors = new JLabel(book.getMetadataList(MetadataType.AUTHOR).stream()
                .map(Metadata::get)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Author"));
        final JLabel price = new JLabel("$" + book.getPrice());

        verticalInformationGroup.addComponent(title)
                .addComponent(authors)
                .addComponent(price);

        horizontalInformationGroup.addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(authors, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(price, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        rightHorizontalGroup.addComponent(icon).addGroup(horizontalInformationGroup);
        rightVerticalGroup.addComponent(icon).addGroup(verticalInformationGroup);
        horizontalGroup.addGroup(rightHorizontalGroup);
        verticalGroup.addGroup(rightVerticalGroup);
    }


}
