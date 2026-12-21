// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class bmh
extends JPanel {
    dkh Ua = dkh.aqz();
    private boolean awK = false;
    private o bpI = null;
    private String cEq = "X";
    private String cEr = "X";
    private String Title = "Integer2 panel";
    private gzz cEs = null;
    private gzz cEt = null;

    public bmh() {
        this("no title", new o(0, 0));
    }

    public bmh(String string, o o2) {
        this.bpI = o2;
        this.Title = string;
        this.SC();
    }

    public bmh(String string, o o2, String string2, String string3) {
        this.bpI = o2;
        this.Title = string;
        this.cEq = string2;
        this.cEr = string3;
        this.SC();
    }

    private void SC() {
        assert (this.bpI != null) : "Cannot initialize with null Integer2!";
        this.setLayout(new FlowLayout());
        JLabel jLabel = new JLabel(this.Title);
        this.add(jLabel);
        this.cEs = new gzz(this.cEq, Integer.toString(this.bpI.getX()));
        this.add(this.cEs);
        this.cEt = new gzz(this.cEr, Integer.toString(this.bpI.getY()));
        this.add(this.cEt);
    }

    public o SD() {
        int n2 = 0;
        try {
            n2 = Integer.parseInt(this.cEs.ait());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not Integer compatible!");
        }
        this.bpI.a(n2);
        try {
            n2 = Integer.parseInt(this.cEt.ait());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not Integer compatible!");
        }
        this.bpI.b(n2);
        return this.bpI;
    }

    public void c(o o2) {
        this.bpI = o2;
        this.cEs.k(Integer.toString(this.bpI.getX()));
        this.cEt.k(Integer.toString(this.bpI.getY()));
    }

    public boolean hasChanged() {
        if (this.cEs.hasChanged() || this.cEt.hasChanged()) {
            this.awK = true;
        }
        boolean bl2 = this.awK;
        this.awK = false;
        return bl2;
    }
}

