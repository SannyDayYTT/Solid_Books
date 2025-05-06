package cs.shoots.library.view.components.admin;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppButton;

import javax.swing.*;
import java.util.List;

public class AdminControlPanel extends AppPanel {

    public void onCreate(AppContext context) {

        final GroupLayout layout = new GroupLayout(this);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        GroupLayout.SequentialGroup verticalGroup = layout.createSequentialGroup();
        GroupLayout.ParallelGroup horizontalGroup = layout.createParallelGroup();
        // Define button texts
        final AppButton bookCatalog = new AppButton("Books", () -> context.switchPanel("admin-catalog"));
        final AppButton sections = new AppButton("Sections", () -> showDialog("Sections", MetadataType.SECTION));
        final AppButton genres = new AppButton("Genres", () -> showDialog("Genres", MetadataType.GENRE));
        final AppButton publishers = new AppButton("Publishers", () -> showDialog("Publishers", MetadataType.PUBLISHER));
        final AppButton authors = new AppButton("Authors", () -> showDialog("Authors", MetadataType.AUTHOR));
        final AppButton languages = new AppButton("Languages", () -> showDialog("Languages", MetadataType.LANGUAGE));


        verticalGroup.addGroup(layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(bookCatalog, 10, 20, 50)
                        .addComponent(sections, 10, 20, 50)
                        .addComponent(genres, 10, 20, 50)
                )
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                        .addComponent(publishers, 10, 20, 50)
                        .addComponent(authors, 10, 20, 50)
                        .addComponent(languages, 10, 20, 50)
                )
                .addGap(0, 0, Short.MAX_VALUE)
        );

        horizontalGroup.addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                        .addComponent(bookCatalog, 20, 150, 300)
                        .addComponent(sections, 20, 150, 300)
                        .addComponent(genres, 20, 150, 300)
                )
                .addGroup(layout.createSequentialGroup()
                        .addComponent(publishers, 20, 150, 300)
                        .addComponent(authors, 20, 150, 300)
                        .addComponent(languages, 20, 150, 300)
                )
        );

        layout.setHorizontalGroup(horizontalGroup);
        layout.setVerticalGroup(verticalGroup);
        this.setLayout(layout);
    }

    private void showDialog(String title, MetadataType metadataType) {
        final MetadataController metadataController = getController("metadata");
        final List<Metadata> metadataList = metadataController.getMetadata(metadataType);
        final AdminMetadataDialog dialog = new AdminMetadataDialog(metadataType, title, "Add %s".formatted(capitalizeFirst(metadataType.name())), metadataList.stream().filter(metadata -> metadata.getId() > 0).toList());
        dialog.setVisible(true);
    }

    public String capitalizeFirst(String a) {
        return Character.toUpperCase(a.charAt(0)) + a.substring(1).toLowerCase();
    }
}
