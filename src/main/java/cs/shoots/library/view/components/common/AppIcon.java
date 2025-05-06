package cs.shoots.library.view.components.common;

import cs.shoots.library.Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public class AppIcon extends JLabel {

    public AppIcon(final String resource, int width, int height) {
        try (InputStream stream = Main.class.getClassLoader().getResourceAsStream(resource)) {
            if (stream == null) {
                System.out.println("Image not found");
                return;
            }
            final Image image = ImageIO.read(stream).getScaledInstance(width, height, Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(image));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public AppIcon(final String resource, int width, int height, Runnable onClick) {
        this(resource, width, height);
        if (onClick == null) return;
        setOnClickListener(onClick);
    }

    public void setOnClickListener(Runnable onClick) {
        if (onClick == null) return;
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                onClick.run();
            }
        });
    }
}
