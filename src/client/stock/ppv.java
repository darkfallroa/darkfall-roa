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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class ppv
extends nzy {
    private nvt bwdk;
    private dwk cazr;
    private nym cazg;
    private nyo cagd;
    private nym cazs;
    JSlider cazt;
    private nym cazu;
    JSlider cazv;
    private nym cazw;
    JSlider cazx;
    private nym cazy;
    JSlider cazz;
    private nym cbaa;
    JSlider cbab;
    private nym cbac;
    JSlider cbad;
    private nym cbae;
    JSlider cbaf;
    private nym cbag;
    JSlider cbah;
    private nym cbai;
    JSlider cbaj;
    private nym cbak;
    JSlider cbal;
    private nym cbam;
    JSlider cban;
    private nym cbao;
    JSlider cbap;
    private nym cbaq;
    JSlider cbar;
    private nym cbas;
    JSlider cbat;
    private nym cbau;
    JSlider cbav;
    private nym cbaw;
    JSlider cbax;
    private nym cbay;
    JSlider cbaz;
    private nym cbba;
    JSlider cbbb;
    private nym cbbc;
    JSlider cbbd;
    private nym cbbe;
    JSlider cbbf;
    private nym cbbg;
    JSlider cbbh;
    private nym cbbi;
    JSlider cbbj;
    private nym cbbk;
    JSlider cbbl;
    nyi cbbm = null;
    nyi cbbn = null;
    nwe cbbo = null;
    nwe cbbp = null;
    private JButton caoo = null;
    private float cbbq = 10.0f;

    public ppv(dwk dwk2) {
        this.setTitle("ParticleSystem properties");
        this.setPreferredSize(new Dimension(600, 350));
        this.cazr = dwk2;
        this.tyt();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tyt() {
        JPanel jPanel = null;
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aaj(jPanel);
        this.aaa("General", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aal(jPanel);
        this.aaa("Colors", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aav(jPanel);
        this.aaa("Scale+Rotation", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aat(jPanel);
        this.aaa("Gravity", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aau(jPanel);
        this.aaa("Magnet", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aas(jPanel);
        this.aaa("Wind", jPanel);
    }

    private void aaj(JPanel jPanel) {
        nyf nyf2 = new nyf("GUID", this.cazr.getGUID().toString());
        jPanel.add(nyf2);
        this.caoo = new JButton("Save As Template");
        this.caoo.addActionListener(new ppw(this));
        jPanel.add(this.caoo);
        this.cazg = new nym("TextureName", this.cazr.getTextureName());
        jPanel.add(this.cazg);
        this.cagd = new nyo("Position", new SFVector3(this.cazr.getPosition()));
        jPanel.add(this.cagd);
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cazt = new JSlider(0, 100);
        this.cazt.setValue((int)(this.cazr.jxj() * this.cbbq));
        this.cazt.addChangeListener(new pqh(this));
        jPanel2.add(this.cazt);
        this.cazs = new nym("Lifetime", Float.toString(this.cazr.jxj()));
        jPanel2.add(this.cazs);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cazv = new JSlider(0, 1000);
        this.cazv.setValue((int)(this.cazr.jxk() * this.cbbq));
        this.cazv.addChangeListener(new pqp(this));
        jPanel2.add(this.cazv);
        this.cazu = new nym("Launch Speed", Float.toString(this.cazr.jxk()));
        jPanel2.add(this.cazu);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cazx = new JSlider(-1000, 1000);
        this.cazx.setValue((int)(this.cazr.jxl() * this.cbbq));
        this.cazx.addChangeListener(new pqq(this));
        jPanel2.add(this.cazx);
        this.cazw = new nym("Launch Acceleration", Float.toString(this.cazr.jxl()));
        jPanel2.add(this.cazw);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cazz = new JSlider(0, 2000);
        this.cazz.setValue(this.cazr.getNumParticles());
        this.cazz.addChangeListener(new pqr(this));
        jPanel2.add(this.cazz);
        this.cazy = new nym("Nr Of Particles", Float.toString(this.cazr.getNumParticles()));
        jPanel2.add(this.cazy);
        jPanel.add(jPanel2);
    }

    private void aas(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbaj = new JSlider(0, 1000);
        this.cbaj.setValue((int)(this.cazr.jxq() * this.cbbq));
        this.cbaj.addChangeListener(new pqs(this));
        jPanel2.add(this.cbaj);
        this.cbai = new nym("Wind Heading", Float.toString(this.cazr.jxq()));
        jPanel2.add(this.cbai);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbal = new JSlider(0, 1000);
        this.cbal.setValue((int)(this.cazr.jxr() * this.cbbq));
        this.cbal.addChangeListener(new pqt(this));
        jPanel2.add(this.cbal);
        this.cbak = new nym("Wind Pitch", Float.toString(this.cazr.jxr()));
        jPanel2.add(this.cbak);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cban = new JSlider(0, 1000);
        this.cban.setValue((int)(this.cazr.jxs() * this.cbbq));
        this.cban.addChangeListener(new pqu(this));
        jPanel2.add(this.cban);
        this.cbam = new nym("Wind Scale", Float.toString(this.cazr.jxs()));
        jPanel2.add(this.cbam);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbap = new JSlider(0, 1000);
        this.cbap.setValue((int)(this.cazr.jxt() * this.cbbq));
        this.cbap.addChangeListener(new pqv(this));
        jPanel2.add(this.cbap);
        this.cbao = new nym("Wind Start Effect", Float.toString(this.cazr.jxt()));
        jPanel2.add(this.cbao);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbar = new JSlider(0, 1000);
        this.cbar.setValue((int)(this.cazr.jxu() * this.cbbq));
        this.cbar.addChangeListener(new ppx(this));
        jPanel2.add(this.cbar);
        this.cbaq = new nym("Wind End Effect", Float.toString(this.cazr.jxu()));
        jPanel2.add(this.cbaq);
        jPanel.add(jPanel2);
    }

    private void aat(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbat = new JSlider(0, 100);
        this.cbat.setValue((int)(this.cazr.jxv() * this.cbbq));
        this.cbat.addChangeListener(new ppy(this));
        jPanel2.add(this.cbat);
        this.cbas = new nym("Gravity Heading", Float.toString(this.cazr.jxv()));
        jPanel2.add(this.cbas);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbav = new JSlider(0, 100);
        this.cbav.setValue((int)(this.cazr.jxw() * this.cbbq));
        this.cbav.addChangeListener(new ppz(this));
        jPanel2.add(this.cbav);
        this.cbau = new nym("Gravity Pitch", Float.toString(this.cazr.jxw()));
        jPanel2.add(this.cbau);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbax = new JSlider(0, 1000);
        this.cbax.setValue((int)(this.cazr.jxx() * this.cbbq));
        this.cbax.addChangeListener(new pqa(this));
        jPanel2.add(this.cbax);
        this.cbaw = new nym("Gravity Scale", Float.toString(this.cazr.jxx()));
        jPanel2.add(this.cbaw);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbaz = new JSlider(-1000, 1000);
        this.cbaz.setValue((int)(this.cazr.jxy() * this.cbbq));
        this.cbaz.addChangeListener(new pqb(this));
        jPanel2.add(this.cbaz);
        this.cbay = new nym("Gravity Acceleration", Float.toString(this.cazr.jxy()));
        jPanel2.add(this.cbay);
        jPanel.add(jPanel2);
    }

    private void aau(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbb = new JSlider(0, 100);
        this.cbbb.setValue((int)(this.cazr.jxz() * this.cbbq));
        this.cbbb.addChangeListener(new pqc(this));
        jPanel2.add(this.cbbb);
        this.cbba = new nym("Magnet Heading", Float.toString(this.cazr.jxz()));
        jPanel2.add(this.cbba);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbd = new JSlider(0, 100);
        this.cbbd.setValue((int)(this.cazr.jya() * this.cbbq));
        this.cbbd.addChangeListener(new pqd(this));
        jPanel2.add(this.cbbd);
        this.cbbc = new nym("Magnet Pitch", Float.toString(this.cazr.jya()));
        jPanel2.add(this.cbbc);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbf = new JSlider(0, 1000);
        this.cbbf.setValue((int)(this.cazr.jyb() * this.cbbq));
        this.cbbf.addChangeListener(new pqe(this));
        jPanel2.add(this.cbbf);
        this.cbbe = new nym("Magnet Distance", Float.toString(this.cazr.jyb()));
        jPanel2.add(this.cbbe);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbh = new JSlider(0, 1000);
        this.cbbh.setValue((int)(this.cazr.jyc() * this.cbbq));
        this.cbbh.addChangeListener(new pqf(this));
        jPanel2.add(this.cbbh);
        this.cbbg = new nym("Magnet Strength", Float.toString(this.cazr.jyc()));
        jPanel2.add(this.cbbg);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbj = new JSlider(0, 1000);
        this.cbbj.setValue((int)(this.cazr.jyd() * this.cbbq));
        this.cbbj.addChangeListener(new pqg(this));
        jPanel2.add(this.cbbj);
        this.cbbi = new nym("Magnet Start Effect", Float.toString(this.cazr.jyd()));
        jPanel2.add(this.cbbi);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbbl = new JSlider(0, 1000);
        this.cbbl.setValue((int)(this.cazr.jye() * this.cbbq));
        this.cbbl.addChangeListener(new pqi(this));
        jPanel2.add(this.cbbl);
        this.cbbk = new nym("Magnet End Effect", Float.toString(this.cazr.jye()));
        jPanel2.add(this.cbbk);
        jPanel.add(jPanel2);
    }

    private void aal(JPanel jPanel) {
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.cazr.getStartColor();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.cbbo = new nwe(color, "Choose Start color for GUID[" + String.valueOf(this.cazr.getGUID()) + "]");
        this.cbbo.tel().addChangeListener(new pqj(this));
        this.cbbm = new nyi(this, this.cbbo, "EmitColor", color);
        jPanel.add(this.cbbm);
        sFColorRGBA = this.cazr.getEndColor();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.cbbp = new nwe(color, "Choose End color for GUID[" + String.valueOf(this.cazr.getGUID()) + "]");
        this.cbbp.tel().addChangeListener(new pqk(this));
        this.cbbn = new nyi(this, this.cbbp, "FadeColor", color);
        jPanel.add(this.cbbn);
        boolean bl = false;
    }

    private void aav(JPanel jPanel) {
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbab = new JSlider(0, 1000);
        this.cbab.setValue((int)(this.cazr.jxm() * this.cbbq));
        this.cbab.addChangeListener(new pql(this));
        jPanel2.add(this.cbab);
        this.cbaa = new nym("Start Scale", Float.toString(this.cazr.jxm()));
        jPanel2.add(this.cbaa);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbad = new JSlider(0, 1000);
        this.cbad.setValue((int)(this.cazr.jxn() * this.cbbq));
        this.cbad.addChangeListener(new pqm(this));
        jPanel2.add(this.cbad);
        this.cbac = new nym("End Scale", Float.toString(this.cazr.jxn()));
        jPanel2.add(this.cbac);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbaf = new JSlider(0, 1000);
        this.cbaf.setValue((int)(this.cazr.jxo() * this.cbbq));
        this.cbaf.addChangeListener(new pqn(this));
        jPanel2.add(this.cbaf);
        this.cbae = new nym("Start Rotation", Float.toString(this.cazr.jxo()));
        jPanel2.add(this.cbae);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cbah = new JSlider(0, 2000);
        this.cbah.setValue((int)(this.cazr.jxp() * this.cbbq));
        this.cbah.addChangeListener(new pqo(this));
        jPanel2.add(this.cbah);
        this.cbag = new nym("End Rotation", Float.toString(this.cazr.jxp()));
        jPanel2.add(this.cbag);
        jPanel.add(jPanel2);
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        this.tgg();
        if (this.cbbo != null) {
            this.cbbo.dispose();
        }
        if (this.cbbp != null) {
            this.cbbp.dispose();
        }
        this.dispose();
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        if (this.cbbo != null) {
            this.cbbo.dispose();
        }
        if (this.cbbp != null) {
            this.cbbp.dispose();
        }
        this.dispose();
    }

    @Override
    protected void tgg() {
        int n = 0;
        Color color = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        if (this.cbbm.nbh()) {
            nhv.aav(0, this.getClass().getName(), "StartLnTColor HAS CHANGED!");
            color = this.cbbm.getColor();
            f = (float)color.getAlpha() / 255.0f;
            f2 = (float)color.getRed() / 255.0f;
            f3 = (float)color.getGreen() / 255.0f;
            f4 = (float)color.getBlue() / 255.0f;
            gfe2.setStartColor(new SFColorRGBA(f2, f3, f4, f));
            n |= 0x1000000;
        }
        if (this.cbbn.nbh()) {
            nhv.aav(0, this.getClass().getName(), "EndLnTColor HAS CHANGED!");
            color = this.cbbn.getColor();
            f = (float)color.getAlpha() / 255.0f;
            f2 = (float)color.getRed() / 255.0f;
            f3 = (float)color.getGreen() / 255.0f;
            f4 = (float)color.getBlue() / 255.0f;
            gfe2.setEndColor(new SFColorRGBA(f2, f3, f4, f));
            n |= 0x2000000;
        }
        if (this.cazs.nbh()) {
            gfe2.aqi(Float.parseFloat(this.cazs.ter()));
            n |= 4;
        }
        if (this.cbaa.nbh()) {
            gfe2.aql(Float.parseFloat(this.cbaa.ter()));
            n |= 0x20;
        }
        if (this.cbac.nbh()) {
            gfe2.aqm(Float.parseFloat(this.cbac.ter()));
            n |= 0x40;
        }
        if (this.cazy.nbh()) {
            gfe2.setNumParticles(Integer.parseInt(this.cazy.ter()));
            n |= 0x4000000;
        }
        if (this.cazg.nbh()) {
            gfe2.setTextureName(this.cazg.ter());
            n |= 0x8000000;
        }
        if (n != 0) {
            gfe2.cqz(n);
            this.bwdk.aaa(gfe2);
        }
    }

    void bbe(float f) {
        float f2 = f / this.cbbq;
        this.cazs.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(4);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqi(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbf(float f) {
        float f2 = f / this.cbbq;
        this.cazu.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(16);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqj(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbg(float f) {
        float f2 = f / this.cbbq;
        this.cazw.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(8);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqk(f2);
        this.bwdk.aaa(gfe2);
    }

    void edu(int n) {
        this.cazy.bvb(Integer.toString(n));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x4000000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.setNumParticles(n);
        this.bwdk.aaa(gfe2);
    }

    void bbh(float f) {
        float f2 = f / this.cbbq;
        this.cbai.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(512);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqp(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbi(float f) {
        float f2 = f / this.cbbq;
        this.cbak.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(1024);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqq(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbj(float f) {
        float f2 = f / this.cbbq;
        this.cbam.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(2048);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqr(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbk(float f) {
        float f2 = f / this.cbbq;
        this.cbao.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(4096);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqs(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbl(float f) {
        float f2 = f / this.cbbq;
        this.cbaq.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(8192);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqt(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbm(float f) {
        float f2 = f / this.cbbq;
        this.cbas.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(16384);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqu(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbn(float f) {
        float f2 = f / this.cbbq;
        this.cbau.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(32768);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqv(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbo(float f) {
        float f2 = f / this.cbbq;
        this.cbaw.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(65536);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqw(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbp(float f) {
        float f2 = f / this.cbbq;
        this.cbay.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(131072);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqx(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbq(float f) {
        float f2 = f / this.cbbq;
        this.cbba.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(262144);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqy(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbr(float f) {
        float f2 = f / this.cbbq;
        this.cbbc.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(524288);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqz(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbs(float f) {
        float f2 = f / this.cbbq;
        this.cbbe.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x100000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.ara(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbt(float f) {
        float f2 = f / this.cbbq;
        this.cbbg.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x200000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.arb(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbu(float f) {
        float f2 = f / this.cbbq;
        this.cbbi.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x400000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.arc(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbv(float f) {
        float f2 = f / this.cbbq;
        this.cbbk.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x800000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.ard(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbw(float f) {
        float f2 = f / this.cbbq;
        this.cbaa.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(32);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aql(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbx(float f) {
        float f2 = f / this.cbbq;
        this.cbac.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(64);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqm(f2);
        this.bwdk.aaa(gfe2);
    }

    void bby(float f) {
        float f2 = f / this.cbbq;
        this.cbae.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(128);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqn(f2);
        this.bwdk.aaa(gfe2);
    }

    void bbz(float f) {
        float f2 = f / this.cbbq;
        this.cbag.bvb(Float.toString(f2));
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(256);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.bic(this.cazr.getGUID());
        gfe2.aqo(f2);
        this.bwdk.aaa(gfe2);
    }

    void add(SFColorRGBA sFColorRGBA) {
        nhv.aav(0, this.getClass().getName(), "Setting StartColor??");
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x1000000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.setStartColor(sFColorRGBA);
        this.bwdk.aaa(gfe2);
    }

    void ade(SFColorRGBA sFColorRGBA) {
        nhv.aav(0, this.getClass().getName(), "Setting EndColor");
        gfe gfe2 = (gfe)this.bwdk.aac(6658);
        gfe2.cqz(0x2000000);
        gfe2.bfa(this.cazr.getGUID());
        gfe2.aal(net.bowf);
        gfe2.setEndColor(sFColorRGBA);
        this.bwdk.aaa(gfe2);
    }

    void agn(ActionEvent actionEvent) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/object/particlesystem/");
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
        if (object != null && n == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                hge hge2 = (hge)this.bwdk.aac(4097);
                hge2.cvj(23);
                try {
                    hge2.setFileName(((File)object).getAbsolutePath());
                    nhv.aav(0, this.getClass().getName(), "Thg SaveFile is:" + String.valueOf(object));
                }
                catch (Exception exception) {
                    nhv.aav(4, this.getClass().getName(), "SFFile Not Found.. New SFFile!");
                }
                hge2.ahm(this.cazr.getGUID());
                this.bwdk.aaa(hge2);
                String string3 = "Saving ParticleSystemTemplate [" + String.valueOf(object) + "]";
                nhv.aav(0, this.getClass().getName(), string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }
}

