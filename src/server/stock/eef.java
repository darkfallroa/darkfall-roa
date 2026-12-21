// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import spenefett.util.SFVector3;

public class eef
extends JFrame {
    JButton fgp;
    private JFormattedTextField fgq;
    private JLabel fgr;
    private JFormattedTextField fgs;
    private JFormattedTextField fgt;
    private JLabel fgu;
    private JFormattedTextField fgv;
    private JFormattedTextField fgw;
    private JFormattedTextField fgx;
    private JLabel fgy;
    private JLabel dv;
    private JLabel Nx;
    private JLabel cGA;
    private JLabel cGB;

    public eef() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.hf();
        this.setLocationRelativeTo(null);
    }

    private void hf() {
        this.fgr = new JLabel();
        this.fgu = new JLabel();
        this.fgv = new JFormattedTextField();
        this.fgp = new JButton();
        this.fgy = new JLabel();
        this.fgw = new JFormattedTextField();
        this.fgq = new JFormattedTextField();
        this.dv = new JLabel();
        this.Nx = new JLabel();
        this.fgs = new JFormattedTextField();
        this.cGA = new JLabel();
        this.fgt = new JFormattedTextField();
        this.cGB = new JLabel();
        this.fgx = new JFormattedTextField();
        bfu bfu2 = new bfu(this);
        this.setDefaultCloseOperation(3);
        this.fgr.setText("Lat");
        this.fgu.setText("Lon");
        try {
            this.fgv.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgv.setToolTipText("minutes");
        this.fgp.setText("GO");
        this.fgp.addActionListener(bfu2);
        this.fgy.setFont(new Font("Tahoma", 0, 24));
        this.fgy.setHorizontalAlignment(0);
        this.fgy.setText("Tile");
        this.fgy.setToolTipText("if a \"?\" is displayed then the coordinates are outside the known world.");
        try {
            this.fgw.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgw.setToolTipText("seconds");
        try {
            this.fgq.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("?")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgq.setToolTipText("E or W");
        this.dv.setText("'");
        this.Nx.setText("\"");
        try {
            this.fgs.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgs.setToolTipText("minutes");
        this.cGA.setText("'");
        try {
            this.fgt.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgt.setToolTipText("seconds");
        this.cGB.setText("\"");
        try {
            this.fgx.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("?")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.fgx.setToolTipText("N or S");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.fgy, GroupLayout.Alignment.LEADING, -1, 173, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.fgu).addComponent(this.fgr)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.fgv, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgw, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgq, -2, 23, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.fgs, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGA).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgt, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGB).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgx, -2, 23, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgp, -2, 55, -2))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.fgu).addComponent(this.fgv, -2, -1, -2).addComponent(this.fgw, -2, -1, -2).addComponent(this.dv).addComponent(this.Nx).addComponent(this.fgq, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.fgr).addComponent(this.fgs, -2, -1, -2).addComponent(this.fgt, -2, -1, -2).addComponent(this.cGA).addComponent(this.cGB).addComponent(this.fgx, -2, -1, -2))).addComponent(this.fgp, -2, 47, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.fgy).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    void bz(ActionEvent actionEvent) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        String string = "";
        try {
            n4 = Integer.parseInt(this.fgv.getText());
            n5 = Integer.parseInt(this.fgw.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.fgy.setText("Lon?");
            return;
        }
        string = this.fgq.getText();
        if ("w".equalsIgnoreCase(string)) {
            n4 *= -1;
            n5 *= -1;
        } else if (!"e".equalsIgnoreCase(string)) {
            this.fgy.setText("Lon?");
            return;
        }
        n2 = n4 * 60 + n5 % 60;
        try {
            n4 = Integer.parseInt(this.fgs.getText());
            n5 = Integer.parseInt(this.fgt.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.fgy.setText("Lat?");
            return;
        }
        string = this.fgx.getText();
        if ("n".equalsIgnoreCase(string)) {
            n4 *= -1;
            n5 *= -1;
        } else if (!"s".equalsIgnoreCase(string)) {
            this.fgy.setText("Lat?");
            return;
        }
        n3 = n4 * 60 + n5 % 60;
        o o2 = new o();
        o2.a(n2);
        o2.b(n3);
        SFVector3 sFVector3 = hip.h(o2);
        o o3 = hip.bX(sFVector3);
        String string2 = "?";
        if (o3.getX() >= 0 && o3.getX() < hip.idM.W && o3.getY() >= 0 && o3.getY() < hip.idM.H) {
            string2 = hip.i(o3);
        }
        this.fgy.setText(string2);
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new epe());
    }
}

