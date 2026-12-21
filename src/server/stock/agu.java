// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JToggleButton;
import javax.swing.filechooser.FileFilter;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class agu
extends JInternalFrame {
    private els avo = null;
    private JButton avp;
    private JButton avq;
    private JButton avr;
    private JList avs;
    private JButton avt;
    private JCheckBox avu;
    private JCheckBox avv;
    private JButton avw;
    private jzu avx;
    private JButton avy;
    private jzu avz;
    private JButton alM;
    private JToggleButton avA;
    private JButton avB;
    private JLabel ajJ;
    private JLabel ajK;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JPanel avD;
    private JScrollPane tZ;
    private JSlider avE;
    private frh fx;
    private lk avF = new lk();

    public agu() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.avs = new JList();
        this.ajJ = new JLabel();
        this.tW = new JPanel();
        this.avv = new JCheckBox();
        this.avz = new jzu();
        this.avx = new jzu();
        this.avy = new JButton();
        this.avw = new JButton();
        this.avu = new JCheckBox();
        this.tX = new JPanel();
        this.avp = new JButton();
        this.avt = new JButton();
        this.avq = new JButton();
        this.avC = new JPanel();
        this.ajK = new JLabel();
        this.avE = new JSlider();
        this.avD = new JPanel();
        this.avr = new JButton();
        this.alM = new JButton();
        this.avB = new JButton();
        this.avA = new JToggleButton();
        this.setClosable(true);
        this.setTitle("Camera Path Dialog");
        this.tZ.setViewportView(this.avs);
        this.ajJ.setText("List of points in current camera path");
        this.tW.setBorder(BorderFactory.createTitledBorder("rotation"));
        this.avv.setText("Rotate Camera");
        this.avv.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.avv.setMargin(new Insets(0, 0, 0, 0));
        this.avv.addActionListener(new loq(this));
        this.avy.setText("Set Start Rot");
        this.avy.addActionListener(new los(this));
        this.avw.setText("Set End Rot");
        this.avw.addActionListener(new lor(this));
        this.avu.setText("ReverseRotation");
        this.avu.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.avu.setMargin(new Insets(0, 0, 0, 0));
        this.avu.addActionListener(new lol(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.avv).addPreferredGap(0).add((Component)this.avu)).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.avz, -2, -1, -2).add((Component)this.avx, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.avy).add((Component)this.avw)))).addContainerGap(60, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.avz, -2, -1, -2).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((Component)this.avy))).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(2).add((Component)this.avx, -2, -1, -2).add((Component)this.avw)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.avv).add((Component)this.avu)).addContainerGap()));
        this.avp.setText("Add Point");
        this.avp.addActionListener(new lok(this));
        this.avt.setText("Remove Point");
        this.avt.addActionListener(new loo(this));
        this.avq.setText("Clear Point List");
        this.avq.addActionListener(new lom(this));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.avp).addPreferredGap(0).add((Component)this.avt).addPreferredGap(0).add((Component)this.avq).addContainerGap(153, Short.MAX_VALUE)));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.avp).add((Component)this.avt).add((Component)this.avq)).addContainerGap(-1, Short.MAX_VALUE)));
        this.ajK.setText("Path time (seconds):");
        this.avE.setMajorTickSpacing(10);
        this.avE.setMinorTickSpacing(5);
        this.avE.setPaintLabels(true);
        this.avE.setPaintTicks(true);
        this.avE.setValue(10);
        GroupLayout groupLayout3 = new GroupLayout((Container)this.avC);
        this.avC.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.ajK).add(18, 18, 18).add((Component)this.avE, -1, 319, Short.MAX_VALUE).addContainerGap()));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.avE, -2, -1, -2).add((Component)this.ajK)).addContainerGap(-1, Short.MAX_VALUE)));
        this.avr.setText("Load");
        this.avr.addActionListener(new lpe(this));
        this.alM.setText("Save");
        this.alM.addActionListener(new lph(this));
        this.avB.setText("Test Path");
        this.avB.addActionListener(new jld(this));
        this.avA.setText("Show trajectory");
        this.avA.addActionListener(new jlh(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.avr).addPreferredGap(0).add((Component)this.alM).addPreferredGap(0, 134, Short.MAX_VALUE).add((Component)this.avA).addPreferredGap(0).add((Component)this.avB).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.avr).add((Component)this.alM).add((Component)this.avB).add((Component)this.avA)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((Component)this.tW, -1, -1, Short.MAX_VALUE).add((Component)this.avC, -1, -1, Short.MAX_VALUE).add((Component)this.tX, -1, -1, Short.MAX_VALUE).add((Component)this.tZ, -1, 456, Short.MAX_VALUE).add((Component)this.ajJ, -2, 233, -2).add((Component)this.avD, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.ajJ).addPreferredGap(0).add((Component)this.tZ, -2, -1, -2).addPreferredGap(1).add((Component)this.tX, -2, -1, -2).addPreferredGap(0).add((Component)this.avC, -2, -1, -2).add(16, 16, 16).add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((Component)this.avD, -1, -1, Short.MAX_VALUE)));
        GroupLayout groupLayout6 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((Component)this.tV, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void i(ActionEvent actionEvent) {
        this.avF.I(this.avu.isSelected());
    }

    private void j(ActionEvent actionEvent) {
        this.avF.H(this.avv.isSelected());
    }

    private void k(ActionEvent actionEvent) {
        SFVector3 sFVector3 = act.agM;
        this.avz.ad(sFVector3);
        this.avF.l(sFVector3);
    }

    private void l(ActionEvent actionEvent) {
        SFVector3 sFVector3 = act.agM;
        this.avx.ad(sFVector3);
        this.avF.k(sFVector3);
    }

    private void m(ActionEvent actionEvent) {
        assert (this.fx != null);
        SFGUID sFGUID = this.fx.DT();
        els els2 = new els();
        els2.setGUID(sFGUID);
        els2.a(this.avF);
        this.fx.a(els2);
    }

    private void n(ActionEvent actionEvent) {
        int n2 = this.avs.getSelectedIndex();
        if (n2 < 0) {
            return;
        }
        List list = this.avF.hK();
        list.remove(n2);
        this.avs.setListData(new Vector(list));
        this.avs.revalidate();
        this.avs.repaint();
    }

    private void o(ActionEvent actionEvent) {
        List list = this.avF.hK();
        list.clear();
        this.avs.setListData(new Vector(list));
        this.avs.revalidate();
        this.avs.repaint();
    }

    private void p(ActionEvent actionEvent) {
        Object object;
        if (this.avF.hK().size() < 3) {
            JOptionPane.showMessageDialog(this.fx.aVC(), "You need atleast 3 points to make a path!");
            return;
        }
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/camera paths/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.setDialogType(1);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            String string = ((File)object).getName().toLowerCase();
            if (!string.endsWith(".xml")) {
                string = string + ".xml";
            }
            ay ay2 = new ay();
            ay2.a(string, this.avF);
        }
    }

    private void q(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/camera paths/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.setDialogType(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        lk lk2 = null;
        if (object != null && n2 == 0) {
            ctp ctp2 = new ctp();
            lk2 = ctp2.F((jtz)object);
        }
        if (lk2 != null) {
            this.avF = lk2;
            this.avs.setListData(new Vector(this.avF.hK()));
            this.avs.revalidate();
            this.avs.repaint();
        }
        this.avz.ad(this.avF.hM());
        this.avx.ad(this.avF.hL());
        this.avE.setValue((int)this.avF.getDuration());
        this.avv.setSelected(this.avF.hN());
    }

    private void r(ActionEvent actionEvent) {
        SFVector3 sFVector3 = new SFVector3(act.agL);
        List list = this.avF.hK();
        list.add(sFVector3);
        this.avs.setListData(new Vector(list));
        this.avs.revalidate();
        this.avs.repaint();
    }

    private void s(ActionEvent actionEvent) {
        this.vQ();
    }

    private void vQ() {
        SFGUID sFGUID = this.fx.DT();
        exv exv2 = this.fx.hn(sFGUID);
        assert (exv2 != null);
        if (this.avo != null) {
            this.avo.fro = true;
        }
        this.avo = new els();
        this.avo.setGUID(sFGUID);
        this.avo.frn = true;
        this.avo.a(this.avF);
        if (!this.avA.isSelected()) {
            // empty if block
        }
        jlp jlp2 = (jlp)this.fx.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = this.avo;
        this.fx.a(jlp2);
    }

    private void it() {
        this.avs.setListData(new Vector(this.avF.hK()));
        this.avz.setTitle("Start Rotation");
        this.avx.setTitle("End Rotation");
        this.avE.addChangeListener(new jlg(this));
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(agu agu2, ActionEvent actionEvent) {
        agu2.j(actionEvent);
    }

    static /* synthetic */ void b(agu agu2, ActionEvent actionEvent) {
        agu2.k(actionEvent);
    }

    static /* synthetic */ void c(agu agu2, ActionEvent actionEvent) {
        agu2.l(actionEvent);
    }

    static /* synthetic */ void d(agu agu2, ActionEvent actionEvent) {
        agu2.i(actionEvent);
    }

    static /* synthetic */ void e(agu agu2, ActionEvent actionEvent) {
        agu2.r(actionEvent);
    }

    static /* synthetic */ void f(agu agu2, ActionEvent actionEvent) {
        agu2.n(actionEvent);
    }

    static /* synthetic */ void g(agu agu2, ActionEvent actionEvent) {
        agu2.o(actionEvent);
    }

    static /* synthetic */ void h(agu agu2, ActionEvent actionEvent) {
        agu2.q(actionEvent);
    }

    static /* synthetic */ void i(agu agu2, ActionEvent actionEvent) {
        agu2.p(actionEvent);
    }

    static /* synthetic */ void j(agu agu2, ActionEvent actionEvent) {
        agu2.m(actionEvent);
    }

    static /* synthetic */ void k(agu agu2, ActionEvent actionEvent) {
        agu2.s(actionEvent);
    }

    static /* synthetic */ JSlider a(agu agu2) {
        return agu2.avE;
    }

    static /* synthetic */ lk b(agu agu2) {
        return agu2.avF;
    }
}

