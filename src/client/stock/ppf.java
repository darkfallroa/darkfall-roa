// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;

public class ppf
extends nzd {
    private nvt bwdk = null;
    private Dimension bwny = new Dimension(400, 600);
    private dwh caxv;
    nyc caxw;
    private nyo cagd;
    nyc caxx;
    private nwp caxy;
    nzt caxz;
    nzt caya;
    nyi cayb;
    nwe cayc;
    nyc cayd;
    nzt caye;
    nwf cayf;
    private JPanel cayg;
    private JPanel cayh;

    public ppf(dwh dwh2) {
        super(false);
        this.caxv = dwh2;
        this.tge();
        this.setPreferredSize(this.bwny);
        this.setTitle("Spherical Light [" + String.valueOf(this.caxv.getGUID()) + "] Properties");
        this.setClosable(true);
        this.pack();
    }

    private void tge() {
        Box box2 = Box.createVerticalBox();
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.caxw = new nyc("Light On", this.caxv.isOn(), false);
        this.caxw.aac(new ppg(this));
        jPanel.add(this.caxw);
        this.cagd = new nyo("Position", this.caxv.getPosition(), true);
        this.cagd.aad(new ppi(this));
        jPanel.add(this.cagd);
        this.caxx = new nyc("InnerLight On", this.caxv.isInnerOn(), false);
        this.caxx.aac(new ppj(this));
        jPanel.add(this.caxx);
        this.cayd = new nyc("OuterLight On", this.caxv.isOuterOn(), false);
        this.cayd.aac(new ppk(this));
        jPanel.add(this.cayd);
        box2.add(jPanel);
        this.cayg = new JPanel(new FlowLayout(2));
        this.cayg.setBorder(BorderFactory.createTitledBorder("Inner Light Properties"));
        this.caxy = new nwp("Inner Texturename", this.caxv.jwq(), false);
        this.caxy.ebu(23);
        this.caxy.aab(new ppl(this));
        this.cayg.add(this.caxy);
        this.caxz = new nzt("Inner Radius", 0.0f, 10.0f, this.caxv.getInnerRadius(), 2, false);
        this.caxz.aab(new ppm(this));
        this.cayg.add(this.caxz);
        this.caya = new nzt("Inner Intensity", 0.0f, 1.0f, this.caxv.getInnerIntensity(), 2, false);
        this.caya.aab(new ppn(this));
        this.cayg.add(this.caya);
        this.cayc = new nwe(this.caxv.getInnerColor().getColor(), "Choose Inner color for GUID[" + String.valueOf(this.caxv.getGUID()) + "]");
        this.cayc.tel().addChangeListener(new ppo(this));
        this.cayb = new nyi(this, this.cayc, "InnerColor", this.caxv.getInnerColor().getColor(), false);
        this.cayg.add(this.cayb);
        box2.add(this.cayg);
        this.cayh = new JPanel(new FlowLayout(2));
        this.cayh.setBorder(BorderFactory.createTitledBorder("Outer Light Properties"));
        Object[] objectArray = new String[]{"0", "1", "2", "3"};
        this.cayf = new nwf("OuterColorNumber", objectArray, this.caxv.getOuterColorNumber(), false);
        this.cayf.aaa(new ppp(this));
        this.cayh.add(this.cayf);
        this.caye = new nzt("Outer Radius", 0.0f, 20.0f, this.caxv.getOuterRadius(), 2, false);
        this.caye.aab(new pph(this));
        this.cayh.add(this.caye);
        box2.add(this.cayh);
        this.bwhv.add(box2);
    }

    void ada(SFColorRGBA sFColorRGBA) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setInnerColor(sFColorRGBA);
        fyz2.cpu(fyz.aipb);
        this.bwdk.aaa(fyz2);
    }

    void bbc(float f) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setInnerRadius(f);
        fyz2.cpu(fyz.aioy);
        this.bwdk.aaa(fyz2);
    }

    void baw(float f) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setInnerIntensity(f);
        fyz2.cpu(fyz.aipa);
        this.bwdk.aaa(fyz2);
    }

    void bbd(float f) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setOuterRadius(f);
        fyz2.cpu(fyz.aioz);
        this.bwdk.aaa(fyz2);
    }

    void edt(int n) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setOuterColorNumber(n);
        fyz2.cpu(fyz.aipd);
        this.bwdk.aaa(fyz2);
    }

    void bsd(boolean bl) {
        if (this.caxv.jwq() != null && !this.caxv.jwq().equals("") || !bl) {
            fyz fyz2 = (fyz)this.bwdk.aac(1538);
            fyz2.bfa(this.caxv.getGUID());
            fyz2.aal(net.boyu);
            fyz2.setInnerOn(bl);
            fyz2.cpu(fyz.aipf);
            this.bwdk.aaa(fyz2);
        } else {
            JOptionPane.showInternalMessageDialog(this, "Must set Texture before inner Light can be turned on!");
            this.caxx.bqs(false);
        }
    }

    void bse(boolean bl) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setOuterOn(bl);
        fyz2.cpu(fyz.aipe);
        this.bwdk.aaa(fyz2);
    }

    void bsf(boolean bl) {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setOn(bl);
        fyz2.cpu(fyz.aiow);
        this.bwdk.aaa(fyz2);
    }

    void ubg() {
        fyz fyz2 = (fyz)this.bwdk.aac(1538);
        fyz2.bfa(this.caxv.getGUID());
        fyz2.aal(net.boyu);
        fyz2.setPosition(this.cagd.lhw());
        fyz2.cpu(fyz.ModifyPosition);
        this.bwdk.aaa(fyz2);
    }

    void ubh() {
        lqo lqo2 = this.aaa(new pxa("dds", "Texture Files (*.dds)"), SFDarkfallConfig.bprh + "texture//dds");
        if (lqo2 != null) {
            String string = lqo2.getAbsolutePath();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            nhv.aav(0, this.getClass().getName(), "textureNameButtonPressed() : MeshDir = " + string2);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                this.caxy.bvb(string);
                fyz fyz2 = (fyz)this.bwdk.aac(1538);
                fyz2.bfa(this.caxv.getGUID());
                fyz2.aal(net.boyu);
                fyz2.setTextureName(string);
                fyz2.cpu(fyz.aipc);
                this.bwdk.aaa(fyz2);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot choose a file outside of the Install directory!", "Error", 0);
            }
        }
    }

    private lqo aaa(pxa pxa2, String string) {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            nwx2.addChoosableFileFilter(pxa2);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return null;
        }
        lqo lqo2 = null;
        if (n == 0) {
            lqo2 = nwx2.tfa();
        }
        return lqo2;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

