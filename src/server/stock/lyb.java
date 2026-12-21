// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JPanel;

public class lyb
extends dqj {
    private gzz lBx = new gzz("Delta Time Per Unit", "0");
    private cj lBy = new cj("Set Name", "n/a");
    private ahb lBz;
    private cuh lBA;
    private Dimension lBB = new Dimension(350, 200);

    public lyb(cuh cuh2) {
        super(true);
        this.lBA = cuh2;
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        this.lBy.k(this.lBA.Lv());
        jPanel.add(this.lBy);
        this.lBz = new ahb("Distance Timer Type", (Object[])cuh.eac, this.lBA.Ib());
        jPanel.add(this.lBz);
        this.lBx.k(Double.toString(this.lBA.Id()));
        jPanel.add(this.lBx);
        this.ezQ.add(jPanel);
    }

    @Override
    protected void qx() {
        int n2;
        if (this.lBz.hasChanged() && (n2 = this.lBz.getSelectedIndex()) != -1) {
            this.lBA.gP(n2);
        }
        if (this.lBx.hasChanged()) {
            this.lBA.I(Double.parseDouble(this.lBx.ait()));
        }
    }
}

