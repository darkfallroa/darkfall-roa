// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFDarkfallConfig;

public class pcp
extends JPanel {
    private JCheckBox bzlr;
    private JTextField bzls;
    private JComboBox bzlt;
    private JTextField bzlu;
    private JButton bwcv;
    private JTextField bzlv;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private brg bzlw;

    public pcp() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bzls = new JTextField();
        this.bwcv = new JButton();
        this.bwcg = new JPanel();
        this.icj = new JLabel();
        this.bzlt = new JComboBox();
        this.ick = new JLabel();
        this.bzlv = new JTextField();
        this.bzlr = new JCheckBox();
        this.bwih = new JPanel();
        this.bwce = new JLabel();
        this.bzlu = new JTextField();
        this.bwcf.setBorder(BorderFactory.createTitledBorder("File"));
        this.bwcv.setText("...");
        this.bwcv.addActionListener(new pcq(this));
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addContainerGap().addComponent(this.bzls, -1, 312, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcv).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bzls, -2, -1, -2).addComponent(this.bwcv)).addContainerGap(8, Short.MAX_VALUE)));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Time"));
        this.icj.setText("Hours:");
        this.bzlt.setModel(new DefaultComboBoxModel<String>(new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"}));
        this.ick.setText("Minutes:");
        this.bzlv.setText("00");
        GroupLayout groupLayout2 = new GroupLayout(this.bwcg);
        this.bwcg.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bzlt, -2, -1, -2).addGap(18, 18, 18).addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bzlv, -2, 31, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bzlt, -2, -1, -2).addComponent(this.ick).addComponent(this.bzlv, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Fade-in time"));
        this.bwce.setText("Minutes:");
        this.bzlu.setText("60");
        GroupLayout groupLayout3 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.bwce).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bzlu, -2, 35, -2).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bzlu, -2, -1, -2).addComponent(this.bwce)).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this);
        this.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bzlr).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwcg, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwih, -2, -1, -2).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.bzlr).addComponent(this.bwcg, -1, -1, Short.MAX_VALUE).addComponent(this.bwih, -1, -1, Short.MAX_VALUE).addComponent(this.bwcf, 0, 58, Short.MAX_VALUE)).addContainerGap(-1, Short.MAX_VALUE)));
    }

    void abt(ActionEvent actionEvent) {
        this.two();
    }

    public void aaa(brg brg2) {
        this.bzlw = brg2;
        this.bzls.setText(this.bzlw.Filename);
        int n = this.bzlw.mlf;
        assert (n < 1440);
        int n2 = this.bzlw.mlf / 60;
        int n3 = this.bzlw.mlf % 60;
        Object object = Integer.toString(n2);
        if (n2 < 10) {
            object = "0" + (String)object;
        }
        this.bzlt.setSelectedItem(object);
        this.bzlv.setText(Integer.toString(n3));
        this.bzlu.setText(Integer.toString(this.bzlw.mlg));
    }

    public boolean twn() {
        int n = -1;
        try {
            n = Integer.parseInt(this.bzlv.getText());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        int n2 = -1;
        try {
            n2 = Integer.parseInt((String)this.bzlt.getSelectedItem());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        int n3 = -1;
        try {
            n3 = Integer.parseInt(this.bzlu.getText());
        }
        catch (NumberFormatException numberFormatException) {
            return false;
        }
        if (n == -1 || n2 == -1 || n3 == -1) {
            return false;
        }
        this.bzlw.mlf = n = n2 * 60 + n;
        this.bzlw.mlg = n3;
        return true;
    }

    private void two() {
        lqo lqo2;
        nwx nwx2 = null;
        int n = 0;
        try {
            lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/environment/");
            nwx2 = new nwx(lqo2);
            pxa pxa2 = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showDialog(this, "Choose File");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo2 = nwx2.tfa();
        if (lqo2 == null || n != 0) {
            return;
        }
        this.bzlw.Filename = lqo2.getName();
        this.bzls.setText(this.bzlw.Filename);
    }

    public String lfj() {
        return this.bzlw.Filename;
    }

    public boolean twp() {
        return this.bzlr.isSelected();
    }
}

