package cs.shoots.library.view.layouts;

import java.awt.*;

public class WrapLayout extends FlowLayout {
    private final int itemExtentWidth;
    private final int itemExtentHeight;

    public WrapLayout(int align, int itemExtentWidth, int itemExtentHeight) {
        super(align);
        this.itemExtentWidth = itemExtentWidth;
        this.itemExtentHeight = itemExtentHeight;
    }

    @Override
    public Dimension preferredLayoutSize(Container target) {
        return layoutSize(target);
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        Dimension minimum = layoutSize(target);
        minimum.width -= (getHgap() + 1);
        return minimum;
    }

    private synchronized Dimension layoutSize(Container target) {
        synchronized (target.getTreeLock()) {

            int targetWidth = target.getSize().width;
            if (targetWidth == 0) return new Dimension(0, 0);
            Insets insets = target.getInsets();
            // gaps
            int horizontalGap = getHgap();
            int verticalGap = getVgap();

            int members = target.getComponentCount();

            int maxWidth = targetWidth - insets.left - insets.right - (horizontalGap * 2);
            int availableColumns = Math.max(1, maxWidth / itemExtentWidth);
            int rows = (int) Math.ceil((double) members / availableColumns);

            return new Dimension(itemExtentWidth, rows * itemExtentHeight + verticalGap * (rows - 1) + insets.top + insets.bottom + verticalGap * 2);
        }
    }
}