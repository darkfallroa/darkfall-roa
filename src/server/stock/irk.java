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

public class irk
extends dqj {
    private frh fx = null;
    private lke jex = null;
    private gzz jey = null;
    private jzu jez = null;
    private jzu jeA = null;
    private lke jeB = null;
    private lke jeC = null;
    private jzu jeD = null;
    private jzu jeE = null;
    private dwq jeF = null;
    private dwq jeG = null;
    private cj jeH = null;
    private lhb jeI = null;
    private lza jeJ = null;
    private gbc jeK = null;
    private jzu jeL = null;
    private JButton jeM = null;
    private float jeN = 628.31854f;
    private Dimension dP = new Dimension(800, 400);

    public irk(gbc gbc2) {
        assert (gbc2 != null) : "Planet cannot be null!";
        this.jeK = gbc2;
        this.setTitle("Planet Properties");
        this.setPreferredSize(this.dP);
        this.setClosable(true);
        this.qw();
        this.pack();
    }

    private void qw() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.jex = new lke("Intensity", 0.0f, 1.0f, this.jeK.Cb(), 2);
        this.jex.a(new gaa(this));
        jPanel.add(this.jex);
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.jeK.Ca();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.jeJ = new lza(color, "Choose Planet Color for GUID[" + this.jeK.getGUID() + "]");
        this.jeJ.getColorSelectionModel().addChangeListener(new gab(this));
        this.jeI = new lhb(this, this.jeJ, "Light Color", color);
        jPanel.add(this.jeI);
        JPanel jPanel2 = new JPanel();
        jPanel2.setBorder(new EtchedBorder());
        this.jeM = new JButton("Get Camera Rotation");
        this.jeM.addActionListener(new gad(this));
        jPanel2.add((Component)this.jeM, "North");
        this.jeA = new jzu("Rotation", this.jeK.BW());
        jPanel2.add(this.jeA);
        jPanel.add(jPanel2);
        int n2 = (int)this.jeN;
        this.jeB = new lke("RotationX", 0.0f, (float)Math.PI * 2, this.jeK.BW().x, 2);
        this.jeB.a(new gae(this));
        jPanel.add(this.jeB);
        this.jeC = new lke("RotationZ", 0.0f, (float)Math.PI * 2, this.jeK.BW().z, 2);
        this.jeC.a(new fzw(this));
        jPanel.add(this.jeC);
        this.jeD = new jzu("Local Rotation", this.jeK.BX());
        jPanel.add(this.jeD);
        this.jez = new jzu("Distance", this.jeK.BV());
        jPanel.add(this.jez);
        this.jeE = new jzu("Self-Light Direction", this.jeK.BY());
        jPanel.add(this.jeE);
        this.jeF = new dwq("Visible ", this.jeK.isVisible());
        jPanel.add(this.jeF);
        this.jeG = new dwq("Active ", this.jeK.baq());
        jPanel.add(this.jeG);
        this.jey = new gzz("Logical Distance ", Float.toString(this.jeK.BZ()));
        jPanel.add(this.jey);
        this.jeH = new cj("Planet Filename", this.jeK.getXMLName());
        jPanel.add(this.jeH);
        this.ezQ.add(jPanel);
    }

    @Override
    protected void qx() {
        ara ara2 = (ara)this.fx.g(1797);
        ara2.hD(this.jeK.getGUID());
        ara2.l(bvd.cVT);
        int n2 = 0;
        if (this.jez.hasChanged()) {
            n2 |= 4;
            ara2.F(this.jez.aaq());
        }
        if (this.jeD.hasChanged()) {
            n2 |= 0x20;
            ara2.H(this.jeD.aaq());
        }
        if (this.jeA.hasChanged()) {
            n2 |= 0x10;
            ara2.G(this.jeA.aaq());
        }
        if (this.jeE.hasChanged()) {
            n2 |= 0x400;
            ara2.I(this.jeE.aaq());
        }
        if (this.jeF.hasChanged()) {
            n2 |= 0x100;
            ara2.setVisible(this.jeF.awL());
        }
        if (this.jeG.hasChanged()) {
            n2 |= 0x200;
            ara2.setActive(this.jeG.awL());
        }
        if (this.jey.hasChanged()) {
            n2 |= 8;
            ara2.bz(Float.parseFloat(this.jey.ait()));
        }
        if (n2 != 0) {
            ara2.eW(n2);
            this.fx.a(ara2);
        } else {
            dkh.c(0, "spenefett.worldbuilder.gui.darkfall.object.worldobject.environment.SFPlanetPropertiesDialog", "ApplyChanges() : Nothing to do. Not sending Message!");
        }
    }

    private void ik(float f2) {
        ara ara2 = (ara)this.fx.g(1797);
        ara2.eW(128);
        ara2.hD(this.jeK.getGUID());
        ara2.l(bvd.cVT);
        ara2.bA(f2);
        this.fx.a(ara2);
    }

    private void il(float f2) {
        SFVector3 sFVector3 = this.jeA.aaq();
        sFVector3.setX(f2);
        this.jeA.ad(sFVector3);
        ara ara2 = (ara)this.fx.g(1797);
        ara2.eW(16);
        ara2.hD(this.jeK.getGUID());
        ara2.l(bvd.cVT);
        ara2.G(new SFVector3(sFVector3));
        this.fx.a(ara2);
    }

    private void im(float f2) {
        SFVector3 sFVector3 = this.jeA.aaq();
        sFVector3.setZ(f2);
        this.jeA.ad(sFVector3);
        ara ara2 = (ara)this.fx.g(1797);
        ara2.eW(16);
        ara2.hD(this.jeK.getGUID());
        ara2.l(bvd.cVT);
        ara2.G(new SFVector3(sFVector3));
        this.fx.a(ara2);
    }

    private void W(SFColorRGBA sFColorRGBA) {
        ara ara2 = (ara)this.fx.g(1797);
        ara2.hD(this.jeK.getGUID());
        ara2.l(bvd.cVT);
        ara2.eW(64);
        ara2.g(sFColorRGBA);
        this.fx.a(ara2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void cC(ActionEvent actionEvent) {
        SFVector3 sFVector3 = new SFVector3(act.agM);
        sFVector3.add(new SFVector3(1.5707964f, 0.0f, 0.0f));
        this.jeA.ad(sFVector3);
    }

    static /* synthetic */ lke a(irk irk2) {
        return irk2.jex;
    }

    static /* synthetic */ void a(irk irk2, float f2) {
        irk2.ik(f2);
    }

    static /* synthetic */ lza b(irk irk2) {
        return irk2.jeJ;
    }

    static /* synthetic */ void a(irk irk2, SFColorRGBA sFColorRGBA) {
        irk2.W(sFColorRGBA);
    }

    static /* synthetic */ lhb c(irk irk2) {
        return irk2.jeI;
    }

    static /* synthetic */ void a(irk irk2, ActionEvent actionEvent) {
        irk2.cC(actionEvent);
    }

    static /* synthetic */ lke d(irk irk2) {
        return irk2.jeB;
    }

    static /* synthetic */ void b(irk irk2, float f2) {
        irk2.il(f2);
    }

    static /* synthetic */ lke e(irk irk2) {
        return irk2.jeC;
    }

    static /* synthetic */ void c(irk irk2, float f2) {
        irk2.im(f2);
    }
}

