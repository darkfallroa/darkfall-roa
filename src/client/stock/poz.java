// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;
import spenefett.util.SFColor;
import spenefett.util.SFVector3;

public class poz
extends nzy {
    private dwf caxe = null;
    private int caxf = 0;
    private nvt bwdk = null;
    private int caxg = 0;
    nyj caxh = null;
    nyj caxi = null;
    nyj caxj = null;
    private nyo cagd = null;
    private nym caxk = null;
    private nyo caxl = null;
    private nyo cavw = null;
    nwe caxm = null;
    nwe caxn = null;
    nwe caxo = null;
    private JButton caxp = null;
    private boolean caxq = false;

    public poz(dwf dwf2) {
        this.setTitle("Light properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.caxe = dwf2;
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
        this.aaa("Color", jPanel);
        if (this.caxe.getObjectType() == 10) {
            this.caxg = 1;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.aao(jPanel);
            this.aaa("DirectionalLight specifics", jPanel);
        } else if (this.caxe.getObjectType() == 8) {
            this.caxg = 4;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.aak(jPanel);
            this.aaa("Position", jPanel);
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.aan(jPanel);
            this.aaa("PointLight specifics", jPanel);
        } else if (this.caxe.getObjectType() == 9) {
            this.caxg = 2;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.aak(jPanel);
            this.aaa("Position", jPanel);
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.aam(jPanel);
            this.aaa("SpotLight specifics", jPanel);
        }
    }

    private void aaj(JPanel jPanel) {
        nyf nyf2 = null;
        nyf2 = new nyf("LightType", bbi.hxo[this.caxe.getObjectType()]);
        jPanel.add(nyf2);
        nyf2 = new nyf("GUID", this.caxe.getGUID().toString());
        jPanel.add(nyf2);
        this.caxp = new JButton("Show Light Gizmo");
        this.caxp.addActionListener(new ppa(this));
        jPanel.add(this.caxp);
    }

    private void aal(JPanel jPanel) {
        SFColor sFColor = null;
        Color color = null;
        sFColor = this.caxe.jwn();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.caxm = new nwe(color, "Choose Ambient color for GUID[" + String.valueOf(this.caxe.getGUID()) + "]");
        this.caxm.tel().addChangeListener(new ppb(this));
        this.caxh = new nyj(this, this.caxm, "Ambient", color);
        jPanel.add(this.caxh);
        sFColor = this.caxe.jwj();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.caxn = new nwe(color, "Choose Diffuse color for GUID[" + String.valueOf(this.caxe.getGUID()) + "]");
        this.caxn.tel().addChangeListener(new ppc(this));
        this.caxi = new nyj(this, this.caxn, "Diffuse", color);
        jPanel.add(this.caxi);
        sFColor = this.caxe.jwk();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.caxo = new nwe(color, "Choose Specular color for GUID[" + String.valueOf(this.caxe.getGUID()) + "]");
        this.caxo.tel().addChangeListener(new ppd(this));
        this.caxj = new nyj(this, this.caxo, "Specular", color);
        jPanel.add(this.caxj);
    }

    private void aam(JPanel jPanel) {
        nhv.aav(4, this.getClass().getName(), ".buildSpotLightingTab  NOT IMPLMENTED!");
    }

    private void aan(JPanel jPanel) {
        this.caxk = new nym("Range", Float.toString(((dwg)this.caxe).getRange()));
        jPanel.add(this.caxk);
    }

    private void aao(JPanel jPanel) {
        if (this.caxe.getObjectType() == 9) {
            this.cavw = new nyo("Direction", ((dwi)this.caxe).jho());
            jPanel.add(this.cavw);
        } else if (this.caxe.getObjectType() == 10) {
            this.cavw = new nyo("Direction", ((dwd)this.caxe).jho());
            jPanel.add(this.cavw);
        }
    }

    private void aak(JPanel jPanel) {
        if (this.caxe.getObjectType() == 9 || this.caxe.getObjectType() == 8) {
            this.cagd = new nyo("Position", ((dwg)this.caxe).getPosition());
            jPanel.add(this.cagd);
        }
    }

    @Override
    protected void aaj(ActionEvent actionEvent) {
        this.tgg();
        if (this.caxm != null) {
            this.caxm.dispose();
        }
        if (this.caxn != null) {
            this.caxn.dispose();
        }
        if (this.caxo != null) {
            this.caxo.dispose();
        }
        this.dispose();
    }

    @Override
    protected void aak(ActionEvent actionEvent) {
        if (this.caxm != null) {
            this.caxm.dispose();
        }
        if (this.caxn != null) {
            this.caxn.dispose();
        }
        if (this.caxo != null) {
            this.caxo.dispose();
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
        fyy fyy2 = (fyy)this.bwdk.aac(1537);
        fyy2.bfa(this.caxe.getGUID());
        fyy2.aal(net.bowf);
        if (this.caxh.nbh()) {
            color = this.caxh.getColor();
            f = color.getRed();
            f2 = color.getGreen();
            f3 = color.getBlue();
            fyy2.aaa(new SFColor(f /= 255.0f, f2 /= 255.0f, f3 /= 255.0f));
            n |= 8;
        }
        if (this.caxi.nbh()) {
            color = this.caxi.getColor();
            f = color.getRed();
            f2 = color.getGreen();
            f3 = color.getBlue();
            fyy2.aab(new SFColor(f /= 255.0f, f2 /= 255.0f, f3 /= 255.0f));
            n |= 0x10;
        }
        if (this.caxj.nbh()) {
            color = this.caxj.getColor();
            f = color.getRed();
            f2 = color.getGreen();
            f3 = color.getBlue();
            fyy2.aac(new SFColor(f /= 255.0f, f2 /= 255.0f, f3 /= 255.0f));
            n |= 0x20;
        }
        if (this.caxe.getObjectType() == 10) {
            this.aaa(n, fyy2);
        } else if (this.caxe.getObjectType() == 8) {
            this.aab(n, fyy2);
        } else if (this.caxe.getObjectType() == 9) {
            this.aac(n, fyy2);
        }
    }

    private void aaa(int n, fyy fyy2) {
        if (this.cavw.nbh()) {
            SFVector3 sFVector3 = this.cavw.lhw();
            fyy2.agl(sFVector3);
            n |= 0x40;
            nhv.aav(0, this.getClass().getName(), "DirectionalLight Direction has changed! New Dir:" + String.valueOf(sFVector3));
        }
        if (n != 0) {
            fyy2.cpt(n |= 1);
            this.bwdk.aaa(fyy2);
        }
    }

    private void aab(int n, fyy fyy2) {
        if (this.caxk.nbh()) {
            float f = 0.0f;
            try {
                f = Float.parseFloat(this.caxk.ter());
            }
            catch (Exception exception) {
                System.out.println("The Range string is not FLOAT compatible!");
            }
            n |= 0x100;
            fyy2.setRange(f);
        }
        if (this.cagd.nbh()) {
            SFVector3 sFVector3 = this.cagd.lhw();
            fyy2.setPosition(sFVector3);
            n |= 0x80;
            nhv.aav(0, this.getClass().getName(), "PointLight Position has changed! New Pos:" + String.valueOf(sFVector3));
        }
        if (n != 0) {
            fyy2.cpt(n |= 4);
            this.bwdk.aaa(fyy2);
        }
    }

    private void aac(int n, fyy fyy2) {
        if (n != 0) {
            fyy2.cpt(n |= 2);
            this.bwdk.aaa(fyy2);
        }
    }

    void aad(SFColor sFColor) {
        fyy fyy2 = (fyy)this.bwdk.aac(1537);
        fyy2.cpt(8 | this.caxg);
        fyy2.bfa(this.caxe.getGUID());
        fyy2.aal(net.bowf);
        fyy2.aaa(sFColor);
        this.bwdk.aaa(fyy2);
    }

    void aae(SFColor sFColor) {
        fyy fyy2 = (fyy)this.bwdk.aac(1537);
        fyy2.cpt(0x10 | this.caxg);
        fyy2.bfa(this.caxe.getGUID());
        fyy2.aal(net.bowf);
        fyy2.aab(sFColor);
        this.bwdk.aaa(fyy2);
    }

    void aaf(SFColor sFColor) {
        fyy fyy2 = (fyy)this.bwdk.aac(1537);
        fyy2.cpt(0x20 | this.caxg);
        fyy2.bfa(this.caxe.getGUID());
        fyy2.aal(net.bowf);
        fyy2.aac(sFColor);
        this.bwdk.aaa(fyy2);
    }

    void agx(ActionEvent actionEvent) {
        if (!this.caxq && this.caxe.getObjectType() != 10) {
            this.ubf();
            this.caxq = true;
        }
    }

    private void ubf() {
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.cvj(17);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.ahm(this.caxe.getGUID());
        this.bwdk.aaa(hge2);
    }
}

