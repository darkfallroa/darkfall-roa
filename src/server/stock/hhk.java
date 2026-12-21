// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

public class hhk
extends JDialog
implements ActionListener {
    private String title;
    private String hXT;
    private String hXU;
    private String hXV;
    private static Vector values = new Vector();
    private JPanel hXW = new JPanel();
    private static JLabel hXX = new JLabel();
    private JPanel hXY = new JPanel();
    private BorderLayout ezS = new BorderLayout();
    private static JTextField hXZ = new JTextField();
    private static JSlider hYa = new JSlider();
    private JPanel hYb = new JPanel();
    private BorderLayout ezT = new BorderLayout();
    private static JSlider hYc = new JSlider();
    private static JTextField hYd = new JTextField();
    private GridLayout hYe = new GridLayout();
    private Border hYf = BorderFactory.createEtchedBorder(Color.white, new Color(178, 178, 178));
    private Border hYg = new TitledBorder(this.hYf, "  %");
    private Border hYh = BorderFactory.createEtchedBorder(Color.white, new Color(178, 178, 178));
    private Border hYi = new TitledBorder(this.hYh, " Gold ");
    private JPanel hYj = new JPanel();
    private JButton hYk = new JButton();
    private JButton hYl = new JButton();
    private FlowLayout dx = new FlowLayout();

    public hhk(String string, String string2, String string3, String string4) {
        this.setTitle(string);
        this.setModal(true);
        this.setResizable(false);
        this.setSize(460, 250);
        this.setLayout(new GridLayout(1, 1));
        this.title = string;
        this.hXT = string2;
        this.hXU = string3;
        this.hXV = string4;
        this.bX();
    }

    private void bX() {
        this.hXW.setBackground(UIManager.getColor("CheckBox.highlight"));
        this.hXW.setBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(178, 178, 178)));
        this.hXW.setMaximumSize(new Dimension(460, 200));
        this.hXW.setMinimumSize(new Dimension(460, 200));
        this.hXW.setPreferredSize(new Dimension(460, 200));
        this.hXW.setBounds(new Rectangle(4, 4, 456, 201));
        this.hXW.setLayout(this.hYe);
        hXX.setFont(new Font("Dialog", 1, 12));
        hXX.setOpaque(true);
        this.hXY.setLayout(this.ezS);
        hXZ.setBorder(this.hYi);
        hXZ.setMaximumSize(new Dimension(65, 34));
        hXZ.setMinimumSize(new Dimension(65, 34));
        hXZ.setOpaque(false);
        hXZ.setPreferredSize(new Dimension(65, 34));
        hXZ.setText("0");
        hXZ.setHorizontalAlignment(0);
        hXZ.setBounds(new Rectangle(365, 56, 65, 34));
        hXZ.addActionListener(new cjr(this));
        hYa.setMaximum(200000);
        hYa.setMinimum(0);
        hYa.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(165, 163, 151)), "Cost"));
        hYa.setOpaque(false);
        hYa.setBounds(new Rectangle(2, 47, 363, 46));
        hYa.setPaintTicks(true);
        hYa.setPaintLabels(true);
        hYa.addChangeListener(new cjp(this));
        this.hYb.setLayout(this.ezT);
        hYc.setMaximum(100);
        hYc.setMinimum(0);
        hYc.setValue(0);
        hYc.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(165, 163, 151)), "Drop Chance (%)"));
        hYc.setOpaque(false);
        hYc.setBounds(new Rectangle(2, 94, 362, 45));
        hYc.setPaintTicks(true);
        hYc.setPaintLabels(true);
        hYc.setPaintTrack(true);
        hYc.addChangeListener(new cjn(this));
        hYd.setBorder(this.hYg);
        hYd.setMinimumSize(new Dimension(65, 34));
        hYd.setOpaque(false);
        hYd.setPreferredSize(new Dimension(65, 34));
        hYd.setText("0");
        hYd.setHorizontalAlignment(0);
        hYd.setBounds(new Rectangle(364, 102, 66, 35));
        hYd.addActionListener(new cjk(this));
        this.hYe.setColumns(1);
        this.hYe.setRows(4);
        hXX.setText("resourceNameLabel");
        this.hYk.setFont(new Font("Dialog", 1, 12));
        this.hYk.setToolTipText("");
        this.hYk.setText("     Ok     ");
        this.hYl.setFont(new Font("Dialog", 1, 12));
        this.hYl.setText("   Cancel   ");
        this.hYj.setLayout(this.dx);
        this.dx.setAlignment(2);
        this.dx.setVgap(10);
        this.hXW.add(hXX);
        this.hXW.add(this.hXY);
        this.hXY.add((Component)hXZ, "East");
        this.hXY.add((Component)hYa, "Center");
        this.hXW.add(this.hYb);
        this.hXW.add(this.hYj);
        this.hYj.add(this.hYk);
        this.hYj.add(this.hYl);
        this.hYl.addActionListener(this);
        this.hYk.addActionListener(this);
        this.hYb.add((Component)hYc, "Center");
        this.hYb.add((Component)hYd, "East");
        this.getContentPane().add(this.hXW);
    }

    public static Vector d(String string, String string2, String string3, String string4) {
        hhk hhk2 = new hhk(string, string2, string3, string4);
        hYa.setValue(Integer.parseInt(string3));
        hXZ.setText(string3);
        hXX.setText(string2);
        hXX.setHorizontalAlignment(0);
        if (string4 != null && !string4.equals("")) {
            if (string4.indexOf(".") != -1) {
                hYc.setValue(Integer.parseInt(string4.substring(0, string4.indexOf("."))));
                hYd.setText(string4);
            }
        } else {
            hYc.setValue(0);
            hYd.setText("0.0");
        }
        hhk2.setVisible(true);
        return values;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        values = new Vector();
        if (actionEvent.getSource() == this.hYl) {
            values.add(this.hXU);
            if (this.hXV.indexOf(".") == -1) {
                values.add(this.hXV + ".0");
            } else {
                values.add(this.hXV);
            }
            this.dispose();
        } else {
            this.hXV = String.valueOf(hYc.getValue());
            this.hXU = String.valueOf(hYa.getValue());
            values.add(this.hXU);
            if (this.hXV.indexOf(".") == -1) {
                values.add(this.hXV + ".0");
            } else {
                values.add(this.hXV);
            }
            this.dispose();
        }
    }

    static /* synthetic */ JTextField bpQ() {
        return hXZ;
    }

    static /* synthetic */ JSlider bpR() {
        return hYa;
    }

    static /* synthetic */ JSlider bpS() {
        return hYc;
    }

    static /* synthetic */ JTextField bpT() {
        return hYd;
    }
}

