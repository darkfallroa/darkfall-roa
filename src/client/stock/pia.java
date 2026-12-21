// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pia
extends nzd {
    private nvt bwdk = null;
    nwe cafl;
    private duw cafm;
    nyj cafn;
    nzt cafo;
    nzt cafp;
    private Dimension bwny = new Dimension(350, 220);

    public pia(duw duw2) {
        super(false);
        this.cafm = duw2;
        if (this.cafm.jsk() == null) {
            this.cafm.aaa(new dux());
            JOptionPane.showInternalMessageDialog(this, "This Object has problems. Close the TintColor dialog and save the world!", "ERROR", 0);
        }
        this.setPreferredSize(this.bwny);
        this.setIconifiable(false);
        this.setMaximizable(false);
        this.setClosable(true);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cafl = new nwe(this.cafm.jsk().gvs().getColor(), "Mesh Tint Color");
        this.cafl.tel().addChangeListener(new pib(this));
        this.cafn = new nyj(this, this.cafl, "Mesh Tint Color", this.cafm.jsk().gvs().getColor(), false);
        jPanel.add(this.cafn);
        this.cafp = new nzt("Power", 0.0f, 1.0f, this.cafm.jsk().ghz(), 2, false);
        this.cafp.aab(new pic(this));
        jPanel.add(this.cafp);
        if (SFWorldbuilderGlobals.bvxi) {
            this.cafo = new nzt("Multiplyer", 0.0f, 10.0f, this.cafm.jsk().jsq(), 2, false);
            this.cafo.aab(new pid(this));
            jPanel.add(this.cafo);
        }
        this.bwhv.add(jPanel);
    }

    void acq(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.cafo.cod());
        this.cafm.jsk().aak(sFColorRGBA);
        this.edo(3);
    }

    void baj(float f) {
        this.cafm.jsk().abu(f);
        this.edo(5);
    }

    void bak(float f) {
        this.cafm.jsk().aph(f);
        this.edo(9);
    }

    private void edo(int n) {
        gdn gdn2 = (gdn)this.bwdk.aac(1032);
        gdn2.cqq(n);
        if ((n & 2) != 0) {
            gdn2.aak(this.cafm.jsk().gvs());
        }
        if ((n & 4) != 0) {
            gdn2.abu(this.cafm.jsk().ghz());
        }
        if ((n & 8) != 0) {
            gdn2.arz(this.cafm.jsk().jsq());
        }
        gdn2.bfa(this.cafm.getGUID());
        gdn2.aal(net.boyu);
        this.bwdk.aaa(gdn2);
        nhv.aav(0, this.getClass().getSimpleName(), "getMeshTint() : Sending Msg");
    }

    public duw tys() {
        return this.cafm;
    }

    public void aad(duw duw2) {
        this.cafm = duw2;
    }

    public nvt thc() {
        return this.bwdk;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

