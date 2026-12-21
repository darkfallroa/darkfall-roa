// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class nyk
extends JPanel {
    nhv ajf = nhv.sgx();
    private boolean bwbu = false;
    private ngk bwda = null;
    private String bwgg = "X";
    private String bwgh = "X";
    private String Title = "Integer2 panel";
    private nym bwgi = null;
    private nym bwgj = null;

    public nyk() {
        this("no title", new ngk(0, 0));
    }

    public nyk(String string, ngk ngk2) {
        this.bwda = ngk2;
        this.Title = string;
        this.tfq();
    }

    public nyk(String string, ngk ngk2, String string2, String string3) {
        this.bwda = ngk2;
        this.Title = string;
        this.bwgg = string2;
        this.bwgh = string3;
        this.tfq();
    }

    private void tfq() {
        assert (this.bwda != null) : "Cannot initialize with null Integer2!";
        this.setLayout(new FlowLayout());
        JLabel jLabel = new JLabel(this.Title);
        this.add(jLabel);
        this.bwgi = new nym(this.bwgg, Integer.toString(this.bwda.qdc()));
        this.add(this.bwgi);
        this.bwgj = new nym(this.bwgh, Integer.toString(this.bwda.qdd()));
        this.add(this.bwgj);
    }

    public ngk tfr() {
        int n = 0;
        try {
            n = Integer.parseInt(this.bwgi.ter());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not Integer compatible!");
        }
        this.bwda.dlh(n);
        try {
            n = Integer.parseInt(this.bwgj.ter());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not Integer compatible!");
        }
        this.bwda.dli(n);
        return this.bwda;
    }

    public void aal(ngk ngk2) {
        this.bwda = ngk2;
        this.bwgi.bvb(Integer.toString(this.bwda.qdc()));
        this.bwgj.bvb(Integer.toString(this.bwda.qdd()));
    }

    public boolean nbh() {
        if (this.bwgi.nbh() || this.bwgj.nbh()) {
            this.bwbu = true;
        }
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }
}

