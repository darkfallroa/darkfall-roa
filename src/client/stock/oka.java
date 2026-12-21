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
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class oka
extends JInternalFrame
implements ActionListener {
    private JButton bxjx;
    private JButton bxjy;
    private JButton bxjz;
    private JButton bxka;
    JButton bxkb;
    private JButton bxkc;
    private JButton bxkd;
    JTextField bxke;
    private JTextField bxkf;
    nzt bxkg;
    private JButton bxkh;
    private JButton bxki;
    private JPanel bxkj;
    private JPanel bxkk;
    private JCheckBox bwfs;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibj;
    JProgressBar bwii;
    private static final boolean bxkl = false;
    private static final float bxkm = 5000.0f;
    nvt bwdk = null;
    private oku bxkn = null;
    ojr bxko = null;
    private Random ayr = new Random();
    private nvb bwji;
    ojq bxkp = null;
    List ayp = ner.rzj();
    List ayq = ner.rzj();
    private okr bxkq = null;
    private int bxkr = 256;
    private int bxks = 256;
    private boolean bxkt = true;
    private float bxku = 1.5707964f;
    private String bxkv = "scatter_default.jpg";
    private Set ayt;
    private boolean ays = false;
    aev bxkw;

    public oka() {
        this.cpz();
        this.tmd();
    }

    private void cpz() {
        this.bwcg = new JPanel();
        this.bxkk = new JPanel();
        this.bxjx = new JButton();
        this.bxkd = new JButton();
        this.bxki = new JButton();
        this.bxka = new JButton();
        this.ick = new JLabel();
        this.bxkf = new JTextField();
        this.bxkh = new JButton();
        this.bwih = new JPanel();
        this.bxkb = new JButton();
        this.bxjy = new JButton();
        this.bwfs = new JCheckBox();
        this.bxkc = new JButton();
        this.icj = new JLabel();
        this.bxke = new JTextField();
        this.bxkg = new nzt();
        this.bwce = new JLabel();
        this.bwii = new JProgressBar();
        this.bxjz = new JButton();
        this.ibj = new JPanel();
        this.bxkj = new JPanel();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Object Scatter Tool");
        this.addInternalFrameListener(new okb(this));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Object palette"));
        this.bxkk.setLayout(new BorderLayout());
        this.bxjx.setText("Add..");
        this.bxjx.addActionListener(new oki(this));
        this.bxkd.setText("Load");
        this.bxkd.addActionListener(new okj(this));
        this.bxki.setText("Save");
        this.bxki.addActionListener(new okk(this));
        this.bxka.setText("Check Total %");
        this.bxka.addActionListener(new okl(this));
        this.ick.setText("Total %");
        this.bxkf.setEditable(false);
        this.bxkh.setText("Randomize Weighting %");
        this.bxkh.addActionListener(new okm(this));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxkk, -1, 642, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxkd).add(18, 18, 18).add((Component)this.bxki).add(18, 18, 18).add((Component)this.bxjx).addPreferredGap(0, 29, Short.MAX_VALUE).add((Component)this.bxkh).addPreferredGap(0).add((Component)this.bxka).addPreferredGap(0).add((Component)this.ick).addPreferredGap(0).add((Component)this.bxkf, -2, 102, -2))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bxkk, -1, 284, Short.MAX_VALUE).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.bxkf, -2, -1, -2).add((Component)this.bxka).add((Component)this.bxkd).add((Component)this.bxki).add((Component)this.bxjx).add((Component)this.bxkh))));
        this.bxkb.setText("Generate Data");
        this.bxkb.addActionListener(new okn(this));
        this.bxjy.setText("Add to World");
        this.bxjy.addActionListener(new oko(this));
        this.bwfs.setText("Use RGB Colors");
        this.bwfs.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwfs.setMargin(new Insets(0, 0, 0, 0));
        this.bxkc.setText("Load Tile Info");
        this.bxkc.addActionListener(new okp(this));
        this.icj.setText("Maximum number of objects to scatter:");
        this.bxke.setText("10");
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxke, -2, 72, -2).addPreferredGap(1).add((Component)this.bxkg, -2, -1, -2).addContainerGap()).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxkc, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bxkb, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bxjy).addPreferredGap(1).add((Component)this.bwfs).add(664, 664, 664)))));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bxke, -2, -1, -2).add((Component)this.icj)).add((Component)this.bxkg, -2, -1, -2)).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(2).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bxkc).add((Component)this.bxkb).add((Component)this.bxjy)).add((Component)this.bwfs)).addContainerGap()));
        this.bwce.setText("Progress:");
        this.bxjz.setText("Cancel");
        this.bxjz.setEnabled(false);
        this.bxjz.addActionListener(new okc(this));
        this.ibj.setBorder(BorderFactory.createTitledBorder("Scattered Objects"));
        this.bxkj.setLayout(new BorderLayout());
        GroupLayout groupLayout3 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bxkj, -2, 256, -2));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bxkj, -2, 256, -2));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add(1, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwce).addPreferredGap(0).add((Component)this.bwii, -2, 203, -2).addPreferredGap(0).add((Component)this.bxjz)).add((GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.ibj, -2, -1, -2)).add(1, (Component)this.bwih, -2, 620, -2)).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.ibj, -2, -1, -2).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).addPreferredGap(1).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((Component)this.bwce).add((GroupLayout.Group)groupLayout4.createParallelGroup(2).add((Component)this.bxjz).add((Component)this.bwii, -2, -1, -2))))).addContainerGap()));
        this.pack();
    }

    void acp(ActionEvent actionEvent) {
        this.ays = true;
    }

    void acq(ActionEvent actionEvent) {
        this.tme();
    }

    void acr(ActionEvent actionEvent) {
        this.aiv();
    }

    void acs(ActionEvent actionEvent) {
        this.tmh();
    }

    void act(ActionEvent actionEvent) {
        this.tmj();
    }

    void acu(ActionEvent actionEvent) {
        this.tmi();
    }

    void acv(ActionEvent actionEvent) {
        this.tmg();
    }

    void acw(ActionEvent actionEvent) {
        this.aix();
    }

    void aac(InternalFrameEvent internalFrameEvent) {
        if (this.bxkw != null) {
            this.bxkw.akz();
        }
    }

    void acx(ActionEvent actionEvent) {
        this.tmf();
    }

    private void tmd() {
        SFScatterToolWorker sFScatterToolWorker;
        this.bxkn = new oku(this);
        this.bxko = new ojr(this);
        this.aac(this.bxkk);
        this.bxkg.bvn("Scatter Radius");
        this.bxkg.aby(500.0f);
        this.bxkg.abz(1.0f);
        this.bxkg.azw(100.0f);
        this.bxkg.aab(new okd(this));
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.PAINT_VEGETATION;
        if (this.bxkw != null && (sFScatterToolWorker = this.bxkw.alj()) != null) {
            sFScatterToolWorker.setRadius(this.bxkg.cod());
            sFScatterToolWorker.aap(this.ayp);
        }
        this.bxke.addKeyListener(new oke(this));
    }

    void tme() {
        int n = 0;
        int n2 = this.ayp.size();
        for (int i = 0; i < n2; ++i) {
            oju oju2 = (oju)this.ayp.get(i);
            n += oju2.tma();
        }
        if (n == 100) {
            this.bxkf.setBackground(Color.green);
        } else {
            this.bxkf.setBackground(Color.red);
        }
        this.bxkf.setText("" + n);
    }

    private void tmf() {
        oju oju2;
        int n;
        if (this.ayp.isEmpty()) {
            return;
        }
        int n2 = 0;
        int n3 = 100 / this.ayp.size();
        int n4 = this.ayp.size();
        for (n = 0; n < n4; ++n) {
            oju2 = (oju)this.ayp.get(n);
            oju2.ecp(n3);
            n2 += n3;
        }
        if (n2 < 100) {
            n4 = 0;
            for (n = 100 - n2; n > 0; --n) {
                oju2 = (oju)this.ayp.get(n4);
                oju2.ecp(oju2.tma() + 1);
                if (++n4 != this.ayp.size()) continue;
                n4 = 0;
            }
        }
        nhv.aav(0, this.getClass().getSimpleName(), "randomizeWeighting() Done.");
        this.tme();
        this.bxkp.revalidate();
        this.bxkp.repaint();
    }

    private void aiv() {
        if (SFWorldbuilderGlobals.bvwn == null) {
            JOptionPane.showMessageDialog(this, "No HeightObject selected!");
            return;
        }
        luv luv2 = new luv();
        luv2.qpf();
        SFObject sFObject = this.bwdk.aad(SFWorldbuilderGlobals.bvwn);
        if (sFObject == null) {
            JOptionPane.showMessageDialog(this, "Could not get selected Height Object!");
            return;
        }
        String string = sFObject.getObjectDescriptionFilename();
        int n = string.lastIndexOf("/");
        if (n == -1) {
            n = string.lastIndexOf("/");
        }
        if (n > 0) {
            string = string.substring(n + 1);
        }
        this.ayt = luv2.bio(string);
        if (this.ayt != null) {
            JOptionPane.showMessageDialog(this, "Tile info for [" + string + "] contains [" + this.ayt.size() + "] MaterialRanges");
        }
    }

    private void aac(JPanel jPanel) {
        okt okt2 = new okt(this, new BorderLayout());
        ojs ojs2 = new ojs(this.ayp);
        this.bxkp = new ojq(ojs2, this);
        this.bxkp.addMouseListener(this.bxkn);
        this.bxkp.setSelectionMode(2);
        this.bxkp.setDefaultRenderer(Color.class, new okq(this, true));
        ojs2.addTableModelListener(new okf(this));
        this.bxkp.getColumnModel().getColumn(1).setCellRenderer(new okw(this));
        this.bxkp.getColumnModel().getColumn(1).setCellEditor(new okv(this));
        this.bxkp.getColumnModel().getColumn(6).setCellRenderer(new oks(this));
        this.bxkp.getColumnModel().getColumn(0).setMinWidth(200);
        this.bxkp.getColumnModel().getColumn(1).setMinWidth(150);
        this.bxkp.getColumnModel().getColumn(5).setMaxWidth(28);
        this.bxkp.getColumnModel().getColumn(5).setMaxWidth(28);
        this.bxkp.getColumnModel().getColumn(6).setMinWidth(50);
        this.bxkp.getColumnModel().getColumn(6).setMaxWidth(50);
        this.bxkp.setRowHeight(50);
        this.bxkp.setShowVerticalLines(true);
        this.bxkp.setShowHorizontalLines(true);
        JTableHeader jTableHeader = this.bxkp.getTableHeader();
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        JScrollPane jScrollPane = new JScrollPane(this.bxkp);
        okt2.add(jScrollPane);
        okt2.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        this.bxkp.setDropTarget(new DropTarget(this, 1, new pwj(), true));
        jPanel.add(okt2);
    }

    private List aad(SFVector3 sFVector3, int n) {
        if (sFVector3 == null || sFVector3.isAbsoluteZero()) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is zero!", "Error", 0);
            assert (false);
            return null;
        }
        ArrayList arrayList = ner.dwb(n);
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector32 = new SFVector3(0.0f, 5000.0f, 0.0f);
            SFVector3 sFVector33 = SFVector3.generatePointOnXZDisc(sFVector3.x);
            sFVector32.add(sFVector33);
            sFVector32.y = 5000.0f;
            arrayList.add(sFVector32);
        }
        return arrayList;
    }

    private SFVector3 getPosition() {
        if (this.bxkw.alj() != null) {
            return this.bxkw.alj().getPosition();
        }
        return SFWorldbuilderGlobals.bvxf;
    }

    private float ais() {
        return this.getPosition().y - this.bxkg.cod();
    }

    private float ait() {
        return this.getPosition().y + this.bxkg.cod();
    }

    private void agh(List list) {
        SFWorldbuilderGlobals.bvxw.clear();
        SFVector3 sFVector3 = this.getPosition();
        for (SFVector3 sFVector32 : list) {
            sFVector32.add(sFVector3);
        }
        hgy hgy2 = (hgy)this.bwdk.aac(4123);
        hgy2.bfa(net.boyu);
        hgy2.aal(net.bowf);
        hgy2.adh(list);
        this.bwdk.aaa(hgy2);
        for (int i = 0; SFWorldbuilderGlobals.bvxw.isEmpty() && i < 1000; ++i) {
            try {
                Thread.sleep(100L);
                continue;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (SFWorldbuilderGlobals.bvxw.isEmpty()) assert (false);
    }

    private oju aas(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 == null) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is null!", "Error", 0);
            assert (false);
            return null;
        }
        oju oju2 = null;
        SFVector3 sFVector33 = this.getPosition();
        sFVector32.subtract(sFVector33);
        ngl ngl2 = this.aat(sFVector3, sFVector32);
        if (ngl2 == null) {
            return oju2;
        }
        oju oju3 = this.aiu();
        if (oju3 == null) {
            return null;
        }
        oju2 = new oju(oju3);
        oju2.setPosition(new SFVector3(sFVector32));
        oju2.aan(new ngl(ngl2));
        if (!this.aaa(oju2)) {
            return null;
        }
        float f = (float)oju2.tlw() * this.ayr.nextFloat();
        SFVector3 sFVector34 = new SFVector3(0.0f, f, 0.0f);
        oju2.setRotation(sFVector34);
        return oju2;
    }

    private boolean aaa(oju oju2) {
        boolean bl = true;
        int n = this.ayq.size();
        for (int i = 0; i < n; ++i) {
            oju oju3 = (oju)this.ayq.get(i);
            if (this.aaa(oju3.getPosition(), oju3.tly(), oju2.getPosition(), oju2.tly())) continue;
            bl = false;
            break;
        }
        return bl;
    }

    private List air() {
        Vector vector = SFWorldbuilderGlobals.bvxw;
        ArrayList arrayList = ner.rzj();
        if (vector.isEmpty()) {
            return arrayList;
        }
        for (mrq mrq2 : vector) {
            boolean[] blArray = mrq2.roi();
            SFVector3[] sFVector3Array = mrq2.roj();
            int[] nArray = mrq2.rok();
            float[] fArray = mrq2.rol();
            for (int i = 0; i < blArray.length; ++i) {
                if (!this.aaa(blArray[i], nArray[i], fArray[i], sFVector3Array[i])) continue;
                arrayList.add(sFVector3Array[i]);
            }
        }
        return arrayList;
    }

    private boolean aaa(boolean bl, int n, float f, SFVector3 sFVector3) {
        if (!bl) {
            return false;
        }
        float f2 = sFVector3.y;
        if (f2 < this.ais() || f2 > this.ait()) {
            return false;
        }
        if (!this.aci(n)) {
            return false;
        }
        return !(f < -1.5707964f) && !(f > 1.5707964f);
    }

    private boolean aci(int n) {
        Set set2 = nsz.sws();
        if (this.ayt != null) {
            for (nsx nsx2 : this.ayt) {
                if (n < nsx2.swk() || n > nsx2.swk() + nsx2.swj() || !set2.contains(nsx2.swl())) continue;
                nsy nsy2 = nsz.ebb(nsx2.swl());
                if (nsy2 == null) {
                    assert (false);
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean aaa(SFVector3 sFVector3, float f, SFVector3 sFVector32, float f2) {
        Rectangle rectangle = new Rectangle((int)(sFVector32.x - f2), (int)(sFVector32.z - f2), (int)(2.0f * f2), (int)(2.0f * f2));
        Rectangle rectangle2 = new Rectangle((int)(sFVector3.x - f), (int)(sFVector3.z - f), (int)(2.0f * f), (int)(2.0f * f));
        return !rectangle.intersects(rectangle2);
    }

    private oju aiu() {
        oju oju2 = null;
        oju oju3 = null;
        int n = 0;
        int n2 = 100;
        int n3 = this.ayr.nextInt(1 + n2 - n) + n;
        int n4 = 0;
        int n5 = this.ayp.size();
        for (int i = 0; i < n5; ++i) {
            oju3 = (oju)this.ayp.get(i);
            if (n3 > (n4 += oju3.tma())) continue;
            oju2 = oju3;
            break;
        }
        if (oju2 == null && !this.ayp.isEmpty()) {
            oju2 = (oju)this.ayp.get(new Random().nextInt(this.ayp.size()));
            nhv.aav(0, "SFScatterTool", "getRandomObjectBasedOnWeighting() Erro with weightingTotals. Getting random object= " + oju2.tlx());
        }
        return oju2;
    }

    private ngl aat(SFVector3 sFVector3, SFVector3 sFVector32) {
        ngl ngl2 = new ngl(0, 0, 0);
        if (sFVector32.x > sFVector3.x || sFVector32.z > sFVector3.z || sFVector32.x < -sFVector3.x || sFVector32.z < -sFVector3.z) {
            return null;
        }
        float f = (sFVector32.x + sFVector3.x) / sFVector3.x / 2.0f;
        float f2 = (sFVector32.z + sFVector3.z) / sFVector3.z / 2.0f;
        ngl2.X = (int)(f * (float)this.bxkr);
        ngl2.btfs = this.bxks - (int)(f2 * (float)this.bxks) - 1;
        if (ngl2.X < 0 || ngl2.X > this.bxkr || ngl2.btfs < 0 || ngl2.btfs > this.bxks) {
            // empty if block
        }
        return ngl2;
    }

    private void tmg() {
        if (this.bxkw.alj() == null) {
            JOptionPane.showInternalMessageDialog(this, "No ScatterArea activated. Press F8 to activate.", "Error", 0);
            return;
        }
        SFVector3 sFVector3 = this.getPosition();
        ngk ngk2 = new ngk();
        int n = (int)this.bxkg.cod();
        int n2 = (int)this.bxkg.cod();
        ngk2.dlh(n);
        ngk2.dli(n2);
        this.ayq.clear();
        if (sFVector3 == null || ngk2.qdc() == 0 || ngk2.qdd() == 0) {
            JOptionPane.showInternalMessageDialog(this, "Area Size is Zero or null!", "Error", 0);
            return;
        }
        this.bxkb.setEnabled(false);
        this.bwji = new okg(this, ngk2);
        this.bwji.bmb();
    }

    Object aan(ngk ngk2) {
        int n = Integer.parseInt(this.bxke.getText());
        oju oju2 = null;
        this.bwii.setMinimum(0);
        this.bwii.setMaximum(n);
        this.bwii.setValue(0);
        this.bwii.setString("");
        this.bwii.setStringPainted(true);
        this.bwii.setForeground(Color.DARK_GRAY);
        SFVector3 sFVector3 = new SFVector3(ngk2.qdc(), 1.0f, ngk2.qdd());
        sFVector3.x = 1.0f * sFVector3.x;
        sFVector3.y = 1.0f * sFVector3.y;
        sFVector3.z = 1.0f * sFVector3.z;
        List list = null;
        int n2 = n * 5;
        for (int i = 0; this.ayq.size() < n && i < n2 && !this.ays; ++i) {
            this.bxjz.setEnabled(true);
            if (list == null || list.isEmpty()) {
                int n3 = n * 2;
                List list2 = this.aad(sFVector3, n3);
                if (SFWorldbuilderGlobals.bvwn != null) {
                    this.agh(list2);
                    list = this.air();
                } else {
                    for (SFVector3 sFVector32 : list2) {
                        sFVector32.setY(this.getPosition().getY());
                    }
                    list = list2;
                }
            }
            if (!list.isEmpty() && (oju2 = this.aas(sFVector3, (SFVector3)list.remove(0))) != null) {
                this.ayq.add(oju2);
            }
            okh okh2 = new okh(this);
            SwingUtilities.invokeLater(okh2);
        }
        this.agi(this.ayq);
        this.bwii.setString("[" + this.ayq.size() + "] Objects scattered ");
        this.bxkb.setEnabled(true);
        this.bxjz.setEnabled(false);
        this.ays = false;
        return "done";
    }

    private void agi(List list) {
        Dimension dimension = new Dimension(this.bxkr, this.bxks);
        BufferedImage bufferedImage = new BufferedImage(dimension.width, dimension.height, 2);
        Color color = new Color(0.0f, 0.0f, 0.0f);
        for (int i = 0; i < dimension.width; ++i) {
            for (int j = 0; j < dimension.height; ++j) {
                bufferedImage.setRGB(i, j, color.getRGB());
            }
        }
        oju oju2 = null;
        ngl ngl2 = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            oju2 = (oju)list.get(i);
            if (oju2 == null) continue;
            ngl2 = oju2.tmb();
            if (ngl2 != null) {
                Rectangle rectangle = new Rectangle(0, 0, this.bxkr, this.bxks);
                if (!rectangle.contains(ngl2.X, ngl2.btfs)) continue;
                bufferedImage.setRGB(ngl2.qdc(), ngl2.sfn(), oju2.tlz().getRGB());
                continue;
            }
            JOptionPane.showInternalMessageDialog(this, "DataSet Invalid. Resetting Dataset", "DataSet invalid", 0);
            this.ayq.clear();
            return;
        }
        if (this.bxkq == null) {
            this.bxkq = new okr(this, new Dimension(256, 256));
            this.bxkj.add(this.bxkq);
        }
        this.bxkq.aaa(bufferedImage);
        this.bxkj.repaint();
        this.bxkj.revalidate();
    }

    private void aix() {
        SFVector3 sFVector3 = this.getPosition();
        if (!this.ayq.isEmpty() && sFVector3 != null) {
            oju oju2 = null;
            for (int i = 0; i < this.ayq.size(); ++i) {
                oju2 = (oju)this.ayq.get(i);
                hge hge2 = (hge)this.bwdk.aac(4097);
                hge2.cvj(20);
                hge2.bfa(net.boyu);
                hge2.aal(net.bowf);
                if (oju2.tkl()) {
                    hge2.setFileName(oju2.tlx());
                } else {
                    hge2.setFileName(SFDarkfallConfig.bprh + "xml/" + oju2.tlx());
                }
                SFVector3 sFVector32 = new SFVector3(oju2.getPosition());
                sFVector32.add(sFVector3);
                hge2.setPosition(sFVector32);
                hge2.setRotation(oju2.getRotation());
                hge2.azq(false);
                this.bwdk.aaa(hge2);
            }
        }
    }

    private void tmh() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/");
            pxa pxa2 = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showDialog(this, "Load");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        if (n == 0 && nwx2.tfa().exists()) {
            this.abq(nwx2.tfa());
        }
    }

    private void tmi() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/worldbuilder/scatter-configs/");
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showDialog(this, "Load");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (n != 0 || !((File)object).exists()) {
            return;
        }
        pxu pxu2 = new pxu();
        ojt ojt2 = pxu2.act((lqo)object);
        this.bxke.setText(Integer.toString(ojt2.tlp()));
        String string = ojt2.tlq();
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/scatter//" + string);
        this.ayp.clear();
        this.ayp.addAll(ojt2.tls());
        this.invalidate();
        this.bxkp.revalidate();
        this.tme();
        SFScatterToolWorker sFScatterToolWorker = this.bxkw.alj();
        if (sFScatterToolWorker != null) {
            sFScatterToolWorker.setRadius(this.bxkg.cod());
            sFScatterToolWorker.aap(this.ayp);
            sFScatterToolWorker.ack(ojt2.tlp());
        }
    }

    private void tmj() {
        Object object;
        nwx nwx2 = null;
        String string = SFDarkfallConfig.bprh + "xml-files/worldbuilder/scatter-configs/";
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.bve(".xml");
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (n == 0 && object != null) {
            ojt ojt2 = new ojt();
            ojt2.abg("New Description");
            int n2 = (int)this.bxkg.cod();
            int n3 = (int)this.bxkg.cod();
            ngk ngk2 = new ngk();
            ngk2.dlh(n2);
            ngk2.dli(n3);
            ojt2.aam(ngk2);
            ojt2.eco(Integer.parseInt(this.bxke.getText()));
            ojt2.agg(this.ayp);
            pxv pxv2 = new pxv();
            pxv2.aaa(ojt2, (lqo)object);
        }
    }

    public void abq(lqo lqo2) {
        if (lqo2 == null) {
            return;
        }
        oju oju2 = new oju();
        String string = null;
        String string2 = lqo2.getAbsolutePath();
        Object object = SFDarkfallConfig.bprh + "xml/";
        Object object2 = SFDarkfallConfig.bprh + "xml-files/object/animation/";
        string2 = lqq.bfe(string2.toLowerCase());
        object = lqq.bfe(((String)object).toLowerCase());
        object2 = lqq.bfe(((String)object2).toLowerCase());
        if (string2.startsWith((String)object)) {
            string = string2.substring(((String)object).length());
        } else if (string2.startsWith((String)object2)) {
            string = string2;
            oju2.brb(true);
        } else {
            string = lqo2.getName();
        }
        oju2.bwe(string);
        ((ojs)this.bxkp.getModel()).aab(oju2);
        this.tme();
        SFScatterToolWorker sFScatterToolWorker = this.bxkw.alj();
        if (sFScatterToolWorker != null) {
            sFScatterToolWorker.aap(this.ayp);
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bxkw = (aev)this.bwdk.aad(net.boyu);
        assert (this.bxkw != null);
    }

    private ojt tmk() {
        int n = (int)this.bxkg.cod();
        int n2 = Integer.parseInt(this.bxke.getText());
        ojt ojt2 = new ojt();
        ojt2.aam(new ngk(n, n));
        ojt2.eco(n2);
        ojt2.agg(this.ayp);
        return ojt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Remove Object")) {
            int n = this.bxkp.getSelectedRow();
            ((ojs)this.bxkp.getModel()).ecd(n);
        }
    }
}

