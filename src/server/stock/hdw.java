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

public class hdw
extends JInternalFrame {
    private JButton Ns;
    private JSlider hVd;
    private JCheckBox hVe;
    private JCheckBox hVf;
    private JButton Nv;
    private JCheckBox hVg;
    private JCheckBox hVh;
    private JCheckBox hVi;
    private JCheckBox hVj;
    private JCheckBox hVk;
    private JCheckBox hVl;
    private JCheckBox hVm;
    private JCheckBox hVn;
    private JSlider hVo;
    private JCheckBox hVp;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JPanel tV;
    private JPanel tX;
    private JSeparator fzq;
    private JSeparator hVq;
    private JSeparator hVr;

    public hdw() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.Nv = new JButton();
        this.Ns = new JButton();
        this.tX = new JPanel();
        this.dv = new JLabel();
        this.hVg = new JCheckBox();
        this.hVk = new JCheckBox();
        this.hVl = new JCheckBox();
        this.hVp = new JCheckBox();
        this.hVn = new JCheckBox();
        this.hVi = new JCheckBox();
        this.hVh = new JCheckBox();
        this.hVm = new JCheckBox();
        this.fzq = new JSeparator();
        this.Nx = new JLabel();
        this.hVq = new JSeparator();
        this.hVd = new JSlider();
        this.ajJ = new JLabel();
        this.hVr = new JSeparator();
        this.ajK = new JLabel();
        this.hVo = new JSlider();
        this.cGA = new JLabel();
        this.hVj = new JCheckBox();
        this.hVe = new JCheckBox();
        this.hVf = new JCheckBox();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setTitle("Worldbuilder Preferences");
        this.Nv.setText("Ok");
        this.Nv.addActionListener(new bae(this));
        this.Ns.setText("Cancel");
        this.Ns.addActionListener(new baf(this));
        this.dv.setText("Object Selection:");
        this.hVg.setText("Select object with one mouse-click");
        this.hVg.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVg.setMargin(new Insets(0, 0, 0, 0));
        this.hVk.setText("Select objects from all objectspaces");
        this.hVk.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVk.setMargin(new Insets(0, 0, 0, 0));
        this.hVl.setText("Selected last object loaded");
        this.hVl.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVl.setMargin(new Insets(0, 0, 0, 0));
        this.hVp.setText("Use shader to mark object selection");
        this.hVp.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVp.setMargin(new Insets(0, 0, 0, 0));
        this.hVn.setText("Show Thumbnails in FileExplorer");
        this.hVn.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVn.setMargin(new Insets(0, 0, 0, 0));
        this.hVi.setText("Power User");
        this.hVi.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVi.setMargin(new Insets(0, 0, 0, 0));
        this.hVh.setText("One instance of Wizard dialogs");
        this.hVh.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVh.setMargin(new Insets(0, 0, 0, 0));
        this.hVm.setText("Show Messageboxes when processing");
        this.hVm.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVm.setMargin(new Insets(0, 0, 0, 0));
        this.Nx.setText("Interface Settings:");
        this.hVd.setMajorTickSpacing(25);
        this.hVd.setMinorTickSpacing(5);
        this.hVd.setPaintLabels(true);
        this.hVd.setPaintTicks(true);
        this.hVd.setToolTipText("Sets the delay between each frame rendered. Increase frame-delay to increase the worldbuilder gui responsiveness.");
        this.hVd.setValue(10);
        this.hVd.addChangeListener(new bag(this));
        this.ajJ.setText("Frame Delay (ms);");
        this.ajK.setText("Speed Sensitivity:");
        this.hVo.setMajorTickSpacing(2000);
        this.hVo.setMaximum(20000);
        this.hVo.setMinorTickSpacing(500);
        this.hVo.setPaintTicks(true);
        this.hVo.setToolTipText("Sets the sensitivity for the mouse wheel");
        this.hVo.addChangeListener(new bah(this));
        this.cGA.setText("Behaviour:");
        this.hVj.setText("Random Rotate Nature objects");
        this.hVj.setToolTipText("If checked, will rotate all objects from the nature-folder with a random value on insertion");
        this.hVj.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hVj.setMargin(new Insets(0, 0, 0, 0));
        this.hVe.setText("Automatically go to selected objects.");
        this.hVe.addActionListener(new baa(this));
        this.hVf.setText("Offset Camera on GoTo objects");
        this.hVf.addActionListener(new bac(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(40, Short.MAX_VALUE).add((Component)this.hVq, -1, 328, Short.MAX_VALUE).add(10, 10, 10)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(34, 34, 34).add((Component)this.hVd, -1, 334, Short.MAX_VALUE).addContainerGap()).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(44, 44, 44).add((Component)this.hVr, -1, 324, Short.MAX_VALUE).addContainerGap()).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add(39, 39, 39).add((Component)this.hVo, -1, 329, Short.MAX_VALUE).addContainerGap()).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(44, 44, 44).add((Component)this.ajK).addContainerGap(248, Short.MAX_VALUE)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(40, Short.MAX_VALUE).add((Component)this.fzq, -1, 328, Short.MAX_VALUE).add(10, 10, 10)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add(41, 41, 41).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (Component)this.Nx).add(2, (Component)this.dv)).addPreferredGap(0)).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap(39, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.cGA).add((Component)this.ajJ)).add(9, 9, 9))).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hVf).add((Component)this.hVe).add((Component)this.hVj).add((Component)this.hVi).add((Component)this.hVh).add((Component)this.hVn).add((Component)this.hVp).add((Component)this.hVl).add((Component)this.hVk).add((Component)this.hVg).add((Component)this.hVm)).add(39, 39, 39)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.hVg).addPreferredGap(0).add((Component)this.hVk).addPreferredGap(0).add((Component)this.hVl).addPreferredGap(0).add((Component)this.hVp)).add((Component)this.dv)).addPreferredGap(0).add((Component)this.fzq, -2, 10, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.hVn)).addPreferredGap(0).add((Component)this.hVh).addPreferredGap(0).add((Component)this.hVm).addPreferredGap(0).add((Component)this.hVi).addPreferredGap(0).add((Component)this.hVq, -2, 10, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.cGA).add((Component)this.hVj)).addPreferredGap(0).add((Component)this.hVe).addPreferredGap(1).add((Component)this.hVf).addPreferredGap(0, 20, Short.MAX_VALUE).add((Component)this.ajJ).addPreferredGap(0).add((Component)this.hVd, -2, 62, -2).addPreferredGap(0).add((Component)this.hVr, -2, 10, -2).addPreferredGap(0).add((Component)this.ajK).addPreferredGap(0).add((Component)this.hVo, -2, -1, -2).addContainerGap()));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (Component)this.tX, -1, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.Nv).addPreferredGap(0, 268, Short.MAX_VALUE).add((Component)this.Ns))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.tX, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.Nv).add((Component)this.Ns)).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void d(ActionEvent actionEvent) {
        this.zW();
    }

    private void c(ActionEvent actionEvent) {
        this.zX();
    }

    private void j(ChangeEvent changeEvent) {
        act.agF = this.hVo.getValue();
    }

    private void k(ChangeEvent changeEvent) {
        act.agE = this.hVd.getValue();
    }

    private void co(ActionEvent actionEvent) {
        act.ahg = this.hVe.isSelected();
    }

    private void cp(ActionEvent actionEvent) {
        act.ahh = this.hVf.isSelected();
    }

    private void it() {
        this.hVg.setSelected(act.agx);
        this.hVh.setSelected(act.agJ);
        this.hVi.setSelected(act.agK);
        this.hVk.setSelected(act.agz);
        this.hVl.setSelected(act.agD);
        this.hVm.setSelected(act.agB);
        this.hVn.setSelected(act.agy);
        this.hVp.setSelected(act.agC);
        this.hVo.setValue((int)act.agF);
        this.hVd.setValue((int)act.agE);
        this.hVj.setSelected(act.agH);
        this.hVe.setSelected(act.ahg);
        this.hVf.setSelected(act.ahh);
    }

    private void zX() {
        act.agx = this.hVg.isSelected();
        act.agJ = this.hVh.isSelected();
        act.agK = this.hVi.isSelected();
        act.agz = this.hVk.isSelected();
        act.agD = this.hVl.isSelected();
        act.agB = this.hVm.isSelected();
        act.agy = this.hVn.isSelected();
        act.agC = this.hVp.isSelected();
        act.agH = this.hVj.isSelected();
        gdw gdw2 = new gdw();
        gdw2.bck();
        this.dispose();
    }

    private void zW() {
        this.dispose();
    }

    static /* synthetic */ void a(hdw hdw2, ActionEvent actionEvent) {
        hdw2.c(actionEvent);
    }

    static /* synthetic */ void b(hdw hdw2, ActionEvent actionEvent) {
        hdw2.d(actionEvent);
    }

    static /* synthetic */ void a(hdw hdw2, ChangeEvent changeEvent) {
        hdw2.k(changeEvent);
    }

    static /* synthetic */ void b(hdw hdw2, ChangeEvent changeEvent) {
        hdw2.j(changeEvent);
    }

    static /* synthetic */ void c(hdw hdw2, ActionEvent actionEvent) {
        hdw2.co(actionEvent);
    }

    static /* synthetic */ void d(hdw hdw2, ActionEvent actionEvent) {
        hdw2.cp(actionEvent);
    }
}

