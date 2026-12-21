// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;

public class pny
extends nzd
implements ActionListener {
    private nvt bwdk = null;
    nzt cauq = null;
    private nyo bxed = null;
    private nyo bxee = null;
    private nxx caur = null;
    private dvp caus = null;

    public pny(dvp dvp2) {
        assert (dvp2 != null) : "Cannot show dialog for NULL Hemisphere object!";
        this.caus = dvp2;
        this.setTitle("Hemisphere Properties");
        this.setSize(400, 300);
        this.setClosable(true);
        this.tyt();
    }

    private void tyt() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cauq = new nzt("Scale", 0.0f, 1.0f, this.caus.getScale(), 2);
        this.cauq.aab(new pnz(this));
        jPanel.add(this.cauq);
        this.bxed = new nyo("Translation", this.caus.amy());
        jPanel.add(this.bxed);
        this.bxee = new nyo("Rotation", this.caus.getRotation());
        jPanel.add(this.bxee);
        if (this.caur == null) {
            this.caur = new nxx(this.caus.jua(), "Cloud Textures");
            this.caur.aaa(new poa(this));
        }
        jPanel.add(this.caur);
        this.bwhv.add(jPanel);
    }

    @Override
    protected void tgg() {
        flj flj2 = (flj)this.bwdk.aac(1796);
        flj2.bfa(this.caus.getGUID());
        flj2.aal(net.boyu);
        if (this.bxed.nbh()) {
            flj2.cnv(flj2.lbc() | 4);
            flj2.aas(this.bxed.lhw());
        }
        if (this.bxee.nbh()) {
            flj2.cnv(flj2.lbc() | 8);
            flj2.setRotation(this.bxee.lhw());
        }
        if (flj2.lbc() != 0) {
            this.bwdk.aaa(flj2);
        }
    }

    void bao(float f) {
        flj flj2 = (flj)this.bwdk.aac(1796);
        flj2.cnv(16);
        flj2.bfa(this.caus.getGUID());
        flj2.aal(net.boyu);
        flj2.setScale(f);
        this.bwdk.aaa(flj2);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

