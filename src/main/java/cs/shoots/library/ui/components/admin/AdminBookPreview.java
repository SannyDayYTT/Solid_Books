package cs.shoots.library.ui.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.AdminController;
import cs.shoots.library.models.books.BookMetadata;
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

    // Add a class like Hassan Suggested instead of whatever I was thinking here
    private final Map<String, JComponent> fields = new HashMap<>();

    @Override
    public void onCreate(AppContext context) {
        final AdminController controller = context.getController("admin");

        controller.setOnBookPreviewClick(() -> rebuild(context));
        // TODO: Rebuild on changes in JList Fields
        // controller.setOnBookPreviewClick(() -> rebuild(context));

        final GroupLayout layout = new GroupLayout(this);

        final GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        final GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.ParallelGroup buttonVerticalGroup = layout.createParallelGroup(GroupLayout.Alignment.LEADING);
        final GroupLayout.SequentialGroup buttonHorizontalGroup = layout.createSequentialGroup();


        final AppIcon icon = new AppIcon("book128.png", 128, 128);
        final JPanel title = createField("Title");
        final JPanel author = createField("Authors");
        final JPanel edition = createField("Edition");
        final JPanel price = createField("Price");
        final JPanel genres = createField("Genres", new AppIcon("edit.png",32,32));
        final JPanel section = createField("Section", new AppIcon("edit.png",32,32));
        final JPanel isbn = createField("codes");
        /*
        final AppButton rentButton = new AppButton("Rent This Book", this::rentBook);
        final AppButton buyButton = new AppButton("Buy This Book", this::buyBook);
        */


        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // information
        verticalGroup.addComponent(icon)
                .addComponent(title)
                .addComponent(edition)
                .addComponent(author)
                .addComponent(genres)
                .addComponent(section)
                .addComponent(isbn)
                .addComponent(price);

        // buttons
        /*buttonVerticalGroup
                .addComponent(rentButton, GroupLayout.Alignment.LEADING)
                .addComponent(buyButton, GroupLayout.Alignment.LEADING);

        verticalGroup.addGroup(buttonVerticalGroup);
        */

        // horizontal information
        horizontalGroup.addComponent(icon, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(title, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(edition, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(author, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(genres, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(section, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(isbn, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(price, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE);

        // buttons
        /*buttonHorizontalGroup
                .addComponent(rentButton, 0, GroupLayout.DEFAULT_SIZE, 200)
                .addComponent(buyButton, 0, GroupLayout.DEFAULT_SIZE, 200);

        horizontalGroup.addGroup(buttonHorizontalGroup);*/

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
        /* Broken currently
        fields.get("title").setText(book.getTitle());
        fields.get("authors").setText(book.getAuthors().stream()
                .map(BookMetadata::getValue)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Author"));
        fields.get("edition").setText("book.getEdition()");
        fields.get("genres").setText(book.getGenres().stream()
                .map(BookMetadata::getValue)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Unknown Genre"));
        fields.get("section").setText(book.getSection().getValue());
        fields.get("price").setText("$" + book.getPrice());
        */
    }

    /* TODO: Delete and Update Buttons
    private void rentBook() {
        // Handle rent button click
        System.out.println("Rent button clicked");
    }

    private void buyBook() {
        // Handle buy button click
        System.out.println("Buy button clicked");
    }
    */

    public JPanel createField(String prefix) {
        JPanel panel = new JPanel();
        JLabel prefixLabel = new JLabel(prefix + ":");
        JTextField field = new JTextField("");

        prefixLabel.setFont(new Font("Arial", Font.BOLD, 14));
        prefixLabel.setForeground(Color.BLACK);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setForeground(Color.BLACK);
        field.setBorder(new EmptyBorder(0, 5, 0, 0));

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(prefixLabel);
        panel.add(field);

        fields.put(prefix.toLowerCase(), field);
        return panel;
    }
    
    public JPanel createField(String prefix, AppIcon icon) {
        JPanel panel = new JPanel();
        JLabel prefixLabel = new JLabel(prefix + ":");
        JLabel label = new JLabel("");

        prefixLabel.setFont(new Font("Arial", Font.BOLD, 14));
        prefixLabel.setForeground(Color.BLACK);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(Color.BLACK);
        label.setBorder(new EmptyBorder(0, 5, 0, 0));
        
        // TODO: Setter for AppIcon onClick runner, 
        /* 
        icon.setOnClick( 
        	() -> App.showDialog(prefix+ " selection", getMetadata(metedataType.valueof(prefix.toLowerCase()))
        	)
        )
        */

        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.add(prefixLabel);
        panel.add(label);
        panel.add(icon);

        fields.put(prefix.toLowerCase(), label);
        return panel;
    }
}
