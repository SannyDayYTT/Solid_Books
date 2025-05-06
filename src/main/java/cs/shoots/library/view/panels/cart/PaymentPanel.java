package cs.shoots.library.view.panels.cart;

import cs.shoots.library.AppContext;
import cs.shoots.library.view.components.cart.PaymentFooter;
import cs.shoots.library.view.components.common.DividedPanel;
import cs.shoots.library.view.components.common.NormalAppBar;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;


public class PaymentPanel extends DividedPanel {

    public final JPanel panel = new JPanel();
    public final JPanel creditCardPanel = new JPanel();

    Boolean creditCardPanelHidden = true;

    Dimension shownPanel = new Dimension(500, 250);
    Dimension hiddenPanel = new Dimension(0, 0);

    private JRadioButton creditButton;

    @Override
    public void onCreate(AppContext context) {

        Font choiceFont = new Font("Segoe UI This", Font.BOLD, 20);
        Font entryFont = new Font("Segoe UI This", Font.BOLD, 18);
        Font titleFont = new Font("Segoe UI This", Font.PLAIN, 10);

        ActionListener radioButtonAL = this::radioButtonClicked;

        Icon codIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("cashIcon.png")));
        JLabel codLabel = new JLabel("COD (Cash on Delivery)", codIcon, SwingConstants.RIGHT);
        codLabel.setFont(choiceFont);
        JRadioButton codButton = new JRadioButton();
        codButton.setSelected(true);
        codButton.addActionListener(radioButtonAL);


        Icon creditIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("creditCardIcon.png")));
        JLabel creditLabel = new JLabel("Credit Card", creditIcon, SwingConstants.RIGHT);
        creditLabel.setFont(choiceFont);
        creditButton = new JRadioButton();
        creditButton.addActionListener(radioButtonAL);

        Icon payPalIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("payPalIcon.png")));
        JLabel payPalLabel = new JLabel(payPalIcon);
        payPalLabel.setFont(choiceFont);
        JRadioButton payPalButton = new JRadioButton();
        payPalButton.addActionListener(radioButtonAL);

        Icon applePayIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("applePayIcon.png")));
        JLabel applePayLabel = new JLabel(applePayIcon);
        applePayLabel.setFont(choiceFont);
        JRadioButton applePayButton = new JRadioButton();
        applePayButton.addActionListener(radioButtonAL);

        Icon googlePayIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("googlePayIcon.png")));
        JLabel googlePayLabel = new JLabel(googlePayIcon);
        googlePayLabel.setFont(choiceFont);
        JRadioButton googlePayButton = new JRadioButton();
        googlePayButton.addActionListener(radioButtonAL);

        ButtonGroup paymentChoice = new ButtonGroup();

        paymentChoice.add(codButton);
        paymentChoice.add(creditButton);
        paymentChoice.add(payPalButton);
        paymentChoice.add(applePayButton);
        paymentChoice.add(googlePayButton);

        GroupLayout layout = new GroupLayout(panel);

        layout.setHorizontalGroup(
                layout.createParallelGroup()
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(codButton)
                                .addComponent(codLabel)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(creditButton)
                                .addComponent(creditLabel)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(creditCardPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(payPalButton)
                                .addComponent(payPalLabel)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(applePayButton)
                                .addComponent(applePayLabel)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(googlePayButton)
                                .addComponent(googlePayLabel)
                        )

        );
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup()
                                .addComponent(codButton)
                                .addComponent(codLabel)
                        )
                        .addGroup(layout.createParallelGroup()
                                .addComponent(creditButton)
                                .addComponent(creditLabel)
                        )
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(creditCardPanel, 0, GroupLayout.PREFERRED_SIZE, GroupLayout.PREFERRED_SIZE)
                        )
                        .addGap(5)
                        .addGroup(layout.createParallelGroup()
                                .addComponent(payPalButton)
                                .addComponent(payPalLabel)
                        )
                        .addGroup(layout.createParallelGroup()
                                .addComponent(applePayButton)
                                .addComponent(applePayLabel)
                        )
                        .addGroup(layout.createParallelGroup()
                                .addComponent(googlePayButton)
                                .addComponent(googlePayLabel)
                        )
        );

        panel.setLayout(layout);

        NormalAppBar appBar = new NormalAppBar();
        appBar.setBackListener(() -> context.switchPanel("cart"));
        setAppBar(appBar);
        setFooter(new PaymentFooter());
        addEmptyDividedElement(1);
        addDividedElement(panel, 2);
        addEmptyDividedElement(1);

        JLabel ccnLabel = new JLabel("Credit Card Information");
        ccnLabel.setFont(entryFont);

        JTextField ccnField = new JTextField();
        ccnField.setFont(entryFont);
        ccnField.setHorizontalAlignment(SwingConstants.CENTER);
        TitledBorder ccnBorder = new TitledBorder("Credit Card Number");
        ccnBorder.setTitleFont(titleFont);
        ccnField.setBorder(ccnBorder);

        JLabel expLabel = new JLabel("EXP");
        expLabel.setFont(entryFont);

        JTextField monthField = new JTextField();
        monthField.setFont(entryFont);
        monthField.setHorizontalAlignment(SwingConstants.CENTER);
        TitledBorder monthBorder = new TitledBorder("Mnth");
        monthBorder.setTitleFont(titleFont);
        monthField.setBorder(monthBorder);

        JLabel slash = new JLabel("/");
        slash.setFont(entryFont);

        JTextField yearField = new JTextField();
        yearField.setFont(entryFont);
        yearField.setHorizontalAlignment(SwingConstants.CENTER);
        TitledBorder yearBorder = new TitledBorder("Year");
        yearBorder.setTitleFont(titleFont);
        yearField.setBorder(yearBorder);

        JTextField cardOwnerField = new JTextField();
        cardOwnerField.setFont(entryFont);
        cardOwnerField.setHorizontalAlignment(SwingConstants.CENTER);
        TitledBorder cardOwnerBorder = new TitledBorder("Card Owner Name");
        cardOwnerBorder.setTitleFont(titleFont);
        cardOwnerField.setBorder(cardOwnerBorder);

        JTextField pinField = new JTextField();
        pinField.setFont(entryFont);
        pinField.setHorizontalAlignment(SwingConstants.CENTER);
        TitledBorder pinBorder = new TitledBorder("PIN");
        pinBorder.setTitleFont(titleFont);
        pinField.setBorder(pinBorder);

        Icon visaIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("visaIcon.png")));
        JLabel visaLabel = new JLabel(visaIcon);

        Icon masterCardIcon = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("masterCardIcon.png")));
        JLabel masterCardLabel = new JLabel(masterCardIcon);

        GroupLayout layout1 = new GroupLayout(creditCardPanel);

        layout1.setHorizontalGroup(
                layout1.createParallelGroup()
                        .addGroup(layout1.createSequentialGroup()
                                .addComponent(ccnLabel)
                        )
                        .addGroup(layout1.createSequentialGroup()
                                .addComponent(ccnField, 300, 300, 300)
                        )
                        .addGroup(layout1.createSequentialGroup()
                                .addComponent(expLabel)
                                .addGap(5)
                                .addComponent(monthField, 40, 40, 40)
                                .addComponent(slash)
                                .addComponent(yearField, 70, 70, 70)
                        )
                        .addGroup(layout1.createSequentialGroup()
                                .addComponent(cardOwnerField, 200, 200, 200)
                                .addGap(5)
                                .addComponent(pinField, 60, 60, 60)
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(visaLabel)
                                .addGap(5)
                                .addComponent(masterCardLabel)

                        )
        );
        layout1.setVerticalGroup(
                layout1.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(ccnLabel)
                        .addComponent(ccnField, 40, 40, 40)
                        .addGroup(layout1.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(expLabel)
                                .addComponent(monthField, 40, 40, 40)
                                .addComponent(slash)
                                .addComponent(yearField, 40, 40, 40)
                        )
                        .addGroup(layout1.createParallelGroup(GroupLayout.Alignment.CENTER)
                                .addComponent(cardOwnerField, 40, 40, 40)
                                .addComponent(pinField, 40, 40, 40)
                                .addComponent(visaLabel)
                                .addComponent(masterCardLabel)
                        )
        );

        creditCardPanel.setLayout(layout1);
        creditCardPanel.setBorder(new RoundedBorder(50));
        creditCardPanel.setPreferredSize(hiddenPanel);

        super.onCreate(context);
    }

    private void radioButtonClicked(ActionEvent evt) {
        if (evt.getSource() == creditButton) {
            if (creditCardPanelHidden) {
                creditCardPanel.setPreferredSize(shownPanel);
                creditCardPanelHidden = !creditCardPanelHidden;
                panel.revalidate();
                panel.repaint();
            }
        } else {
            if (!creditCardPanelHidden) {
                creditCardPanel.setPreferredSize(hiddenPanel);
                creditCardPanelHidden = !creditCardPanelHidden;
                panel.revalidate();
                panel.repaint();
            }
        }
    }

    private record RoundedBorder(int radius) implements Border {

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius, this.radius, this.radius, this.radius);
        }

        @Override
        public boolean isBorderOpaque() {
            return true;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

}
