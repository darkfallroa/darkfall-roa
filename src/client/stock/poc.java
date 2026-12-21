// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class poc
extends nzd {
    private nvt bwdk = null;
    nzt cauv = null;
    private nym cauw = null;
    private nyo caux = null;
    private nyo cauy = null;
    nzt cauz = null;
    nzt cava = null;
    private nyo cavb = null;
    private nyo cavc = null;
    private nyc cavd = null;
    private nyc cave = null;
    private nyf cavf = null;
    nyi cavg = null;
    nwe cavh = null;
    private dvq axu = null;
    private nyo cavi = null;
    private JButton cavj = null;
    private float cavk = 628.31854f;
    private Dimension bwny = new Dimension(800, 400);

    public poc(dvq dvq2) {
        assert (dvq2 != null) : "Planet cannot be null!";
        this.axu = dvq2;
        this.setTitle("Planet Properties");
        this.setPreferredSize(this.bwny);
        this.setClosable(true);
        this.tyt();
        this.pack();
    }

    private void tyt() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cauv = new nzt("Intensity", 0.0f, 1.0f, this.axu.jum(), 2);
        this.cauv.aab(new pod(this));
        jPanel.add(this.cauv);
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.axu.jul();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.cavh = new nwe(color, "Choose Planet Color for GUID[" + String.valueOf(this.axu.getGUID()) + "]");
        this.cavh.tel().addChangeListener(new poe(this));
        this.cavg = new nyi(this, this.cavh, "Light Color", color);
        jPanel.add(this.cavg);
        JPanel jPanel2 = new JPanel();
        jPanel2.setBorder(new EtchedBorder());
        this.cavj = new JButton("Get Camera Rotation");
        this.cavj.addActionListener(new pof(this));
        jPanel2.add((Component)this.cavj, "North");
        this.cauy = new nyo("Rotation", this.axu.juh());
        jPanel2.add(this.cauy);
        jPanel.add(jPanel2);
        int n = (int)this.cavk;
        this.cauz = new nzt("RotationX", 0.0f, (float)Math.PI * 2, this.axu.juh().x, 2);
        this.cauz.aab(new pog(this));
        jPanel.add(this.cauz);
        this.cava = new nzt("RotationZ", 0.0f, (float)Math.PI * 2, this.axu.juh().z, 2);
        this.cava.aab(new poh(this));
        jPanel.add(this.cava);
        this.cavb = new nyo("Local Rotation", this.axu.jui());
        jPanel.add(this.cavb);
        this.caux = new nyo("Distance", this.axu.jub());
        jPanel.add(this.caux);
        this.cavc = new nyo("Self-Light Direction", this.axu.juj());
        jPanel.add(this.cavc);
        this.cavd = new nyc("Visible ", this.axu.isVisible());
        jPanel.add(this.cavd);
        this.cave = new nyc("Active ", this.axu.jun());
        jPanel.add(this.cave);
        this.cauw = new nym("Logical Distance ", Float.toString(this.axu.juk()));
        jPanel.add(this.cauw);
        this.cavf = new nyf("Planet Filename", this.axu.getXMLName());
        jPanel.add(this.cavf);
        this.bwhv.add(jPanel);
    }

    @Override
    protected void tgg() {
        flk flk2 = (flk)this.bwdk.aac(1797);
        flk2.bfa(this.axu.getGUID());
        flk2.aal(net.boyu);
        int n = 0;
        if (this.caux.nbh()) {
            n |= 4;
            flk2.agh(this.caux.lhw());
        }
        if (this.cavb.nbh()) {
            n |= 0x20;
            flk2.agj(this.cavb.lhw());
        }
        if (this.cauy.nbh()) {
            n |= 0x10;
            flk2.agi(this.cauy.lhw());
        }
        if (this.cavc.nbh()) {
            n |= 0x400;
            flk2.agk(this.cavc.lhw());
        }
        if (this.cavd.nbh()) {
            n |= 0x100;
            flk2.setVisible(this.cavd.tfp());
        }
        if (this.cave.nbh()) {
            n |= 0x200;
            flk2.setActive(this.cave.tfp());
        }
        if (this.cauw.nbh()) {
            n |= 8;
            flk2.app(Float.parseFloat(this.cauw.ter()));
        }
        if (n != 0) {
            flk2.cnw(n);
            this.bwdk.aaa(flk2);
        } else {
            nhv.aav(0, "spenefett.worldbuilder.gui.darkfall.object.worldobject.environment.SFPlanetPropertiesDialog", "ApplyChanges() : Nothing to do. Not sending Message!");
        }
    }

    void bap(float f) {
        flk flk2 = (flk)this.bwdk.aac(1797);
        flk2.cnw(128);
        flk2.bfa(this.axu.getGUID());
        flk2.aal(net.boyu);
        flk2.apq(f);
        this.bwdk.aaa(flk2);
    }

    void baq(float f) {
        SFVector3 sFVector3 = this.cauy.lhw();
        sFVector3.setX(f);
        this.cauy.ahg(sFVector3);
        flk flk2 = (flk)this.bwdk.aac(1797);
        flk2.cnw(16);
        flk2.bfa(this.axu.getGUID());
        flk2.aal(net.boyu);
        flk2.agi(new SFVector3(sFVector3));
        this.bwdk.aaa(flk2);
    }

    void bar(float f) {
        SFVector3 sFVector3 = this.cauy.lhw();
        sFVector3.setZ(f);
        this.cauy.ahg(sFVector3);
        flk flk2 = (flk)this.bwdk.aac(1797);
        flk2.cnw(16);
        flk2.bfa(this.axu.getGUID());
        flk2.aal(net.boyu);
        flk2.agi(new SFVector3(sFVector3));
        this.bwdk.aaa(flk2);
    }

    void acu(SFColorRGBA sFColorRGBA) {
        flk flk2 = (flk)this.bwdk.aac(1797);
        flk2.bfa(this.axu.getGUID());
        flk2.aal(net.boyu);
        flk2.cnw(64);
        flk2.aao(sFColorRGBA);
        this.bwdk.aaa(flk2);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    void agw(ActionEvent actionEvent) {
        SFVector3 sFVector3 = new SFVector3(SFWorldbuilderGlobals.bvxg);
        sFVector3.add(new SFVector3(1.5707964f, 0.0f, 0.0f));
        this.cauy.ahg(sFVector3);
    }
}

