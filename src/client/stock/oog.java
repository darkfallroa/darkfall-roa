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
import spenefett.util.SFDarkfallConfig;

public class oog
extends nzd
implements lqr {
    lrh bxun = new lrh();
    private Dimension bwny = new Dimension(450, 650);
    private nyc bxuo;
    private nyc bxup;
    private nyc bxuq;
    private nyc bxur;
    private nyc bxus;
    private nyc bxut;
    private nyc bxuu;
    private nyc bxuv;
    private nyc bxuw;
    private nyc bxux;
    private nyc bxuy;
    private nyc bxuz;
    private nyc bxva;
    private nyc bxvb;
    JButton bxvc = new JButton("Do file-dump");
    private lqo[] bxvd = null;
    private String bxve = ".\\dump\\dfdata\\";
    private String bell = "engine-files.xml";
    private nyf bxvf = new nyf("Target Directory", this.bxve);
    private nyf bxvg = new nyf("Engine SFFile list", this.bell);
    JProgressBar bxvh;
    private nvb bwji;

    public oog(lqo[] lqoArray) {
        super(false);
        this.bxvd = lqoArray;
        this.setClosable(true);
        this.setTitle("SFFile Dump Config");
        this.tge();
        this.setPreferredSize(this.bwny);
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel();
        JPanel jPanel2 = new JPanel(new BorderLayout());
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.add(this.bxvf);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        this.bell = SFDarkfallConfig.bprh + "worldbuilder/dump-lists/" + this.bell;
        this.bxvg = new nyf("Engine SFFile list", this.bell);
        jPanel.add(this.bxvg);
        jPanel.add(jPanel3);
        this.bxuo = new nyc("Copy Mesh Files", this.bxun.qmr(), false);
        this.bxuo.setToolTipText("Will copy Mesh files, if checked");
        jPanel.add(this.bxuo);
        this.bxup = new nyc("Copy XML Files", this.bxun.qmt(), false);
        this.bxup.setToolTipText("Will copy XML files, if checked");
        jPanel.add(this.bxup);
        this.bxuq = new nyc("Copy Texture Files", this.bxun.qms(), false);
        this.bxuq.setToolTipText("Will copy Texture files, if checked");
        jPanel.add(this.bxuq);
        this.bxur = new nyc("Copy Collision Files", this.bxun.qmp(), false);
        this.bxur.setToolTipText("Will copy Collision files, if checked");
        jPanel.add(this.bxur);
        this.bxvb = new nyc("Copy terrain extra files", this.bxun.qnc(), false);
        this.bxvb.setToolTipText("Copies extra files for terrain meshes (detailtextures & veg), if checked");
        jPanel.add(this.bxvb);
        this.bxus = new nyc("Copy Extra Files", this.bxun.qmq(), false);
        this.bxus.setToolTipText("Will copy Extra files (Planet,Hemisphere,..), if checked");
        jPanel.add(this.bxus);
        this.bxut = new nyc("Copy Shader Files", this.bxun.qmv(), false);
        this.bxut.setToolTipText("Will copy Shader files, if checked");
        jPanel.add(this.bxut);
        this.bxuu = new nyc("Copy all Shader Files", this.bxun.qmu(), false);
        this.bxuu.setToolTipText("Will copy ALL the shader files, if checked");
        jPanel.add(this.bxuu);
        this.bxuv = new nyc("Copy all GameLogic Files", this.bxun.qmw(), false);
        this.bxuv.setToolTipText("Will copy ALL the GameLogic files, if checked");
        jPanel.add(this.bxuv);
        this.bxuw = new nyc("Create All data Directories", this.bxun.qmx(), false);
        this.bxuw.setToolTipText("Will all create data directories, if checked");
        jPanel.add(this.bxuw);
        this.bxux = new nyc("Copy all GUI Files", this.bxun.qmy(), false);
        this.bxux.setToolTipText("Will copy ALL the GUI files, if checked");
        jPanel.add(this.bxux);
        this.bxuy = new nyc("Copy all Engine Files", this.bxun.qmz(), false);
        this.bxuy.setToolTipText("Will copy ALL the Engine files defined in the \"engine-file.xml\" file, if checked");
        jPanel.add(this.bxuy);
        this.bxuz = new nyc("Copy all Vegetation Files", this.bxun.qnb(), false);
        this.bxuz.setToolTipText("Will copy ALL the Vegetation files, if checked");
        jPanel.add(this.bxuz);
        this.bxva = new nyc("Copy all Shadow Files", this.bxun.qna(), false);
        this.bxva.setToolTipText("Will copy ALL the Shadow files, if checked");
        jPanel.add(this.bxva);
        this.bxvc.addActionListener(new ooh(this));
        jPanel.add(this.bxvc);
        this.bxvh = new JProgressBar(0, 500);
        jPanel2.add(this.bxvh);
        this.bwhv.add((Component)jPanel, "Center");
        this.bwhv.add((Component)jPanel2, "South");
    }

    protected void top() {
    }

    @Override
    public void aag(int n, int n2, String string) {
        ooi ooi2 = new ooi(this, n2, n);
        SwingUtilities.invokeLater(ooi2);
    }

    protected void toq() {
        int n;
        Serializable serializable;
        int n2;
        if (this.bxuo.nbh()) {
            this.bxun.biq(this.bxuo.tfp());
        }
        if (this.bxuv.nbh()) {
            this.bxun.biv(this.bxuv.tfp());
        }
        if (this.bxux.nbh()) {
            this.bxun.bix(this.bxux.tfp());
        }
        if (this.bxuu.nbh()) {
            this.bxun.bit(this.bxuu.tfp());
        }
        if (this.bxur.nbh()) {
            this.bxun.bio(this.bxur.tfp());
        }
        if (this.bxus.nbh()) {
            this.bxun.bip(this.bxus.tfp());
        }
        if (this.bxut.nbh()) {
            this.bxun.biu(this.bxut.tfp());
        }
        if (this.bxuq.nbh()) {
            this.bxun.bir(this.bxuq.tfp());
        }
        if (this.bxup.nbh()) {
            this.bxun.bis(this.bxup.tfp());
        }
        if (this.bxuw.nbh()) {
            this.bxun.biw(this.bxuw.tfp());
        }
        if (this.bxuy.nbh()) {
            this.bxun.biy(this.bxuy.tfp());
        }
        if (this.bxuz.nbh()) {
            this.bxun.bja(this.bxuz.tfp());
        }
        if (this.bxva.nbh()) {
            this.bxun.biz(this.bxva.tfp());
        }
        if (this.bxvb.nbh()) {
            this.bxun.bjb(this.bxvb.tfp());
        }
        if ((n2 = JOptionPane.showConfirmDialog(this, "Remove existing files from Target dump Area?")) == 2) {
            return;
        }
        if (n2 == 0 && ((File)(serializable = new lqo(this.bxve))).exists()) {
            lqq.aaa((lqo)serializable, true);
        }
        serializable = ner.rzj();
        for (n = 0; n < this.bxvd.length; ++n) {
            serializable.add(this.bxvd[n]);
        }
        n = serializable.size();
        this.bxvh.setString("Copying files..");
        this.bxvh.setStringPainted(true);
        this.bxvh.setMinimum(0);
        this.bxvh.setMaximum(n);
        List list = Collections.unmodifiableList(serializable);
        String string = this.bxve;
        this.bxvc.setEnabled(false);
        this.bwji = new ooj(this, list, string);
        this.bwji.bmb();
    }

    Object aaf(List list, String string) {
        lrg lrg2 = new lrg();
        lrg2.aaa(list, string, this.bxun, this);
        JOptionPane.showMessageDialog(this, "Files Dumped to: " + string);
        this.dispose();
        return "done";
    }
}

