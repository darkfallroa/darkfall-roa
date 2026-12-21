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

public class phu
extends JDialog
implements ActionListener {
    private String afzb;
    private String bueh;
    private String caes;
    private String caet;
    private static Vector caeu = new Vector();
    private JPanel caev = new JPanel();
    private static JLabel caew = new JLabel();
    private JPanel caex = new JPanel();
    private BorderLayout bwhx = new BorderLayout();
    static JTextField caey = new JTextField();
    static JSlider caez = new JSlider();
    private JPanel cafa = new JPanel();
    private BorderLayout bwhy = new BorderLayout();
    static JSlider cafb = new JSlider();
    static JTextField cafc = new JTextField();
    private GridLayout cafd = new GridLayout();
    private Border cafe = BorderFactory.createEtchedBorder(Color.white, new Color(178, 178, 178));
    private Border caff = new TitledBorder(this.cafe, "  %");
    private Border cafg = BorderFactory.createEtchedBorder(Color.white, new Color(178, 178, 178));
    private Border cafh = new TitledBorder(this.cafg, " Gold ");
    private JPanel cafi = new JPanel();
    private JButton cafj = new JButton();
    private JButton cafk = new JButton();
    private FlowLayout bwbw = new FlowLayout();

    public phu(String string, String string2, String string3, String string4) {
        this.setTitle(string);
        this.setModal(true);
        this.setResizable(false);
        this.setSize(460, 250);
        this.setLayout(new GridLayout(1, 1));
        this.afzb = string;
        this.bueh = string2;
        this.caes = string3;
        this.caet = string4;
        this.tge();
    }

    private void tge() {
        this.caev.setBackground(UIManager.getColor("CheckBox.highlight"));
        this.caev.setBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(178, 178, 178)));
        this.caev.setMaximumSize(new Dimension(460, 200));
        this.caev.setMinimumSize(new Dimension(460, 200));
        this.caev.setPreferredSize(new Dimension(460, 200));
        this.caev.setBounds(new Rectangle(4, 4, 456, 201));
        this.caev.setLayout(this.cafd);
        caew.setFont(new Font("Dialog", 1, 12));
        caew.setOpaque(true);
        this.caex.setLayout(this.bwhx);
        caey.setBorder(this.cafh);
        caey.setMaximumSize(new Dimension(65, 34));
        caey.setMinimumSize(new Dimension(65, 34));
        caey.setOpaque(false);
        caey.setPreferredSize(new Dimension(65, 34));
        caey.setText("0");
        caey.setHorizontalAlignment(0);
        caey.setBounds(new Rectangle(365, 56, 65, 34));
        caey.addActionListener(new phv(this));
        caez.setMaximum(200000);
        caez.setMinimum(0);
        caez.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(165, 163, 151)), "Cost"));
        caez.setOpaque(false);
        caez.setBounds(new Rectangle(2, 47, 363, 46));
        caez.setPaintTicks(true);
        caez.setPaintLabels(true);
        caez.addChangeListener(new phw(this));
        this.cafa.setLayout(this.bwhy);
        cafb.setMaximum(100);
        cafb.setMinimum(0);
        cafb.setValue(0);
        cafb.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(0, Color.white, new Color(165, 163, 151)), "Drop Chance (%)"));
        cafb.setOpaque(false);
        cafb.setBounds(new Rectangle(2, 94, 362, 45));
        cafb.setPaintTicks(true);
        cafb.setPaintLabels(true);
        cafb.setPaintTrack(true);
        cafb.addChangeListener(new phx(this));
        cafc.setBorder(this.caff);
        cafc.setMinimumSize(new Dimension(65, 34));
        cafc.setOpaque(false);
        cafc.setPreferredSize(new Dimension(65, 34));
        cafc.setText("0");
        cafc.setHorizontalAlignment(0);
        cafc.setBounds(new Rectangle(364, 102, 66, 35));
        cafc.addActionListener(new phy(this));
        this.cafd.setColumns(1);
        this.cafd.setRows(4);
        caew.setText("resourceNameLabel");
        this.cafj.setFont(new Font("Dialog", 1, 12));
        this.cafj.setToolTipText("");
        this.cafj.setText("     Ok     ");
        this.cafk.setFont(new Font("Dialog", 1, 12));
        this.cafk.setText("   Cancel   ");
        this.cafi.setLayout(this.bwbw);
        this.bwbw.setAlignment(2);
        this.bwbw.setVgap(10);
        this.caev.add(caew);
        this.caev.add(this.caex);
        this.caex.add((Component)caey, "East");
        this.caex.add((Component)caez, "Center");
        this.caev.add(this.cafa);
        this.caev.add(this.cafi);
        this.cafi.add(this.cafj);
        this.cafi.add(this.cafk);
        this.cafk.addActionListener(this);
        this.cafj.addActionListener(this);
        this.cafa.add((Component)cafb, "Center");
        this.cafa.add((Component)cafc, "East");
        this.getContentPane().add(this.caev);
    }

    public static Vector aad(String string, String string2, String string3, String string4) {
        phu phu2 = new phu(string, string2, string3, string4);
        caez.setValue(Integer.parseInt(string3));
        caey.setText(string3);
        caew.setText(string2);
        caew.setHorizontalAlignment(0);
        if (string4 != null && !string4.equals("")) {
            if (string4.indexOf(".") != -1) {
                cafb.setValue(Integer.parseInt(string4.substring(0, string4.indexOf("."))));
                cafc.setText(string4);
            }
        } else {
            cafb.setValue(0);
            cafc.setText("0.0");
        }
        phu2.setVisible(true);
        return caeu;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        caeu = new Vector();
        if (actionEvent.getSource() == this.cafk) {
            caeu.add(this.caes);
            if (this.caet.indexOf(".") == -1) {
                caeu.add(this.caet + ".0");
            } else {
                caeu.add(this.caet);
            }
            this.dispose();
        } else {
            this.caet = String.valueOf(cafb.getValue());
            this.caes = String.valueOf(caez.getValue());
            caeu.add(this.caes);
            if (this.caet.indexOf(".") == -1) {
                caeu.add(this.caet + ".0");
            } else {
                caeu.add(this.caet);
            }
            this.dispose();
        }
    }
}

