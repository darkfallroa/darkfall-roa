// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JPanel;

public class oea
extends nzd {
    private nym bwwc = new nym("Delta Time Per Unit", "0");
    private nyf bwwd = new nyf("Set Name", "n/a");
    private nwf bwwe;
    private nmu bwwf;
    private Dimension bwwg = new Dimension(350, 200);

    public oea(nmu nmu2) {
        super(true);
        this.bwwf = nmu2;
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.bwwd.bvb(this.bwwf.ral());
        jPanel.add(this.bwwd);
        this.bwwe = new nwf("Distance Timer Type", (Object[])nmu.bufg, this.bwwf.qzr());
        jPanel.add(this.bwwe);
        this.bwwc.bvb(Double.toString(this.bwwf.qzs()));
        jPanel.add(this.bwwc);
        this.bwhv.add(jPanel);
    }

    @Override
    protected void tgg() {
        int n;
        if (this.bwwe.nbh() && (n = this.bwwe.nlf()) != -1) {
            this.bwwf.dod(n);
        }
        if (this.bwwc.nbh()) {
            this.bwwf.aif(Double.parseDouble(this.bwwc.ter()));
        }
    }
}

