package cs.shoots.library.ui.components;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import java.awt.*;

public class DividedPanel extends AppPanel {

    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel navigationPanel;
    private JPanel appBar;
    private int navigationPanelHeight = 75;
    private int appBarHeight = 50;
    private double leftRatio = 2;
    private double rightRatio = 1;

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);

        final GridBagConstraints constraint = new GridBagConstraints();

        GroupLayout.ParallelGroup horizontalParallel = layout.createParallelGroup();
        GroupLayout.SequentialGroup verticalSequential = layout.createSequentialGroup();

        if (navigationPanel != null) {
            horizontalParallel.addComponent(navigationPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(navigationPanel, navigationPanelHeight, navigationPanelHeight, navigationPanelHeight);
        }

        if (appBar != null) {
            horizontalParallel.addComponent(appBar, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(appBar, appBarHeight, appBarHeight, appBarHeight);
        }


        JPanel splitPanel;

        if (leftPanel != null && rightPanel != null) {
            final double ratioSum = leftRatio + rightRatio;
            splitPanel = new JPanel();
            splitPanel.setLayout(new GridBagLayout());
            constraint.fill = GridBagConstraints.BOTH;
            constraint.weightx = leftRatio / ratioSum;
            constraint.weighty = 1;
            constraint.gridx = 0;
            constraint.gridy = 0;
            splitPanel.add(leftPanel, constraint);

            constraint.fill = GridBagConstraints.BOTH;
            constraint.weightx = rightRatio / ratioSum;
            constraint.weighty = 1;
            constraint.gridx = 1;
            constraint.gridy = 0;
            splitPanel.add(rightPanel, constraint);
            horizontalParallel.addComponent(splitPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(splitPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
        } else {

            if (leftPanel != null) {
                horizontalParallel.addComponent(leftPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
                verticalSequential.addComponent(leftPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            } else {
                horizontalParallel.addComponent(rightPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
                verticalSequential.addComponent(rightPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            }
        }

        layout.setHorizontalGroup(horizontalParallel);
        layout.setVerticalGroup(verticalSequential);

        setLayout(layout);
    }

    public void setLeftPanel(JPanel leftPanel) {
        this.leftPanel = leftPanel;
    }

    public void setRightPanel(JPanel rightPanel) {
        this.rightPanel = rightPanel;
    }

    public void setNavigationPanel(JPanel navigationPanel) {
        this.navigationPanel = navigationPanel;
    }

    public void setAppBar(JPanel appBar) {
        this.appBar = appBar;
    }

    public void setAppBarHeight(int appBarHeight) {
        this.appBarHeight = appBarHeight;
    }

    public void setNavigationPanelHeight(int navigationPanelHeight) {
        this.navigationPanelHeight = navigationPanelHeight;
    }

    public void setLeftRatio(double leftRatio) {
        this.leftRatio = leftRatio;
    }

    public void setRightRatio(double rightRatio) {
        this.rightRatio = rightRatio;
    }
}
