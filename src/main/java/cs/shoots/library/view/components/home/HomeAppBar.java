package cs.shoots.library.view.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.BookController;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.BookFilter;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.utils.AppPanel;
import cs.shoots.library.view.components.common.AppButton;
import cs.shoots.library.view.components.common.AppDialog;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class HomeAppBar extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
        final GroupLayout layout = new GroupLayout(this);
        AppButton genreSelection = new AppButton("Genres", () -> showDialog("Genre Selection", MetadataType.GENRE));
        AppButton selectionSelection = new AppButton("Sections", () -> showDialog("Section Selection", MetadataType.SECTION));
        AppButton newArrival = new AppButton("New Arrivals", () -> updateFilter(BookFilter.NEW_ARRIVALS));
        AppButton bestSellers = new AppButton("Best Sellers", () -> updateFilter(BookFilter.POPULAR));

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup().addComponent(genreSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(selectionSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(newArrival, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(bestSellers, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40));

        layout.setHorizontalGroup(layout.createSequentialGroup().addComponent(genreSelection, 0, GroupLayout.DEFAULT_SIZE, 90).addComponent(selectionSelection, 0, GroupLayout.DEFAULT_SIZE, 90).addComponent(newArrival, 0, GroupLayout.DEFAULT_SIZE, 120).addComponent(bestSellers, 0, GroupLayout.DEFAULT_SIZE, 120));

        setLayout(layout);
    }

    private void updateFilter(BookFilter filter) {
        final BookController controller = getController("books");
        controller.setFilter(filter);
        controller.updateBooks();
    }

    private void showDialog(String title, MetadataType type) {
        final MetadataController metadataController = getController("metadata");
        final BookController bookController = getController("books");

        AppDialog.showDialog(title, metadataController.getMetadata(type), type == MetadataType.GENRE, Metadata::get, selectedItems -> {
            bookController.setFilter(BookFilter.ALL);
            if (type == MetadataType.GENRE) {
                bookController.setGenreFilters(selectedItems);
            } else {
                bookController.setSectionFilter(selectedItems.stream().findFirst().orElse(null));
            }
            bookController.updateBooks();
        });
    }
}
