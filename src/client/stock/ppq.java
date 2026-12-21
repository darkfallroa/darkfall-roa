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
import spenefett.util.SFDarkfallConfig;

public class ppq
extends nzy {
    private dwj cays = null;
    private nvt bwdk = null;
    nyi cayt = null;
    nyi cayu = null;
    private nym cayv = null;
    private nym cayw = null;
    private nym cayx = null;
    private nwf cayy = null;
    private nym cayz = null;
    private nym caza = null;
    private nym cazb = null;
    private nym cazc = null;
    private nym cazd = null;
    private nym caze = null;
    private nym cazf = null;
    private nym cazg = null;
    private nyo cagd = null;
    private nyo cazh = null;
    private nyo cazi = null;
    nwe cazj = null;
    nwe cazk = null;
    private JButton caoo = null;
    private nwf cazl = null;
    private nym cazm = null;
    private nym cazn = null;

    public ppq(dwj dwj2) {
        this.setTitle("ParticleSystem properties");
        this.setPreferredSize(new Dimension(600, 350));
        this.cays = dwj2;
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
        this.aak(jPanel);
        this.aaa("Position", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aaq(jPanel);
        this.aaa("Gravity&Velocity", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aar(jPanel);
        this.aaa("Scales", jPanel);
        jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout(0));
        this.aap(jPanel);
        this.aaa("Point data", jPanel);
    }

    private void aaj(JPanel jPanel) {
        nyf nyf2 = new nyf("GUID", this.cays.getGUID().toString());
        jPanel.add(nyf2);
        this.caoo = new JButton("Save As Template");
        this.caoo.addActionListener(new ppr(this));
        jPanel.add(this.caoo);
    }

    private void aap(JPanel jPanel) {
        this.cayz = new nym("PointSize", Float.toString(this.cays.jwx()));
        jPanel.add(this.cayz);
        this.cazb = new nym("MinSize", Float.toString(this.cays.jwz()));
        jPanel.add(this.cazb);
        this.caza = new nym("MaxSize", Float.toString(this.cays.jwy()));
        jPanel.add(this.caza);
        this.cazc = new nym("NumberOfEmittingParticles", Integer.toString(this.cays.jxe()));
        jPanel.add(this.cazc);
        this.caze = new nym("MaxNumberOfParticlesInAction", Integer.toString(this.cays.jxf()));
        jPanel.add(this.caze);
        this.cazf = new nym("FadeTime", Float.toString(this.cays.jxd()));
        jPanel.add(this.cazf);
        this.cazg = new nym("TextureName", this.cays.getTextureName());
        jPanel.add(this.cazg);
    }

    private void aal(JPanel jPanel) {
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.cays.jwv();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.cazj = new nwe(color, "Choose Emit color for GUID[" + String.valueOf(this.cays.getGUID()) + "]");
        this.cazj.tel().addChangeListener(new pps(this));
        this.cayt = new nyi(this, this.cazj, "EmitColor", color);
        jPanel.add(this.cayt);
        sFColorRGBA = this.cays.jww();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.cazk = new nwe(color, "Choose Fade color for GUID[" + String.valueOf(this.cays.getGUID()) + "]");
        this.cazk.tel().addChangeListener(new ppt(this));
        this.cayu = new nyi(this, this.cazk, "FadeColor", color);
        jPanel.add(this.cayu);
        int n = 0;
        if (this.cays.jxg()) {
            n = 1;
        }
        this.cazl = new nwf("Blend Alpha Only:", (Object[])new String[]{"FALSE", "TRUE"}, n);
        jPanel.add(this.cazl);
    }

    private void aak(JPanel jPanel) {
        this.cagd = new nyo("Position", this.cays.getPosition());
        jPanel.add(this.cagd);
    }

    private void aaq(JPanel jPanel) {
        this.cazh = new nyo("Gravity", this.cays.jwt());
        jPanel.add(this.cazh);
        this.cazi = new nyo("StartVelocity", this.cays.jwu());
        jPanel.add(this.cazi);
        this.cazm = new nym("AngleStart1", Float.toString(this.cays.jxh()));
        jPanel.add(this.cazm);
        this.cazn = new nym("AngleStart2", Float.toString(this.cays.jxi()));
        jPanel.add(this.cazn);
    }

    private void aar(JPanel jPanel) {
        this.cayv = new nym("ScaleA", Float.toString(this.cays.jxa()));
        jPanel.add(this.cayv);
        this.cayw = new nym("ScaleB", Float.toString(this.cays.jxb()));
        jPanel.add(this.cayw);
        this.cayx = new nym("ScaleC", Float.toString(this.cays.jxc()));
        jPanel.add(this.cayx);
        int n = 0;
        if (this.cays.isConstantSize()) {
            n = 1;
        }
        this.cayy = new nwf("ContantSize:", (Object[])new String[]{"FALSE", "TRUE"}, n);
        jPanel.add(this.cayy);
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        this.tgg();
        if (this.cazj != null) {
            this.cazj.dispose();
        }
        if (this.cazk != null) {
            this.cazk.dispose();
        }
        this.dispose();
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        if (this.cazj != null) {
            this.cazj.dispose();
        }
        if (this.cazk != null) {
            this.cazk.dispose();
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
        gfd gfd2 = (gfd)this.bwdk.aac(6657);
        gfd2.bfa(this.cays.getGUID());
        gfd2.aal(net.bowf);
        gfd2.ahm(this.cays.getGUID());
        if (this.cayt.nbh()) {
            nhv.aav(0, this.getClass().getName(), "EmitLnTColor HAS CHANGED!");
            color = this.cayt.getColor();
            f = (float)color.getAlpha() / 255.0f;
            f2 = (float)color.getRed() / 255.0f;
            f3 = (float)color.getGreen() / 255.0f;
            f4 = (float)color.getBlue() / 255.0f;
            gfd2.aay(new SFColorRGBA(f2, f3, f4, f));
            n |= 0x100;
        }
        if (this.cayu.nbh()) {
            nhv.aav(0, this.getClass().getName(), "FadeLnTColor HAS CHANGED!");
            color = this.cayu.getColor();
            f = (float)color.getAlpha() / 255.0f;
            f2 = (float)color.getRed() / 255.0f;
            f3 = (float)color.getGreen() / 255.0f;
            f4 = (float)color.getBlue() / 255.0f;
            gfd2.aaz(new SFColorRGBA(f2, f3, f4, f));
            n |= 0x200;
        }
        if (this.cazf.nbh()) {
            gfd2.apn(Float.parseFloat(this.cazf.ter()));
            n |= 0x20000;
        }
        if (this.cayy.nbh()) {
            n |= 0x400;
            if (this.cayy.nlf() == 0) {
                gfd2.setConstantSize(false);
                nhv.aav(0, this.getClass().getName(), "ContantSize now is FALSE");
            } else {
                nhv.aav(0, this.getClass().getName(), "ContantSize now is TRUE");
                gfd2.setConstantSize(true);
            }
            n |= 0x400;
        }
        if (this.caza.nbh()) {
            gfd2.aqb(Float.parseFloat(this.caza.ter()));
            n |= 0x1000;
        }
        if (this.cazb.nbh()) {
            gfd2.aqc(Float.parseFloat(this.cazb.ter()));
            n |= 0x2000;
        }
        if (this.cayz.nbh()) {
            gfd2.aqa(Float.parseFloat(this.cayz.ter()));
            n |= 0x800;
        }
        if (this.cayv.nbh()) {
            gfd2.aqd(Float.parseFloat(this.cayv.ter()));
            n |= 0x4000;
        }
        if (this.cayw.nbh()) {
            gfd2.aqe(Float.parseFloat(this.cayw.ter()));
            n |= 0x8000;
        }
        if (this.cayx.nbh()) {
            gfd2.aqf(Float.parseFloat(this.cayx.ter()));
            n |= 0x10000;
        }
        if (this.cazc.nbh()) {
            gfd2.cfi(Integer.parseInt(this.cazc.ter()));
            n |= 0x40000;
        }
        if (this.caze.nbh()) {
            gfd2.cfj(Integer.parseInt(this.caze.ter()));
            n |= 0x20;
        }
        if (this.cagd.nbh()) {
            gfd2.setPosition(this.cagd.lhw());
            n |= 4;
        }
        if (this.cazh.nbh()) {
            gfd2.agn(this.cazh.lhw());
            n |= 0x10;
        }
        if (this.cazi.nbh()) {
            gfd2.ago(this.cazi.lhw());
            n |= 0x80;
        }
        if (this.cazg.nbh()) {
            gfd2.setTextureName(this.cazg.ter());
            n |= 8;
        }
        if (this.cazl.nbh()) {
            n |= 0x80000;
            if (this.cazl.nlf() == 0) {
                nhv.aav(0, this.getClass().getName(), "ModifyAlphaOnlyBlend now is FALSE");
                gfd2.auc(false);
            } else {
                nhv.aav(0, this.getClass().getName(), "ModifyAlphaOnlyBlend now is TRUE");
                gfd2.auc(true);
            }
        }
        if (this.cazm.nbh()) {
            gfd2.aqg(Float.parseFloat(this.cazm.ter()));
            n |= 0x100000;
        }
        if (this.cazn.nbh()) {
            gfd2.aqh(Float.parseFloat(this.cazn.ter()));
            n |= 0x200000;
        }
        if (n != 0) {
            gfd2.cqx(n);
            this.bwdk.aaa(gfd2);
        }
    }

    void adb(SFColorRGBA sFColorRGBA) {
        nhv.aav(0, this.getClass().getName(), "Setting EmitColor??");
        gfd gfd2 = (gfd)this.bwdk.aac(6657);
        gfd2.cqx(256);
        gfd2.bfa(this.cays.getGUID());
        gfd2.aal(net.bowf);
        gfd2.ahm(this.cays.getGUID());
        gfd2.aay(sFColorRGBA);
        this.bwdk.aaa(gfd2);
    }

    void adc(SFColorRGBA sFColorRGBA) {
        nhv.aav(0, this.getClass().getName(), "Setting FadeColor??");
        gfd gfd2 = (gfd)this.bwdk.aac(6657);
        gfd2.cqx(512);
        gfd2.bfa(this.cays.getGUID());
        gfd2.aal(net.bowf);
        gfd2.ahm(this.cays.getGUID());
        gfd2.aaz(sFColorRGBA);
        this.bwdk.aaa(gfd2);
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
                hge2.cvj(10);
                try {
                    hge2.setFileName(((File)object).getAbsolutePath());
                    nhv.aav(0, this.getClass().getName(), "Thg SaveFile is:" + String.valueOf(object));
                }
                catch (Exception exception) {
                    nhv.aav(4, this.getClass().getName(), "SFFile Not Found.. New SFFile!");
                }
                hge2.ahm(this.cays.getGUID());
                this.bwdk.aaa(hge2);
                String string3 = "Saving ParticleSystemTemplate [" + String.valueOf(object) + "]";
                nhv.aav(0, this.getClass().getName(), string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }
}

