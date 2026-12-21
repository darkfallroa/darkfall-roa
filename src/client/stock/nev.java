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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class nev
extends JFrame {
    JButton bphb;
    private JFormattedTextField bphc;
    private JLabel bphd;
    private JFormattedTextField bphe;
    private JFormattedTextField bphf;
    private JLabel bphg;
    private JFormattedTextField bphh;
    private JFormattedTextField bphi;
    private JFormattedTextField bphj;
    private JLabel bphk;
    private JLabel icj;
    private JLabel ick;
    private JLabel bphl;
    private JLabel bphm;

    public nev() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.cpz();
        this.setLocationRelativeTo(null);
    }

    private void cpz() {
        this.bphd = new JLabel();
        this.bphg = new JLabel();
        this.bphh = new JFormattedTextField();
        this.bphb = new JButton();
        this.bphk = new JLabel();
        this.bphi = new JFormattedTextField();
        this.bphc = new JFormattedTextField();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bphe = new JFormattedTextField();
        this.bphl = new JLabel();
        this.bphf = new JFormattedTextField();
        this.bphm = new JLabel();
        this.bphj = new JFormattedTextField();
        ney ney2 = new ney(this);
        this.setDefaultCloseOperation(3);
        this.bphd.setText("Lat");
        this.bphg.setText("Lon");
        try {
            this.bphh.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphh.setToolTipText("minutes");
        this.bphb.setText("GO");
        this.bphb.addActionListener(ney2);
        this.bphk.setFont(new Font("Tahoma", 0, 24));
        this.bphk.setHorizontalAlignment(0);
        this.bphk.setText("Tile");
        this.bphk.setToolTipText("if a \"?\" is displayed then the coordinates are outside the known world.");
        try {
            this.bphi.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphi.setToolTipText("seconds");
        try {
            this.bphc.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("?")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphc.setToolTipText("E or W");
        this.icj.setText("'");
        this.ick.setText("\"");
        try {
            this.bphe.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphe.setToolTipText("minutes");
        this.bphl.setText("'");
        try {
            this.bphf.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphf.setToolTipText("seconds");
        this.bphm.setText("\"");
        try {
            this.bphj.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("?")));
        }
        catch (ParseException parseException) {
            parseException.printStackTrace();
        }
        this.bphj.setToolTipText("N or S");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.bphk, GroupLayout.Alignment.LEADING, -1, 173, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.LEADING, groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bphg).addComponent(this.bphd)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.bphh, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphi, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphc, -2, 23, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bphe, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphl).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphf, -2, 23, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphm).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphj, -2, 23, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphb, -2, 55, -2))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphg).addComponent(this.bphh, -2, -1, -2).addComponent(this.bphi, -2, -1, -2).addComponent(this.icj).addComponent(this.ick).addComponent(this.bphc, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphd).addComponent(this.bphe, -2, -1, -2).addComponent(this.bphf, -2, -1, -2).addComponent(this.bphl).addComponent(this.bphm).addComponent(this.bphj, -2, -1, -2))).addComponent(this.bphb, -2, 47, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bphk).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    void aag(ActionEvent actionEvent) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        String string = "";
        try {
            n3 = Integer.parseInt(this.bphh.getText());
            n4 = Integer.parseInt(this.bphi.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bphk.setText("Lon?");
            return;
        }
        string = this.bphc.getText();
        if ("w".equalsIgnoreCase(string)) {
            n3 *= -1;
            n4 *= -1;
        } else if (!"e".equalsIgnoreCase(string)) {
            this.bphk.setText("Lon?");
            return;
        }
        n = n3 * 60 + n4 % 60;
        try {
            n3 = Integer.parseInt(this.bphe.getText());
            n4 = Integer.parseInt(this.bphf.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bphk.setText("Lat?");
            return;
        }
        string = this.bphj.getText();
        if ("n".equalsIgnoreCase(string)) {
            n3 *= -1;
            n4 *= -1;
        } else if (!"s".equalsIgnoreCase(string)) {
            this.bphk.setText("Lat?");
            return;
        }
        n2 = n3 * 60 + n4 % 60;
        ngk ngk2 = new ngk();
        ngk2.dlh(n);
        ngk2.dli(n2);
        SFVector3 sFVector3 = SFDarkfallConfig.aaf(ngk2);
        ngk ngk3 = SFDarkfallConfig.ajg(sFVector3);
        String string2 = "?";
        if (ngk3.qdc() >= 0 && ngk3.qdc() < SFDarkfallConfig.bpkf.W && ngk3.qdd() >= 0 && ngk3.qdd() < SFDarkfallConfig.bpkf.H) {
            string2 = SFDarkfallConfig.aag(ngk3);
        }
        this.bphk.setText(string2);
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new nex());
    }
}

