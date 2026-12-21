// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;

public class oto
extends JInternalFrame {
    private JButton byra;
    private JButton byrb;
    private JCheckBox byrc;
    private JCheckBox byrd;
    private JCheckBox byre;
    private JComboBox byrf;
    private JSlider byrg;
    private JSlider byrh;
    private JSlider byri;
    private JTextField byrj;
    private JTextField byrk;
    private JTextField byrl;
    private JTextField byrm;
    private JTextField byrn;
    private JTextField byro;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JLabel bphm;
    private JLabel bxrm;
    private JPanel bwcf;
    public static oto byrp = null;
    dwu byrq = null;
    public static final float byrr = 4.0f;
    private boolean byrs = false;

    public oto() {
        this.cpz();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.byrm = new JTextField();
        this.ick = new JLabel();
        this.byrl = new JTextField();
        this.bwce = new JLabel();
        this.byro = new JTextField();
        this.byrb = new JButton();
        this.byra = new JButton();
        this.byrh = new JSlider();
        this.hzx = new JLabel();
        this.bphl = new JLabel();
        this.bphm = new JLabel();
        this.byrk = new JTextField();
        this.byrn = new JTextField();
        this.byrd = new JCheckBox();
        this.byre = new JCheckBox();
        this.byrg = new JSlider();
        this.byri = new JSlider();
        this.byrj = new JTextField();
        this.byrc = new JCheckBox();
        this.byrf = new JComboBox();
        this.bxrm = new JLabel();
        this.setTitle("Sound Emitter Properties...");
        this.bwcf.setBorder(new SoftBevelBorder(0));
        this.icj.setText("Min Radius:");
        this.ick.setText("Max Radius:");
        this.byrl.addActionListener(new otp(this));
        this.bwce.setText("Sound Xml:");
        this.byrb.setText("Set Max Radius From Camera");
        this.byra.setText("Pick");
        this.hzx.setText("Inner Cone Angle:");
        this.bphl.setText("Outer Cone Angle:");
        this.bphm.setText("Outside Cone Volume:");
        this.byrk.setText("360");
        this.byrn.setText("360");
        this.byrd.setText("Display Min Sphere");
        this.byre.setText("Silence all other Sound Emitters");
        this.byrc.setText("Display Max Sphere");
        this.bxrm.setText("RollOff Type:");
        GroupLayout groupLayout = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.byrd, -1, 408, Short.MAX_VALUE).addComponent(this.byrc, -1, 408, Short.MAX_VALUE).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.bwce, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.ick, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.icj, GroupLayout.Alignment.LEADING)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.byro, -1, 276, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byra, -2, 63, -2)).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.byrm, GroupLayout.Alignment.LEADING).addComponent(this.byrl, GroupLayout.Alignment.LEADING, -1, 78, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.byrb, -1, 261, Short.MAX_VALUE).addComponent(this.byrh, -1, 261, Short.MAX_VALUE))))).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.hzx, GroupLayout.Alignment.LEADING).addComponent(this.bphl, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.byrn).addComponent(this.byrk, -1, 59, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.byrg, -2, -1, -2).addComponent(this.byri, -2, -1, -2))).addGroup(groupLayout.createSequentialGroup().addComponent(this.bphm).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byrj, -2, 74, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 224, Short.MAX_VALUE)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bxrm).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byrf, -2, 147, -2)).addComponent(this.byre)).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.byro, -2, -1, -2).addComponent(this.byra)).addGap(31, 31, 31).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.byrm, -2, -1, -2)).addComponent(this.byrh, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.byrl, -2, -1, -2).addComponent(this.byrb)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.hzx).addComponent(this.byrk, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphl).addComponent(this.byrn, -2, -1, -2))).addGroup(groupLayout.createSequentialGroup().addComponent(this.byrg, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.byri, -2, -1, -2))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bphm).addComponent(this.byrj, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.byrd).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byrc).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byre).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxrm).addComponent(this.byrf, -2, -1, -2)).addContainerGap(24, Short.MAX_VALUE)));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void aek(ActionEvent actionEvent) {
    }

    public void tes() {
        byrp = this;
        otq otq2 = new otq(this);
        this.byro.addActionListener(otq2);
        this.byrm.addActionListener(otq2);
        this.byrl.addActionListener(otq2);
        this.byrk.addActionListener(otq2);
        this.byrn.addActionListener(otq2);
        this.byrj.addActionListener(otq2);
        this.byrc.addActionListener(otq2);
        this.byrd.addActionListener(otq2);
        this.byre.addActionListener(otq2);
        this.byrg.setMinimum(0);
        this.byrg.setMaximum(360);
        this.byri.setMinimum(0);
        this.byri.setMaximum(360);
        this.byrh.setMinimum(0);
        this.byrh.setMaximum(10000);
        otr otr2 = new otr(this);
        this.byrh.addChangeListener(otr2);
        this.byrg.addChangeListener(otr2);
        this.byri.addChangeListener(otr2);
        this.byra.addActionListener(new ots(this));
        this.setClosable(true);
        this.byra.setVisible(false);
        this.addInternalFrameListener(new ott(this));
        this.byrb.addActionListener(new otu(this));
        this.addInternalFrameListener(new otv(this));
        this.byrf.addItem("Logarithimic");
        this.byrf.addItem("Linear");
        this.byrf.setSelectedIndex(0);
        this.byrf.addActionListener(otq2);
    }

    public dwu trk() {
        return this.byrq;
    }

    public void aab(dwu dwu2) {
        this.byrq = dwu2;
        dwu.aaa(this.byrq);
        this.trl();
    }

    public void trl() {
        cfy cfy2 = this.byrq.jzf();
        this.byro.setText(cfy2.fur());
        this.byrm.setText(String.valueOf(cfy2.fus()));
        this.byrl.setText(String.valueOf(cfy2.getMaxRadius()));
        this.byrk.setText(String.valueOf(cfy2.fun()));
        this.byrn.setText(String.valueOf(cfy2.fup()));
        this.byrj.setText(String.valueOf(cfy2.getConeOutsideVolume()));
        this.byrd.setSelected(dwu.jzj());
        this.byrc.setSelected(this.byrq.jzg());
        this.byre.setSelected(dwu.jzh());
        this.byrf.setSelectedIndex(cfy2.getRollOffType());
        if (cfy2.getRollOffType() == 0) {
            this.byrl.setEnabled(false);
        } else {
            this.byrl.setEnabled(true);
        }
        this.trm();
    }

    private void trm() {
        this.byrs = true;
        cfy cfy2 = this.byrq.jzf();
        this.byrg.setValue(cfy2.fun());
        this.byri.setValue(cfy2.fup());
        this.byrh.setValue((int)cfy2.fus() * 100);
        this.byrs = false;
    }

    void trn() {
        if (this.byrq.isCleanedUp()) {
            return;
        }
        if (this.byrs) {
            return;
        }
        this.byrm.setText(String.valueOf((float)this.byrh.getValue() / 100.0f));
        this.byrk.setText(String.valueOf(this.byrg.getValue()));
        this.byrn.setText(String.valueOf(this.byri.getValue()));
        this.tro();
    }

    public void tro() {
        if (this.byrq.isCleanedUp()) {
            return;
        }
        cfy cfy2 = this.byrq.jzf();
        cfy2.ame(this.byro.getText());
        cfy2.ahu(Float.valueOf(this.byrm.getText()).floatValue());
        if (cfy2.getRollOffType() == 0) {
            cfy2.setMaxRadius(cfy2.fus() * 4.0f);
            this.byrl.setText(String.valueOf(cfy2.getMaxRadius()));
        } else {
            cfy2.setMaxRadius(Float.valueOf(this.byrl.getText()).floatValue());
        }
        cfy2.bdf(Integer.valueOf(this.byrk.getText()));
        cfy2.bdg(Integer.valueOf(this.byrn.getText()));
        cfy2.setConeOutsideVolume(Long.valueOf(this.byrj.getText()));
        cfy2.setRollOffType(this.byrf.getSelectedIndex());
        dwu.auk(this.byrd.isSelected());
        this.byrq.aui(this.byrc.isSelected());
        dwu.auj(this.byre.isSelected());
        if (cfy2.getRollOffType() == 0) {
            this.byrl.setEnabled(false);
        } else {
            this.byrl.setEnabled(true);
        }
        this.trm();
        this.byrq.jzd();
    }
}

