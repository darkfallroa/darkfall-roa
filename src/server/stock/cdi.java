// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class cdi
extends dqj {
    private frh fx = null;
    private lza dzk;
    private izh dzl;
    private bfz dzm;
    private lke dzn;
    private lke dzo;
    private Dimension dP = new Dimension(350, 220);

    public cdi(izh izh2) {
        super(false);
        this.dzl = izh2;
        if (this.dzl.bMy() == null) {
            this.dzl.a(new bfy());
            JOptionPane.showInternalMessageDialog(this, "This Object has problems. Close the TintColor dialog and save the world!", "ERROR", 0);
        }
        this.setPreferredSize(this.dP);
        this.setIconifiable(false);
        this.setMaximizable(false);
        this.setClosable(true);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.dzk = new lza(this.dzl.bMy().LA().getColor(), "Mesh Tint Color");
        this.dzk.getColorSelectionModel().addChangeListener(new rn(this));
        this.dzm = new bfz(this, this.dzk, "Mesh Tint Color", this.dzl.bMy().LA().getColor(), false);
        jPanel.add(this.dzm);
        this.dzo = new lke("Power", 0.0f, 1.0f, this.dzl.bMy().getPower(), 2, false);
        this.dzo.a(new ro(this));
        jPanel.add(this.dzo);
        if (act.agO) {
            this.dzn = new lke("Multiplyer", 0.0f, 10.0f, this.dzl.bMy().LB(), 2, false);
            this.dzn.a(new rp(this));
            jPanel.add(this.dzn);
        }
        this.ezQ.add(jPanel);
    }

    private void u(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.dzn.getValue());
        this.dzl.bMy().p(sFColorRGBA);
        this.kY(3);
    }

    private void dw(float f2) {
        this.dzl.bMy().setPower(f2);
        this.kY(5);
    }

    private void dx(float f2) {
        this.dzl.bMy().ce(f2);
        this.kY(9);
    }

    private void kY(int n2) {
        fni fni2 = (fni)this.fx.g(1032);
        fni2.tT(n2);
        if ((n2 & 2) != 0) {
            fni2.p(this.dzl.bMy().LA());
        }
        if ((n2 & 4) != 0) {
            fni2.setPower(this.dzl.bMy().getPower());
        }
        if ((n2 & 8) != 0) {
            fni2.D(this.dzl.bMy().LB());
        }
        fni2.hD(this.dzl.getGUID());
        fni2.l(bvd.cVT);
        this.fx.a(fni2);
        dkh.c(0, this.getClass().getSimpleName(), "getMeshTint() : Sending Msg");
    }

    public izh abZ() {
        return this.dzl;
    }

    public void b(izh izh2) {
        this.dzl = izh2;
    }

    public frh ca() {
        return this.fx;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ lza a(cdi cdi2) {
        return cdi2.dzk;
    }

    static /* synthetic */ void a(cdi cdi2, SFColorRGBA sFColorRGBA) {
        cdi2.u(sFColorRGBA);
    }

    static /* synthetic */ bfz b(cdi cdi2) {
        return cdi2.dzm;
    }

    static /* synthetic */ lke c(cdi cdi2) {
        return cdi2.dzo;
    }

    static /* synthetic */ void a(cdi cdi2, float f2) {
        cdi2.dw(f2);
    }

    static /* synthetic */ lke d(cdi cdi2) {
        return cdi2.dzn;
    }

    static /* synthetic */ void b(cdi cdi2, float f2) {
        cdi2.dx(f2);
    }
}

