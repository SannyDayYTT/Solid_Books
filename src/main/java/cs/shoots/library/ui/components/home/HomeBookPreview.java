package cs.shoots.library.ui.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.controllers.CartController;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.ui.components.common.AppIcon;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.utils.interfaces.AppFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class HomeBookPreview extends AppPanel {

    private final Map<String, JLabel> labels = new HashMap<>();

    @Override
    public void onCreate(AppContext context) {
        final BookController bookController = context.getController("books");

        bookController.setOnBookPreviewClick(this::updateBookPreview);

        final GroupLayout layout = new GroupLayout(this);

        final GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.ParallelGroup buttonVerticalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.SequentialGroup buttonHorizontalGroup = layout.createSequentialGroup();


        final AppIcon icon = new AppIcon("book128.png", 128, 128);
        final JPanel title = createLabel("Title");
        final JPanel author = createLabel("Authors");
        final JPanel edition = createLabel("Edition");
        final JPanel price = createLabel("Price");
        final JPanel genres = createLabel("Genres");
        final JPanel language = createLabel("Languages");
        final JPanel section = createLabel("Section");
//        final JPanel isbn = createLabel("codes");
        final AppButton rentButton = new AppButton("Rent This Book", () -> addItem(CartItemType.RENT));
        final AppButton buyButton = new AppButton("Buy This Book", () -> addItem(CartItemType.BUY));


        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // information
        verticalGroup.addComponent(icon)
                .addComponent(title)
                .addComponent(edition)
                .addComponent(author)
                .addComponent(genres)
                .addComponent(language)
                .addComponent(section)
//                .addComponent(isbn)
                .addComponent(price);

        // buttons
        buttonVerticalGroup
                .addComponent(rentButton, GroupLayout.Alignment.LEADING)
                .addComponent(buyButton, GroupLayout.Alignment.LEADING);

        verticalGroup.addGroup(buttonVerticalGroup);

        // horizontal information
        horizontalGroup.addComponent(icon, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(edition, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(author, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(genres, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(language, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(section, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                .addComponent(isbn, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(price, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        // buttons
        buttonHorizontalGroup
                .addComponent(rentButton, 0, 150, 150)
                .addComponent(buyButton, 0, 150, 150);

        horizontalGroup.addGroup(buttonHorizontalGroup);

        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);
        setVisible(false);
        setLayout(layout);
    }

    private void updateBookPreview() {
        final BookController bookController = getController("books");
        final IBook book = bookController.getSelectedBook();
        if (book == null) return;
        setVisible(true);
        labels.get("title").setText(book.getTitle());
        labels.get("edition").setText(book.getEdition());
        labels.get("authors").setText(book.getMetadataList(MetadataType.AUTHOR).stream()
                .map(Metadata::get)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Author"));
        labels.get("genres").setText(book.getMetadataList(MetadataType.GENRE).stream()
                .map(Metadata::get)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Genre"));
        labels.get("languages").setText(book.getMetadataList(MetadataType.LANGUAGE).stream()
                .map(Metadata::get)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Language"));
        labels.get("section").setText(book.getSection().get());
        labels.get("price").setText("$" + book.getPrice());
    }

    private void addItem(CartItemType type) {
        final CartController cartController = getController("cart");
        final BookController bookController = getController("books");
        final IBook book = bookController.getSelectedBook();
        try {
            cartController.addItem(book, type);
            AppFrame.showInfo("Item added to cart");
        } catch (IllegalArgumentException e) {
            AppFrame.showError(e.getMessage());
        }
    }

    public JPanel createLabel(String prefix) {
        JPanel panel = new JPanel();
        JLabel prefixLabel = new JLabel(prefix + ":");
        JLabel label = new JLabel();

        prefixLabel.setFont(new Font("Arial", Font.BOLD, 14));
        prefixLabel.setForeground(Color.BLACK);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(Color.BLACK);
        label.setBorder(new EmptyBorder(0, 5, 0, 0));

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(prefixLabel);
        panel.add(label);

        labels.put(prefix.toLowerCase(), label);
        return panel;
    }

}
