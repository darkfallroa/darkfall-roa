// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class nwg
extends JInternalFrame {
    private JTextField bwby;
    private JTextField bwbz;
    private JTextField bwca;
    private JTextField bwcb;
    private JTextField bwcc;
    private JButton bwcd;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JPanel bwcf;
    private JPanel bwcg;

    public nwg() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.ick = new JLabel();
        this.bwcb = new JTextField();
        this.bwby = new JTextField();
        this.bwce = new JLabel();
        this.bwca = new JTextField();
        this.bwcc = new JTextField();
        this.hzx = new JLabel();
        this.bphl = new JLabel();
        this.bwbz = new JTextField();
        this.bwcg = new JPanel();
        this.bwcd = new JButton();
        this.setClosable(true);
        this.setTitle("Coords Converter");
        this.icj.setText("South:");
        this.ick.setText("East:");
        this.bwce.setText("World Coords:");
        this.bwca.setEditable(false);
        this.bwcc.addActionListener(new nwh(this));
        this.hzx.setText("'");
        this.bphl.setText("'");
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.bwce).addComponent(this.ick).addComponent(this.icj)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.bwca, -1, 311, Short.MAX_VALUE).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bwby, GroupLayout.Alignment.LEADING).addComponent(this.bwcb, GroupLayout.Alignment.LEADING, -1, 60, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout.createSequentialGroup().addComponent(this.hzx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcc, -2, 74, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bphl).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwbz))))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bwcb, -2, -1, -2).addComponent(this.hzx).addComponent(this.bwcc, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bwby, -2, -1, -2).addComponent(this.bphl).addComponent(this.bwbz, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.bwca, -2, -1, -2)).addContainerGap(19, Short.MAX_VALUE)));
        this.bwcd.setText("Convert");
        this.bwcd.addActionListener(new nwi(this));
        GroupLayout groupLayout2 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(329, Short.MAX_VALUE).addComponent(this.bwcd).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.bwcd).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.bwcf, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcg, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bwcg, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void aah(ActionEvent actionEvent) {
        this.ten();
    }

    void aai(ActionEvent actionEvent) {
    }

    private void ten() {
        int n = 0;
        try {
            n = Integer.parseInt(this.bwcb.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bwca.setText("incorrect format for south field");
            return;
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.bwcc.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bwca.setText("incorrect format for SouthMinutes field");
            return;
        }
        int n3 = 0;
        try {
            n3 = Integer.parseInt(this.bwby.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bwca.setText("incorrect format for East field");
            return;
        }
        int n4 = 0;
        try {
            n4 = Integer.parseInt(this.bwbz.getText());
        }
        catch (NumberFormatException numberFormatException) {
            this.bwca.setText("incorrect format for EastMinutes field");
            return;
        }
        int n5 = n3 * 60 + n4 % 60;
        int n6 = n * 60 + n2 % 60;
        SFVector3 sFVector3 = SFDarkfallConfig.aaf(new ngk(n5, n6));
        String string = SFDarkfallConfig.ajh(sFVector3);
        String string2 = sFVector3.toString() + " (" + string + ")";
        this.bwca.setText(string2);
    }
}

