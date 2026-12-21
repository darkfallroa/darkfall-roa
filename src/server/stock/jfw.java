// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

public class jfw
extends dqj
implements ActionListener {
    private frh fx = null;
    private lke jyE = null;
    private jzu jyF = null;
    private jzu Zk = null;
    private lpf jyG = null;
    private drw jyH = null;

    public jfw(drw drw2) {
        assert (drw2 != null) : "Cannot show dialog for NULL Hemisphere object!";
        this.jyH = drw2;
        this.setTitle("Hemisphere Properties");
        this.setSize(400, 300);
        this.setClosable(true);
        this.qw();
    }

    private void qw() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.jyE = new lke("Scale", 0.0f, 1.0f, this.jyH.getScale(), 2);
        this.jyE.a(new hqj(this));
        jPanel.add(this.jyE);
        this.jyF = new jzu("Translation", this.jyH.kD());
        jPanel.add(this.jyF);
        this.Zk = new jzu("Rotation", this.jyH.getRotation());
        jPanel.add(this.Zk);
        if (this.jyG == null) {
            this.jyG = new lpf(this.jyH.kE(), "Cloud Textures");
            this.jyG.b(new tc(this));
        }
        jPanel.add(this.jyG);
        this.ezQ.add(jPanel);
    }

    @Override
    protected void qx() {
        ear ear2 = (ear)this.fx.g(1796);
        ear2.hD(this.jyH.getGUID());
        ear2.l(bvd.cVT);
        if (this.jyF.hasChanged()) {
            ear2.pN(ear2.azA() | 4);
            ear2.s(this.jyF.aaq());
        }
        if (this.Zk.hasChanged()) {
            ear2.pN(ear2.azA() | 8);
            ear2.setRotation(this.Zk.aaq());
        }
        if (ear2.azA() != 0) {
            this.fx.a(ear2);
        }
    }

    private void iG(float f2) {
        ear ear2 = (ear)this.fx.g(1796);
        ear2.pN(16);
        ear2.hD(this.jyH.getGUID());
        ear2.l(bvd.cVT);
        ear2.setScale(f2);
        this.fx.a(ear2);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ lke a(jfw jfw2) {
        return jfw2.jyE;
    }

    static /* synthetic */ void a(jfw jfw2, float f2) {
        jfw2.iG(f2);
    }
}

