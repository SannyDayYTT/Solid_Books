package cs.shoots.library.ui.components.home;

import cs.shoots.library.AppContext;
import cs.shoots.library.controllers.MetadataController;
import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.BookMetadata;
import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.ui.components.common.AppDialog;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class HomeAppBar extends AppPanel {

    @Override
    public void onCreate(AppContext context) {
        setBorder(new MatteBorder(2, 0, 2, 0, Color.BLACK));
        final GroupLayout layout = new GroupLayout(this);
        AppButton genreSelection = new AppButton("Genres", () -> showDialog(MetadataType.GENRE));
        AppButton selectionSelection = new AppButton("Sections", () -> showDialog(MetadataType.SECTION));
        AppButton newArrival = new AppButton("New Arrivals", () -> {
        });
        AppButton bestSellers = new AppButton("Best Sellers", () -> {
        });

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup().addComponent(genreSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(selectionSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(newArrival, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40).addComponent(bestSellers, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40));

        layout.setHorizontalGroup(layout.createSequentialGroup().addComponent(genreSelection, 0, GroupLayout.DEFAULT_SIZE, 90).addComponent(selectionSelection, 0, GroupLayout.DEFAULT_SIZE, 90).addComponent(newArrival, 0, GroupLayout.DEFAULT_SIZE, 120).addComponent(bestSellers, 0, GroupLayout.DEFAULT_SIZE, 120));

        setLayout(layout);
    }

    private void showDialog(MetadataType type) {
        final MetadataController controller = getController("metadata");

        AppDialog.showDialog("Genre Selection", controller.getMetadata(type), BookMetadata::get, selectedItems -> {
            // Handle the selected items
            System.out.println("Selected genres: " + selectedItems);
        });
    }
}
