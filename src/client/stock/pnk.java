// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class pnk
extends nzd
implements ActionListener {
    duw znh = null;
    nvt bwdk = null;
    private nym cafv = null;
    nyf catk;
    private JPanel cafz = null;
    private nxx caga = null;
    private JPanel cagb = null;
    private JButton catl = new JButton("Change ResourceType");
    private JButton cyty = new JButton("X +90");
    private JButton cytz = new JButton("Y +90");
    private JButton cyua = new JButton("Z +90");
    private nyo cagd = null;
    private nyo bxee = null;
    private JButton catm = new JButton("Change Mesh Tint Color");

    public pnk(duw duw2) {
        this.znh = duw2;
        this.setTitle("Object GUID " + String.valueOf(this.znh.getGUID()));
        this.setPreferredSize(new Dimension(550, 280));
        this.setClosable(true);
        this.tyt();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tyt() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        this.aaj(jPanel);
        this.bwhv.add(jPanel);
    }

    private void aaj(JPanel jPanel) {
        Object var2_2 = null;
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel.add(jPanel2);
        nyf nyf2 = new nyf("ObjectType", bbi.aqq(this.znh.getObjectType()), false);
        jPanel2.add(nyf2);
        int n = this.znh.getResourceType();
        this.catk = new nyf("ResourceType", "not set", false);
        this.eds(n);
        jPanel2.add(this.catk);
        this.catl.addActionListener(new pnl(this));
        jPanel2.add(this.catl);
        nyf nyf3 = new nyf("XML SFFile:", this.znh.getObjectDescriptionFilename(), false);
        jPanel.add(nyf3);
        this.cagd = new nyo("Position", this.znh.getPosition(), false);
        jPanel.add(this.cagd);
        this.bxee = new nyo("Rotation", this.znh.cob(), false);
        jPanel.add(this.bxee);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel3.add(new JLabel("Rotate 90 deg (radians: PI/2):"));
        this.cyty.addActionListener(new pnm(this));
        this.cytz.addActionListener(new spm(this));
        this.cyua.addActionListener(new spn(this));
        jPanel3.add(this.cyty);
        jPanel3.add(this.cytz);
        jPanel3.add(this.cyua);
        jPanel.add(jPanel3);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel.add(jPanel4);
        this.catm.addActionListener(new spo(this));
        jPanel4.add(this.catm);
    }

    public void eds(int n) {
        this.znh.aai(n);
        if (n == 0) {
            this.catk.bvb("not set");
        } else {
            this.catk.bvb(SFGamelogicInfo.sby().dww(n));
        }
        this.catk.revalidate();
    }

    void fsr(int n) {
        SFVector3 sFVector3 = this.bxee.lhw();
        float f = 1.5707964f;
        if (n == 0) {
            sFVector3.setX(pnk.bhk(sFVector3.getX() + f));
        } else if (n == 1) {
            sFVector3.setY(pnk.bhk(sFVector3.getY() + f));
        } else {
            sFVector3.setZ(pnk.bhk(sFVector3.getZ() + f));
        }
        this.bxee.ahg(sFVector3);
        this.znh.aab(sFVector3);
        gda gda2 = (gda)this.bwdk.aac(1025);
        gda2.bfa(this.znh.getGUID());
        gda2.setPosition(this.cagd.lhw());
        gda2.setRotation(new nir(sFVector3));
        gda2.cqj(8);
        this.bwdk.aaa(gda2);
        nhv.aav(0, this.getClass().getName(), "rotateQuarterTurn() axis=" + n + " New Rot: " + String.valueOf(sFVector3));
    }

    private static float bhk(float f) {
        return (float)Math.atan2(Math.sin(f), Math.cos(f));
    }

    @Override
    protected void tgg() {
        gda gda2;
        boolean bl = false;
        if (this.cagd.nbh()) {
            gda2 = (gda)this.bwdk.aac(1025);
            gda2.bfa(this.znh.getGUID());
            gda2.setPosition(this.cagd.lhw());
            gda2.setRotation(new nir(this.bxee.lhw()));
            gda2.cqj(8);
            this.bwdk.aaa(gda2);
            this.znh.setPosition(this.cagd.lhw());
            nhv.aav(0, this.getClass().getName(), "Object Position has changed! New Pos: " + String.valueOf(this.cagd.lhw()));
        }
        if (this.bxee.nbh()) {
            gda2 = (gda)this.bwdk.aac(1025);
            gda2.bfa(this.znh.getGUID());
            gda2.setPosition(this.cagd.lhw());
            gda2.setRotation(new nir(this.bxee.lhw()));
            gda2.cqj(8);
            this.bwdk.aaa(gda2);
            this.znh.aab(this.bxee.lhw());
            nhv.aav(0, this.getClass().getName(), "Object Rotation has changed! New Rot: " + String.valueOf(this.bxee.lhw()));
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }
}

