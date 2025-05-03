package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AdminController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.ui.components.common.AppIcon;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class AdminBookPreview extends AppPanel {

    private final Map<String, JComponent> fields = new HashMap<>();

    @Override
    public void onCreate(AppContext context) {
        final AdminController controller = context.getController("admin");
        controller.setOnBookPreviewClick(() -> rebuild(context));

        final GroupLayout layout = new GroupLayout(this);

        final GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.ParallelGroup buttonVerticalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.SequentialGroup buttonHorizontalGroup = layout.createSequentialGroup();


        final AppIcon icon = new AppIcon("book128.png", 128, 128);
        final JPanel title = createField("Title");
        final JPanel edition = createField("Edition");
        final JPanel price = createField("Price");
        final JPanel authors = createField("Authors", () -> System.out.println("Authors"));
        final JPanel genres = createField("Genres", () -> System.out.println("Genres"));
        final JPanel section = createField("Section", () -> System.out.println("Section"));
        final JPanel languages = createField("Languages", () -> System.out.println("Languages"));
        final AppButton rentButton = new AppButton("Update", () -> {
        });
        final AppButton buyButton = new AppButton("Delete", () -> {
        });
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        verticalGroup.addComponent(icon)
                .addComponent(title, 30, 30, 30)
                .addComponent(edition, 30, 30, 30)
                .addComponent(authors, 30, 30, 30)
                .addComponent(genres, 30, 30, 30)
                .addComponent(section, 30, 30, 30)
                .addComponent(languages, 30, 30, 30)
                .addComponent(price, 30, 30, 30);

        buttonVerticalGroup
                .addComponent(rentButton, GroupLayout.Alignment.LEADING)
                .addComponent(buyButton, GroupLayout.Alignment.LEADING);

        verticalGroup.addGroup(buttonVerticalGroup);


        horizontalGroup.addComponent(icon, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(edition, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(authors, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(genres, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(section, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(languages, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(price, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        buttonHorizontalGroup
                .addComponent(rentButton, 0, 150, 150)
                .addComponent(buyButton, 0, 150, 150);

        horizontalGroup.addGroup(buttonHorizontalGroup);

        layout.setVerticalGroup(verticalGroup);
        layout.setHorizontalGroup(horizontalGroup);
        setVisible(false);
        setLayout(layout);
    }

    @Override
    public void onRebuild(AppContext context) {
        final AdminController controller = context.getController("admin");
        final IBook book = controller.getSelectedBook();
        if (book == null) return;
        setVisible(true);
        getTextField("title").setText(book.getTitle());
        updateMetadata("authors", book, MetadataType.AUTHOR);
        updateMetadata("genres", book, MetadataType.GENRE);
        updateMetadata("languages", book, MetadataType.LANGUAGE);
        getText("section").setText(book.getSection().get());
        getTextField("edition").setText(book.getEdition());
        getTextField("price").setText(String.valueOf(book.getPrice()));
    }

    private void updateMetadata(String key, IBook book, MetadataType genre) {
        getText(key).setText(book.getMetadataList(genre).stream()
                .map(Metadata::get)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown " + key));
    }

    private JTextField getTextField(String key) {
        return (JTextField) fields.get(key);
    }

    private JLabel getText(String key) {
        return ((JLabel) fields.get(key));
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

    public JPanel createField(String prefix, Runnable action) {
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

        fields.put(prefix.toLowerCase(), label);
        return panel;
    }
}
