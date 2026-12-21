// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.dnd.DropTarget;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.AbstractButton;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
import javax.swing.filechooser.FileFilter;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreationStatesTemplateMapper;
import spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreationStatesTemplateMapper$Mapping;

public class bkz
extends kxu
implements cfj,
ActionListener {
    private JButton cBw = new JButton("Save Animation");
    private JButton cBx = new JButton("Synchronize Animation Tracks");
    private gzz cBy = new gzz("Max Tracks", "1");
    private gzz cBz = new gzz("Max Events", "1");
    private cj cBA = new cj("Animation XML file", "n/a", false);
    private cj cBB = new cj("Animation Mesh file", "n/a", false);
    private cj cBC = new cj("GUID", "n/a", false);
    private hji cBD = null;
    private JTable cBE = null;
    private kws cBF = null;
    private kws cBG = null;
    private ksg cBH = null;
    private frh fx = null;
    private igg cBI = null;
    private jeu cBJ;
    private sq cBK;
    private bmx cBL;
    private lpf cBM = null;
    private lpf cBN = null;
    private JButton cBO = new JButton("Change AnimationPart Info");
    private JButton cBP = new JButton("Save AnimationPart Info");
    private cj cBQ = new cj("Multi-part Template type", "n/a");
    private cj cBR = new cj("Number of Animation Parts", "n/a");
    private JButton cBS = new JButton("Save Transitions");
    private JButton cBT = new JButton("Load Transitions");
    private JButton cBU = new JButton("Add Transition");
    private gzz cBV = new gzz("Name", "n/a");
    private cj cBW = new cj("Filename", "n/a");
    private JButton cBX = new JButton("New");
    private JButton cBY = new JButton("Delete");
    private JButton cBZ = new JButton("Save AttachPoints SFFile");
    private JButton cCa = new JButton("Dump Frame names to console");
    private jof cCb;
    private JButton cCc = new JButton("Play Selected State");
    private JButton cCd = new JButton("Add State");
    private JButton cCe = new JButton("RemoveState");
    private JButton cCf = new JButton("Auto-setup States");
    private JButton cCg = new JButton("Visualize Attachpoints");
    private JButton cCh = new JButton("Reload APs");
    private JButton cCi = new JButton("Refresh Durations");
    private JButton cCj = new JButton("Load State file");
    private JButton cCk = new JButton("Save State file");
    private cj cCl = new cj("States XML file", "n/a");
    private JButton cCm = new JButton("Normal_Idle");
    private JButton cCn = new JButton("Attack_Idle");
    private JCheckBox cCo = new JCheckBox("Attach Weapons on playback");
    private JPanel cCp;
    private cj cCq = new cj("Filename", "n/a");
    private JButton cCr = new JButton("Load DistanceTimer SFFile");
    private JButton cCs = new JButton("Save DistanceTimer SFFile");
    private SFVector3 cCt = null;
    private jei cCu = null;
    private SFGUID cCv = null;
    private Dimension cnB = new Dimension(1100, 450);
    private Map cCw = new HashMap();
    zx cCx = null;
    private JTextField cCy = null;

    public bkz(igg igg2) {
        super(false);
        this.cBI = igg2;
        assert (this.cBI != null) : "AnimationObject is null!";
        this.cBJ = new jeu(this);
        this.cBK = new sq(this);
        this.cBL = new bmx(this);
        this.cBH = new ksg(this);
        this.setTitle("Edit Animation Properties");
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.QO();
        this.QQ();
        this.QV();
        this.QW();
        this.QP();
        this.QY();
        this.QZ();
        this.QR();
        this.QN();
        this.pack();
        this.kPn.setSelectedIndex(2);
    }

    @Override
    public void dispose() {
        this.QU();
        super.dispose();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public frh ca() {
        return this.fx;
    }

    private void QN() {
        dve dve2 = new dve();
        dve2.e(this.cBI);
        dve2.a(this.fx);
        this.addTab("Dress Char", dve2);
    }

    private void QO() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cBA.k(this.cBI.dX());
        jPanel.add(this.cBA);
        this.cBB.k(this.cBI.getObjectDescriptionFilename());
        jPanel.add(this.cBB);
        this.cBC.k(this.cBI.getGUID().toString());
        jPanel.add(this.cBC);
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder(1));
        this.cBy.k(Integer.toString(this.cBI.zc()));
        jPanel2.add(this.cBy);
        this.cBz.k(Integer.toString(this.cBI.zd()));
        jPanel2.add(this.cBz);
        jPanel.add(jPanel2);
        this.cBw.setToolTipText("<HTML>Save the Animation SFFile you<br>Remember to save ALL the other files too.</HTML>");
        this.cBw.addActionListener(new kdz(this));
        jPanel.add(this.cBw);
        this.cBx.setToolTipText("<HTML>Synchronize the animation tracks, so all parts have the same position</HTML>");
        this.cBx.addActionListener(new kdy(this));
        jPanel.add(this.cBx);
        this.addTab("General", jPanel);
    }

    private void QP() {
        Object var1_1 = null;
        List list = null;
        list = this.cBI.bEb().ahL();
        this.cBG = new kws();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.addTab("Tracks", jScrollPane);
        JPanel jPanel = null;
        jPanel = this.M(list);
        box2.add(jPanel);
    }

    private void QQ() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        this.cBW.k(this.cBI.bDZ().bFB());
        jPanel2.add(this.cBW);
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        jPanel3.add(this.cBT);
        this.cBT.addActionListener(new kdx(this));
        jPanel3.add(this.cBS);
        this.cBS.addActionListener(new kdu(this));
        jPanel3.add(this.cBU);
        this.cBU.addActionListener(new kdt(this));
        jPanel.add((Component)jPanel3, "South");
        jPanel.add((Component)jPanel2, "North");
        JPanel jPanel4 = new JPanel(new BorderLayout());
        this.n(jPanel4);
        jPanel.add((Component)jPanel4, "Center");
        this.addTab("Transitions", jPanel);
    }

    private void QR() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout());
        this.cBM = new lpf(kvs.cgy(), "Attachpoints defined for this Animation", true);
        this.cBM.setVisibleRowCount(10);
        this.cBM.b(this.cBH);
        this.QS();
        jPanel2.add(this.cBM);
        this.cCa.addActionListener(new kds(this));
        jPanel3.add(this.cCa);
        this.cBX.addActionListener(new kdp(this));
        jPanel3.add(this.cBX);
        this.cBY.addActionListener(new kdw(this));
        jPanel3.add(this.cBY);
        this.cBZ.addActionListener(new kdv(this));
        jPanel3.add(this.cBZ);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.addTab("Attach Points", jPanel);
    }

    private void QS() {
        List list = kvs.cgL();
        Map map2 = ezk.iG(this.cBI.getFileName());
        if (map2 != null) {
            int n2 = 0;
            for (dqc dqc2 : map2.values()) {
                ++n2;
                list.add(dqc2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "updateListData() : NO AttachPoints found for Mesh = " + this.cBI.dX());
        }
        Collections.sort(list);
        this.cBM.getList().setListData((Vector)list);
        this.cBM.revalidate();
    }

    private zx QT() {
        if (this.cCx != null) {
            return this.cCx;
        }
        rq rq2 = new rq();
        String string = rq2.s(new jtz(hip.igT + "xml/" + this.cBI.getObjectDescriptionFilename()));
        zx zx2 = (zx)this.cCw.get(string);
        if (zx2 == null) {
            dux dux2 = hsj.bvJ();
            fcv fcv2 = dux2.hv(string);
            string = (fcv2 = dux2.f(fcv2)).getName();
            zx2 = (zx)this.cCw.get(string);
            if (zx2 == null) {
                fcv2 = dux2.f(fcv2);
                string = fcv2.getName();
                zx2 = (zx)this.cCw.get(string);
            }
        }
        this.cCx = zx2;
        return zx2;
    }

    private void QU() {
        if (this.cCv != null) {
            gxa gxa2 = (gxa)this.fx.uk(2310);
            gxa2.awP = true;
            gxa2.dt = this.cCv;
            gqw gqw2 = new gqw(this);
            this.fx.a(gxa2, gqw2, null);
        }
    }

    private void QV() {
        Object object;
        Object object2;
        Object object3;
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout(2));
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.cCc.addActionListener(new gqq(this));
        jPanel3.add(this.cCc);
        this.cCd.addActionListener(new gqr(this));
        jPanel3.add(this.cCd);
        this.cCe.addActionListener(new gqt(this));
        jPanel3.add(this.cCe);
        this.cCf.addActionListener(new gqu(this));
        jPanel3.add(this.cCf);
        this.cCg.addActionListener(new gjo(this));
        jPanel3.add(this.cCg);
        this.cCh.addActionListener(new gjp(this));
        jPanel3.add(this.cCh);
        this.cCi.addActionListener(new gjr(this));
        jPanel3.add(this.cCi);
        this.cCj.addActionListener(new gjs(this));
        jPanel3.add(this.cCj);
        this.cCk.addActionListener(new gjt(this));
        jPanel3.add(this.cCk);
        this.cCl.k(this.cBI.bEa().ms());
        jPanel4.add(this.cCl);
        jPanel4.add(this.cCm);
        jPanel4.add(this.cCn);
        jPanel4.add(this.cCo);
        Document document = null;
        try {
            document = jqv.pK("xml-files/gamelogicinfo/creaturemovementspeedlist.xml");
            object3 = jqv.f("list", document);
            object2 = jqv.h("MovementSpeedInfo", (Node)object3);
            object = object2.iterator();
            while (object.hasNext()) {
                Node node = (Node)object.next();
                zx zx2 = new zx(this, null);
                String string = jqv.i("ResourceName", node).getTextContent();
                zx2.abj = Float.valueOf(jqv.i("ContactVelocityClimbing", node).getTextContent()).floatValue();
                zx2.abk = Float.valueOf(jqv.i("ContactVelocityCrouchWalk", node).getTextContent()).floatValue();
                zx2.abl = Float.valueOf(jqv.i("ContactVelocityWalk", node).getTextContent()).floatValue();
                zx2.abm = Float.valueOf(jqv.i("ContactVelocityRun", node).getTextContent()).floatValue();
                zx2.abn = Float.valueOf(jqv.i("ContactVelocityRunStrafe", node).getTextContent()).floatValue();
                zx2.abo = Float.valueOf(jqv.i("ContactVelocitySprint", node).getTextContent()).floatValue();
                zx2.abp = Float.valueOf(jqv.i("ContactVelocitySwim", node).getTextContent()).floatValue();
                zx2.abq = Float.valueOf(jqv.i("ContactVelocitySwimFast", node).getTextContent()).floatValue();
                this.cCw.put(string, zx2);
            }
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "createStatesTab() : failed to load creature movement speed list xml file ");
        }
        catch (iyg iyg2) {
            dkh.c(5, this.getClass().getName(), "createStatesTab() : failed to load creature movement speed list." + iyg2.getMessage());
        }
        object3 = new JButton("Run!");
        jPanel4.add((Component)object3);
        ((AbstractButton)object3).addActionListener(new gjx(this));
        object2 = new JButton("Reset");
        ((AbstractButton)object2).addActionListener(new gjw(this));
        jPanel4.add((Component)object2);
        this.cCy = new JTextField("0");
        jPanel4.add(this.cCy);
        object = new Dimension(80, 20);
        this.cCy.setPreferredSize((Dimension)object);
        this.cCy.setMinimumSize((Dimension)object);
        this.cCo.addActionListener(new gkb(this));
        this.cCm.addActionListener(new gjy(this));
        this.cCn.addActionListener(new gke(this));
        this.m(jPanel2);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.addTab("States", jPanel);
    }

    private void QW() {
        JPanel jPanel = new JPanel(new BorderLayout());
        dyt dyt2 = new dyt(this, new BorderLayout());
        this.k(dyt2);
        jPanel.add((Component)dyt2, "Center");
        this.addTab("Animation Sets", jPanel);
    }

    private void k(JPanel jPanel) {
        List list = this.cBI.bEc().HW();
        hsi hsi2 = new hsi(list);
        this.cBD = new hji(hsi2);
        this.cBD.addMouseListener(this.cBH);
        this.cBD.setSelectionMode(2);
        JTableHeader jTableHeader = this.cBD.getTableHeader();
        this.cBD.setShowVerticalLines(true);
        this.cBD.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cBD.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cBD);
        jPanel.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        jPanel.add(jScrollPane);
    }

    private void QX() {
        jny jny2 = this.cBI.bEa();
        bbo bbo2 = this.cBI.bEc();
        for (hb hb2 : jny2.bSQ()) {
            bfq bfq2 = bbo2.ds(hb2.getSetName());
            if (bfq2 != null) {
                hb2.F((float)bfq2.getDuration());
                continue;
            }
            dkh.c(5, this.getClass().getName(), "refreshStateDurations() : not found animation set " + hb2.getSetName());
        }
        this.cCb.updateUI();
    }

    private void m(JPanel jPanel) {
        cfr cfr2 = new cfr(this.cBI.bEa().bSQ());
        this.cCb = new jof(cfr2);
        this.cCb.addMouseListener(this.cBH);
        this.cCb.setSelectionMode(2);
        JTableHeader jTableHeader = this.cCb.getTableHeader();
        this.cCb.setShowVerticalLines(true);
        this.cCb.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cCb.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
            tableColumnModel.getColumn(i2).setPreferredWidth(cfr2.adg()[i2]);
            tableColumnModel.getColumn(i2).setMinWidth(cfr2.adg()[i2]);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cCb);
        jPanel.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        jPanel.add(jScrollPane);
    }

    private JPanel M(List list) {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JLabel jLabel = new JLabel("Track table for [" + this.cBI.getObjectDescriptionFilename() + "]");
        jPanel2.add((Component)jLabel, "North");
        jPanel2.setBackground(Color.RED);
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(615, 150));
        jkw jkw2 = new jkw(list);
        this.cBG = new kws(jkw2);
        this.cBG.addMouseListener(this.cBH);
        this.cBG.setSelectionMode(2);
        JTableHeader jTableHeader = this.cBG.getTableHeader();
        this.cBG.setShowVerticalLines(true);
        this.cBG.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cBG.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cBG);
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "North");
        return jPanel;
    }

    private void QY() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new BorderLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JPanel jPanel4 = new JPanel(new FlowLayout(2));
        iyb iyb2 = this.cBI.bEi();
        if (iyb2 != null) {
            this.cBQ.k(iyb2.getName());
            this.cBR.k(Integer.toString(iyb2.bLI()));
            Object[] objectArray = iyb2.bLJ();
            this.cBN = new lpf(objectArray);
        } else {
            Object[] objectArray = new String[]{"no partfile loaded"};
            this.cBN = new lpf(objectArray);
        }
        jPanel3.add(this.cBQ);
        jPanel3.add(this.cBR);
        this.cBN.setVisibleRowCount(10);
        this.cBN.b(this.cBH);
        jPanel2.add(this.cBN);
        this.cBO.addActionListener(new gkd(this));
        jPanel4.add(this.cBO);
        this.cBP.addActionListener(new gjd(this));
        jPanel4.add(this.cBP);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "North");
        jPanel.add((Component)jPanel4, "South");
        this.addTab("Animation Parts", jPanel);
    }

    private void n(JPanel jPanel) {
        bbu bbu2 = new bbu(this.cBI.bDY(), this.cBI.bEa());
        this.cBF = new kws(bbu2);
        this.cBF.addMouseListener(this.cBH);
        this.cBF.setSelectionMode(2);
        JTableHeader jTableHeader = this.cBF.getTableHeader();
        this.cBF.setShowVerticalLines(true);
        this.cBF.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        TableColumnModel tableColumnModel = this.cBF.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cBF);
        jPanel.add(jScrollPane);
    }

    private void QZ() {
        JPanel jPanel = new JPanel(new BorderLayout());
        this.cCp = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel("Distance Timers");
        jPanel3.add(jLabel);
        this.cCq.k(this.cBI.bEh().ms());
        jPanel3.add(this.cCq);
        this.o(this.cCp);
        this.cCr.addActionListener(new gjf(this));
        jPanel2.add(this.cCr);
        this.cCs.addActionListener(new giz(this));
        jPanel2.add(this.cCs);
        jPanel.add((Component)jPanel3, "North");
        jPanel.add((Component)this.cCp, "Center");
        jPanel.add((Component)jPanel2, "South");
        this.addTab("DistanceTimers", jPanel);
    }

    private void o(JPanel jPanel) {
        fjz fjz2 = new fjz(this.cBI.bEh().sX());
        this.cBE = new kws(fjz2);
        this.cBE.addMouseListener(this.cBH);
        this.cBE.setSelectionMode(2);
        JTableHeader jTableHeader = this.cBE.getTableHeader();
        this.cBE.setShowVerticalLines(true);
        this.cBE.setShowHorizontalLines(true);
        jTableHeader.setReorderingAllowed(false);
        jTableHeader.setVerifyInputWhenFocusTarget(true);
        bmg bmg2 = new bmg();
        jTableHeader.addMouseListener(new kfw(jTableHeader, bmg2));
        jTableHeader.addMouseListener(this.cBH);
        TableColumnModel tableColumnModel = this.cBE.getColumnModel();
        int n2 = tableColumnModel.getColumnCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            tableColumnModel.getColumn(i2).setHeaderRenderer(bmg2);
        }
        JScrollPane jScrollPane = new JScrollPane(this.cBE);
        jPanel.setDropTarget(new DropTarget(this, 1, new fxe(), true));
        jPanel.add(jScrollPane);
    }

    protected void Ra() {
        Map map2;
        int n2;
        dqc dqc2 = (dqc)this.cBM.getList().getSelectedValue();
        if (dqc2 != null && (n2 = JOptionPane.showConfirmDialog(this, "Are you sure want to delete AttachPoint: " + dqc2.getName() + " ?")) == 0 && (map2 = ezk.iG(this.cBI.getFileName())) != null) {
            map2.remove(dqc2.getName());
            this.QS();
        }
    }

    protected void Rb() {
        cym cym2 = new cym();
        cym2.i(hsj.bwc());
        JOptionPane.showMessageDialog(this, "AttachPoints SFFile Saved!");
    }

    protected void Rc() {
        String[] stringArray = this.cBI.aiK();
        if (stringArray != null) {
            dkh.c(0, this.getClass().getName(), "showAnimationFramesButton_ActionPerformed() : ---- Start Frames List ----");
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                System.out.println(stringArray[i2]);
            }
            dkh.c(0, this.getClass().getName(), "showAnimationFramesButton_ActionPerformed() : ---- End Frames List ----");
        }
    }

    protected void Rd() {
        block3: {
            Object object = JOptionPane.showInputDialog(this, "AttachPoint", "Choose new Attach point", -1, null, ezk.aKZ(), ezk.aKZ()[0]);
            if (object != null) {
                Map map2 = ezk.iG(this.cBI.getFileName());
                if (map2 == null) {
                    dkh.c(4, this.getClass().getName(), "attachPointNewButton_ActionPerformed() : NO AttachPoints found for Mesh = " + this.cBI.dX() + ", Creating New AttachPointsMap");
                    map2 = kvs.cgz();
                    ezk.c(this.cBI.getFileName(), map2);
                }
                Object object2 = map2.keySet().iterator();
                while (object2.hasNext()) {
                    if (!object2.next().equals(object)) continue;
                    int n2 = JOptionPane.showInternalConfirmDialog(this, "This AttachPoint has already been created. Do you want to override the old attachpoint with this new one?");
                    if (n2 != 0) break block3;
                }
                object2 = new dqc();
                ((dqc)object2).setName((String)object);
                ((dqc)object2).bd(this.cBI.aiK()[0]);
                ((dqc)object2).setRotation(new SFVector3());
                ((dqc)object2).s(new SFVector3());
                map2.put(((dqc)object2).getName(), object2);
                this.QS();
                return;
            }
        }
    }

    @Override
    protected void qx() {
        if (this.cBV.hasChanged()) {
            this.cBI.bDZ().setName(this.cBV.ait());
        }
    }

    private void ed(String string) {
        Object[] objectArray;
        iyb iyb2 = null;
        if (string != null) {
            objectArray = new dse();
            iyb2 = objectArray.gR(string);
        } else {
            iyb2 = this.Re();
        }
        objectArray = iyb2.bLJ();
        this.cBQ.k(iyb2.getName());
        this.cBQ.updateUI();
        this.cBR.k(Integer.toString(iyb2.bLI()));
        this.cBR.updateUI();
        this.cBN.setListData(objectArray);
        this.cBN.updateUI();
        this.cBI.a(iyb2);
    }

    private iyb Re() {
        iyb iyb2 = new iyb();
        iyb2.aL("No SFFile");
        iyb2.setName("No Name");
        iyb2.Ev(1);
        iyb2.z(new String[]{"Whole Animation"});
        return iyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Properties")) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Properties!");
        } else if (!actionEvent.getActionCommand().equals("Refresh")) {
            if (actionEvent.getActionCommand().equals("Add Attachpoint")) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Attatchpoint");
            } else if (actionEvent.getActionCommand().equals("Remove Attachpoint")) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Attatchpoint");
            } else if (actionEvent.getActionCommand().equals("Add Transition")) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Transition");
                this.Rg();
            } else if (actionEvent.getActionCommand().equals("Remove Transition")) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "actionPerformed() : Add Transition");
                this.Rh();
            } else if (actionEvent.getActionCommand().equals("Refresh")) {
                this.cBE.repaint();
            } else if (actionEvent.getActionCommand().equals("Add DistanceTimer")) {
                this.Rf();
            } else if (actionEvent.getActionCommand().equals("Remove DistanceTimer")) {
                this.sV();
            }
        }
    }

    private void sV() {
        fjz fjz2;
        cuh cuh2;
        if (this.cBE.getSelectedRow() != -1 && (cuh2 = (fjz2 = (fjz)this.cBE.getModel()).tE(this.cBE.getSelectedRow())) != null) {
            this.cBI.bEh().b(cuh2);
            this.cBE.revalidate();
        }
    }

    private void Rf() {
        Object[] objectArray = this.cBI.bEc().HX();
        String string = (String)JOptionPane.showInternalInputDialog(this, "Choose Set", "Choose Set for DistanceTimer", 3, null, objectArray, objectArray[0]);
        if (string != null) {
            cuh cuh2 = new cuh();
            cuh2.dI(string);
            this.cBI.bEh().a(cuh2);
            this.cBE.revalidate();
        }
    }

    private void Rg() {
        hsb hsb2 = new hsb();
        this.cBI.bDZ().b(hsb2);
        this.cBF.revalidate();
    }

    private void Rh() {
        bbu bbu2;
        hsb hsb2 = null;
        if (this.cBF.getSelectedRow() != -1 && (hsb2 = (bbu2 = (bbu)this.cBF.getModel()).gQ(this.cBF.getSelectedRow())) != null) {
            this.cBI.bDZ().c(hsb2);
            this.cBF.revalidate();
        }
    }

    protected void R(ActionEvent actionEvent) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.hD(this.cBI.getGUID());
        ezb2.l(bvd.cUO);
        ezb2.V(65536);
        this.fx.a(ezb2);
    }

    private void S(ActionEvent actionEvent) {
        hb hb2 = new hb();
        hb2.setSetName("normal_idle");
        this.cBI.bEa().e(hb2);
        this.cCb.revalidate();
    }

    private void T(ActionEvent actionEvent) {
        int n2;
        int[] nArray = this.cCb.getSelectedRows();
        if (nArray.length == 0) {
            JOptionPane.showInternalMessageDialog(this, "An AnimationState Must be selected from the list!", "Error: No Selected State", 0);
            return;
        }
        hb[] hbArray = new hb[nArray.length];
        for (n2 = 0; n2 < nArray.length; ++n2) {
            hbArray[n2] = ((cfr)this.cCb.getModel()).ln(nArray[n2]);
        }
        for (n2 = 0; n2 < hbArray.length; ++n2) {
            if (hbArray[n2] == null) continue;
            int n3 = hbArray[n2].fk();
            this.cBI.bEa().FD(n3);
        }
        this.cCb.revalidate();
    }

    private String Ri() {
        SFAnimationCreationStatesTemplateMapper sFAnimationCreationStatesTemplateMapper = this.Rm();
        List list = sFAnimationCreationStatesTemplateMapper.fne;
        for (SFAnimationCreationStatesTemplateMapper$Mapping sFAnimationCreationStatesTemplateMapper$Mapping : list) {
            List list2 = sFAnimationCreationStatesTemplateMapper$Mapping.AnimationFilenames;
            if (!list2.contains(this.cBI.dX())) continue;
            return sFAnimationCreationStatesTemplateMapper$Mapping.TemplateFilename;
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ee(String string) {
        assert (string != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/states/" + string);
        if (!jtz2.exists()) {
            dkh.c(5, this.getClass().getSimpleName(), "autoSetupMagic() : TEMPLATE NOT EXIST MY GOD OUCH ommmfg! ->" + jtz2);
            return;
        }
        cqs cqs2 = new cqs();
        cqs2.B(this.cBI.dX());
        jny jny2 = cqs2.fD(jtz2.getName());
        Object object = this.cBI;
        synchronized (object) {
            this.cBI.d(jny2);
            this.cCb.bTc().V(jny2.bSQ());
            this.cBI.bEa().aL(jtz2.getName());
        }
        this.cCb.revalidate();
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadAnimationStateListButton_actionPerformed() : AnimationStateList is " + jny2);
        object = this.cBI.bEa().bSQ();
        ArrayList arrayList = kvs.cgy();
        Object object2 = object.iterator();
        while (object2.hasNext()) {
            hb hb2 = (hb)object2.next();
            this.a(hb2);
            this.b(hb2);
            if (hb2.fl() != 0.0f) continue;
            dkh.c(0, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is 0 for State [" + byg.ku(hb2.fk()) + "], so AnimSet does not exist. Removing State.");
            arrayList.add(hb2);
            object2.remove();
        }
        object2 = this.cBI.dX();
        int n2 = ((String)object2).lastIndexOf(".xml");
        assert (n2 > 0);
        object2 = ((String)object2).substring(0, n2) + "_states.xml";
        dkh.c(0, this.getClass().getSimpleName(), "autoSetupMagic() : StateFilename = " + (String)object2);
        this.cBI.bEa().aL((String)object2);
        this.cCl.k(this.cBI.bEa().ms());
        this.cCl.repaint();
        if (arrayList.isEmpty()) {
            return;
        }
        String string2 = "== Erros setting up animation ==\n";
        for (hb hb3 : arrayList) {
            string2 = string2 + "Missing AnimationSet [" + hb3.getSetName() + "]  for State [" + byg.ku(hb3.fk()) + "]\n";
        }
        mi mi2 = new mi((Frame)this.fx, false);
        mi2.ab(string2);
        mi2.setLocationRelativeTo(this.fx);
        mi2.ac("Animation Auto Setup Error Results");
        mi2.ab(string2);
        mi2.setVisible(true);
    }

    private void Rj() {
        Object object;
        List list = this.cBI.bEc().HW();
        String[] stringArray = byg.Zp();
        String[] stringArray2 = byg.Zq();
        ArrayList arrayList = kvs.cgy();
        int n2 = 0;
        for (Object object2 : list) {
            boolean bl2 = false;
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                object = this.cBI.bEa().FF(byg.eL(stringArray[i2]));
                if (object != null) continue;
                String string = null;
                boolean bl3 = false;
                if (stringArray[i2].equalsIgnoreCase(((bfq)object2).Lv())) {
                    string = stringArray[i2];
                    bl3 = true;
                }
                if (!bl3 && stringArray2[i2] != null && stringArray2[i2].equalsIgnoreCase(((bfq)object2).Lv())) {
                    string = stringArray2[i2];
                    bl3 = true;
                }
                if (!bl3 || string == null) continue;
                ++n2;
                hb hb2 = new hb();
                if (((bfq)object2).Lw() == 1) {
                    hb2.t(true);
                    hb2.setLooping(false);
                    dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : AnimationSet [" + ((bfq)object2).Lv() + "] is Partial. Setting State to Pure Partial!");
                }
                int n3 = byg.eK(stringArray[i2]);
                hb2.ae(n3);
                hb2.setSetName(((bfq)object2).Lv());
                this.a(hb2);
                int n4 = string.lastIndexOf("_");
                if (n4 != -1) {
                    String string2 = string.substring(n4 + 1);
                    dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Last Part of Anim is: " + string2);
                    if (string2.equals("01")) {
                        dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : GOT NUMBERSTRING = \"" + string2 + "\" Integer Value = " + Integer.parseInt(string2));
                        this.a(hb2, list);
                    }
                }
                this.cBI.bEa().e(hb2);
                dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Found Matching State for Set [" + ((bfq)object2).Lv() + "], State = " + hb2);
                bl2 = true;
            }
            if (bl2) continue;
            dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Found NO Matching State for Set [" + ((bfq)object2).Lv() + "]");
            arrayList.add(((bfq)object2).Lv());
        }
        Object object3 = "";
        for (String string : arrayList) {
            object3 = (String)object3 + "[" + string + "]\n ";
        }
        if (!arrayList.isEmpty()) {
            Object object2;
            object2 = new JPanel(new BorderLayout());
            ((Container)object2).add((Component)new JLabel("Animation Sets not converted (" + arrayList.size() + "):"), "North");
            JScrollPane jScrollPane = new JScrollPane((Component)object2);
            Dimension dimension = new Dimension(300, 500);
            jScrollPane.setMaximumSize(dimension);
            jScrollPane.setPreferredSize(dimension);
            object = new JList<Object>(arrayList.toArray());
            ((Container)object2).add((Component)object, "Center");
            dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Sets Mapped = " + n2 + ", Sets NOT Mapped = " + (list.size() - n2) + ", The sets = " + arrayList);
            JOptionPane.showMessageDialog(this, jScrollPane, "Error Mapping Animation Sets!", 0);
        }
        dkh.c(0, this.getClass().getName(), "autoSetupStatesButton_ActionPerformed() : Sets Mapped = " + n2 + ", Sets NOT Mapped = " + (list.size() - n2) + ", The sets = " + arrayList);
        this.cCb.revalidate();
    }

    private void a(hb hb2, List list) {
        Object object;
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        String string = byg.ku(hb2.fk());
        if (string == null) {
            dkh.c(5, this.getClass().getName(), "findAlternativeAnimationSets : ERROR");
            return;
        }
        int n2 = string.lastIndexOf("_");
        if (n2 != -1) {
            object = string.substring(n2 + 1);
            if (!((String)object).equals("01")) {
                return;
            }
        } else {
            return;
        }
        string = string.substring(0, n2 + 1);
        dkh.c(0, this.getClass().getName(), "findAlternativeAnimationSets() : Substringed StateName = " + string);
        object = kvs.cgz();
        for (bfq bfq2 : list) {
            object.put(bfq2.Lv(), bfq2);
        }
        ArrayList arrayList = kvs.cgy();
        int n3 = 2;
        boolean bl2 = false;
        do {
            bl2 = false;
            String string2 = decimalFormat.format(n3);
            String string3 = string + string2;
            ++n3;
            dkh.c(0, this.getClass().getName(), "findAlternativeAnimationSets() : Trying to Find AnimSet with name = " + string3);
            for (bfq bfq3 : list) {
                if (!bfq3.Lv().equalsIgnoreCase(string3)) continue;
                dkh.c(0, this.getClass().getName(), "findAlternativeAnimationSets() : Found Alternative Set = " + bfq3.Lv());
                arrayList.add(bfq3.Lv());
                bl2 = true;
            }
        } while (bl2);
        if (!arrayList.isEmpty()) {
            hb2.e(arrayList);
        }
        dkh.c(0, this.getClass().getName(), "findAlternativeAnimationSets() : Done Adding [" + arrayList.size() + "] Alternative Sets for State = " + string);
    }

    public boolean a(hb hb2) {
        boolean bl2 = false;
        double d2 = 0.0;
        String string = null;
        bbo bbo2 = this.cBI.bEc();
        bfq bfq2 = null;
        string = hb2.getSetName();
        bfq2 = bbo2.ds(string);
        if (bfq2 != null) {
            d2 = bfq2.getDuration();
            int n2 = hb2.fk();
            if (byg.kp(n2)) {
                dkh.c(0, "SFAnimationCreateDialog", "calculateStateDuration() Shortening state = " + bfq2);
                d2 -= d2 * (double)0.1f;
                if (d2 < 0.0) {
                    dkh.c(5, "SFAnimationCreateDialog", "calculateStateDuration() Duration is too short!!!!!");
                    d2 = bfq2.getDuration();
                }
            }
            bl2 = true;
        } else {
            dkh.c(0, this.getClass().getName(), "calculateStateDuration() : Something Wrong. Set not Found for State: " + string);
        }
        hb2.F((float)d2);
        return bl2;
    }

    public void b(hb hb2) {
        double d2 = 0.0;
        String string = null;
        bbo bbo2 = this.cBI.bEc();
        bfq bfq2 = null;
        string = hb2.getSetName();
        bfq2 = bbo2.ds(string);
        if (bfq2 != null) {
            boolean bl2 = false;
            if (bfq2.Lw() == 1) {
                bl2 = true;
            }
            if (hb2.isPartial() != bl2) {
                dkh.c(4, this.getClass().getSimpleName(), "checkStateType() : State and Set Partial Type to not match for State [" + byg.ku(hb2.fk()) + "]. Setting State to Partial = " + bl2);
                hb2.t(bl2);
            }
        } else {
            dkh.c(4, this.getClass().getName(), "checkStateType() : Something Wrong. Set not Found for State: " + string);
        }
    }

    private void Rk() {
        hb hb2 = this.cCb.bTb();
        if (hb2 != null && hb2 instanceof hb) {
            Object object;
            Object object22;
            hb hb3 = hb2;
            if (hb3.getSetName() == null) {
                String string = byg.ku(hb3.fk());
                JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + string + "] has invalid setname [null]!");
                return;
            }
            List list = this.cBI.bEc().HW();
            boolean bl2 = false;
            for (Object object22 : list) {
                if (!((bfq)object22).Lv().equalsIgnoreCase(hb3.getSetName())) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                object = byg.ku(hb3.fk());
                JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + (String)object + "] refers to non-existing set [" + hb3.getSetName() + "] !");
                return;
            }
            dkh.c(0, this.getClass().getSimpleName(), "playStateButton_ActionPerformed() : Sending AnimationStartMessage!");
            object = this.QT();
            if (object != null) {
                object22 = byg.ku(hb3.fk());
                Float f2 = Float.valueOf(0.0f);
                if (((String)object22).contains("run")) {
                    f2 = Float.valueOf(((zx)object).abm);
                } else if (((String)object22).contains("walk")) {
                    f2 = Float.valueOf(((zx)object).abl);
                } else if (((String)object22).contains("swim")) {
                    f2 = Float.valueOf(((zx)object).abp);
                }
                if (((String)object22).contains("sprint")) {
                    f2 = Float.valueOf(((zx)object).abo);
                }
                if (((String)object22).contains("crouch")) {
                    f2 = Float.valueOf(((zx)object).abk);
                }
                if (((String)object22).contains("backward")) {
                    f2 = Float.valueOf(-f2.floatValue());
                }
                this.cCy.setText(f2.toString());
            }
            object22 = (jgp)this.fx.g(7425);
            ((SFMessageBase)object22).hD(this.cBI.getGUID());
            ((SFMessageBase)object22).l(bvd.cUO);
            ((jgp)object22).jzv = hb3.fk();
            this.fx.a((SFMessageBase)object22);
        } else {
            JOptionPane.showInternalMessageDialog(this, "An AnimationState Must be selected from the list!", "Error: No Selected State", 0);
        }
    }

    private void U(ActionEvent actionEvent) {
        eda eda2;
        acx acx2;
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/distancetimers/");
            object = new fez("xml", "DistanceTimer Templates");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0 && (acx2 = (eda2 = new eda()).hS(((File)object).getName())) != null) {
            this.cBI.c(acx2);
            this.cCq.k(acx2.ms());
            this.cCq.repaint();
            ((fjz)this.cBE.getModel()).aq(acx2.sX());
            this.cBE.revalidate();
        }
    }

    protected void V(ActionEvent actionEvent) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/distancetimers/");
            krn2.addChoosableFileFilter(new fez("xml", "XML Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null && n2 == 0) {
            String string = jtz2.toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveDistanceTimerButton_actionPerformed() : Save DistanceTimer file");
                kah kah2 = new kah();
                kah2.a(this.cBI.bEh(), jtz2);
                this.cBI.bEh().aL(jtz2.getName());
                this.cCq.k(jtz2.getName());
                this.cCq.repaint();
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void W(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/states/");
            object = new fez("xml", "Animation State Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            cqs cqs2 = new cqs();
            cqs2.B(this.cBI.dX());
            jny jny2 = cqs2.fD(((File)object).getName());
            igg igg2 = this.cBI;
            synchronized (igg2) {
                this.cBI.d(jny2);
                this.cCb.bTc().V(jny2.bSQ());
                this.cBI.bEa().aL(((File)object).getName());
                this.cCl.k(this.cBI.bEa().ms());
                this.cCl.repaint();
            }
            this.cCb.revalidate();
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadAnimationStateListButton_actionPerformed() : AnimationStateList is " + jny2);
        }
    }

    protected void X(ActionEvent actionEvent) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        boolean bl2 = this.Rl();
        if (!bl2) {
            // empty if block
        }
        krn krn2 = null;
        int n2 = 0;
        String string = this.cBI.bEa().ms();
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/states/");
            krn2.addChoosableFileFilter(new fez("xml", "XML Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            if (string != null && string.length() > 0) {
                krn2.setSelectedFile(new jtz(string));
            }
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null) {
            object4 = this.cBI.bEa().bSQ();
            object3 = object4.iterator();
            while (object3.hasNext()) {
                object2 = (hb)object3.next();
                this.a((hb)object2);
                if (((hb)object2).fl() == 0.0f) {
                    dkh.c(5, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is 0 for State [" + byg.ku(((hb)object2).fk()) + "], so AnimSet does not exist. Removing State.");
                }
                dkh.c(5, this.getClass().getSimpleName(), "autoSetupMagic() : Duration is [" + ((hb)object2).fl() + "] for State [" + byg.ku(((hb)object2).fk()) + "]");
            }
            if (n2 == 0) {
                object3 = jtz2.toString();
                object2 = ((String)object3).substring(0, hip.igT.length());
                object3 = ((String)object3).substring(hip.igT.length() - 1);
                if (((String)object2).equalsIgnoreCase(hip.igT)) {
                    dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveAnimationStateListButton_actionPerformed() : Save StateList file");
                    object = new igq();
                    ((igq)object).a(this.cBI.bEa(), jtz2);
                    this.cBI.bEa().aL(jtz2.getName());
                    this.cCl.k(this.cBI.bEa().ms());
                    this.cCl.repaint();
                } else {
                    JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
                }
            }
        }
        object4 = new cno();
        object3 = kvs.cgz();
        object2 = this.cBI.bEa().bSQ();
        object = object2.iterator();
        while (object.hasNext()) {
            hb hb2 = (hb)object.next();
            List list = hb2.ft();
            if (list == null || list.isEmpty()) continue;
            String string2 = byg.ku(hb2.fk());
            object3.put(string2, list);
        }
        object = kqo.qR(this.cBI.dX()) + "_effects.xml";
        if (!object3.isEmpty()) {
            ((cno)object4).b((Map)object3, (String)object);
        }
    }

    private boolean Rl() {
        boolean bl2 = true;
        List list = this.cBI.bEa().bSQ();
        for (hb hb2 : list) {
            Object object;
            if (hb2.getSetName() == null) {
                object = byg.ku(hb2.fk());
                dkh.c(5, this.getClass().getSimpleName(), "validateStateMappings() : State [" + (String)object + "] has invalid setname [null]!");
                bl2 = false;
            }
            object = this.cBI.bEc().HW();
            boolean bl3 = false;
            Object object2 = object.iterator();
            while (object2.hasNext()) {
                bfq bfq2 = (bfq)object2.next();
                if (!bfq2.Lv().equalsIgnoreCase(hb2.getSetName())) continue;
                bl3 = true;
                break;
            }
            if (bl3) continue;
            object2 = byg.ku(hb2.fk());
            dkh.c(5, this.getClass().getSimpleName(), "validateStateMappings() : State [" + (String)object2 + "] refers to non-existing set [" + hb2.getSetName() + "] !");
            bl2 = false;
        }
        return bl2;
    }

    private void Y(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/parts/");
            object = new fez("xml", "Animation Part Templates");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            this.ed(((File)object).getName());
        }
    }

    protected void Z(ActionEvent actionEvent) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/parts/");
            krn2.addChoosableFileFilter(new fez("xml", "XML Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null && n2 == 0) {
            String string = jtz2.toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveTransitionButtonButton_actionPerformed() : Save Transition file");
                jgf jgf2 = new jgf();
                jgf2.a(this.cBI.bEi(), jtz2);
                this.cBI.bEi().aL(jtz2.getName());
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    protected void aa(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/transitions/");
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "loadTransitionButtonButton_actionPerformed() : Load Transition");
            iip iip2 = new iip();
            ijv ijv2 = iip2.ah((jtz)object);
            if (ijv2 != null) {
                this.cBI.a(ijv2);
                bbu bbu2 = (bbu)this.cBF.getModel();
                bbu2.F(ijv2.bFA());
                this.cBV.k(ijv2.getName());
                this.cBW.k(ijv2.bFB());
                this.cBW.repaint();
            }
            this.cBF.revalidate();
        }
    }

    protected void ab(ActionEvent actionEvent) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/transitions/");
            krn2.addChoosableFileFilter(new fez("xml", "XML Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null && n2 == 0) {
            String string = jtz2.toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationCreateDialog", "saveTransitionButtonButton_actionPerformed() : Save Transition file");
                kgc kgc2 = new kgc();
                kgc2.a(this.cBI.bDZ(), jtz2);
                this.cBI.bDZ().nL(jtz2.getName());
                this.cBW.k(this.cBI.bDZ().bFB());
                this.cBW.repaint();
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    private void ac(ActionEvent actionEvent) {
        boolean bl2 = false;
        int n2 = JOptionPane.showConfirmDialog(this, "Save All Files?", "Save options", 0, 3);
        if (n2 == 0) {
            bl2 = true;
        }
        krn krn2 = null;
        n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/animation/");
            krn2.addChoosableFileFilter(new fez("xml", "Animation Files"));
            krn2.ec(".xml");
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            throw new haf(exception);
        }
        jtz jtz2 = krn2.lR();
        if (jtz2 != null && n2 == 0) {
            String string = jtz2.toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                jxv jxv2 = new jxv();
                jxv2.a(this.cBI, jtz2, bl2);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    @Override
    public void a(krn krn2, jtz jtz2) {
        SFGUID sFGUID = this.fx.aVL().bk(this.cBI.getGUID());
        dkh.c(0, this.getClass().getName(), "loadFileChooserFile() : Callback from Attachable Item FikleExplorer! NewGUID = " + sFGUID);
        gky gky2 = (gky)this.fx.g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(jtz2.getAbsolutePath());
        gky2.c(sFGUID);
        gky2.kr(true);
        this.fx.a(gky2);
        act.agu = sFGUID;
    }

    private void ef(String string) {
        ehf ehf2;
        String[] stringArray = this.cBI.aiK();
        if (stringArray == null) {
            dkh.c(5, this.getClass().getName(), "showSetFrameInfo() : AnimObject's framenames is null!");
            return;
        }
        Map map2 = this.cBI.bEj();
        if (map2 == null) {
            dkh.c(5, this.getClass().getName(), "showSetFrameInfo() : SetFrameInfoMap is null!");
            return;
        }
        String[] stringArray2 = (String[])map2.get(string);
        if (stringArray2 == null) {
            dkh.c(5, this.getClass().getName(), "showSetFrameInfo() : SetFrameInfoMap does not contain FrameNames for Set [" + string + "]");
            return;
        }
        dkh.c(0, this.getClass().getName(), "showSetFrameInfo() : Frames for Set [" + string + "]");
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2];
            String string3 = "n/a";
            for (int i3 = 0; i3 < stringArray2.length; ++i3) {
                if (!string2.equals(stringArray2[i3])) continue;
                string3 = stringArray2[i3];
                arrayList2.add(string3);
                break;
            }
            ehf2 = new ehf(string2, string3);
            arrayList.add(ehf2);
        }
        if (arrayList2.size() != stringArray2.length) {
            dkh.c(0, this.getClass().getName(), "showSetFrameInfo() : SetFrameNames.length = " + stringArray2.length + ", MappedSetFrameList.size() = " + arrayList2.size());
            ArrayList arrayList3 = kvs.cgy();
            for (int i4 = 0; i4 < stringArray2.length; ++i4) {
                arrayList3.add(stringArray2[i4]);
            }
            arrayList3.removeAll(arrayList2);
            for (String string3 : arrayList3) {
                ehf2 = new ehf("NOT IN REF.POSE", string3);
                arrayList.add(ehf2);
            }
        }
        bep bep2 = new bep(string, arrayList);
        this.fx.aVC().add(bep2);
        bep2.setVisible(true);
    }

    public void a(SFAnimationCreationStatesTemplateMapper sFAnimationCreationStatesTemplateMapper) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFAnimationCreationStatesTemplateMapper.class);
        String string = xStream.toXML(sFAnimationCreationStatesTemplateMapper);
        Document document = jqv.pM(string);
        String string2 = hip.igT + "xml-files/worldbuilder/animation_statemapping.xml";
        gbw.b(document, new jtz(string2));
    }

    public SFAnimationCreationStatesTemplateMapper Rm() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFAnimationCreationStatesTemplateMapper.class);
        String string = hip.igT + "xml-files/worldbuilder/animation_statemapping.xml";
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = kqo.qH(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        assert (string2.length() > 0);
        Object object = xStream.fromXML(string2);
        assert (object instanceof SFAnimationCreationStatesTemplateMapper);
        return (SFAnimationCreationStatesTemplateMapper)object;
    }

    static /* synthetic */ void a(bkz bkz2, ActionEvent actionEvent) {
        bkz2.ac(actionEvent);
    }

    static /* synthetic */ void a(bkz bkz2) {
        bkz2.Rg();
    }

    static /* synthetic */ SFVector3 b(bkz bkz2) {
        return bkz2.cCt;
    }

    static /* synthetic */ igg c(bkz bkz2) {
        return bkz2.cBI;
    }

    static /* synthetic */ jei d(bkz bkz2) {
        return bkz2.cCu;
    }

    static /* synthetic */ SFGUID a(bkz bkz2, SFGUID sFGUID) {
        bkz2.cCv = sFGUID;
        return bkz2.cCv;
    }

    static /* synthetic */ void e(bkz bkz2) {
        bkz2.Rk();
    }

    static /* synthetic */ void b(bkz bkz2, ActionEvent actionEvent) {
        bkz2.S(actionEvent);
    }

    static /* synthetic */ void c(bkz bkz2, ActionEvent actionEvent) {
        bkz2.T(actionEvent);
    }

    static /* synthetic */ String f(bkz bkz2) {
        return bkz2.Ri();
    }

    static /* synthetic */ void a(bkz bkz2, String string) {
        bkz2.ee(string);
    }

    static /* synthetic */ void g(bkz bkz2) {
        bkz2.Rj();
    }

    static /* synthetic */ frh h(bkz bkz2) {
        return bkz2.fx;
    }

    static /* synthetic */ void i(bkz bkz2) {
        bkz2.QX();
    }

    static /* synthetic */ void d(bkz bkz2, ActionEvent actionEvent) {
        bkz2.W(actionEvent);
    }

    static /* synthetic */ SFGUID j(bkz bkz2) {
        return bkz2.cCv;
    }

    static /* synthetic */ JTextField k(bkz bkz2) {
        return bkz2.cCy;
    }

    static /* synthetic */ SFVector3 a(bkz bkz2, SFVector3 sFVector3) {
        bkz2.cCt = sFVector3;
        return bkz2.cCt;
    }

    static /* synthetic */ jei a(bkz bkz2, jei jei2) {
        bkz2.cCu = jei2;
        return bkz2.cCu;
    }

    static /* synthetic */ void l(bkz bkz2) {
        bkz2.QU();
    }

    static /* synthetic */ JCheckBox m(bkz bkz2) {
        return bkz2.cCo;
    }

    static /* synthetic */ void e(bkz bkz2, ActionEvent actionEvent) {
        bkz2.Y(actionEvent);
    }

    static /* synthetic */ void f(bkz bkz2, ActionEvent actionEvent) {
        bkz2.U(actionEvent);
    }

    static /* synthetic */ kws n(bkz bkz2) {
        return bkz2.cBF;
    }

    static /* synthetic */ sq o(bkz bkz2) {
        return bkz2.cBK;
    }

    static /* synthetic */ jof p(bkz bkz2) {
        return bkz2.cCb;
    }

    static /* synthetic */ hji q(bkz bkz2) {
        return bkz2.cBD;
    }

    static /* synthetic */ lpf r(bkz bkz2) {
        return bkz2.cBM;
    }

    static /* synthetic */ lpf s(bkz bkz2) {
        return bkz2.cBN;
    }

    static /* synthetic */ JTable t(bkz bkz2) {
        return bkz2.cBE;
    }

    static /* synthetic */ bmx u(bkz bkz2) {
        return bkz2.cBL;
    }

    static /* synthetic */ kws v(bkz bkz2) {
        return bkz2.cBG;
    }

    static /* synthetic */ jeu w(bkz bkz2) {
        return bkz2.cBJ;
    }

    static /* synthetic */ void b(bkz bkz2, String string) {
        bkz2.ef(string);
    }
}

