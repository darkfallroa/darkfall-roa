// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Rectangle;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.InternalFrameEvent;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class aoq
extends JInternalFrame
implements ActionListener {
    private JButton aMv;
    private JButton aMw;
    private JButton aMx;
    private JButton aMy;
    private JButton aMz;
    private JButton aMA;
    private JButton aMB;
    private JTextField aMC;
    private JTextField aMD;
    private lke aME;
    private JButton aMF;
    private JButton aMG;
    private JPanel aMH;
    private JPanel aMI;
    private JCheckBox aMJ;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tW;
    private JPanel tX;
    private JPanel avD;
    private JProgressBar tY;
    private static final boolean bX = false;
    private static final float aMK = 5000.0f;
    private frh fx = null;
    private bjp aML = null;
    private ald aMM = null;
    private Random aMN = new Random();
    private ahe aMO;
    fum aMP = null;
    List aMQ = kvs.cgy();
    List aMR = kvs.cgy();
    private itk aMS = null;
    private int aMT = 256;
    private int aMU = 256;
    private boolean aMV = true;
    private float aMW = 1.5707964f;
    private String aMX = "scatter_default.jpg";
    private Set aMY;
    private boolean aMZ = false;
    private bkm aNa;

    public aoq() {
        this.hf();
        this.AG();
    }

    private void hf() {
        this.tW = new JPanel();
        this.aMI = new JPanel();
        this.aMv = new JButton();
        this.aMB = new JButton();
        this.aMG = new JButton();
        this.aMy = new JButton();
        this.Nx = new JLabel();
        this.aMD = new JTextField();
        this.aMF = new JButton();
        this.tX = new JPanel();
        this.aMz = new JButton();
        this.aMw = new JButton();
        this.aMJ = new JCheckBox();
        this.aMA = new JButton();
        this.dv = new JLabel();
        this.aMC = new JTextField();
        this.aME = new lke();
        this.ajJ = new JLabel();
        this.tY = new JProgressBar();
        this.aMx = new JButton();
        this.avD = new JPanel();
        this.aMH = new JPanel();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Object Scatter Tool");
        this.addInternalFrameListener(new bsn(this));
        this.tW.setBorder(BorderFactory.createTitledBorder("Object palette"));
        this.aMI.setLayout(new BorderLayout());
        this.aMv.setText("Add..");
        this.aMv.addActionListener(new bsq(this));
        this.aMB.setText("Load");
        this.aMB.addActionListener(new bsr(this));
        this.aMG.setText("Save");
        this.aMG.addActionListener(new brx(this));
        this.aMy.setText("Check Total %");
        this.aMy.addActionListener(new brz(this));
        this.Nx.setText("Total %");
        this.aMD.setEditable(false);
        this.aMF.setText("Randomize Weighting %");
        this.aMF.addActionListener(new bsa(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.aMI, -1, 642, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.aMB).add(18, 18, 18).add((Component)this.aMG).add(18, 18, 18).add((Component)this.aMv).addPreferredGap(0, 29, Short.MAX_VALUE).add((Component)this.aMF).addPreferredGap(0).add((Component)this.aMy).addPreferredGap(0).add((Component)this.Nx).addPreferredGap(0).add((Component)this.aMD, -2, 102, -2))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.aMI, -1, 284, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.aMD, -2, -1, -2).add((Component)this.aMy).add((Component)this.aMB).add((Component)this.aMG).add((Component)this.aMv).add((Component)this.aMF))));
        this.aMz.setText("Generate Data");
        this.aMz.addActionListener(new bsb(this));
        this.aMw.setText("Add to World");
        this.aMw.addActionListener(new bsf(this));
        this.aMJ.setText("Use RGB Colors");
        this.aMJ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.aMJ.setMargin(new Insets(0, 0, 0, 0));
        this.aMA.setText("Load Tile Info");
        this.aMA.addActionListener(new bsh(this));
        this.dv.setText("Maximum number of objects to scatter:");
        this.aMC.setText("10");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.aMC, -2, 72, -2).addPreferredGap(1).add((Component)this.aME, -2, -1, -2).addContainerGap()).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.aMA, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.aMz, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.aMw).addPreferredGap(1).add((Component)this.aMJ).add(664, 664, 664)))));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.aMC, -2, -1, -2).add((Component)this.dv)).add((Component)this.aME, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.aMA).add((Component)this.aMz).add((Component)this.aMw)).add((Component)this.aMJ)).addContainerGap()));
        this.ajJ.setText("Progress:");
        this.aMx.setText("Cancel");
        this.aMx.setEnabled(false);
        this.aMx.addActionListener(new hor(this));
        this.avD.setBorder(BorderFactory.createTitledBorder("Scattered Objects"));
        this.aMH.setLayout(new BorderLayout());
        GroupLayout groupLayout3 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.aMH, -2, 256, -2));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.aMH, -2, 256, -2));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add(1, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.ajJ).addPreferredGap(0).add((Component)this.tY, -2, 203, -2).addPreferredGap(0).add((Component)this.aMx)).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tW, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.avD, -2, -1, -2)).add(1, (Component)this.tX, -2, 620, -2)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.avD, -2, -1, -2).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.tW, -1, -1, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.tX, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.ajJ).add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((Component)this.aMx).add((Component)this.tY, -2, -1, -2))))).addContainerGap()));
        this.pack();
    }

    private void A(ActionEvent actionEvent) {
        this.aMZ = true;
    }

    private void B(ActionEvent actionEvent) {
        this.AH();
    }

    private void C(ActionEvent actionEvent) {
        this.AJ();
    }

    private void D(ActionEvent actionEvent) {
        this.AQ();
    }

    private void E(ActionEvent actionEvent) {
        this.AS();
    }

    private void F(ActionEvent actionEvent) {
        this.AR();
    }

    private void G(ActionEvent actionEvent) {
        this.AO();
    }

    private void H(ActionEvent actionEvent) {
        this.AP();
    }

    private void a(InternalFrameEvent internalFrameEvent) {
        if (this.aNa != null) {
            this.aNa.PR();
        }
    }

    private void I(ActionEvent actionEvent) {
        this.AI();
    }

    private void AG() {
        epl epl2;
        this.aML = new bjp(this);
        this.aMM = new ald(this);
        this.c(this.aMI);
        this.aME.rN("Scatter Radius");
        this.aME.eQ(500.0f);
        this.aME.eR(1.0f);
        this.aME.jZ(100.0f);
        this.aME.a(new hoq(this));
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION;
        if (this.aNa != null && (epl2 = this.aNa.Qb()) != null) {
            epl2.setRadius(this.aME.getValue());
            epl2.af(this.aMQ);
        }
        this.aMC.addKeyListener(new hop(this));
    }

    private void AH() {
        int n2 = 0;
        int n3 = this.aMQ.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cpp cpp2 = (cpp)this.aMQ.get(i2);
            n2 += cpp2.aiG();
        }
        if (n2 == 100) {
            this.aMD.setBackground(Color.green);
        } else {
            this.aMD.setBackground(Color.red);
        }
        this.aMD.setText("" + n2);
    }

    private void AI() {
        cpp cpp2;
        int n2;
        if (this.aMQ.isEmpty()) {
            return;
        }
        int n3 = 0;
        int n4 = 100 / this.aMQ.size();
        int n5 = this.aMQ.size();
        for (n2 = 0; n2 < n5; ++n2) {
            cpp2 = (cpp)this.aMQ.get(n2);
            cpp2.me(n4);
            n3 += n4;
        }
        if (n3 < 100) {
            n5 = 0;
            for (n2 = 100 - n3; n2 > 0; --n2) {
                cpp2 = (cpp)this.aMQ.get(n5);
                cpp2.me(cpp2.aiG() + 1);
                if (++n5 != this.aMQ.size()) continue;
                n5 = 0;
            }
        }
        dkh.c(0, this.getClass().getSimpleName(), "randomizeWeighting() Done.");
        this.AH();
        this.aMP.revalidate();
        this.aMP.repaint();
    }

    private void AJ() {
        if (act.agt == null) {
            JOptionPane.showMessageDialog(this, "No HeightObject selected!");
            return;
        }
        on on2 = new on();
        on2.lu();
        kof kof2 = this.fx.br(act.agt);
        if (kof2 == null) {
            JOptionPane.showMessageDialog(this, "Could not get selected Height Object!");
            return;
        }
        String string = kof2.getObjectDescriptionFilename();
        int n2 = string.lastIndexOf("/");
        if (n2 == -1) {
            n2 = string.lastIndexOf("/");
        }
        if (n2 > 0) {
            string = string.substring(n2 + 1);
        }
        this.aMY = on2.au(string);
        if (this.aMY != null) {
            JOptionPane.showMessageDialog(this, "Tile info for [" + string + "] contains [" + this.aMY.size() + "] MaterialRanges");
        }
    }

    private void c(JPanel jPanel) {
        jtg jtg2 = new jtg(this, new BorderLayout());
        fnd fnd2 = new fnd(this.aMQ);
        this.aMP = new fum(fnd2, this);
        this.aMP.addMouseListener(this.aML);
        this.aMP.setSelectionMode(2);
        this.aMP.setDefaultRenderer(Color.class, new jse(this, true));
        fnd2.addTableModelListener(new hon(this));
        this.aMP.getColumnModel().getColumn(1).setCellRenderer(new ff(this));
        this.aMP.getColumnModel().getColumn(1).setCellEditor(new gbg(this));
        this.aMP.getColumnModel().getColumn(6).setCellRenderer(new hxk(this));
        this.aMP.getColumnModel().getColumn(0).setMinWidth(200);
        this.aMP.getColumnModel().getColumn(1).setMinWidth(150);
        this.aMP.getColumnModel().getColumn(5).setMaxWidth(28);
        this.aMP.getColumnModel().getColumn(5).setMaxWidth(28);
        this.aMP.getColumnModel().getColumn(6).setMinWidth(50);
        this.aMP.getColumnModel().getColumn(6).setMaxWidth(50);
        this.aMP.setRowHeight(50);
        this.aMP.setShowVerticalLines(true);
        this.aMP.setShowHorizontalLines(true);
        JTableHeader jTableHeader = this.aMP.getTableHeader();
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        JScrollPane jScrollPane = new JScrollPane(this.aMP);
        jtg2.add(jScrollPane);
        jtg2.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        this.aMP.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        jPanel.add(jtg2);
    }

    private List b(SFVector3 sFVector3, int n2) {
        if (sFVector3 == null || sFVector3.isAbsoluteZero()) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is zero!", "Error", 0);
            assert (false);
            return null;
        }
        ArrayList arrayList = kvs.Il(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            SFVector3 sFVector32 = new SFVector3(0.0f, 5000.0f, 0.0f);
            SFVector3 sFVector33 = SFVector3.generatePointOnXZDisc(sFVector3.x);
            sFVector32.add(sFVector33);
            sFVector32.y = 5000.0f;
            arrayList.add(sFVector32);
        }
        return arrayList;
    }

    private SFVector3 getPosition() {
        if (this.aNa.Qb() != null) {
            return this.aNa.Qb().getPosition();
        }
        return act.agL;
    }

    private float AK() {
        return this.getPosition().y - this.aME.getValue();
    }

    private float AL() {
        return this.getPosition().y + this.aME.getValue();
    }

    private void w(List list) {
        act.ahd.clear();
        SFVector3 sFVector3 = this.getPosition();
        for (SFVector3 sFVector32 : list) {
            sFVector32.add(sFVector3);
        }
        cbv cbv2 = (cbv)this.fx.g(4123);
        cbv2.hD(bvd.cVT);
        cbv2.l(bvd.cUO);
        cbv2.S(list);
        this.fx.a(cbv2);
        for (int i2 = 0; act.ahd.isEmpty() && i2 < 1000; ++i2) {
            try {
                Thread.sleep(100L);
                continue;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (act.ahd.isEmpty()) assert (false);
    }

    private cpp c(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is null!", "Error", 0);
            assert (false);
            return null;
        }
        cpp cpp2 = null;
        SFVector3 sFVector33 = this.getPosition();
        sFVector32.subtract(sFVector33);
        n n2 = this.d(sFVector3, sFVector32);
        if (n2 == null) {
            return cpp2;
        }
        cpp cpp3 = this.AN();
        if (cpp3 == null) {
            return null;
        }
        cpp2 = new cpp(cpp3);
        cpp2.setPosition(new SFVector3(sFVector32));
        cpp2.a(new n(n2));
        if (!this.a(cpp2)) {
            return null;
        }
        float f2 = (float)cpp2.aiC() * this.aMN.nextFloat();
        SFVector3 sFVector34 = new SFVector3(0.0f, f2, 0.0f);
        cpp2.setRotation(sFVector34);
        return cpp2;
    }

    private boolean a(cpp cpp2) {
        boolean bl2 = true;
        int n2 = this.aMR.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cpp cpp3 = (cpp)this.aMR.get(i2);
            if (this.a(cpp3.getPosition(), cpp3.aiE(), cpp2.getPosition(), cpp2.aiE())) continue;
            bl2 = false;
            break;
        }
        return bl2;
    }

    private List AM() {
        Vector vector = act.ahd;
        ArrayList arrayList = kvs.cgy();
        if (vector.isEmpty()) {
            return arrayList;
        }
        for (bwu bwu2 : vector) {
            boolean[] blArray = bwu2.Yl();
            SFVector3[] sFVector3Array = bwu2.Ym();
            int[] nArray = bwu2.Yn();
            float[] fArray = bwu2.Yo();
            for (int i2 = 0; i2 < blArray.length; ++i2) {
                if (!this.a(blArray[i2], nArray[i2], fArray[i2], sFVector3Array[i2])) continue;
                arrayList.add(sFVector3Array[i2]);
            }
        }
        return arrayList;
    }

    private boolean a(boolean bl2, int n2, float f2, SFVector3 sFVector3) {
        if (!bl2) {
            return false;
        }
        float f3 = sFVector3.y;
        if (f3 < this.AK() || f3 > this.AL()) {
            return false;
        }
        if (!this.eF(n2)) {
            return false;
        }
        return !(f2 < -1.5707964f) && !(f2 > 1.5707964f);
    }

    private boolean eF(int n2) {
        Set set = jiq.bQv();
        if (this.aMY != null) {
            for (fft fft2 : this.aMY) {
                if (n2 < fft2.aOs() || n2 > fft2.aOs() + fft2.aOr() || !set.contains(fft2.aOt())) continue;
                apd apd2 = jiq.Fj(fft2.aOt());
                if (apd2 == null) {
                    assert (false);
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean a(SFVector3 sFVector3, float f2, SFVector3 sFVector32, float f3) {
        Rectangle rectangle = new Rectangle((int)(sFVector32.x - f3), (int)(sFVector32.z - f3), (int)(2.0f * f3), (int)(2.0f * f3));
        Rectangle rectangle2 = new Rectangle((int)(sFVector3.x - f2), (int)(sFVector3.z - f2), (int)(2.0f * f2), (int)(2.0f * f2));
        return !rectangle.intersects(rectangle2);
    }

    private cpp AN() {
        cpp cpp2 = null;
        cpp cpp3 = null;
        int n2 = 0;
        int n3 = 100;
        int n4 = this.aMN.nextInt(1 + n3 - n2) + n2;
        int n5 = 0;
        int n6 = this.aMQ.size();
        for (int i2 = 0; i2 < n6; ++i2) {
            cpp3 = (cpp)this.aMQ.get(i2);
            if (n4 > (n5 += cpp3.aiG())) continue;
            cpp2 = cpp3;
            break;
        }
        if (cpp2 == null && !this.aMQ.isEmpty()) {
            cpp2 = (cpp)this.aMQ.get(new Random().nextInt(this.aMQ.size()));
            dkh.c(0, "SFScatterTool", "getRandomObjectBasedOnWeighting() Erro with weightingTotals. Getting random object= " + cpp2.aiD());
        }
        return cpp2;
    }

    private n d(SFVector3 sFVector3, SFVector3 sFVector32) {
        n n2 = new n(0, 0, 0);
        if (sFVector32.x > sFVector3.x || sFVector32.z > sFVector3.z || sFVector32.x < -sFVector3.x || sFVector32.z < -sFVector3.z) {
            return null;
        }
        float f2 = (sFVector32.x + sFVector3.x) / sFVector3.x / 2.0f;
        float f3 = (sFVector32.z + sFVector3.z) / sFVector3.z / 2.0f;
        n2.X = (int)(f2 * (float)this.aMT);
        n2.D = this.aMU - (int)(f3 * (float)this.aMU) - 1;
        if (n2.X < 0 || n2.X > this.aMT || n2.D < 0 || n2.D > this.aMU) {
            // empty if block
        }
        return n2;
    }

    private void AO() {
        if (this.aNa.Qb() == null) {
            JOptionPane.showInternalMessageDialog(this, "No ScatterArea activated. Press F8 to activate.", "Error", 0);
            return;
        }
        SFVector3 sFVector3 = this.getPosition();
        o o2 = new o();
        int n2 = (int)this.aME.getValue();
        int n3 = (int)this.aME.getValue();
        o2.a(n2);
        o2.b(n3);
        this.aMR.clear();
        if (sFVector3 == null || o2.getX() == 0 || o2.getY() == 0) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is Zero or null!", "Error", 0);
            return;
        }
        this.aMz.setEnabled(false);
        this.aMO = new hol(this, o2);
        this.aMO.start();
    }

    private Object a(o o2) {
        int n2 = Integer.parseInt(this.aMC.getText());
        cpp cpp2 = null;
        this.tY.setMinimum(0);
        this.tY.setMaximum(n2);
        this.tY.setValue(0);
        this.tY.setString("");
        this.tY.setStringPainted(true);
        this.tY.setForeground(Color.DARK_GRAY);
        SFVector3 sFVector3 = new SFVector3(o2.getX(), 1.0f, o2.getY());
        sFVector3.x = 1.0f * sFVector3.x;
        sFVector3.y = 1.0f * sFVector3.y;
        sFVector3.z = 1.0f * sFVector3.z;
        List list = null;
        int n3 = n2 * 5;
        for (int i2 = 0; this.aMR.size() < n2 && i2 < n3 && !this.aMZ; ++i2) {
            this.aMx.setEnabled(true);
            if (list == null || list.isEmpty()) {
                int n4 = n2 * 2;
                List list2 = this.b(sFVector3, n4);
                if (act.agt != null) {
                    this.w(list2);
                    list = this.AM();
                } else {
                    for (SFVector3 sFVector32 : list2) {
                        sFVector32.setY(this.getPosition().getY());
                    }
                    list = list2;
                }
            }
            if (!list.isEmpty() && (cpp2 = this.c(sFVector3, (SFVector3)list.remove(0))) != null) {
                this.aMR.add(cpp2);
            }
            hob hob2 = new hob(this);
            SwingUtilities.invokeLater(hob2);
        }
        this.x(this.aMR);
        this.tY.setString("[" + this.aMR.size() + "] Objects scattered ");
        this.aMz.setEnabled(true);
        this.aMx.setEnabled(false);
        this.aMZ = false;
        return "done";
    }

    private void x(List list) {
        Dimension dimension = new Dimension(this.aMT, this.aMU);
        BufferedImage bufferedImage = new BufferedImage(dimension.width, dimension.height, 2);
        Color color = new Color(0.0f, 0.0f, 0.0f);
        for (int i2 = 0; i2 < dimension.width; ++i2) {
            for (int i3 = 0; i3 < dimension.height; ++i3) {
                bufferedImage.setRGB(i2, i3, color.getRGB());
            }
        }
        cpp cpp2 = null;
        n n2 = null;
        int n3 = list.size();
        for (int i4 = 0; i4 < n3; ++i4) {
            cpp2 = (cpp)list.get(i4);
            if (cpp2 == null) continue;
            n2 = cpp2.aiH();
            if (n2 != null) {
                Rectangle rectangle = new Rectangle(0, 0, this.aMT, this.aMU);
                if (!rectangle.contains(n2.X, n2.D)) continue;
                bufferedImage.setRGB(n2.getX(), n2.g(), cpp2.aiF().getRGB());
                continue;
            }
            JOptionPane.showInternalMessageDialog(this, "DataSet Invalid. Resetting Dataset", "DataSet invalid", 0);
            this.aMR.clear();
            return;
        }
        if (this.aMS == null) {
            this.aMS = new itk(this, new Dimension(256, 256));
            this.aMH.add(this.aMS);
        }
        this.aMS.a(bufferedImage);
        this.aMH.repaint();
        this.aMH.revalidate();
    }

    private void AP() {
        SFVector3 sFVector3 = this.getPosition();
        if (!this.aMR.isEmpty() && sFVector3 != null) {
            cpp cpp2 = null;
            for (int i2 = 0; i2 < this.aMR.size(); ++i2) {
                cpp2 = (cpp)this.aMR.get(i2);
                gky gky2 = (gky)this.fx.g(4097);
                gky2.wu(20);
                gky2.hD(bvd.cVT);
                gky2.l(bvd.cUO);
                if (cpp2.aiI()) {
                    gky2.setFileName(cpp2.aiD());
                } else {
                    gky2.setFileName(hip.igT + "xml/" + cpp2.aiD());
                }
                SFVector3 sFVector32 = new SFVector3(cpp2.getPosition());
                sFVector32.add(sFVector3);
                gky2.setPosition(sFVector32);
                gky2.setRotation(cpp2.getRotation());
                gky2.ks(false);
                this.fx.a(gky2);
            }
        }
    }

    private void AQ() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/");
            fez fez2 = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showDialog(this, "Load");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        if (n2 == 0 && krn2.lR().exists()) {
            this.v(krn2.lR());
        }
    }

    private void AR() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/worldbuilder/scatter-configs/");
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showDialog(this, "Load");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (n2 != 0 || !((File)object).exists()) {
            return;
        }
        glx glx2 = new glx();
        gal gal2 = glx2.Y((jtz)object);
        this.aMC.setText(Integer.toString(gal2.aZV()));
        String string = gal2.aZW();
        jtz jtz2 = new jtz(hip.igT + "worldbuilder/scatter/" + "/" + string);
        this.aMQ.clear();
        this.aMQ.addAll(gal2.aZY());
        this.invalidate();
        this.aMP.revalidate();
        this.AH();
        epl epl2 = this.aNa.Qb();
        if (epl2 != null) {
            epl2.setRadius(this.aME.getValue());
            epl2.af(this.aMQ);
            epl2.rf(gal2.aZV());
        }
    }

    private void AS() {
        Object object;
        krn krn2 = null;
        String string = hip.igT + "xml-files/worldbuilder/scatter-configs/";
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (n2 == 0 && object != null) {
            gal gal2 = new gal();
            gal2.setDescription("New Description");
            int n3 = (int)this.aME.getValue();
            int n4 = (int)this.aME.getValue();
            o o2 = new o();
            o2.a(n3);
            o2.b(n4);
            gal2.e(o2);
            gal2.uY(Integer.parseInt(this.aMC.getText()));
            gal2.ay(this.aMQ);
            lrn lrn2 = new lrn();
            lrn2.a(gal2, (jtz)object);
        }
    }

    public void v(jtz jtz2) {
        if (jtz2 == null) {
            return;
        }
        cpp cpp2 = new cpp();
        String string = null;
        String string2 = jtz2.getAbsolutePath();
        String string3 = hip.igT + "xml/";
        String string4 = hip.igT + "xml-files/object/animation/";
        string2 = kqo.qM(string2.toLowerCase());
        string3 = kqo.qM(string3.toLowerCase());
        string4 = kqo.qM(string4.toLowerCase());
        if (string2.startsWith(string3)) {
            string = string2.substring(string3.length());
        } else if (string2.startsWith(string4)) {
            string = string2;
            cpp2.eK(true);
        } else {
            string = jtz2.getName();
        }
        cpp2.fC(string);
        ((fnd)this.aMP.getModel()).b(cpp2);
        this.AH();
        epl epl2 = this.aNa.Qb();
        if (epl2 != null) {
            epl2.af(this.aMQ);
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.aNa = (bkm)this.fx.br(bvd.cVT);
        assert (this.aNa != null);
    }

    private gal AT() {
        int n2 = (int)this.aME.getValue();
        int n3 = Integer.parseInt(this.aMC.getText());
        gal gal2 = new gal();
        gal2.e(new o(n2, n2));
        gal2.uY(n3);
        gal2.ay(this.aMQ);
        return gal2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Remove Object")) {
            int n2 = this.aMP.getSelectedRow();
            ((fnd)this.aMP.getModel()).dl(n2);
        }
    }

    static /* synthetic */ void a(aoq aoq2, InternalFrameEvent internalFrameEvent) {
        aoq2.a(internalFrameEvent);
    }

    static /* synthetic */ void a(aoq aoq2, ActionEvent actionEvent) {
        aoq2.D(actionEvent);
    }

    static /* synthetic */ void b(aoq aoq2, ActionEvent actionEvent) {
        aoq2.F(actionEvent);
    }

    static /* synthetic */ void c(aoq aoq2, ActionEvent actionEvent) {
        aoq2.E(actionEvent);
    }

    static /* synthetic */ void d(aoq aoq2, ActionEvent actionEvent) {
        aoq2.B(actionEvent);
    }

    static /* synthetic */ void e(aoq aoq2, ActionEvent actionEvent) {
        aoq2.I(actionEvent);
    }

    static /* synthetic */ void f(aoq aoq2, ActionEvent actionEvent) {
        aoq2.G(actionEvent);
    }

    static /* synthetic */ void g(aoq aoq2, ActionEvent actionEvent) {
        aoq2.H(actionEvent);
    }

    static /* synthetic */ void h(aoq aoq2, ActionEvent actionEvent) {
        aoq2.C(actionEvent);
    }

    static /* synthetic */ void i(aoq aoq2, ActionEvent actionEvent) {
        aoq2.A(actionEvent);
    }

    static /* synthetic */ bkm a(aoq aoq2) {
        return aoq2.aNa;
    }

    static /* synthetic */ lke b(aoq aoq2) {
        return aoq2.aME;
    }

    static /* synthetic */ JTextField c(aoq aoq2) {
        return aoq2.aMC;
    }

    static /* synthetic */ void d(aoq aoq2) {
        aoq2.AH();
    }

    static /* synthetic */ Object a(aoq aoq2, o o2) {
        return aoq2.a(o2);
    }

    static /* synthetic */ JButton e(aoq aoq2) {
        return aoq2.aMz;
    }

    static /* synthetic */ JProgressBar f(aoq aoq2) {
        return aoq2.tY;
    }

    static /* synthetic */ ald g(aoq aoq2) {
        return aoq2.aMM;
    }

    static /* synthetic */ frh h(aoq aoq2) {
        return aoq2.fx;
    }
}

