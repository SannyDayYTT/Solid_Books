package cs.shoots.library.ui.components.home;

import cs.shoots.library.ui.components.AppDialog;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.Arrays;

public class HomeAppBar extends JPanel {

    public HomeAppBar() {
        setBorder(new MatteBorder(2, 0, 2, 0, Color.BLACK));
        final GroupLayout layout = new GroupLayout(this);
        HomeAppBarButton genreSelection = new HomeAppBarButton("Genres", this::showGenreSelectionPane);
        HomeAppBarButton selectionSelection = new HomeAppBarButton("Sections", () -> {});
        HomeAppBarButton newArrival = new HomeAppBarButton("New Arrivals", () -> {});
        HomeAppBarButton bestSellers = new HomeAppBarButton("Best Sellers", () -> {});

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

    private void showSectionsSelectionPane() {
        AppDialog.showDialog("Genre Selection", Arrays.asList("Fiction", "Non-Fiction", "Science Fiction", "Fantasy", "Mystery"), selectedItems -> {
            // Handle the selected items
            System.out.println("Selected genres: " + selectedItems);
        });
    }

    public static class TE {

    }
}
