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

public class bcf
extends dqj {
    private frh fx = null;
    private Dimension dP = new Dimension(400, 600);
    private lyr bwU;
    private dwq bwV;
    private jzu Zj;
    private dwq bwW;
    private cow bwX;
    private lke bwY;
    private lke bwZ;
    private lhb bxa;
    private lza bxb;
    private dwq bxc;
    private lke bxd;
    private ahb bxe;
    private JPanel bxf;
    private JPanel bxg;

    public bcf(lyr lyr2) {
        super(false);
        this.bwU = lyr2;
        this.bX();
        this.setPreferredSize(this.dP);
        this.setTitle("Spherical Light [" + this.bwU.getGUID() + "] Properties");
        this.setClosable(true);
        this.pack();
    }

    private void bX() {
        Box box2 = Box.createVerticalBox();
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.bwV = new dwq("Light On", this.bwU.isOn(), false);
        this.bwV.f(new lsp(this));
        jPanel.add(this.bwV);
        this.Zj = new jzu("Position", this.bwU.getPosition(), true);
        this.Zj.g(new lss(this));
        jPanel.add(this.Zj);
        this.bwW = new dwq("InnerLight On", this.bwU.isInnerOn(), false);
        this.bwW.f(new lta(this));
        jPanel.add(this.bwW);
        this.bxc = new dwq("OuterLight On", this.bwU.isOuterOn(), false);
        this.bxc.f(new ltb(this));
        jPanel.add(this.bxc);
        box2.add(jPanel);
        this.bxf = new JPanel(new FlowLayout(2));
        this.bxf.setBorder(BorderFactory.createTitledBorder("Inner Light Properties"));
        this.bwX = new cow("Inner Texturename", this.bwU.csf(), false);
        this.bwX.md(23);
        this.bwX.e(new ltd(this));
        this.bxf.add(this.bwX);
        this.bwY = new lke("Inner Radius", 0.0f, 10.0f, this.bwU.getInnerRadius(), 2, false);
        this.bwY.a(new ltg(this));
        this.bxf.add(this.bwY);
        this.bwZ = new lke("Inner Intensity", 0.0f, 1.0f, this.bwU.getInnerIntensity(), 2, false);
        this.bwZ.a(new lsx(this));
        this.bxf.add(this.bwZ);
        this.bxb = new lza(this.bwU.getInnerColor().getColor(), "Choose Inner color for GUID[" + this.bwU.getGUID() + "]");
        this.bxb.getColorSelectionModel().addChangeListener(new lsy(this));
        this.bxa = new lhb(this, this.bxb, "InnerColor", this.bwU.getInnerColor().getColor(), false);
        this.bxf.add(this.bxa);
        box2.add(this.bxf);
        this.bxg = new JPanel(new FlowLayout(2));
        this.bxg.setBorder(BorderFactory.createTitledBorder("Outer Light Properties"));
        Object[] objectArray = new String[]{"0", "1", "2", "3"};
        this.bxe = new ahb("OuterColorNumber", objectArray, this.bwU.getOuterColorNumber(), false);
        this.bxe.a(new lsz(this));
        this.bxg.add(this.bxe);
        this.bxd = new lke("Outer Radius", 0.0f, 20.0f, this.bwU.getOuterRadius(), 2, false);
        this.bxd.a(new lpt(this));
        this.bxg.add(this.bxd);
        box2.add(this.bxg);
        this.ezQ.add(box2);
    }

    private void o(SFColorRGBA sFColorRGBA) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setInnerColor(sFColorRGBA);
        hjw2.zC(hjw.imP);
        this.fx.a(hjw2);
    }

    private void bY(float f2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setInnerRadius(f2);
        hjw2.zC(hjw.imM);
        this.fx.a(hjw2);
    }

    private void bM(float f2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setInnerIntensity(f2);
        hjw2.zC(hjw.imO);
        this.fx.a(hjw2);
    }

    private void bZ(float f2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setOuterRadius(f2);
        hjw2.zC(hjw.imN);
        this.fx.a(hjw2);
    }

    private void gV(int n2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setOuterColorNumber(n2);
        hjw2.zC(hjw.imQ);
        this.fx.a(hjw2);
    }

    private void cc(boolean bl2) {
        if (this.bwU.csf() != null && !this.bwU.csf().equals("") || !bl2) {
            hjw hjw2 = (hjw)this.fx.g(1538);
            hjw2.hD(this.bwU.getGUID());
            hjw2.l(bvd.cVT);
            hjw2.setInnerOn(bl2);
            hjw2.zC(hjw.imS);
            this.fx.a(hjw2);
        } else {
            JOptionPane.showInternalMessageDialog(this, "Must set Texture before inner Light can be turned on!");
            this.bwW.gs(false);
        }
    }

    private void cd(boolean bl2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setOuterOn(bl2);
        hjw2.zC(hjw.imR);
        this.fx.a(hjw2);
    }

    private void ce(boolean bl2) {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setOn(bl2);
        hjw2.zC(hjw.buX);
        this.fx.a(hjw2);
    }

    private void Iz() {
        hjw hjw2 = (hjw)this.fx.g(1538);
        hjw2.hD(this.bwU.getGUID());
        hjw2.l(bvd.cVT);
        hjw2.setPosition(this.Zj.aaq());
        hjw2.zC(hjw.ModifyPosition);
        this.fx.a(hjw2);
    }

    private void IA() {
        jtz jtz2 = this.a(new fez("dds", "Texture Files (*.dds)"), hip.igT + "texture/" + "/" + "dds");
        if (jtz2 != null) {
            String string = jtz2.getAbsolutePath();
            String string2 = string.substring(0, hip.igT.length());
            dkh.c(0, this.getClass().getName(), "textureNameButtonPressed() : MeshDir = " + string2);
            if (string2.equalsIgnoreCase(hip.igT)) {
                this.bwX.k(string);
                hjw hjw2 = (hjw)this.fx.g(1538);
                hjw2.hD(this.bwU.getGUID());
                hjw2.l(bvd.cVT);
                hjw2.setTextureName(string);
                hjw2.zC(hjw.oT);
                this.fx.a(hjw2);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot choose a file outside of the Install directory!", "Error", 0);
            }
        }
    }

    private jtz a(fez fez2, String string) {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            krn2.addChoosableFileFilter(fez2);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return null;
        }
        jtz jtz2 = null;
        if (n2 == 0) {
            jtz2 = krn2.lR();
        }
        return jtz2;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ dwq a(bcf bcf2) {
        return bcf2.bwV;
    }

    static /* synthetic */ void a(bcf bcf2, boolean bl2) {
        bcf2.ce(bl2);
    }

    static /* synthetic */ void b(bcf bcf2) {
        bcf2.Iz();
    }

    static /* synthetic */ dwq c(bcf bcf2) {
        return bcf2.bwW;
    }

    static /* synthetic */ void b(bcf bcf2, boolean bl2) {
        bcf2.cc(bl2);
    }

    static /* synthetic */ dwq d(bcf bcf2) {
        return bcf2.bxc;
    }

    static /* synthetic */ void c(bcf bcf2, boolean bl2) {
        bcf2.cd(bl2);
    }

    static /* synthetic */ void e(bcf bcf2) {
        bcf2.IA();
    }

    static /* synthetic */ lke f(bcf bcf2) {
        return bcf2.bwY;
    }

    static /* synthetic */ void a(bcf bcf2, float f2) {
        bcf2.bY(f2);
    }

    static /* synthetic */ lke g(bcf bcf2) {
        return bcf2.bwZ;
    }

    static /* synthetic */ void b(bcf bcf2, float f2) {
        bcf2.bM(f2);
    }

    static /* synthetic */ lza h(bcf bcf2) {
        return bcf2.bxb;
    }

    static /* synthetic */ void a(bcf bcf2, SFColorRGBA sFColorRGBA) {
        bcf2.o(sFColorRGBA);
    }

    static /* synthetic */ lhb i(bcf bcf2) {
        return bcf2.bxa;
    }

    static /* synthetic */ ahb j(bcf bcf2) {
        return bcf2.bxe;
    }

    static /* synthetic */ void a(bcf bcf2, int n2) {
        bcf2.gV(n2);
    }

    static /* synthetic */ lke k(bcf bcf2) {
        return bcf2.bxd;
    }

    static /* synthetic */ void c(bcf bcf2, float f2) {
        bcf2.bZ(f2);
    }
}

