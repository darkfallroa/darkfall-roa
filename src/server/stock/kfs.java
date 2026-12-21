// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileFilter;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class kfs
extends dqj
implements cfj {
    private frh fx = null;
    private kof dxE = null;
    private Dimension cnB = new Dimension(600, 300);
    private dqc amx;
    private SFGUID AttachPointRelationGUID;
    private gzz kpA = new gzz("GUID", "n/a");
    private SFGUID dxG = null;
    private JButton kpB = new JButton("Get GUID");
    private JButton kpC = new JButton("Load");
    private JButton kpD = new JButton("AttachPoint Edit Mode");
    private dwq kpE;
    private cj kpF = new cj("FrameName", "n/a", false);
    private jzu jyF = null;
    private jzu Zk = null;
    private JButton kpG = new JButton("Change");
    private JButton kpH = new JButton("Attach");
    private JButton kpI = new JButton("Detach");

    public kfs(kof kof2, dqc dqc2) {
        this.dxE = kof2;
        this.amx = dqc2;
        if (this.aiI()) {
            this.amx.cj(0);
        }
        assert (this.dxE != null) : "AnimationObject is null!";
        assert (this.amx != null) : "AttachPoint is null!";
        this.setTitle("Properties for attachpoint: " + this.amx.getName());
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(false);
        this.bX();
        this.pack();
    }

    public kfs(dqc dqc2) {
        this.amx = dqc2;
        if (this.aiI()) {
            this.amx.cj(0);
        }
        assert (this.amx != null) : "AttachPoint is null!";
        this.setTitle("Properties for attachpoint: " + this.amx.getName());
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(false);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        JPanel jPanel5 = new JPanel(new FlowLayout());
        jPanel5.setBorder(BorderFactory.createTitledBorder("Animated object attachpoint info"));
        this.kpE = new dwq("Attach To Bone", true, false);
        jPanel5.add(this.kpE);
        this.kpE.addChangeListener(new apk(this));
        this.kpF.k(this.amx.oo());
        jPanel5.add(this.kpF);
        this.kpG.addActionListener(new apj(this));
        jPanel5.add(this.kpG);
        if (!this.aiI()) {
            this.kpG.setEnabled(false);
        }
        jPanel4.add(jPanel5);
        JPanel jPanel6 = new JPanel();
        jPanel6.setLayout(new BoxLayout(jPanel6, 1));
        this.Zk = new jzu("Rotation", this.amx.getRotation(), false);
        jPanel6.add(this.Zk);
        this.jyF = new jzu("Translation", this.amx.kD(), false);
        jPanel6.add(this.jyF);
        jPanel2.add(jPanel6);
        jPanel3.setBorder(BorderFactory.createTitledBorder("For AttachPoint Testing"));
        String string = null;
        string = this.dxG != null ? this.dxG.toOutString() : "n/a";
        this.kpA.k(string);
        jPanel3.add(this.kpA);
        this.kpC.addActionListener(new apq(this));
        jPanel3.add(this.kpC);
        this.kpB.addActionListener(new apo(this));
        jPanel3.add(this.kpB);
        this.kpH.addActionListener(new apu(this));
        jPanel3.add(this.kpH);
        this.kpI.addActionListener(new apr(this));
        jPanel3.add(this.kpI);
        this.kpD.addActionListener(new apg(this));
        jPanel3.add(this.kpD);
        jPanel.add((Component)jPanel4, "North");
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.ezQ.add(jPanel);
    }

    protected void nj(boolean bl2) {
        if (this.aiI()) {
            this.kpG.setEnabled(bl2);
            if (bl2) {
                dkh.c(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Anim2Mesh");
                this.amx.cj(0);
            } else {
                this.amx.cj(1);
                dkh.c(0, this.getClass().getName(), "applyAttachToBoneCheckboxChange() : Setting Mesh2Mesh");
            }
        } else {
            this.kpG.setEnabled(false);
            this.amx.cj(1);
        }
    }

    private void bSH() {
        if (!this.aiI()) {
            JOptionPane.showInternalMessageDialog(this, "The object is not an animatedObject!");
            return;
        }
        Object object = JOptionPane.showInputDialog(this, "Select Bone", "Choose new Bone", -1, null, ((igg)this.dxE).aiK(), this.amx.oo());
        if (object != null) {
            this.amx.bd((String)object);
            this.kpF.k((String)object);
        }
    }

    private void cW(ActionEvent actionEvent) {
        this.dxG = this.fx.aVD();
        if (this.dxG != null) {
            this.kpA.k(this.dxG.toString());
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void bZu() {
        this.dxG = this.fx.aVD();
        if (this.dxG != null) {
            act.agq = SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT;
            act.aha = this.amx;
            if (this.dxE instanceof bdf) {
                act.ahc = ((bdf)this.dxE).getPosition();
            } else if (this.dxE instanceof izh) {
                act.ahc = ((izh)this.dxE).getPosition();
            } else {
                dkh.c(5, "SFAttachPointEditDialog", "setAttachPointEditModeButton_ActionPerformed() Invalid objecttype provided: " + this.dxE.getClass().getName());
            }
            act.ahb = this.AttachPointRelationGUID;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void cX(ActionEvent actionEvent) {
        String string = hip.igT + "xml/" + "waw";
        FileFilter[] fileFilterArray = new FileFilter[1];
        fez fez2 = new fez("xml", "XML Files");
        fileFilterArray[0] = fez2;
        dbg dbg2 = new dbg(this.fx.aVC(), string, fileFilterArray, true);
        dbg2.a(this.fx);
        dbg2.a(this);
        this.fx.aVC().add(dbg2);
        dbg2.setVisible(true);
    }

    @Override
    public void a(krn krn2, jtz jtz2) {
        if (jtz2 == null) {
            dkh.c(5, this.getClass().getName(), "loadFileChooserFile() : The SFFile is null!");
            return;
        }
        SFGUID sFGUID = this.fx.aVL().bk(this.dxE.getGUID());
        dkh.c(0, this.getClass().getName(), "loadFileChooserFile() : Callback from Attachable Item FikleExplorer! NewGUID = " + sFGUID);
        gky gky2 = (gky)this.fx.g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(jtz2.getAbsolutePath());
        gky2.c(sFGUID);
        gky2.kr(false);
        this.fx.a(gky2);
        act.agu = sFGUID;
    }

    private void abA() {
        if (this.dxG == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        if (this.AttachPointRelationGUID != null) {
            JOptionPane.showInternalMessageDialog(this, "Item already attached to this Attachpoint!", "Error: Could not Attach Item", 0);
            return;
        }
        if (!this.dxG.equals(this.dxE.getGUID())) {
            this.AttachPointRelationGUID = this.fx.DT();
            vi vi2 = (vi)this.fx.g(4112);
            if (this.amx.ou() == 0) {
                vi2.ci(5);
            } else if (this.amx.ou() == 1) {
                vi2.ci(64);
                vi2.ad(true);
            } else assert (false);
            vi2.hD(this.dxE.getGUID());
            vi2.l(bvd.cUO);
            vi2.aq(this.dxE.getGUID());
            vi2.ap(this.dxG);
            vi2.setAttachPointName("");
            vi2.bd(this.amx.oo());
            vi2.setRotation(this.amx.getRotation());
            vi2.s(this.amx.kD());
            vi2.G(this.AttachPointRelationGUID);
            vi2.cj(this.amx.ou());
            this.fx.a(vi2);
        } else {
            dkh.c(4, this.getClass().getName(), "attachItemButton_ActionPerformed() : Could not Attach Item. ");
        }
    }

    private void bZv() {
        if (this.AttachPointRelationGUID == null) {
            dkh.c(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached!");
            JOptionPane.showMessageDialog(this, "Nothing attached!");
            return;
        }
        if (this.dxG != null && !this.dxG.equals(this.dxE.getGUID())) {
            vi vi2 = (vi)this.fx.g(4112);
            if (this.amx.ou() == 0) {
                vi2.ci(2);
            } else if (this.amx.ou() == 1) {
                vi2.ci(1);
            } else assert (false);
            vi2.hD(this.dxE.getGUID());
            vi2.l(bvd.cUO);
            vi2.aq(this.dxE.getGUID());
            vi2.ap(this.dxG);
            vi2.setAttachPointName("");
            vi2.bd(this.amx.oo());
            vi2.setRotation(new SFVector3());
            vi2.s(new SFVector3());
            vi2.G(this.AttachPointRelationGUID);
            vi2.cj(this.amx.ou());
            this.fx.a(vi2);
            this.AttachPointRelationGUID = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private boolean aiI() {
        return this.dxE instanceof igg;
    }

    public final void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ dwq a(kfs kfs2) {
        return kfs2.kpE;
    }

    static /* synthetic */ void b(kfs kfs2) {
        kfs2.bSH();
    }

    static /* synthetic */ void a(kfs kfs2, ActionEvent actionEvent) {
        kfs2.cX(actionEvent);
    }

    static /* synthetic */ void b(kfs kfs2, ActionEvent actionEvent) {
        kfs2.cW(actionEvent);
    }

    static /* synthetic */ void c(kfs kfs2) {
        kfs2.abA();
    }

    static /* synthetic */ void d(kfs kfs2) {
        kfs2.bZv();
    }

    static /* synthetic */ void e(kfs kfs2) {
        kfs2.bZu();
    }
}

