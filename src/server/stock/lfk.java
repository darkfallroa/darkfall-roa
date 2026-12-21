// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

public class lfk
extends dqj
implements ent {
    ekp kXk = new ekp();
    private Dimension dP = new Dimension(450, 650);
    private dwq kXl;
    private dwq kXm;
    private dwq kXn;
    private dwq kXo;
    private dwq kXp;
    private dwq kXq;
    private dwq kXr;
    private dwq kXs;
    private dwq kXt;
    private dwq kXu;
    private dwq kXv;
    private dwq kXw;
    private dwq kXx;
    private dwq kXy;
    private JButton kXz = new JButton("Do file-dump");
    private jtz[] kXA = null;
    private String kXB = ".\\dump\\dfdata\\";
    private String bbC = "engine-files.xml";
    private cj kXC = new cj("Target Directory", this.kXB);
    private cj kXD = new cj("Engine SFFile list", this.bbC);
    private JProgressBar kXE;
    private ahe aMO;

    public lfk(jtz[] jtzArray) {
        super(false);
        this.kXA = jtzArray;
        this.setClosable(true);
        this.setTitle("SFFile Dump Config");
        this.bX();
        this.setPreferredSize(this.dP);
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.add(this.kXC);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        this.bbC = hip.igT + "worldbuilder/dump-lists/" + this.bbC;
        this.kXD = new cj("Engine SFFile list", this.bbC);
        jPanel.add(this.kXD);
        jPanel.add(jPanel3);
        this.kXl = new dwq("Copy Mesh Files", this.kXk.aDS(), false);
        this.kXl.setToolTipText("Will copy Mesh files, if checked");
        jPanel.add(this.kXl);
        this.kXm = new dwq("Copy XML Files", this.kXk.aDU(), false);
        this.kXm.setToolTipText("Will copy XML files, if checked");
        jPanel.add(this.kXm);
        this.kXn = new dwq("Copy Texture Files", this.kXk.aDT(), false);
        this.kXn.setToolTipText("Will copy Texture files, if checked");
        jPanel.add(this.kXn);
        this.kXo = new dwq("Copy Collision Files", this.kXk.aDQ(), false);
        this.kXo.setToolTipText("Will copy Collision files, if checked");
        jPanel.add(this.kXo);
        this.kXy = new dwq("Copy terrain extra files", this.kXk.aEd(), false);
        this.kXy.setToolTipText("Copies extra files for terrain meshes (detailtextures & veg), if checked");
        jPanel.add(this.kXy);
        this.kXp = new dwq("Copy Extra Files", this.kXk.aDR(), false);
        this.kXp.setToolTipText("Will copy Extra files (Planet,Hemisphere,..), if checked");
        jPanel.add(this.kXp);
        this.kXq = new dwq("Copy Shader Files", this.kXk.aDW(), false);
        this.kXq.setToolTipText("Will copy Shader files, if checked");
        jPanel.add(this.kXq);
        this.kXr = new dwq("Copy all Shader Files", this.kXk.aDV(), false);
        this.kXr.setToolTipText("Will copy ALL the shader files, if checked");
        jPanel.add(this.kXr);
        this.kXs = new dwq("Copy all GameLogic Files", this.kXk.aDX(), false);
        this.kXs.setToolTipText("Will copy ALL the GameLogic files, if checked");
        jPanel.add(this.kXs);
        this.kXt = new dwq("Create All data Directories", this.kXk.aDY(), false);
        this.kXt.setToolTipText("Will all create data directories, if checked");
        jPanel.add(this.kXt);
        this.kXu = new dwq("Copy all GUI Files", this.kXk.aDZ(), false);
        this.kXu.setToolTipText("Will copy ALL the GUI files, if checked");
        jPanel.add(this.kXu);
        this.kXv = new dwq("Copy all Engine Files", this.kXk.aEa(), false);
        this.kXv.setToolTipText("Will copy ALL the Engine files defined in the \"engine-file.xml\" file, if checked");
        jPanel.add(this.kXv);
        this.kXw = new dwq("Copy all Vegetation Files", this.kXk.aEc(), false);
        this.kXw.setToolTipText("Will copy ALL the Vegetation files, if checked");
        jPanel.add(this.kXw);
        this.kXx = new dwq("Copy all Shadow Files", this.kXk.aEb(), false);
        this.kXx.setToolTipText("Will copy ALL the Shadow files, if checked");
        jPanel.add(this.kXx);
        this.kXz.addActionListener(new cob(this));
        jPanel.add(this.kXz);
        this.kXE = new JProgressBar(0, 500);
        jPanel2.add(this.kXE);
        this.ezQ.add((Component)jPanel, "Center");
        this.ezQ.add((Component)jPanel2, "South");
    }

    protected void ckQ() {
    }

    @Override
    public void a(int n2, int n3, String string) {
        com com2 = new com(this, n3, n2);
        SwingUtilities.invokeLater(com2);
    }

    protected void ckR() {
        int n2;
        Serializable serializable;
        int n3;
        if (this.kXl.hasChanged()) {
            this.kXk.hb(this.kXl.awL());
        }
        if (this.kXs.hasChanged()) {
            this.kXk.hg(this.kXs.awL());
        }
        if (this.kXu.hasChanged()) {
            this.kXk.hi(this.kXu.awL());
        }
        if (this.kXr.hasChanged()) {
            this.kXk.he(this.kXr.awL());
        }
        if (this.kXo.hasChanged()) {
            this.kXk.gZ(this.kXo.awL());
        }
        if (this.kXp.hasChanged()) {
            this.kXk.ha(this.kXp.awL());
        }
        if (this.kXq.hasChanged()) {
            this.kXk.hf(this.kXq.awL());
        }
        if (this.kXn.hasChanged()) {
            this.kXk.hc(this.kXn.awL());
        }
        if (this.kXm.hasChanged()) {
            this.kXk.hd(this.kXm.awL());
        }
        if (this.kXt.hasChanged()) {
            this.kXk.hh(this.kXt.awL());
        }
        if (this.kXv.hasChanged()) {
            this.kXk.hj(this.kXv.awL());
        }
        if (this.kXw.hasChanged()) {
            this.kXk.hl(this.kXw.awL());
        }
        if (this.kXx.hasChanged()) {
            this.kXk.hk(this.kXx.awL());
        }
        if (this.kXy.hasChanged()) {
            this.kXk.hm(this.kXy.awL());
        }
        if ((n3 = JOptionPane.showConfirmDialog(this, "Remove existing files from Target dump Area?")) == 2) {
            return;
        }
        if (n3 == 0 && ((File)(serializable = new jtz(this.kXB))).exists()) {
            kqo.e((jtz)serializable, true);
        }
        serializable = kvs.cgy();
        for (n2 = 0; n2 < this.kXA.length; ++n2) {
            serializable.add(this.kXA[n2]);
        }
        n2 = serializable.size();
        this.kXE.setString("Copying files..");
        this.kXE.setStringPainted(true);
        this.kXE.setMinimum(0);
        this.kXE.setMaximum(n2);
        List list = Collections.unmodifiableList(serializable);
        String string = this.kXB;
        this.kXz.setEnabled(false);
        this.aMO = new coo(this, list, string);
        this.aMO.start();
    }

    private Object a(List list, String string) {
        atb atb2 = new atb();
        atb2.a(list, string, this.kXk, this);
        JOptionPane.showMessageDialog(this, "Files Dumped to: " + string);
        this.dispose();
        return "done";
    }

    static /* synthetic */ JProgressBar a(lfk lfk2) {
        return lfk2.kXE;
    }

    static /* synthetic */ Object a(lfk lfk2, List list, String string) {
        return lfk2.a(list, string);
    }

    static /* synthetic */ JButton b(lfk lfk2) {
        return lfk2.kXz;
    }
}

