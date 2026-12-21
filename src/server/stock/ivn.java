// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import org.jdesktop.layout.GroupLayout;

public class ivn
extends JInternalFrame {
    private JButton avp;
    private JTextField jiV;
    private JTextField itj;
    private JSlider jiW;
    private JButton jiX;
    private JSlider jiY;
    private JCheckBox aMJ;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JList aJu;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JScrollPane tZ;
    dwv jiZ;
    frh fx;

    public ivn() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.itj = new JTextField();
        this.Nx = new JLabel();
        this.jiV = new JTextField();
        this.tW = new JPanel();
        this.tZ = new JScrollPane();
        this.aJu = new JList();
        this.avp = new JButton();
        this.jiX = new JButton();
        this.tX = new JPanel();
        this.ajJ = new JLabel();
        this.jiY = new JSlider();
        this.aMJ = new JCheckBox();
        this.ajK = new JLabel();
        this.jiW = new JSlider();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Elevator Properties");
        this.dv.setText("Meshfile:");
        this.itj.setEditable(false);
        this.Nx.setText("GUID:");
        this.jiV.setEditable(false);
        this.tW.setBorder(BorderFactory.createTitledBorder("Control Points"));
        this.aJu.setModel(new bli(this));
        this.tZ.setViewportView(this.aJu);
        this.avp.setText("Add");
        this.avp.addActionListener(new blj(this));
        this.jiX.setText("Refresh");
        this.jiX.addActionListener(new blo(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 245, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.avp).addPreferredGap(0).add((Component)this.jiX))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.tZ, -2, 263, -2).addPreferredGap(0, 43, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.avp).add((Component)this.jiX)).addContainerGap()));
        this.ajJ.setText("Speed:");
        this.jiY.setMajorTickSpacing(2);
        this.jiY.setMaximum(5);
        this.jiY.setMinorTickSpacing(1);
        this.jiY.setPaintLabels(true);
        this.jiY.setPaintTicks(true);
        this.jiY.setSnapToTicks(true);
        this.jiY.addChangeListener(new blp(this));
        this.aMJ.setText("Loop the route");
        this.aMJ.addActionListener(new blm(this));
        this.ajK.setText("PauseTime (secs):");
        this.jiW.setMajorTickSpacing(5);
        this.jiW.setMaximum(20);
        this.jiW.setMinorTickSpacing(2);
        this.jiW.setPaintLabels(true);
        this.jiW.setPaintTicks(true);
        this.jiW.setSnapToTicks(true);
        this.jiW.addChangeListener(new bln(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((Component)this.ajK).add((Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.aMJ).add(2, (Component)this.jiY, -1, 343, Short.MAX_VALUE).add(2, (Component)this.jiW, -1, 343, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.jiY, -2, -1, -2).add((Component)this.ajJ)).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(26, 26, 26).add((Component)this.jiW, -2, -1, -2)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(39, 39, 39).add((Component)this.ajK))).add(27, 27, 27).add((Component)this.aMJ).addContainerGap(190, Short.MAX_VALUE)));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.dv).add((Component)this.Nx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.itj, -1, 694, Short.MAX_VALUE).add((Component)this.jiV, -2, 149, -2))).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.tW, -2, -1, -2).addPreferredGap(1).add((Component)this.tX, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.dv).add((Component)this.itj, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.Nx).add((Component)this.jiV, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.tX, -1, -1, Short.MAX_VALUE).add((Component)this.tW, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    private void cD(ActionEvent actionEvent) {
        this.bKJ();
    }

    private void r(ActionEvent actionEvent) {
        this.bKH();
    }

    private void cn(ActionEvent actionEvent) {
        this.bKG();
    }

    private void l(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.bKE();
        }
    }

    private void m(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.bKF();
        }
    }

    private void it() {
        this.bKJ();
    }

    private void bKE() {
        float f2 = this.jiY.getValue();
        if (f2 <= 0.0f) {
            f2 = 0.1f;
        }
        dkh.c(0, this.getClass().getSimpleName(), "changeSpeed() : Speed = " + f2);
        hwf hwf2 = (hwf)this.fx.g(1036);
        hwf2.hD(this.jiZ.getGUID());
        hwf2.l(bvd.cUO);
        hwf2.setSpeed(f2);
        hwf2.Be(32);
        this.fx.a(hwf2);
    }

    private void bKF() {
        float f2 = this.jiW.getValue();
        dkh.c(0, this.getClass().getSimpleName(), "changePauseTime() : PauseTime = " + f2);
        hwf hwf2 = (hwf)this.fx.g(1036);
        hwf2.hD(this.jiZ.getGUID());
        hwf2.l(bvd.cUO);
        hwf2.hE(f2);
        hwf2.Be(16);
        this.fx.a(hwf2);
    }

    private void bKG() {
        boolean bl2 = this.aMJ.isSelected();
        dkh.c(0, this.getClass().getSimpleName(), "changeLooping() : Looping = " + bl2);
        hwf hwf2 = (hwf)this.fx.g(1036);
        hwf2.hD(this.jiZ.getGUID());
        hwf2.l(bvd.cUO);
        hwf2.aJ(bl2);
        hwf2.Be(8);
        this.fx.a(hwf2);
    }

    private void bKH() {
        hwf hwf2 = (hwf)this.fx.g(1036);
        hwf2.hD(this.jiZ.getGUID());
        hwf2.l(bvd.cUO);
        hwf2.setPosition(act.agL);
        hwf2.setRotation(new jei());
        hwf2.Be(1);
        this.fx.a(hwf2);
        try {
            Thread.sleep(50L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.bKJ();
    }

    private void bKI() {
        hwf hwf2 = (hwf)this.fx.g(1036);
        hwf2.hD(this.jiZ.getGUID());
        hwf2.l(bvd.cUO);
        hwf2.setPosition(act.agL);
        hwf2.setRotation(new jei());
        hwf2.Be(2);
        this.fx.a(hwf2);
    }

    private void bKJ() {
        if (this.jiZ == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setupJList() : Elevator is null!");
            return;
        }
        List list = this.jiZ.getPoints();
        ArrayList arrayList = kvs.cgy();
        for (dzc dzc2 : list) {
            arrayList.add(dzc2.getPosition());
        }
        this.aJu.setListData(arrayList.toArray());
    }

    public void a(dwv dwv2) {
        this.jiZ = dwv2;
        this.jiV.setText(this.jiZ.getGUID().toString());
        this.itj.setText(this.jiZ.getObjectDescriptionFilename());
        this.bKJ();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(ivn ivn2, ActionEvent actionEvent) {
        ivn2.r(actionEvent);
    }

    static /* synthetic */ void b(ivn ivn2, ActionEvent actionEvent) {
        ivn2.cD(actionEvent);
    }

    static /* synthetic */ void a(ivn ivn2, ChangeEvent changeEvent) {
        ivn2.l(changeEvent);
    }

    static /* synthetic */ void c(ivn ivn2, ActionEvent actionEvent) {
        ivn2.cn(actionEvent);
    }

    static /* synthetic */ void b(ivn ivn2, ChangeEvent changeEvent) {
        ivn2.m(changeEvent);
    }
}

