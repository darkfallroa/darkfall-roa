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

public class dxd
extends kxu {
    private uj eJf = null;
    private int eJg = 0;
    private frh fx = null;
    private int eJh = 0;
    private bfz eJi = null;
    private bfz eJj = null;
    private bfz eJk = null;
    private jzu Zj = null;
    private gzz eJl = null;
    private jzu eJm = null;
    private jzu amb = null;
    private lza eJn = null;
    private lza eJo = null;
    private lza eJp = null;
    private JButton eJq = null;
    private boolean eJr = false;

    public dxd(uj uj2) {
        this.setTitle("Light properties");
        this.setPreferredSize(new Dimension(450, 300));
        this.eJf = uj2;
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
        this.addTab("Color", jPanel);
        if (this.eJf.getObjectType() == 10) {
            this.eJh = 1;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.v(jPanel);
            this.addTab("DirectionalLight specifics", jPanel);
        } else if (this.eJf.getObjectType() == 8) {
            this.eJh = 4;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.l(jPanel);
            this.addTab("Position", jPanel);
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.u(jPanel);
            this.addTab("PointLight specifics", jPanel);
        } else if (this.eJf.getObjectType() == 9) {
            this.eJh = 2;
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.l(jPanel);
            this.addTab("Position", jPanel);
            jPanel = new JPanel();
            jPanel.setLayout(new FlowLayout(0));
            this.t(jPanel);
            this.addTab("SpotLight specifics", jPanel);
        }
    }

    private void b(JPanel jPanel) {
        cj cj2 = null;
        cj2 = new cj("LightType", kiv.kxa[this.eJf.getObjectType()]);
        jPanel.add(cj2);
        cj2 = new cj("GUID", this.eJf.getGUID().toString());
        jPanel.add(cj2);
        this.eJq = new JButton("Show Light Gizmo");
        this.eJq.addActionListener(new alz(this));
        jPanel.add(this.eJq);
    }

    private void i(JPanel jPanel) {
        SFColor sFColor = null;
        Color color = null;
        sFColor = this.eJf.nS();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.eJn = new lza(color, "Choose Ambient color for GUID[" + this.eJf.getGUID() + "]");
        this.eJn.getColorSelectionModel().addChangeListener(new aly(this));
        this.eJi = new bfz(this, this.eJn, "Ambient", color);
        jPanel.add(this.eJi);
        sFColor = this.eJf.nO();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.eJo = new lza(color, "Choose Diffuse color for GUID[" + this.eJf.getGUID() + "]");
        this.eJo.getColorSelectionModel().addChangeListener(new alx(this));
        this.eJj = new bfz(this, this.eJo, "Diffuse", color);
        jPanel.add(this.eJj);
        sFColor = this.eJf.nP();
        color = new Color(sFColor.R, sFColor.G, sFColor.B);
        this.eJp = new lza(color, "Choose Specular color for GUID[" + this.eJf.getGUID() + "]");
        this.eJp.getColorSelectionModel().addChangeListener(new alw(this));
        this.eJk = new bfz(this, this.eJp, "Specular", color);
        jPanel.add(this.eJk);
    }

    private void t(JPanel jPanel) {
        dkh.c(4, this.getClass().getName(), ".buildSpotLightingTab  NOT IMPLMENTED!");
    }

    private void u(JPanel jPanel) {
        this.eJl = new gzz("Range", Float.toString(((afc)this.eJf).getRange()));
        jPanel.add(this.eJl);
    }

    private void v(JPanel jPanel) {
        if (this.eJf.getObjectType() == 9) {
            this.amb = new jzu("Direction", ((hyj)this.eJf).am());
            jPanel.add(this.amb);
        } else if (this.eJf.getObjectType() == 10) {
            this.amb = new jzu("Direction", ((brk)this.eJf).am());
            jPanel.add(this.amb);
        }
    }

    private void l(JPanel jPanel) {
        if (this.eJf.getObjectType() == 9 || this.eJf.getObjectType() == 8) {
            this.Zj = new jzu("Position", ((afc)this.eJf).getPosition());
            jPanel.add(this.Zj);
        }
    }

    @Override
    protected void e(ActionEvent actionEvent) {
        this.qx();
        if (this.eJn != null) {
            this.eJn.dispose();
        }
        if (this.eJo != null) {
            this.eJo.dispose();
        }
        if (this.eJp != null) {
            this.eJp.dispose();
        }
        this.dispose();
    }

    @Override
    protected void g(ActionEvent actionEvent) {
        if (this.eJn != null) {
            this.eJn.dispose();
        }
        if (this.eJo != null) {
            this.eJo.dispose();
        }
        if (this.eJp != null) {
            this.eJp.dispose();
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
        fcw fcw2 = (fcw)this.fx.g(1537);
        fcw2.hD(this.eJf.getGUID());
        fcw2.l(bvd.cUO);
        if (this.eJi.hasChanged()) {
            color = this.eJi.getColor();
            f2 = color.getRed();
            f3 = color.getGreen();
            f4 = color.getBlue();
            fcw2.a(new SFColor(f2 /= 255.0f, f3 /= 255.0f, f4 /= 255.0f));
            n2 |= 8;
        }
        if (this.eJj.hasChanged()) {
            color = this.eJj.getColor();
            f2 = color.getRed();
            f3 = color.getGreen();
            f4 = color.getBlue();
            fcw2.b(new SFColor(f2 /= 255.0f, f3 /= 255.0f, f4 /= 255.0f));
            n2 |= 0x10;
        }
        if (this.eJk.hasChanged()) {
            color = this.eJk.getColor();
            f2 = color.getRed();
            f3 = color.getGreen();
            f4 = color.getBlue();
            fcw2.c(new SFColor(f2 /= 255.0f, f3 /= 255.0f, f4 /= 255.0f));
            n2 |= 0x20;
        }
        if (this.eJf.getObjectType() == 10) {
            this.a(n2, fcw2);
        } else if (this.eJf.getObjectType() == 8) {
            this.b(n2, fcw2);
        } else if (this.eJf.getObjectType() == 9) {
            this.c(n2, fcw2);
        }
    }

    private void a(int n2, fcw fcw2) {
        if (this.amb.hasChanged()) {
            SFVector3 sFVector3 = this.amb.aaq();
            fcw2.Y(sFVector3);
            n2 |= 0x40;
            dkh.c(0, this.getClass().getName(), "DirectionalLight Direction has changed! New Dir:" + sFVector3);
        }
        if (n2 != 0) {
            fcw2.sD(n2 |= 1);
            this.fx.a(fcw2);
        }
    }

    private void b(int n2, fcw fcw2) {
        if (this.eJl.hasChanged()) {
            float f2 = 0.0f;
            try {
                f2 = Float.parseFloat(this.eJl.ait());
            }
            catch (Exception exception) {
                System.out.println("The Range string is not FLOAT compatible!");
            }
            n2 |= 0x100;
            fcw2.setRange(f2);
        }
        if (this.Zj.hasChanged()) {
            SFVector3 sFVector3 = this.Zj.aaq();
            fcw2.setPosition(sFVector3);
            n2 |= 0x80;
            dkh.c(0, this.getClass().getName(), "PointLight Position has changed! New Pos:" + sFVector3);
        }
        if (n2 != 0) {
            fcw2.sD(n2 |= 4);
            this.fx.a(fcw2);
        }
    }

    private void c(int n2, fcw fcw2) {
        if (n2 != 0) {
            fcw2.sD(n2 |= 2);
            this.fx.a(fcw2);
        }
    }

    private void d(SFColor sFColor) {
        fcw fcw2 = (fcw)this.fx.g(1537);
        fcw2.sD(8 | this.eJh);
        fcw2.hD(this.eJf.getGUID());
        fcw2.l(bvd.cUO);
        fcw2.a(sFColor);
        this.fx.a(fcw2);
    }

    private void e(SFColor sFColor) {
        fcw fcw2 = (fcw)this.fx.g(1537);
        fcw2.sD(0x10 | this.eJh);
        fcw2.hD(this.eJf.getGUID());
        fcw2.l(bvd.cUO);
        fcw2.b(sFColor);
        this.fx.a(fcw2);
    }

    private void f(SFColor sFColor) {
        fcw fcw2 = (fcw)this.fx.g(1537);
        fcw2.sD(0x20 | this.eJh);
        fcw2.hD(this.eJf.getGUID());
        fcw2.l(bvd.cUO);
        fcw2.c(sFColor);
        this.fx.a(fcw2);
    }

    private void bu(ActionEvent actionEvent) {
        if (!this.eJr && this.eJf.getObjectType() != 10) {
            this.axm();
            this.eJr = true;
        }
    }

    private void axm() {
        gky gky2 = (gky)this.fx.g(4097);
        gky2.wu(17);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.c(this.eJf.getGUID());
        this.fx.a(gky2);
    }

    static /* synthetic */ void a(dxd dxd2, ActionEvent actionEvent) {
        dxd2.bu(actionEvent);
    }

    static /* synthetic */ lza a(dxd dxd2) {
        return dxd2.eJn;
    }

    static /* synthetic */ void a(dxd dxd2, SFColor sFColor) {
        dxd2.d(sFColor);
    }

    static /* synthetic */ bfz b(dxd dxd2) {
        return dxd2.eJi;
    }

    static /* synthetic */ lza c(dxd dxd2) {
        return dxd2.eJo;
    }

    static /* synthetic */ void b(dxd dxd2, SFColor sFColor) {
        dxd2.e(sFColor);
    }

    static /* synthetic */ bfz d(dxd dxd2) {
        return dxd2.eJj;
    }

    static /* synthetic */ lza e(dxd dxd2) {
        return dxd2.eJp;
    }

    static /* synthetic */ void c(dxd dxd2, SFColor sFColor) {
        dxd2.f(sFColor);
    }

    static /* synthetic */ bfz f(dxd dxd2) {
        return dxd2.eJk;
    }
}

