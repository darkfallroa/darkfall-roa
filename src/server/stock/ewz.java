// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

public class ewz
extends JPanel {
    dkh Ua = dkh.aqz();
    private boolean awK = false;
    private n fGx = null;
    private dqj fGy = null;
    private gzz cEs = null;
    private gzz cEt = null;
    private gzz fGz = null;

    public ewz(dqj dqj2, String string, n n2) {
        this.fGy = dqj2;
        this.fGx = n2;
        this.setLayout(new FlowLayout());
        this.setBorder(new EtchedBorder());
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.cEs = new gzz("X", Integer.toString(this.fGx.getX()));
        this.add(this.cEs);
        this.cEt = new gzz("Y", Integer.toString(this.fGx.getY()));
        this.add(this.cEt);
        this.fGz = new gzz("Z", Integer.toString(this.fGx.g()));
        this.add(this.fGz);
    }

    public n aKb() {
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.cEs.ait());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not Integer compatible!");
        }
        this.fGx.X = n2;
        try {
            n2 = Integer.parseInt(this.cEt.ait());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not Integer compatible!");
        }
        this.fGx.Y = n2;
        try {
            n2 = Integer.parseInt(this.fGz.ait());
        }
        catch (Exception exception) {
            System.out.println("The ZLnT string is not Integer compatible!");
        }
        this.fGx.D = n2;
        return this.fGx;
    }

    public boolean hasChanged() {
        if (this.cEs.hasChanged() || this.cEt.hasChanged() || this.fGz.hasChanged()) {
            this.awK = true;
        }
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }
}

