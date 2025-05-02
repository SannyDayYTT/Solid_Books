package cs.shoots.library.ui.components;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.HomeController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.common.AppIcon;
import cs.shoots.library.utils.AppConstants;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class BookTile extends JPanel {
    public BookTile(IBook book) {
        this.setPreferredSize(new Dimension(AppConstants.BOOK_TILE_WIDTH, AppConstants.BOOK_TILE_HEIGHT));

        final GroupLayout layout = new GroupLayout(this);

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);

        final GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup();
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

        horizontalGroup.addComponent(icon).addGroup(horizontalInformationGroup);
        verticalGroup.addComponent(icon).addGroup(verticalInformationGroup);


        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);

        setBorder(new MatteBorder(1, 1, 1, 1, Color.BLACK));
        setLayout(layout);

        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                final HomeController controller = AppContext.getContext().getController("home");
                controller.setSelectedBook(book);
            }
        });
    }
}
