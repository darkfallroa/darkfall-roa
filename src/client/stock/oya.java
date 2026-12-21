// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import org.jdesktop.layout.GroupLayout;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class oya
extends JInternalFrame {
    private JButton bojf;
    private JSlider bzat;
    private JCheckBox bzau;
    private JCheckBox bzav;
    private JButton bwcz;
    private JCheckBox bzaw;
    private JCheckBox bzax;
    private JCheckBox bzay;
    private JCheckBox bzaz;
    private JCheckBox bzba;
    private JCheckBox bzbb;
    private JCheckBox bzbc;
    private JCheckBox bzbd;
    private JSlider bzbe;
    private JCheckBox bzbf;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JLabel bphl;
    private JPanel bwcf;
    private JPanel bwih;
    private JSeparator ibl;
    private JSeparator bzbg;
    private JSeparator bzbh;

    public oya() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bwcz = new JButton();
        this.bojf = new JButton();
        this.bwih = new JPanel();
        this.icj = new JLabel();
        this.bzaw = new JCheckBox();
        this.bzba = new JCheckBox();
        this.bzbb = new JCheckBox();
        this.bzbf = new JCheckBox();
        this.bzbd = new JCheckBox();
        this.bzay = new JCheckBox();
        this.bzax = new JCheckBox();
        this.bzbc = new JCheckBox();
        this.ibl = new JSeparator();
        this.ick = new JLabel();
        this.bzbg = new JSeparator();
        this.bzat = new JSlider();
        this.bwce = new JLabel();
        this.bzbh = new JSeparator();
        this.hzx = new JLabel();
        this.bzbe = new JSlider();
        this.bphl = new JLabel();
        this.bzaz = new JCheckBox();
        this.bzau = new JCheckBox();
        this.bzav = new JCheckBox();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setTitle("Worldbuilder Preferences");
        this.bwcz.setText("Ok");
        this.bwcz.addActionListener(new oyb(this));
        this.bojf.setText("Cancel");
        this.bojf.addActionListener(new oyc(this));
        this.icj.setText("Object Selection:");
        this.bzaw.setText("Select object with one mouse-click");
        this.bzaw.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzaw.setMargin(new Insets(0, 0, 0, 0));
        this.bzba.setText("Select objects from all objectspaces");
        this.bzba.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzba.setMargin(new Insets(0, 0, 0, 0));
        this.bzbb.setText("Selected last object loaded");
        this.bzbb.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbb.setMargin(new Insets(0, 0, 0, 0));
        this.bzbf.setText("Use shader to mark object selection");
        this.bzbf.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbf.setMargin(new Insets(0, 0, 0, 0));
        this.bzbd.setText("Show Thumbnails in FileExplorer");
        this.bzbd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbd.setMargin(new Insets(0, 0, 0, 0));
        this.bzay.setText("Power User");
        this.bzay.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzay.setMargin(new Insets(0, 0, 0, 0));
        this.bzax.setText("One instance of Wizard dialogs");
        this.bzax.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzax.setMargin(new Insets(0, 0, 0, 0));
        this.bzbc.setText("Show Messageboxes when processing");
        this.bzbc.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzbc.setMargin(new Insets(0, 0, 0, 0));
        this.ick.setText("Interface Settings:");
        this.bzat.setMajorTickSpacing(25);
        this.bzat.setMinorTickSpacing(5);
        this.bzat.setPaintLabels(true);
        this.bzat.setPaintTicks(true);
        this.bzat.setToolTipText("Sets the delay between each frame rendered. Increase frame-delay to increase the worldbuilder gui responsiveness.");
        this.bzat.setValue(10);
        this.bzat.addChangeListener(new oyd(this));
        this.bwce.setText("Frame Delay (ms);");
        this.hzx.setText("Speed Sensitivity:");
        this.bzbe.setMajorTickSpacing(2000);
        this.bzbe.setMaximum(20000);
        this.bzbe.setMinorTickSpacing(500);
        this.bzbe.setPaintTicks(true);
        this.bzbe.setToolTipText("Sets the sensitivity for the mouse wheel");
        this.bzbe.addChangeListener(new oye(this));
        this.bphl.setText("Behaviour:");
        this.bzaz.setText("Random Rotate Nature objects");
        this.bzaz.setToolTipText("If checked, will rotate all objects from the nature-folder with a random value on insertion");
        this.bzaz.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bzaz.setMargin(new Insets(0, 0, 0, 0));
        this.bzau.setText("Automatically go to selected objects.");
        this.bzau.addActionListener(new oyf(this));
        this.bzav.setText("Offset Camera on GoTo objects");
        this.bzav.addActionListener(new oyg(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(40, Short.MAX_VALUE).add((Component)this.bzbg, -1, 328, Short.MAX_VALUE).add(10, 10, 10)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(34, 34, 34).add((Component)this.bzat, -1, 334, Short.MAX_VALUE).addContainerGap()).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(44, 44, 44).add((Component)this.bzbh, -1, 324, Short.MAX_VALUE).addContainerGap()).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(39, 39, 39).add((Component)this.bzbe, -1, 329, Short.MAX_VALUE).addContainerGap()).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(44, 44, 44).add((Component)this.hzx).addContainerGap(248, Short.MAX_VALUE)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(40, Short.MAX_VALUE).add((Component)this.ibl, -1, 328, Short.MAX_VALUE).add(10, 10, 10)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(41, 41, 41).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.ick).add(2, (Component)this.icj)).addPreferredGap(0)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(39, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.bphl).add((Component)this.bwce)).add(9, 9, 9))).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bzav).add((Component)this.bzau).add((Component)this.bzaz).add((Component)this.bzay).add((Component)this.bzax).add((Component)this.bzbd).add((Component)this.bzbf).add((Component)this.bzbb).add((Component)this.bzba).add((Component)this.bzaw).add((Component)this.bzbc)).add(39, 39, 39)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bzaw).addPreferredGap(0).add((Component)this.bzba).addPreferredGap(0).add((Component)this.bzbb).addPreferredGap(0).add((Component)this.bzbf)).add((Component)this.icj)).addPreferredGap(0).add((Component)this.ibl, -2, 10, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bzbd)).addPreferredGap(0).add((Component)this.bzax).addPreferredGap(0).add((Component)this.bzbc).addPreferredGap(0).add((Component)this.bzay).addPreferredGap(0).add((Component)this.bzbg, -2, 10, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bphl).add((Component)this.bzaz)).addPreferredGap(0).add((Component)this.bzau).addPreferredGap(1).add((Component)this.bzav).addPreferredGap(0, 20, Short.MAX_VALUE).add((Component)this.bwce).addPreferredGap(0).add((Component)this.bzat, -2, 62, -2).addPreferredGap(0).add((Component)this.bzbh, -2, 10, -2).addPreferredGap(0).add((Component)this.hzx).addPreferredGap(0).add((Component)this.bzbe, -2, -1, -2).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.bwih, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwcz).addPreferredGap(0, 268, Short.MAX_VALUE).add((Component)this.bojf))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.bwih, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwcz).add((Component)this.bojf)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void aar(ActionEvent actionEvent) {
        this.tmz();
    }

    void aas(ActionEvent actionEvent) {
        this.tht();
    }

    void aah(ChangeEvent changeEvent) {
        SFWorldbuilderGlobals.bvwz = this.bzbe.getValue();
    }

    void aai(ChangeEvent changeEvent) {
        SFWorldbuilderGlobals.bvwy = this.bzat.getValue();
    }

    void aex(ActionEvent actionEvent) {
        SFWorldbuilderGlobals.bvxz = this.bzau.isSelected();
    }

    void aey(ActionEvent actionEvent) {
        SFWorldbuilderGlobals.bvya = this.bzav.isSelected();
    }

    private void tes() {
        this.bzaw.setSelected(SFWorldbuilderGlobals.bvwr);
        this.bzax.setSelected(SFWorldbuilderGlobals.bvxd);
        this.bzay.setSelected(SFWorldbuilderGlobals.bvxe);
        this.bzba.setSelected(SFWorldbuilderGlobals.bvwt);
        this.bzbb.setSelected(SFWorldbuilderGlobals.bvwx);
        this.bzbc.setSelected(SFWorldbuilderGlobals.bvwv);
        this.bzbd.setSelected(SFWorldbuilderGlobals.bvws);
        this.bzbf.setSelected(SFWorldbuilderGlobals.bvww);
        this.bzbe.setValue((int)SFWorldbuilderGlobals.bvwz);
        this.bzat.setValue((int)SFWorldbuilderGlobals.bvwy);
        this.bzaz.setSelected(SFWorldbuilderGlobals.bvxb);
        this.bzau.setSelected(SFWorldbuilderGlobals.bvxz);
        this.bzav.setSelected(SFWorldbuilderGlobals.bvya);
    }

    private void tht() {
        SFWorldbuilderGlobals.bvwr = this.bzaw.isSelected();
        SFWorldbuilderGlobals.bvxd = this.bzax.isSelected();
        SFWorldbuilderGlobals.bvxe = this.bzay.isSelected();
        SFWorldbuilderGlobals.bvwt = this.bzba.isSelected();
        SFWorldbuilderGlobals.bvwx = this.bzbb.isSelected();
        SFWorldbuilderGlobals.bvwv = this.bzbc.isSelected();
        SFWorldbuilderGlobals.bvws = this.bzbd.isSelected();
        SFWorldbuilderGlobals.bvww = this.bzbf.isSelected();
        SFWorldbuilderGlobals.bvxb = this.bzaz.isSelected();
        pyf pyf2 = new pyf();
        pyf2.ugz();
        this.dispose();
    }

    private void tmz() {
        this.dispose();
    }
}

