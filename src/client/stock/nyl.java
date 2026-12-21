// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EtchedBorder;

public class nyl
extends JPanel {
    nhv ajf = nhv.sgx();
    private boolean bwbu = false;
    private ngl bwdf = null;
    private nzd bwfz = null;
    private nym bwgi = null;
    private nym bwgj = null;
    private nym bwgl = null;

    public nyl(nzd nzd2, String string, ngl ngl2) {
        this.bwfz = nzd2;
        this.bwdf = ngl2;
        this.setLayout(new FlowLayout());
        this.setBorder(new EtchedBorder());
        JLabel jLabel = new JLabel(string);
        this.add(jLabel);
        this.bwgi = new nym("X", Integer.toString(this.bwdf.qdc()));
        this.add(this.bwgi);
        this.bwgj = new nym("Y", Integer.toString(this.bwdf.qdd()));
        this.add(this.bwgj);
        this.bwgl = new nym("Z", Integer.toString(this.bwdf.sfn()));
        this.add(this.bwgl);
    }

    public ngl tfs() {
        int n = 0;
        try {
            n = Integer.parseInt(this.bwgi.ter());
        }
        catch (Exception exception) {
            System.out.println("The XLnT string is not Integer compatible!");
        }
        this.bwdf.X = n;
        try {
            n = Integer.parseInt(this.bwgj.ter());
        }
        catch (Exception exception) {
            System.out.println("The YLnT string is not Integer compatible!");
        }
        this.bwdf.Y = n;
        try {
            n = Integer.parseInt(this.bwgl.ter());
        }
        catch (Exception exception) {
            System.out.println("The ZLnT string is not Integer compatible!");
        }
        this.bwdf.btfs = n;
        return this.bwdf;
    }

    public boolean nbh() {
        if (this.bwgi.nbh() || this.bwgj.nbh() || this.bwgl.nbh()) {
            this.bwbu = true;
        }
        boolean bl = this.bwbu;
        this.bwbu = false;
        return bl;
    }
}

