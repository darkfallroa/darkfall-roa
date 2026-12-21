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
import javax.swing.JPanel;

public class fdw
extends dqj
implements ActionListener {
    private izh dzH = null;
    private frh fx = null;
    private gzz Zb = null;
    cj fXV;
    private JPanel Zf = null;
    private lpf Zg = null;
    private JPanel Zh = null;
    private JButton fXW = new JButton("Change ResourceType");
    private jzu Zj = null;
    private jzu Zk = null;
    private JButton fXX = new JButton("Change Mesh Tint Color");

    public fdw(izh izh2) {
        this.dzH = izh2;
        this.setTitle("Object GUID " + this.dzH.getGUID());
        this.setPreferredSize(new Dimension(550, 280));
        this.setClosable(true);
        this.qw();
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void qw() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        this.b(jPanel);
        this.ezQ.add(jPanel);
    }

    private void b(JPanel jPanel) {
        Object var2_2 = null;
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel.add(jPanel2);
        cj cj2 = new cj("ObjectType", kiv.hC(this.dzH.getObjectType()), false);
        jPanel2.add(cj2);
        int n2 = this.dzH.br();
        this.fXV = new cj("ResourceType", "not set", false);
        this.sI(n2);
        jPanel2.add(this.fXV);
        this.fXW.addActionListener(new dir(this));
        jPanel2.add(this.fXW);
        cj cj3 = new cj("XML SFFile:", this.dzH.getObjectDescriptionFilename(), false);
        jPanel.add(cj3);
        this.Zj = new jzu("Position", this.dzH.getPosition(), false);
        jPanel.add(this.Zj);
        this.Zk = new jzu("Rotation", this.dzH.uX(), false);
        jPanel.add(this.Zk);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        jPanel.add(jPanel3);
        this.fXX.addActionListener(new dip(this));
        jPanel3.add(this.fXX);
    }

    public void sI(int n2) {
        this.dzH.S(n2);
        if (n2 == 0) {
            this.fXV.k("not set");
        } else {
            this.fXV.k(hsj.bvJ().getName(n2));
        }
        this.fXV.revalidate();
    }

    @Override
    protected void qx() {
        enl enl2;
        boolean bl2 = false;
        if (this.Zj.hasChanged()) {
            enl2 = (enl)this.fx.g(1025);
            enl2.hD(this.dzH.getGUID());
            enl2.setPosition(this.Zj.aaq());
            enl2.setRotation(new jei(this.Zk.aaq()));
            enl2.qT(8);
            this.fx.a(enl2);
            dkh.c(0, this.getClass().getName(), "Object Position has changed! New Pos: " + this.Zj.aaq());
        }
        if (this.Zk.hasChanged()) {
            enl2 = (enl)this.fx.g(1025);
            enl2.hD(this.dzH.getGUID());
            enl2.setPosition(this.Zj.aaq());
            enl2.setRotation(new jei(this.Zk.aaq()));
            enl2.qT(32);
            this.fx.a(enl2);
            dkh.c(0, this.getClass().getName(), "Object Rotation has changed! New Pos: " + this.Zj.aaq());
        }
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    static /* synthetic */ frh a(fdw fdw2) {
        return fdw2.fx;
    }

    static /* synthetic */ izh b(fdw fdw2) {
        return fdw2.dzH;
    }
}

