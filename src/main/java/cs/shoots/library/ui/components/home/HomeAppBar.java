package cs.shoots.library.ui.components.home;

import cs.shoots.library.ui.components.common.AppButton;
import cs.shoots.library.ui.components.common.AppDialog;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.Arrays;

public class HomeAppBar extends JPanel {

    public HomeAppBar() {
        setBorder(new MatteBorder(2, 0, 2, 0, Color.BLACK));
        final GroupLayout layout = new GroupLayout(this);
        AppButton genreSelection = new AppButton("Genres", this::showGenreSelectionPane);
        AppButton selectionSelection = new AppButton("Sections", () -> {
        });
        AppButton newArrival = new AppButton("New Arrivals", () -> {
        });
        AppButton bestSellers = new AppButton("Best Sellers", () -> {
        });

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup()
                .addComponent(genreSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                .addComponent(selectionSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                .addComponent(newArrival, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                .addComponent(bestSellers, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
        );

        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addComponent(genreSelection, 0, GroupLayout.DEFAULT_SIZE, 90)
                .addComponent(selectionSelection, 0, GroupLayout.DEFAULT_SIZE, 90)
                .addComponent(newArrival, 0, GroupLayout.DEFAULT_SIZE, 120)
                .addComponent(bestSellers, 0, GroupLayout.DEFAULT_SIZE, 120)
        );

        setLayout(layout);
    }

    private void showGenreSelectionPane() {
        AppDialog.showDialog("Genre Selection", Arrays.asList("Fiction", "Non-Fiction", "Science Fiction", "Fantasy", "Mystery"), selectedItems -> {
            // Handle the selected items
            System.out.println("Selected genres: " + selectedItems);
        });
    }
}
