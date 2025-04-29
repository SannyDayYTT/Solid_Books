package cs.shoots.library.ui.components.home;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class HomeAppBar extends JPanel {

    public HomeAppBar() {
        setBorder(new MatteBorder(2, 0, 2, 0, Color.BLACK));
        final GroupLayout layout = new GroupLayout(this);
        HomeAppBarButton genreSelection = new HomeAppBarButton("Genres", () -> {});
        HomeAppBarButton selectionSelection = new HomeAppBarButton("Sections", () -> {});
        HomeAppBarButton newArrival = new HomeAppBarButton("New Arrivals", () -> {});
        HomeAppBarButton bestSellers = new HomeAppBarButton("Best Sellers", () -> {});

        layout.setAutoCreateContainerGaps(true);
        layout.setAutoCreateGaps(true);
        layout.setVerticalGroup(layout.createParallelGroup()

//                .addComponent(icon)
//                .addComponent(homeIcon)

                        .addComponent(genreSelection, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                        .addComponent(selectionSelection    , GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                        .addComponent(newArrival, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
                        .addComponent(bestSellers, GroupLayout.Alignment.CENTER, 0, GroupLayout.DEFAULT_SIZE, 40)
//                        .addGap(2)
//                .addComponent(shoppingCart)
//                .addComponent(userProfile)
        );

        layout.setHorizontalGroup(layout.createSequentialGroup()
                        .addComponent(genreSelection, 0, GroupLayout.DEFAULT_SIZE, 90)
                        .addComponent(selectionSelection, 0, GroupLayout.DEFAULT_SIZE, 90)
                        .addComponent(newArrival, 0, GroupLayout.DEFAULT_SIZE, 120)
                        .addComponent(bestSellers, 0, GroupLayout.DEFAULT_SIZE, 120)

//                .addComponent(icon)
//                .addComponent(homeIcon)
//                .addGap(100)
//                .addComponent(textField,  0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
//                .addGap(100)
//                .addComponent(shoppingCart)
//                .addComponent(userProfile)
        );

//        setBorder(new EmptyBorder(5, 10, 5, 10));
        setLayout(layout);
    }
}
