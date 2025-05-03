package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AdminController;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.ui.components.common.AppDialog;
import cs.shoots.library.ui.components.common.AppIcon;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.utils.NumberUtils;
import cs.shoots.library.utils.interfaces.AppFrame;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminBookPreview extends AppPanel {

    private final Map<String, JComponent> fields = new HashMap<>();
    private IBook selectedBook;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton createButton;

    @Override
    public void onCreate(AppContext context) {
        final BookController bookController = context.getController("books");
        bookController.setOnBookPreviewClick(this::updateBookPreview);

        final GroupLayout layout = new GroupLayout(this);

        final GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.ParallelGroup buttonVerticalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.SequentialGroup buttonHorizontalGroup = layout.createSequentialGroup();


        final AppIcon icon = new AppIcon("book128.png", 96, 96);
        final JPanel title = createField("Title");
        final JPanel edition = createField("Edition");
        final JPanel price = createField("Price");
        final JPanel quantity = createField("Quantity");
        final JPanel pages = createField("Pages");
        final JPanel authors = createField("Authors", MetadataType.AUTHOR, () -> showMetadataDialog(MetadataType.AUTHOR));
        final JPanel genres = createField("Genres", MetadataType.GENRE, () -> showMetadataDialog(MetadataType.GENRE));
        final JPanel section = createField("Section", MetadataType.SECTION, () -> showMetadataDialog(MetadataType.SECTION));
        final JPanel publisher = createField("Publisher", MetadataType.PUBLISHER, () -> showMetadataDialog(MetadataType.PUBLISHER));
        final JPanel languages = createField("Languages", MetadataType.LANGUAGE, () -> showMetadataDialog(MetadataType.LANGUAGE));

        updateButton = new AppButton("Update", this::updateBook);
        deleteButton = new AppButton("Delete", this::deleteBook);
        createButton = new AppButton("Create", this::createBook);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        verticalGroup.addComponent(icon).addComponent(title, 30, 30, 30).addComponent(edition, 30, 30, 30).addComponent(quantity, 30, 30, 30).addComponent(pages, 30, 30, 30).addComponent(authors, 30, 30, 30).addComponent(genres, 30, 30, 30).addComponent(section, 30, 30, 30).addComponent(publisher, 30, 30, 30).addComponent(languages, 30, 30, 30).addComponent(price, 30, 30, 30);

        buttonVerticalGroup.addComponent(createButton, GroupLayout.Alignment.LEADING).addComponent(updateButton, GroupLayout.Alignment.LEADING).addComponent(deleteButton, GroupLayout.Alignment.LEADING);

        verticalGroup.addGroup(buttonVerticalGroup);


        horizontalGroup.addComponent(icon, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(quantity, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(pages, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(edition, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(authors, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(genres, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(section, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(publisher, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(languages, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(price, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        buttonHorizontalGroup.addComponent(createButton, 0, 300, 300).addComponent(updateButton, 0, 150, 150).addComponent(deleteButton, 0, 150, 150);

        horizontalGroup.addGroup(buttonHorizontalGroup);

        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);
        setVisible(false);
        setLayout(layout);
    }

    private void showMetadataDialog(MetadataType metadataType) {
        final boolean singleSelection = metadataType == MetadataType.SECTION || metadataType == MetadataType.PUBLISHER;
        final MetadataController metadataController = getController("metadata");
        List<Metadata> metadata = singleSelection ? Collections.singletonList(metadataType == MetadataType.SECTION ? selectedBook.getSection() : selectedBook.getPublisher()) : selectedBook.getMetadataList(metadataType);
        AppDialog.showDialog("Select " + metadataType.name(), metadataController.getMetadata(metadataType), metadata, singleSelection, Metadata::get, selected -> onMetadataSelected(metadataType, selected));
    }

    private void onMetadataSelected(MetadataType metadataType, List<Metadata> selected) {
        if (metadataType == MetadataType.PUBLISHER || metadataType == MetadataType.SECTION) {
            Metadata metadata = selected.get(0);
            if (metadataType == MetadataType.PUBLISHER) {
                selectedBook.setPublisher(metadata);
            } else {
                selectedBook.setSection(metadata);
            }
            getText(metadataType).setText(metadata.get());
            return;
        }

        final List<Metadata> bookMetadataList = selectedBook.getMetadataList(metadataType);
        for (Metadata metadata : bookMetadataList) {
            if (selected.contains(metadata)) continue;
            selectedBook.removeMetadata(metadata);
        }

        for (Metadata metadata : selected) {
            if (bookMetadataList.contains(metadata)) continue;
            selectedBook.addMetadata(metadata);
        }

        updateMetadataLabel(selectedBook, metadataType);
    }

    private void createBook() {
        if (bookAssertions()) return;
        final BookController bookController = getController("books");
        final AdminController adminController = getController("admin");
        try {
            selectedBook.setTitle(getTextField("title").getText());
            selectedBook.setEdition(getTextField("edition").getText());
            selectedBook.setPrice(Double.parseDouble(getTextField("price").getText()));
            selectedBook.setQuantity(Integer.parseInt(getTextField("quantity").getText()));
            selectedBook.setPages(Integer.parseInt(getTextField("pages").getText()));
            bookController.createBook(selectedBook);
            adminController.refreshBooks();
            updateBookPreview();
            AppFrame.showSuccess("Book created successfully");
        } catch (NumberFormatException e) {
            AppFrame.showError("Invalid price/quantity/pages: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            AppFrame.showError("Invalid input: " + e.getMessage());
        } catch (Exception e) {
            AppFrame.showError("Unable to update book: " + e.getMessage());
        }


    }

    private void updateBook() {
        if (bookAssertions()) return;
        final BookController bookController = getController("books");
        final AdminController adminController = getController("admin");
        try {
            selectedBook.setTitle(getTextField("title").getText());
            selectedBook.setEdition(getTextField("edition").getText());
            selectedBook.setPrice(Double.parseDouble(getTextField("price").getText()));
            selectedBook.setQuantity(Integer.parseInt(getTextField("quantity").getText()));
            selectedBook.setPages(Integer.parseInt(getTextField("pages").getText()));
            bookController.updateBook(selectedBook);
            adminController.refreshBooks();
            AppFrame.showSuccess("Book updated successfully");
        } catch (NumberFormatException e) {
            AppFrame.showError("Invalid price/quantity/pages: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            AppFrame.showError("Invalid input: " + e.getMessage());
        } catch (Exception e) {
            AppFrame.showError("Unable to update book: " + e.getMessage());
        }
    }

    private void deleteBook() {
        if (selectedBook == null) return;
        final AdminController adminController = getController("admin");
        try {
            adminController.deleteBook(selectedBook);
            setVisible(false);
            AppFrame.showSuccess("Book deleted successfully");
        } catch (SQLException e) {
            AppFrame.showError("Unable to delete book: " + e.getMessage());
        }
    }

    private void updateBookPreview() {
        final BookController controller = getController("books");
        final IBook book = controller.getSelectedBook();
        selectedBook = book;
        if (book == null) return;
        updateButton.setVisible(book.getId() != 0);
        deleteButton.setVisible(book.getId() != 0);
        createButton.setVisible(book.getId() == 0);
        getTextField("title").setText(book.getTitle());
        getTextField("quantity").setText(String.valueOf(book.getQuantity()));
        getTextField("pages").setText(String.valueOf(book.getPages()));
        updateMetadataLabel(book, MetadataType.AUTHOR);
        updateMetadataLabel(book, MetadataType.GENRE);
        updateMetadataLabel(book, MetadataType.LANGUAGE);
        updateSingleMetadataLabel(book.getSection(), MetadataType.SECTION, book.getSection());
        updateSingleMetadataLabel(book.getPublisher(), MetadataType.PUBLISHER, book.getPublisher());
        getTextField("edition").setText(book.getEdition());
        getTextField("price").setText(String.valueOf(book.getPrice()));
        setVisible(true);
    }

    private void updateSingleMetadataLabel(Metadata book, MetadataType metadataType, Metadata metadata) {
        if (book != null) getText(metadataType).setText(metadata.get());
        else getText(metadataType).setText("Unknown");
    }

    private void updateMetadataLabel(IBook book, MetadataType metadataType) {
        getText(metadataType).setText(book.getMetadataList(metadataType).stream().map(Metadata::get).reduce((a, b) -> a + ", " + b).orElse("Unknown"));
    }

    private JTextField getTextField(String key) {
        return (JTextField) fields.get(key);
    }

    private JLabel getText(MetadataType type) {
        return ((JLabel) fields.get(type.name()));
    }

    public JPanel createField(String prefix) {
        JPanel panel = new JPanel();
        JLabel prefixLabel = new JLabel(prefix + ":");
        JTextField field = new JTextField("");

        prefixLabel.setFont(new Font("Arial", Font.BOLD, 14));
        prefixLabel.setForeground(Color.BLACK);
        prefixLabel.setBorder(new EmptyBorder(0, 0, 0, 5));

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setForeground(Color.BLACK);
        field.setMargin(new Insets(0, 5, 0, 5));
        fields.put(prefix.toLowerCase(), field);

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(prefixLabel);
        panel.add(field);

        return panel;
    }

    public JPanel createField(String prefix, MetadataType metadataType, Runnable action) {
        JPanel panel = new JPanel();
        JLabel prefixLabel = new JLabel(prefix + ":");
        JLabel label = new JLabel();

        prefixLabel.setFont(new Font("Arial", Font.BOLD, 14));
        prefixLabel.setForeground(Color.BLACK);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(Color.BLACK);
        label.setBorder(new EmptyBorder(0, 5, 0, 5));


        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(prefixLabel);
        panel.add(label);
        panel.add(new AppIcon("edit.png", 16, 16, action));

        fields.put(metadataType.name(), label);
        return panel;
    }

    private boolean bookAssertions() {
        if (selectedBook == null) {
            AppFrame.showError("No book selected");
            return true;
        }

        final String title = getTextField("title").getText();
        final String edition = getTextField("edition").getText();
        final String price = getTextField("price").getText();
        final String quantity = getTextField("quantity").getText();
        final String pages = getTextField("pages").getText();

        if (title == null || title.isEmpty()) {
            AppFrame.showError("Please enter a title");
            return true;
        }

        if (edition == null || edition.isEmpty()) {
            AppFrame.showError("Please enter an edition");
            return true;
        }

        if (NumberUtils.isNaN(price) || NumberUtils.doubleValue(price) < 0) {
            AppFrame.showError("Please enter a valid price");
            return true;
        }

        if (NumberUtils.isNaN(quantity) || NumberUtils.intValue(quantity) < 0) {
            AppFrame.showError("Please enter a valid quantity");
            return true;
        }

        if (NumberUtils.isNaN(pages) || NumberUtils.intValue(pages) <= 0) {
            AppFrame.showError("Please enter a valid number of pages");
            return true;
        }

        if (selectedBook.getPublisher() == null) {
            AppFrame.showError("Please select a publisher");
            return true;
        }

        if (selectedBook.getSection() == null) {
            AppFrame.showError("Please select a section");
            return true;
        }

        if (selectedBook.getMetadataList(MetadataType.AUTHOR).isEmpty()) {
            AppFrame.showError("Please select at least one author");
            return true;
        }

        if (selectedBook.getMetadataList(MetadataType.GENRE).isEmpty()) {
            AppFrame.showError("Please select at least one genre");
            return true;
        }

        if (selectedBook.getMetadataList(MetadataType.LANGUAGE).isEmpty()) {
            AppFrame.showError("Please select at least one language");
            return true;
        }

        return false;
    }
}
