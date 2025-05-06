package cs.shoots.library.view.components.common;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DividedPanel extends AppPanel {

    private final List<DividedElement> dividedElements = new ArrayList<>();
    private JPanel navigationPanel;
    private JPanel appBar;
    private JPanel footer;
    private int navigationPanelHeight = 50;
    private int appBarHeight = 50;
    private int footerHeight = 50;
    private double totalRatio = 0;

    @Override
    public void onCreate(AppContext context) {
        final GroupLayout layout = new GroupLayout(this);

        final GridBagConstraints constraint = new GridBagConstraints();

        GroupLayout.ParallelGroup horizontalParallel = layout.createParallelGroup();
        GroupLayout.SequentialGroup verticalSequential = layout.createSequentialGroup();

        if (navigationPanel != null) {
            if (navigationPanel instanceof AppPanel) {
                ((AppPanel) navigationPanel).onCreate(AppContext.getContext());
            }
            horizontalParallel.addComponent(navigationPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(navigationPanel, navigationPanelHeight, navigationPanelHeight, navigationPanelHeight);
        }

        if (appBar != null) {
            if (appBar instanceof AppPanel) {
                ((AppPanel) appBar).onCreate(AppContext.getContext());
            }
            horizontalParallel.addComponent(appBar, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(appBar, appBarHeight, appBarHeight, appBarHeight);
        }

        JPanel splitPanel = new JPanel();

        if (totalRatio > 0) {
            final double ratioSum = totalRatio;
            splitPanel.setLayout(new GridBagLayout());
            constraint.fill = GridBagConstraints.BOTH;
            constraint.weightx = 1;
            constraint.weighty = 1;
            constraint.gridx = 0;
            constraint.gridy = 0;

            for (DividedElement dividedElement : dividedElements) {
                constraint.weightx = dividedElement.ratio / ratioSum;
                splitPanel.add(dividedElement.panel, constraint);
                constraint.gridx++;
            }
            if (appBar != null || navigationPanel != null)
                splitPanel.setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
            splitPanel.setOpaque(false);
            horizontalParallel.addComponent(splitPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(splitPanel, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
        }

        if (footer != null) {
            if (footer instanceof AppPanel) {
                ((AppPanel) footer).onCreate(AppContext.getContext());
            }
            horizontalParallel.addComponent(footer, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE, Short.MAX_VALUE);
            verticalSequential.addComponent(footer, footerHeight, footerHeight, footerHeight);
        }

        layout.setHorizontalGroup(horizontalParallel);
        layout.setVerticalGroup(verticalSequential);
        setLayout(layout);
    }

    public void addDividedElement(Component panel, double ratio) {
        if (ratio <= 0) {
            throw new IllegalArgumentException("Ratio must be greater than 0");
        }
        if (panel instanceof AppPanel) {
            ((AppPanel) panel).onCreate(AppContext.getContext());
        }
        dividedElements.add(new DividedElement(panel, ratio));
        totalRatio += ratio;
    }

    public void addEmptyDividedElement(double ratio) {
        if (ratio <= 0) {
            throw new IllegalArgumentException("Ratio must be greater than 0");
        }
        Component glue = Box.createGlue();
        glue.setPreferredSize(new Dimension(Short.MAX_VALUE, 1));
        dividedElements.add(new DividedElement(glue, ratio));
        totalRatio += ratio;
    }

    public void setNavigationPanel(JPanel navigationPanel) {
        this.navigationPanel = navigationPanel;
    }

    public void setAppBar(JPanel appBar) {
        this.appBar = appBar;
    }

    public void setFooter(JPanel footer) {
        this.footer = footer;
    }

    public void setAppBarHeight(int appBarHeight) {
        this.appBarHeight = appBarHeight;
    }

    public void setNavigationPanelHeight(int navigationPanelHeight) {
        this.navigationPanelHeight = navigationPanelHeight;
    }

    public void setFooterHeight(int footerHeight) {
        this.footerHeight = footerHeight;
    }

    record DividedElement(Component panel, double ratio) {
    }
}
