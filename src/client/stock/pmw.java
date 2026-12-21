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
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pmw
extends JInternalFrame {
    private JButton bxqb;
    private JTextField casp;
    private JTextField byom;
    private JSlider casq;
    private JButton casr;
    private JSlider cass;
    private JCheckBox bwfs;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JList bwhn;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JScrollPane hzy;
    dwy cast;
    nvt bwdk;

    public pmw() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.byom = new JTextField();
        this.ick = new JLabel();
        this.casp = new JTextField();
        this.bwcg = new JPanel();
        this.hzy = new JScrollPane();
        this.bwhn = new JList();
        this.bxqb = new JButton();
        this.casr = new JButton();
        this.bwih = new JPanel();
        this.bwce = new JLabel();
        this.cass = new JSlider();
        this.bwfs = new JCheckBox();
        this.hzx = new JLabel();
        this.casq = new JSlider();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Elevator Properties");
        this.icj.setText("Meshfile:");
        this.byom.setEditable(false);
        this.ick.setText("GUID:");
        this.casp.setEditable(false);
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Control Points"));
        this.bwhn.setModel(new pmx(this));
        this.hzy.setViewportView(this.bwhn);
        this.bxqb.setText("Add");
        this.bxqb.addActionListener(new pmy(this));
        this.casr.setText("Refresh");
        this.casr.addActionListener(new pmz(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 245, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxqb).addPreferredGap(0).add((Component)this.casr))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.hzy, -2, 263, -2).addPreferredGap(0, 43, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.bxqb).add((Component)this.casr)).addContainerGap()));
        this.bwce.setText("Speed:");
        this.cass.setMajorTickSpacing(2);
        this.cass.setMaximum(5);
        this.cass.setMinorTickSpacing(1);
        this.cass.setPaintLabels(true);
        this.cass.setPaintTicks(true);
        this.cass.setSnapToTicks(true);
        this.cass.addChangeListener(new pna(this));
        this.bwfs.setText("Loop the route");
        this.bwfs.addActionListener(new pnb(this));
        this.hzx.setText("PauseTime (secs):");
        this.casq.setMajorTickSpacing(5);
        this.casq.setMaximum(20);
        this.casq.setMinorTickSpacing(2);
        this.casq.setPaintLabels(true);
        this.casq.setPaintTicks(true);
        this.casq.setSnapToTicks(true);
        this.casq.addChangeListener(new pnc(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((Component)this.hzx).add((Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwfs).add(2, (Component)this.cass, -1, 343, Short.MAX_VALUE).add(2, (Component)this.casq, -1, 343, Short.MAX_VALUE)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.cass, -2, -1, -2).add((Component)this.bwce)).add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(26, 26, 26).add((Component)this.casq, -2, -1, -2)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add(39, 39, 39).add((Component)this.hzx))).add(27, 27, 27).add((Component)this.bwfs).addContainerGap(190, Short.MAX_VALUE)));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.icj).add((Component)this.ick)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.byom, -1, 694, Short.MAX_VALUE).add((Component)this.casp, -2, 149, -2))).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bwcg, -2, -1, -2).addPreferredGap(1).add((Component)this.bwih, -1, -1, Short.MAX_VALUE))).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.icj).add((Component)this.byom, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.ick).add((Component)this.casp, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bwih, -1, -1, Short.MAX_VALUE).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    void agv(ActionEvent actionEvent) {
        this.ubd();
    }

    void adm(ActionEvent actionEvent) {
        this.ubb();
    }

    void abc(ActionEvent actionEvent) {
        this.uba();
    }

    void aak(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.uay();
        }
    }

    void aal(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        if (!jSlider.getValueIsAdjusting()) {
            this.uaz();
        }
    }

    private void tes() {
        this.ubd();
    }

    private void uay() {
        float f = this.cass.getValue();
        if (f <= 0.0f) {
            f = 0.1f;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "changeSpeed() : Speed = " + f);
        gcv gcv2 = (gcv)this.bwdk.aac(1036);
        gcv2.bfa(this.cast.getGUID());
        gcv2.aal(net.bowf);
        gcv2.setSpeed(f);
        gcv2.cqh(32);
        this.bwdk.aaa(gcv2);
    }

    private void uaz() {
        float f = this.casq.getValue();
        nhv.aav(0, this.getClass().getSimpleName(), "changePauseTime() : PauseTime = " + f);
        gcv gcv2 = (gcv)this.bwdk.aac(1036);
        gcv2.bfa(this.cast.getGUID());
        gcv2.aal(net.bowf);
        gcv2.arx(f);
        gcv2.cqh(16);
        this.bwdk.aaa(gcv2);
    }

    private void uba() {
        boolean bl = this.bwfs.isSelected();
        nhv.aav(0, this.getClass().getSimpleName(), "changeLooping() : Looping = " + bl);
        gcv gcv2 = (gcv)this.bwdk.aac(1036);
        gcv2.bfa(this.cast.getGUID());
        gcv2.aal(net.bowf);
        gcv2.axr(bl);
        gcv2.cqh(8);
        this.bwdk.aaa(gcv2);
    }

    private void ubb() {
        gcv gcv2 = (gcv)this.bwdk.aac(1036);
        gcv2.bfa(this.cast.getGUID());
        gcv2.aal(net.bowf);
        gcv2.setPosition(SFWorldbuilderGlobals.bvxf);
        gcv2.setRotation(new nir());
        gcv2.cqh(1);
        this.bwdk.aaa(gcv2);
        try {
            Thread.sleep(50L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.ubd();
    }

    private void ubc() {
        gcv gcv2 = (gcv)this.bwdk.aac(1036);
        gcv2.bfa(this.cast.getGUID());
        gcv2.aal(net.bowf);
        gcv2.setPosition(SFWorldbuilderGlobals.bvxf);
        gcv2.setRotation(new nir());
        gcv2.cqh(2);
        this.bwdk.aaa(gcv2);
    }

    private void ubd() {
        if (this.cast == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupJList() : Elevator is null!");
            return;
        }
        List list = this.cast.kag();
        ArrayList arrayList = ner.rzj();
        for (dwz dwz2 : list) {
            arrayList.add(dwz2.getPosition());
        }
        this.bwhn.setListData(arrayList.toArray());
    }

    public void aaa(dwy dwy2) {
        this.cast = dwy2;
        this.casp.setText(this.cast.getGUID().toString());
        this.byom.setText(this.cast.getObjectDescriptionFilename());
        this.ubd();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

