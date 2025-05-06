package cs.shoots.library.view.components.cart;

import cs.shoots.library.controllers.CartController;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.cart.CartItem;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.AppConstants;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppIcon;

import javax.swing.*;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class CartTile extends AppPanel {

    private final CartItem item;

    public CartTile(CartItem item) {
        this.item = item;
        final GroupLayout layout = new GroupLayout(this);
        final CartController controller = getController("cart");
        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);

        final GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup();
        final AppIcon deleteIcon = new AppIcon("garbage.png", 32, 32, () -> {
            controller.removeItem(item);
            controller.update();
        });

        buildRightSide(layout, horizontalGroup, verticalGroup);

        horizontalGroup.addGap(0, 0, Short.MAX_VALUE);
        horizontalGroup.addComponent(deleteIcon, 32, 32, 32);
        verticalGroup.addComponent(deleteIcon, GroupLayout.Alignment.CENTER, 32, 32, 32);


        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);

        setLayout(layout);
    }


    private void buildRightSide(GroupLayout layout, GroupLayout.SequentialGroup horizontalGroup, GroupLayout.ParallelGroup verticalGroup) {
        final IBook book = item.book();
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
        final JLabel extra = new JLabel();

        if (item.type() == CartItemType.BUY) {
            extra.setText("Price: $" + book.getPrice());
        } else if (item.type() == CartItemType.RENT) {
            String format = AppConstants.DATE_FORMAT.format(new Date(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(7)));
            extra.setText("Due date: " + format);
        }

        verticalInformationGroup.addComponent(title)
                .addComponent(authors)
                .addComponent(extra);

        horizontalInformationGroup.addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(authors, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(extra, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        rightHorizontalGroup.addComponent(icon).addGroup(horizontalInformationGroup);
        rightVerticalGroup.addComponent(icon).addGroup(verticalInformationGroup);
        horizontalGroup.addGroup(rightHorizontalGroup);
        verticalGroup.addGroup(rightVerticalGroup);
    }
}
