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
import javax.swing.filechooser.FileFilter;
import spenefett.util.SFColorRGBA;

public class drp
extends kxu {
    private bjs eBL = null;
    private frh fx = null;
    private lhb eBM = null;
    private lhb eBN = null;
    private gzz eBO = null;
    private gzz eBP = null;
    private gzz eBQ = null;
    private ahb eBR = null;
    private gzz eBS = null;
    private gzz eBT = null;
    private gzz eBU = null;
    private gzz eBV = null;
    private gzz eBW = null;
    private gzz eBX = null;
    private gzz eBY = null;
    private gzz aBa = null;
    private jzu Zj = null;
    private jzu eBZ = null;
    private jzu eCa = null;
    private lza eCb = null;
    private lza eCc = null;
    private JButton aBZ = null;
    private ahb eCd = null;
    private gzz eCe = null;
    private gzz eCf = null;

    public drp(bjs bjs2) {
        this.setTitle("ParticleSystem properties");
        this.setPreferredSize(new Dimension(600, 350));
        this.eBL = bjs2;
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
        this.l(jPanel);
        this.addTab("Position", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.r(jPanel);
        this.addTab("Gravity&Velocity", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.s(jPanel);
        this.addTab("Scales", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.q(jPanel);
        this.addTab("Point data", jPanel);
    }

    private void b(JPanel jPanel) {
        cj cj2 = new cj("GUID", this.eBL.getGUID().toString());
        jPanel.add(cj2);
        this.aBZ = new JButton("Save As Template");
        this.aBZ.addActionListener(new amy(this));
        jPanel.add(this.aBZ);
    }

    private void q(JPanel jPanel) {
        this.eBS = new gzz("PointSize", Float.toString(this.eBL.OD()));
        jPanel.add(this.eBS);
        this.eBU = new gzz("MinSize", Float.toString(this.eBL.OF()));
        jPanel.add(this.eBU);
        this.eBT = new gzz("MaxSize", Float.toString(this.eBL.OE()));
        jPanel.add(this.eBT);
        this.eBV = new gzz("NumberOfEmittingParticles", Integer.toString(this.eBL.OK()));
        jPanel.add(this.eBV);
        this.eBX = new gzz("MaxNumberOfParticlesInAction", Integer.toString(this.eBL.OL()));
        jPanel.add(this.eBX);
        this.eBY = new gzz("FadeTime", Float.toString(this.eBL.OJ()));
        jPanel.add(this.eBY);
        this.aBa = new gzz("TextureName", this.eBL.getTextureName());
        jPanel.add(this.aBa);
    }

    private void i(JPanel jPanel) {
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.eBL.OB();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.eCb = new lza(color, "Choose Emit color for GUID[" + this.eBL.getGUID() + "]");
        this.eCb.getColorSelectionModel().addChangeListener(new amz(this));
        this.eBM = new lhb(this, this.eCb, "EmitColor", color);
        jPanel.add(this.eBM);
        sFColorRGBA = this.eBL.OC();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.eCc = new lza(color, "Choose Fade color for GUID[" + this.eBL.getGUID() + "]");
        this.eCc.getColorSelectionModel().addChangeListener(new amt(this));
        this.eBN = new lhb(this, this.eCc, "FadeColor", color);
        jPanel.add(this.eBN);
        int n2 = 0;
        if (this.eBL.OM()) {
            n2 = 1;
        }
        this.eCd = new ahb("Blend Alpha Only:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.eCd);
    }

    private void l(JPanel jPanel) {
        this.Zj = new jzu("Position", this.eBL.getPosition());
        jPanel.add(this.Zj);
    }

    private void r(JPanel jPanel) {
        this.eBZ = new jzu("Gravity", this.eBL.Oz());
        jPanel.add(this.eBZ);
        this.eCa = new jzu("StartVelocity", this.eBL.OA());
        jPanel.add(this.eCa);
        this.eCe = new gzz("AngleStart1", Float.toString(this.eBL.ON()));
        jPanel.add(this.eCe);
        this.eCf = new gzz("AngleStart2", Float.toString(this.eBL.OO()));
        jPanel.add(this.eCf);
    }

    private void s(JPanel jPanel) {
        this.eBO = new gzz("ScaleA", Float.toString(this.eBL.OG()));
        jPanel.add(this.eBO);
        this.eBP = new gzz("ScaleB", Float.toString(this.eBL.OH()));
        jPanel.add(this.eBP);
        this.eBQ = new gzz("ScaleC", Float.toString(this.eBL.OI()));
        jPanel.add(this.eBQ);
        int n2 = 0;
        if (this.eBL.isConstantSize()) {
            n2 = 1;
        }
        this.eBR = new ahb("ContantSize:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.eBR);
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        this.qx();
        if (this.eCb != null) {
            this.eCb.dispose();
        }
        if (this.eCc != null) {
            this.eCc.dispose();
        }
        this.dispose();
    }

    @Override
    protected void g(ActionEvent actionEvent) {
        if (this.eCb != null) {
            this.eCb.dispose();
        }
        if (this.eCc != null) {
            this.eCc.dispose();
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
        fpi fpi2 = (fpi)this.fx.g(6657);
        fpi2.hD(this.eBL.getGUID());
        fpi2.l(bvd.cUO);
        fpi2.c(this.eBL.getGUID());
        if (this.eBM.hasChanged()) {
            dkh.c(0, this.getClass().getName(), "EmitLnTColor HAS CHANGED!");
            color = this.eBM.getColor();
            f2 = (float)color.getAlpha() / 255.0f;
            f3 = (float)color.getRed() / 255.0f;
            f4 = (float)color.getGreen() / 255.0f;
            f5 = (float)color.getBlue() / 255.0f;
            fpi2.q(new SFColorRGBA(f3, f4, f5, f2));
            n2 |= 0x100;
        }
        if (this.eBN.hasChanged()) {
            dkh.c(0, this.getClass().getName(), "FadeLnTColor HAS CHANGED!");
            color = this.eBN.getColor();
            f2 = (float)color.getAlpha() / 255.0f;
            f3 = (float)color.getRed() / 255.0f;
            f4 = (float)color.getGreen() / 255.0f;
            f5 = (float)color.getBlue() / 255.0f;
            fpi2.r(new SFColorRGBA(f3, f4, f5, f2));
            n2 |= 0x200;
        }
        if (this.eBY.hasChanged()) {
            fpi2.aS(Float.parseFloat(this.eBY.ait()));
            n2 |= 0x20000;
        }
        if (this.eBR.hasChanged()) {
            n2 |= 0x400;
            if (this.eBR.getSelectedIndex() == 0) {
                fpi2.setConstantSize(false);
                dkh.c(0, this.getClass().getName(), "ContantSize now is FALSE");
            } else {
                dkh.c(0, this.getClass().getName(), "ContantSize now is TRUE");
                fpi2.setConstantSize(true);
            }
            n2 |= 0x400;
        }
        if (this.eBT.hasChanged()) {
            fpi2.cC(Float.parseFloat(this.eBT.ait()));
            n2 |= 0x1000;
        }
        if (this.eBU.hasChanged()) {
            fpi2.cD(Float.parseFloat(this.eBU.ait()));
            n2 |= 0x2000;
        }
        if (this.eBS.hasChanged()) {
            fpi2.cB(Float.parseFloat(this.eBS.ait()));
            n2 |= 0x800;
        }
        if (this.eBO.hasChanged()) {
            fpi2.cE(Float.parseFloat(this.eBO.ait()));
            n2 |= 0x4000;
        }
        if (this.eBP.hasChanged()) {
            fpi2.cF(Float.parseFloat(this.eBP.ait()));
            n2 |= 0x8000;
        }
        if (this.eBQ.hasChanged()) {
            fpi2.cG(Float.parseFloat(this.eBQ.ait()));
            n2 |= 0x10000;
        }
        if (this.eBV.hasChanged()) {
            fpi2.ib(Integer.parseInt(this.eBV.ait()));
            n2 |= 0x40000;
        }
        if (this.eBX.hasChanged()) {
            fpi2.ic(Integer.parseInt(this.eBX.ait()));
            n2 |= 0x20;
        }
        if (this.Zj.hasChanged()) {
            fpi2.setPosition(this.Zj.aaq());
            n2 |= 4;
        }
        if (this.eBZ.hasChanged()) {
            fpi2.U(this.eBZ.aaq());
            n2 |= 0x10;
        }
        if (this.eCa.hasChanged()) {
            fpi2.V(this.eCa.aaq());
            n2 |= 0x80;
        }
        if (this.aBa.hasChanged()) {
            fpi2.setTextureName(this.aBa.ait());
            n2 |= 8;
        }
        if (this.eCd.hasChanged()) {
            n2 |= 0x80000;
            if (this.eCd.getSelectedIndex() == 0) {
                dkh.c(0, this.getClass().getName(), "ModifyAlphaOnlyBlend now is FALSE");
                fpi2.cS(false);
            } else {
                dkh.c(0, this.getClass().getName(), "ModifyAlphaOnlyBlend now is TRUE");
                fpi2.cS(true);
            }
        }
        if (this.eCe.hasChanged()) {
            fpi2.cH(Float.parseFloat(this.eCe.ait()));
            n2 |= 0x100000;
        }
        if (this.eCf.hasChanged()) {
            fpi2.cI(Float.parseFloat(this.eCf.ait()));
            n2 |= 0x200000;
        }
        if (n2 != 0) {
            fpi2.lf(n2);
            this.fx.a(fpi2);
        }
    }

    private void H(SFColorRGBA sFColorRGBA) {
        dkh.c(0, this.getClass().getName(), "Setting EmitColor??");
        fpi fpi2 = (fpi)this.fx.g(6657);
        fpi2.lf(256);
        fpi2.hD(this.eBL.getGUID());
        fpi2.l(bvd.cUO);
        fpi2.c(this.eBL.getGUID());
        fpi2.q(sFColorRGBA);
        this.fx.a(fpi2);
    }

    private void I(SFColorRGBA sFColorRGBA) {
        dkh.c(0, this.getClass().getName(), "Setting FadeColor??");
        fpi fpi2 = (fpi)this.fx.g(6657);
        fpi2.lf(512);
        fpi2.hD(this.eBL.getGUID());
        fpi2.l(bvd.cUO);
        fpi2.c(this.eBL.getGUID());
        fpi2.r(sFColorRGBA);
        this.fx.a(fpi2);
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
                gky2.wu(10);
                try {
                    gky2.setFileName(((File)object).getAbsolutePath());
                    dkh.c(0, this.getClass().getName(), "Thg SaveFile is:" + object);
                }
                catch (Exception exception) {
                    dkh.c(4, this.getClass().getName(), "SFFile Not Found.. New SFFile!");
                }
                gky2.c(this.eBL.getGUID());
                this.fx.a(gky2);
                String string3 = "Saving ParticleSystemTemplate [" + object + "]";
                dkh.c(0, this.getClass().getName(), string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    static /* synthetic */ void a(drp drp2, ActionEvent actionEvent) {
        drp2.w(actionEvent);
    }

    static /* synthetic */ lza a(drp drp2) {
        return drp2.eCb;
    }

    static /* synthetic */ void a(drp drp2, SFColorRGBA sFColorRGBA) {
        drp2.H(sFColorRGBA);
    }

    static /* synthetic */ lhb b(drp drp2) {
        return drp2.eBM;
    }

    static /* synthetic */ lza c(drp drp2) {
        return drp2.eCc;
    }

    static /* synthetic */ void b(drp drp2, SFColorRGBA sFColorRGBA) {
        drp2.I(sFColorRGBA);
    }

    static /* synthetic */ lhb d(drp drp2) {
        return drp2.eBN;
    }
}

