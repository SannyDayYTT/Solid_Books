package cs.shoots.library.view.panels.auth;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.interfaces.AppFrame;
import cs.shoots.library.view.components.common.AppIcon;
import cs.shoots.library.view.components.common.DividedPanel;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Objects;

public abstract class AuthPanel extends DividedPanel {


    private final HashMap<String, JTextField> fields = new HashMap<>();
    private GroupLayout.ParallelGroup horizontalGroup;
    private GroupLayout.SequentialGroup verticalGroup;
    private GroupLayout layout;
    private String footerLabelText;
    private String footerLinkText;
    private String footerScreenName;

    @Override
    public void onCreate(AppContext context) {

        final JPanel panel = new JPanel();

        this.layout = new GroupLayout(panel);
        this.horizontalGroup = layout.createParallelGroup();
        this.verticalGroup = layout.createSequentialGroup();
        this.layout.setHorizontalGroup(horizontalGroup);
        this.layout.setVerticalGroup(verticalGroup);

        layout.setAutoCreateGaps(true);

        verticalGroup.addGap(0, 0, Short.MAX_VALUE);

        addComponent(new AppIcon("userIcon.png", 128, 128), 128, 128);

        onCreateMiddle();

        verticalGroup.addGap(0, 0, Short.MAX_VALUE);

        if (footerLabelText != null && footerLinkText != null && footerScreenName != null) {
            addFooterLabel(footerLabelText, footerLinkText, footerScreenName);
            verticalGroup.addGap(20, 20, 20);
        }

        panel.setLayout(this.layout);

        panel.setBorder(new MatteBorder(0, 2, 0, 2, Color.BLACK));

        addEmptyDividedElement(1);
        addDividedElement(panel, 2);
        addEmptyDividedElement(1);

        try {
            setBackgroundImage(ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResource("loginAndRegisterPagesBackground.jpg"))));
        } catch (Exception exe) {
            AppFrame.showError("Error loading background image");
        }

        super.onCreate(context);
    }

    public abstract void onCreateMiddle();

    protected void createButton(String labelText, Runnable runnable) {
        JButton component = new JButton(labelText);
        component.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runnable.run();
            }
        });
        addComponent(component, 128, 24);
    }

    protected void createNormalField(String key, String labelText) {
        final JTextField component = new JTextField();
        createField(key, labelText, component, null);
    }

    protected void createPasswordField(String key, String labelText) {
        createPasswordField(key, labelText, null);
    }

    protected void createPasswordField(String key, String labelText, Runnable runnable) {
        final JPasswordField component = new JPasswordField();
        createField(key, labelText, component, runnable);
    }

    protected void createField(String key, String labelText, JTextField component, Runnable runnable) {
        final JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI This", Font.BOLD, 18)); // NOI18N
        label.setHorizontalAlignment(SwingConstants.CENTER);
        fields.put(key.toLowerCase(), component);
        if (runnable != null)
            component.addActionListener(e -> runnable.run());
        addComponent(label, GroupLayout.DEFAULT_SIZE, 20);
        addComponent(component, 256, 25);
    }

    protected void addFooterLabel(String labelText, String linkText, String screenName) {
        final JLabel label = new JLabel(labelText);
        final JLabel linkLabel = new JLabel(linkText);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        linkLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        linkLabel.setForeground(new Color(0, 0, 244));
        linkLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                getContext().switchPanel(screenName);
            }
        });

        verticalGroup.addGroup(layout.createParallelGroup().addComponent(label).addComponent(linkLabel));
        horizontalGroup.addGroup(layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE).addComponent(label).addGap(2).addComponent(linkLabel).addGap(0, 0, Short.MAX_VALUE));
    }

    protected void addComponent(JComponent component, int width, int height) {
        horizontalGroup.addGroup(layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE).addComponent(component, width, width, width).addGap(0, 0, Short.MAX_VALUE));
        verticalGroup.addComponent(component, 0, GroupLayout.DEFAULT_SIZE, height);
    }

    public String getText(String key) {
        JTextField component = fields.get(key.toLowerCase());
        if (component instanceof JPasswordField) {
            return new String(((JPasswordField) component).getPassword());
        } else if (component != null) {
            return component.getText();
        }
        return null;
    }

    public void setFooter(String footerLabelText, String footerLinkText, String footerScreenName) {
        this.footerLabelText = footerLabelText;
        this.footerLinkText = footerLinkText;
        this.footerScreenName = footerScreenName;
    }
}
