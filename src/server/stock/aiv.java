// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.border.EtchedBorder;
import javax.swing.filechooser.FileFilter;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class aiv
extends kxu {
    private frh fx;
    private arf aAZ;
    private gzz aBa;
    private jzu Zj;
    private gzz aBb;
    private JSlider aBc;
    private gzz aBd;
    private JSlider aBe;
    private gzz aBf;
    private JSlider aBg;
    private gzz aBh;
    private JSlider aBi;
    private gzz aBj;
    private JSlider aBk;
    private gzz aBl;
    private JSlider aBm;
    private gzz aBn;
    private JSlider aBo;
    private gzz aBp;
    private JSlider aBq;
    private gzz aBr;
    private JSlider aBs;
    private gzz aBt;
    private JSlider aBu;
    private gzz aBv;
    private JSlider aBw;
    private gzz aBx;
    private JSlider aBy;
    private gzz aBz;
    private JSlider aBA;
    private gzz aBB;
    private JSlider aBC;
    private gzz aBD;
    private JSlider aBE;
    private gzz aBF;
    private JSlider aBG;
    private gzz aBH;
    private JSlider aBI;
    private gzz aBJ;
    private JSlider aBK;
    private gzz aBL;
    private JSlider aBM;
    private gzz aBN;
    private JSlider aBO;
    private gzz aBP;
    private JSlider aBQ;
    private gzz aBR;
    private JSlider aBS;
    private gzz aBT;
    private JSlider aBU;
    private lhb aBV = null;
    private lhb aBW = null;
    private lza aBX = null;
    private lza aBY = null;
    private JButton aBZ = null;
    private float aCa = 10.0f;

    public aiv(arf arf2) {
        this.setTitle("ParticleSystem properties");
        this.setPreferredSize(new Dimension(600, 350));
        this.aAZ = arf2;
        this.qw();
        this.pack();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void qw() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.b(jPanel);
        this.addTab("General", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.i(jPanel);
        this.addTab("Colors", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.j(jPanel);
        this.addTab("Scale+Rotation", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.g(jPanel);
        this.addTab("Gravity", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.h(jPanel);
        this.addTab("Magnet", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.f(jPanel);
        this.addTab("Wind", jPanel);
    }

    private void b(JPanel jPanel) {
        cj cj2 = new cj("GUID", this.aAZ.getGUID().toString());
        jPanel.add(cj2);
        this.aBZ = new JButton("Save As Template");
        this.aBZ.addActionListener(new dwu(this));
        jPanel.add(this.aBZ);
        this.aBa = new gzz("TextureName", this.aAZ.getTextureName());
        jPanel.add(this.aBa);
        this.Zj = new jzu("Position", new SFVector3(this.aAZ.getPosition()));
        jPanel.add(this.Zj);
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBc = new JSlider(0, 100);
        this.aBc.setValue((int)(this.aAZ.kc() * this.aCa));
        this.aBc.addChangeListener(new dwt(this));
        jPanel2.add(this.aBc);
        this.aBb = new gzz("Lifetime", Float.toString(this.aAZ.kc()));
        jPanel2.add(this.aBb);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBe = new JSlider(0, 1000);
        this.aBe.setValue((int)(this.aAZ.kd() * this.aCa));
        this.aBe.addChangeListener(new dws(this));
        jPanel2.add(this.aBe);
        this.aBd = new gzz("Launch Speed", Float.toString(this.aAZ.kd()));
        jPanel2.add(this.aBd);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBg = new JSlider(-1000, 1000);
        this.aBg.setValue((int)(this.aAZ.ke() * this.aCa));
        this.aBg.addChangeListener(new dwr(this));
        jPanel2.add(this.aBg);
        this.aBf = new gzz("Launch Acceleration", Float.toString(this.aAZ.ke()));
        jPanel2.add(this.aBf);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBi = new JSlider(0, 2000);
        this.aBi.setValue(this.aAZ.getNumParticles());
        this.aBi.addChangeListener(new dxa(this));
        jPanel2.add(this.aBi);
        this.aBh = new gzz("Nr Of Particles", Float.toString(this.aAZ.getNumParticles()));
        jPanel2.add(this.aBh);
        jPanel.add(jPanel2);
    }

    private void f(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBs = new JSlider(0, 1000);
        this.aBs.setValue((int)(this.aAZ.kj() * this.aCa));
        this.aBs.addChangeListener(new dwz(this));
        jPanel2.add(this.aBs);
        this.aBr = new gzz("Wind Heading", Float.toString(this.aAZ.kj()));
        jPanel2.add(this.aBr);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBu = new JSlider(0, 1000);
        this.aBu.setValue((int)(this.aAZ.kk() * this.aCa));
        this.aBu.addChangeListener(new dwy(this));
        jPanel2.add(this.aBu);
        this.aBt = new gzz("Wind Pitch", Float.toString(this.aAZ.kk()));
        jPanel2.add(this.aBt);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBw = new JSlider(0, 1000);
        this.aBw.setValue((int)(this.aAZ.kl() * this.aCa));
        this.aBw.addChangeListener(new dww(this));
        jPanel2.add(this.aBw);
        this.aBv = new gzz("Wind Scale", Float.toString(this.aAZ.kl()));
        jPanel2.add(this.aBv);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBy = new JSlider(0, 1000);
        this.aBy.setValue((int)(this.aAZ.km() * this.aCa));
        this.aBy.addChangeListener(new dxb(this));
        jPanel2.add(this.aBy);
        this.aBx = new gzz("Wind Start Effect", Float.toString(this.aAZ.km()));
        jPanel2.add(this.aBx);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBA = new JSlider(0, 1000);
        this.aBA.setValue((int)(this.aAZ.kn() * this.aCa));
        this.aBA.addChangeListener(new jc(this));
        jPanel2.add(this.aBA);
        this.aBz = new gzz("Wind End Effect", Float.toString(this.aAZ.kn()));
        jPanel2.add(this.aBz);
        jPanel.add(jPanel2);
    }

    private void g(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBC = new JSlider(0, 100);
        this.aBC.setValue((int)(this.aAZ.ko() * this.aCa));
        this.aBC.addChangeListener(new jb(this));
        jPanel2.add(this.aBC);
        this.aBB = new gzz("Gravity Heading", Float.toString(this.aAZ.ko()));
        jPanel2.add(this.aBB);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBE = new JSlider(0, 100);
        this.aBE.setValue((int)(this.aAZ.kp() * this.aCa));
        this.aBE.addChangeListener(new ja(this));
        jPanel2.add(this.aBE);
        this.aBD = new gzz("Gravity Pitch", Float.toString(this.aAZ.kp()));
        jPanel2.add(this.aBD);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBG = new JSlider(0, 1000);
        this.aBG.setValue((int)(this.aAZ.kq() * this.aCa));
        this.aBG.addChangeListener(new iz(this));
        jPanel2.add(this.aBG);
        this.aBF = new gzz("Gravity Scale", Float.toString(this.aAZ.kq()));
        jPanel2.add(this.aBF);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBI = new JSlider(-1000, 1000);
        this.aBI.setValue((int)(this.aAZ.kr() * this.aCa));
        this.aBI.addChangeListener(new ix(this));
        jPanel2.add(this.aBI);
        this.aBH = new gzz("Gravity Acceleration", Float.toString(this.aAZ.kr()));
        jPanel2.add(this.aBH);
        jPanel.add(jPanel2);
    }

    private void h(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBK = new JSlider(0, 100);
        this.aBK.setValue((int)(this.aAZ.ks() * this.aCa));
        this.aBK.addChangeListener(new iv(this));
        jPanel2.add(this.aBK);
        this.aBJ = new gzz("Magnet Heading", Float.toString(this.aAZ.ks()));
        jPanel2.add(this.aBJ);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBM = new JSlider(0, 100);
        this.aBM.setValue((int)(this.aAZ.kt() * this.aCa));
        this.aBM.addChangeListener(new it(this));
        jPanel2.add(this.aBM);
        this.aBL = new gzz("Magnet Pitch", Float.toString(this.aAZ.kt()));
        jPanel2.add(this.aBL);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBO = new JSlider(0, 1000);
        this.aBO.setValue((int)(this.aAZ.ku() * this.aCa));
        this.aBO.addChangeListener(new is(this));
        jPanel2.add(this.aBO);
        this.aBN = new gzz("Magnet Distance", Float.toString(this.aAZ.ku()));
        jPanel2.add(this.aBN);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBQ = new JSlider(0, 1000);
        this.aBQ.setValue((int)(this.aAZ.kv() * this.aCa));
        this.aBQ.addChangeListener(new ir(this));
        jPanel2.add(this.aBQ);
        this.aBP = new gzz("Magnet Strength", Float.toString(this.aAZ.kv()));
        jPanel2.add(this.aBP);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBS = new JSlider(0, 1000);
        this.aBS.setValue((int)(this.aAZ.kw() * this.aCa));
        this.aBS.addChangeListener(new iq(this));
        jPanel2.add(this.aBS);
        this.aBR = new gzz("Magnet Start Effect", Float.toString(this.aAZ.kw()));
        jPanel2.add(this.aBR);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBU = new JSlider(0, 1000);
        this.aBU.setValue((int)(this.aAZ.kx() * this.aCa));
        this.aBU.addChangeListener(new ih(this));
        jPanel2.add(this.aBU);
        this.aBT = new gzz("Magnet End Effect", Float.toString(this.aAZ.kx()));
        jPanel2.add(this.aBT);
        jPanel.add(jPanel2);
    }

    private void i(JPanel jPanel) {
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.aAZ.getStartColor();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.aBX = new lza(color, "Choose Start color for GUID[" + this.aAZ.getGUID() + "]");
        this.aBX.getColorSelectionModel().addChangeListener(new ic(this));
        this.aBV = new lhb(this, this.aBX, "EmitColor", color);
        jPanel.add(this.aBV);
        sFColorRGBA = this.aAZ.getEndColor();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.aBY = new lza(color, "Choose End color for GUID[" + this.aAZ.getGUID() + "]");
        this.aBY.getColorSelectionModel().addChangeListener(new ia(this));
        this.aBW = new lhb(this, this.aBY, "FadeColor", color);
        jPanel.add(this.aBW);
        boolean bl2 = false;
    }

    private void j(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBk = new JSlider(0, 1000);
        this.aBk.setValue((int)(this.aAZ.kf() * this.aCa));
        this.aBk.addChangeListener(new if(this));
        jPanel2.add(this.aBk);
        this.aBj = new gzz("Start Scale", Float.toString(this.aAZ.kf()));
        jPanel2.add(this.aBj);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBm = new JSlider(0, 1000);
        this.aBm.setValue((int)(this.aAZ.kg() * this.aCa));
        this.aBm.addChangeListener(new id(this));
        jPanel2.add(this.aBm);
        this.aBl = new gzz("End Scale", Float.toString(this.aAZ.kg()));
        jPanel2.add(this.aBl);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBo = new JSlider(0, 1000);
        this.aBo.setValue((int)(this.aAZ.kh() * this.aCa));
        this.aBo.addChangeListener(new hz(this));
        jPanel2.add(this.aBo);
        this.aBn = new gzz("Start Rotation", Float.toString(this.aAZ.kh()));
        jPanel2.add(this.aBn);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.aBq = new JSlider(0, 2000);
        this.aBq.setValue((int)(this.aAZ.ki() * this.aCa));
        this.aBq.addChangeListener(new hy(this));
        jPanel2.add(this.aBq);
        this.aBp = new gzz("End Rotation", Float.toString(this.aAZ.ki()));
        jPanel2.add(this.aBp);
        jPanel.add(jPanel2);
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        this.qx();
        if (this.aBX != null) {
            this.aBX.dispose();
        }
        if (this.aBY != null) {
            this.aBY.dispose();
        }
        this.dispose();
    }

    @Override
    protected void g(ActionEvent actionEvent) {
        if (this.aBX != null) {
            this.aBX.dispose();
        }
        if (this.aBY != null) {
            this.aBY.dispose();
        }
        this.dispose();
    }

    @Override
    protected void qx() {
        int n2 = 0;
        Color color = null;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        if (this.aBV.hasChanged()) {
            dkh.c(0, this.getClass().getName(), "StartLnTColor HAS CHANGED!");
            color = this.aBV.getColor();
            f2 = (float)color.getAlpha() / 255.0f;
            f3 = (float)color.getRed() / 255.0f;
            f4 = (float)color.getGreen() / 255.0f;
            f5 = (float)color.getBlue() / 255.0f;
            jqi2.setStartColor(new SFColorRGBA(f3, f4, f5, f2));
            n2 |= 0x1000000;
        }
        if (this.aBW.hasChanged()) {
            dkh.c(0, this.getClass().getName(), "EndLnTColor HAS CHANGED!");
            color = this.aBW.getColor();
            f2 = (float)color.getAlpha() / 255.0f;
            f3 = (float)color.getRed() / 255.0f;
            f4 = (float)color.getGreen() / 255.0f;
            f5 = (float)color.getBlue() / 255.0f;
            jqi2.setEndColor(new SFColorRGBA(f3, f4, f5, f2));
            n2 |= 0x2000000;
        }
        if (this.aBb.hasChanged()) {
            jqi2.N(Float.parseFloat(this.aBb.ait()));
            n2 |= 4;
        }
        if (this.aBj.hasChanged()) {
            jqi2.Q(Float.parseFloat(this.aBj.ait()));
            n2 |= 0x20;
        }
        if (this.aBl.hasChanged()) {
            jqi2.R(Float.parseFloat(this.aBl.ait()));
            n2 |= 0x40;
        }
        if (this.aBh.hasChanged()) {
            jqi2.setNumParticles(Integer.parseInt(this.aBh.ait()));
            n2 |= 0x4000000;
        }
        if (this.aBa.hasChanged()) {
            jqi2.setTextureName(this.aBa.ait());
            n2 |= 0x8000000;
        }
        if (n2 != 0) {
            jqi2.bu(n2);
            this.fx.a(jqi2);
        }
    }

    private void aT(float f2) {
        float f3 = f2 / this.aCa;
        this.aBb.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(4);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.N(f3);
        this.fx.a(jqi2);
    }

    private void aU(float f2) {
        float f3 = f2 / this.aCa;
        this.aBd.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(16);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.O(f3);
        this.fx.a(jqi2);
    }

    private void aV(float f2) {
        float f3 = f2 / this.aCa;
        this.aBf.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(8);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.P(f3);
        this.fx.a(jqi2);
    }

    private void dX(int n2) {
        this.aBh.k(Integer.toString(n2));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x4000000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.setNumParticles(n2);
        this.fx.a(jqi2);
    }

    private void aW(float f2) {
        float f3 = f2 / this.aCa;
        this.aBr.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(512);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.U(f3);
        this.fx.a(jqi2);
    }

    private void aX(float f2) {
        float f3 = f2 / this.aCa;
        this.aBt.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(1024);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.V(f3);
        this.fx.a(jqi2);
    }

    private void aY(float f2) {
        float f3 = f2 / this.aCa;
        this.aBv.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(2048);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.W(f3);
        this.fx.a(jqi2);
    }

    private void aZ(float f2) {
        float f3 = f2 / this.aCa;
        this.aBx.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(4096);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.X(f3);
        this.fx.a(jqi2);
    }

    private void ba(float f2) {
        float f3 = f2 / this.aCa;
        this.aBz.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(8192);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.Y(f3);
        this.fx.a(jqi2);
    }

    private void bb(float f2) {
        float f3 = f2 / this.aCa;
        this.aBB.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(16384);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.Z(f3);
        this.fx.a(jqi2);
    }

    private void bc(float f2) {
        float f3 = f2 / this.aCa;
        this.aBD.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(32768);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.aa(f3);
        this.fx.a(jqi2);
    }

    private void bd(float f2) {
        float f3 = f2 / this.aCa;
        this.aBF.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(65536);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ab(f3);
        this.fx.a(jqi2);
    }

    private void be(float f2) {
        float f3 = f2 / this.aCa;
        this.aBH.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(131072);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ac(f3);
        this.fx.a(jqi2);
    }

    private void bf(float f2) {
        float f3 = f2 / this.aCa;
        this.aBJ.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(262144);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ad(f3);
        this.fx.a(jqi2);
    }

    private void bg(float f2) {
        float f3 = f2 / this.aCa;
        this.aBL.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(524288);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ae(f3);
        this.fx.a(jqi2);
    }

    private void bh(float f2) {
        float f3 = f2 / this.aCa;
        this.aBN.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x100000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.af(f3);
        this.fx.a(jqi2);
    }

    private void bi(float f2) {
        float f3 = f2 / this.aCa;
        this.aBP.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x200000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ag(f3);
        this.fx.a(jqi2);
    }

    private void bj(float f2) {
        float f3 = f2 / this.aCa;
        this.aBR.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x400000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ah(f3);
        this.fx.a(jqi2);
    }

    private void bk(float f2) {
        float f3 = f2 / this.aCa;
        this.aBT.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x800000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.ai(f3);
        this.fx.a(jqi2);
    }

    private void bl(float f2) {
        float f3 = f2 / this.aCa;
        this.aBj.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(32);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.Q(f3);
        this.fx.a(jqi2);
    }

    private void bm(float f2) {
        float f3 = f2 / this.aCa;
        this.aBl.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(64);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.R(f3);
        this.fx.a(jqi2);
    }

    private void bn(float f2) {
        float f3 = f2 / this.aCa;
        this.aBn.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(128);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.S(f3);
        this.fx.a(jqi2);
    }

    private void bo(float f2) {
        float f3 = f2 / this.aCa;
        this.aBp.k(Float.toString(f3));
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(256);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.lo(this.aAZ.getGUID());
        jqi2.T(f3);
        this.fx.a(jqi2);
    }

    private void d(SFColorRGBA sFColorRGBA) {
        dkh.c(0, this.getClass().getName(), "Setting StartColor??");
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x1000000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.setStartColor(sFColorRGBA);
        this.fx.a(jqi2);
    }

    private void e(SFColorRGBA sFColorRGBA) {
        dkh.c(0, this.getClass().getName(), "Setting EndColor");
        jqi jqi2 = (jqi)this.fx.g(6658);
        jqi2.bu(0x2000000);
        jqi2.hD(this.aAZ.getGUID());
        jqi2.l(bvd.cUO);
        jqi2.setEndColor(sFColorRGBA);
        this.fx.a(jqi2);
    }

    private void w(ActionEvent actionEvent) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/object/particlesystem/");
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
        if (object != null && n2 == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                gky gky2 = (gky)this.fx.g(4097);
                gky2.wu(23);
                try {
                    gky2.setFileName(((File)object).getAbsolutePath());
                    dkh.c(0, this.getClass().getName(), "Thg SaveFile is:" + object);
                }
                catch (Exception exception) {
                    dkh.c(4, this.getClass().getName(), "SFFile Not Found.. New SFFile!");
                }
                gky2.c(this.aAZ.getGUID());
                this.fx.a(gky2);
                String string3 = "Saving ParticleSystemTemplate [" + object + "]";
                dkh.c(0, this.getClass().getName(), string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    static /* synthetic */ void a(aiv aiv2, ActionEvent actionEvent) {
        aiv2.w(actionEvent);
    }

    static /* synthetic */ JSlider a(aiv aiv2) {
        return aiv2.aBc;
    }

    static /* synthetic */ void a(aiv aiv2, float f2) {
        aiv2.aT(f2);
    }

    static /* synthetic */ JSlider b(aiv aiv2) {
        return aiv2.aBe;
    }

    static /* synthetic */ void b(aiv aiv2, float f2) {
        aiv2.aU(f2);
    }

    static /* synthetic */ JSlider c(aiv aiv2) {
        return aiv2.aBg;
    }

    static /* synthetic */ void c(aiv aiv2, float f2) {
        aiv2.aV(f2);
    }

    static /* synthetic */ JSlider d(aiv aiv2) {
        return aiv2.aBi;
    }

    static /* synthetic */ void a(aiv aiv2, int n2) {
        aiv2.dX(n2);
    }

    static /* synthetic */ JSlider e(aiv aiv2) {
        return aiv2.aBs;
    }

    static /* synthetic */ void d(aiv aiv2, float f2) {
        aiv2.aW(f2);
    }

    static /* synthetic */ JSlider f(aiv aiv2) {
        return aiv2.aBu;
    }

    static /* synthetic */ void e(aiv aiv2, float f2) {
        aiv2.aX(f2);
    }

    static /* synthetic */ JSlider g(aiv aiv2) {
        return aiv2.aBw;
    }

    static /* synthetic */ void f(aiv aiv2, float f2) {
        aiv2.aY(f2);
    }

    static /* synthetic */ JSlider h(aiv aiv2) {
        return aiv2.aBy;
    }

    static /* synthetic */ void g(aiv aiv2, float f2) {
        aiv2.aZ(f2);
    }

    static /* synthetic */ JSlider i(aiv aiv2) {
        return aiv2.aBA;
    }

    static /* synthetic */ void h(aiv aiv2, float f2) {
        aiv2.ba(f2);
    }

    static /* synthetic */ JSlider j(aiv aiv2) {
        return aiv2.aBC;
    }

    static /* synthetic */ void i(aiv aiv2, float f2) {
        aiv2.bb(f2);
    }

    static /* synthetic */ JSlider k(aiv aiv2) {
        return aiv2.aBE;
    }

    static /* synthetic */ void j(aiv aiv2, float f2) {
        aiv2.bc(f2);
    }

    static /* synthetic */ JSlider l(aiv aiv2) {
        return aiv2.aBG;
    }

    static /* synthetic */ void k(aiv aiv2, float f2) {
        aiv2.bd(f2);
    }

    static /* synthetic */ JSlider m(aiv aiv2) {
        return aiv2.aBI;
    }

    static /* synthetic */ void l(aiv aiv2, float f2) {
        aiv2.be(f2);
    }

    static /* synthetic */ JSlider n(aiv aiv2) {
        return aiv2.aBK;
    }

    static /* synthetic */ void m(aiv aiv2, float f2) {
        aiv2.bf(f2);
    }

    static /* synthetic */ JSlider o(aiv aiv2) {
        return aiv2.aBM;
    }

    static /* synthetic */ void n(aiv aiv2, float f2) {
        aiv2.bg(f2);
    }

    static /* synthetic */ JSlider p(aiv aiv2) {
        return aiv2.aBO;
    }

    static /* synthetic */ void o(aiv aiv2, float f2) {
        aiv2.bh(f2);
    }

    static /* synthetic */ JSlider q(aiv aiv2) {
        return aiv2.aBQ;
    }

    static /* synthetic */ void p(aiv aiv2, float f2) {
        aiv2.bi(f2);
    }

    static /* synthetic */ JSlider r(aiv aiv2) {
        return aiv2.aBS;
    }

    static /* synthetic */ void q(aiv aiv2, float f2) {
        aiv2.bj(f2);
    }

    static /* synthetic */ JSlider s(aiv aiv2) {
        return aiv2.aBU;
    }

    static /* synthetic */ void r(aiv aiv2, float f2) {
        aiv2.bk(f2);
    }

    static /* synthetic */ lza t(aiv aiv2) {
        return aiv2.aBX;
    }

    static /* synthetic */ void a(aiv aiv2, SFColorRGBA sFColorRGBA) {
        aiv2.d(sFColorRGBA);
    }

    static /* synthetic */ lhb u(aiv aiv2) {
        return aiv2.aBV;
    }

    static /* synthetic */ lza v(aiv aiv2) {
        return aiv2.aBY;
    }

    static /* synthetic */ lhb w(aiv aiv2) {
        return aiv2.aBW;
    }

    static /* synthetic */ void b(aiv aiv2, SFColorRGBA sFColorRGBA) {
        aiv2.e(sFColorRGBA);
    }

    static /* synthetic */ JSlider x(aiv aiv2) {
        return aiv2.aBk;
    }

    static /* synthetic */ void s(aiv aiv2, float f2) {
        aiv2.bl(f2);
    }

    static /* synthetic */ JSlider y(aiv aiv2) {
        return aiv2.aBm;
    }

    static /* synthetic */ void t(aiv aiv2, float f2) {
        aiv2.bm(f2);
    }

    static /* synthetic */ JSlider z(aiv aiv2) {
        return aiv2.aBo;
    }

    static /* synthetic */ void u(aiv aiv2, float f2) {
        aiv2.bn(f2);
    }

    static /* synthetic */ JSlider A(aiv aiv2) {
        return aiv2.aBq;
    }

    static /* synthetic */ void v(aiv aiv2, float f2) {
        aiv2.bo(f2);
    }
}

