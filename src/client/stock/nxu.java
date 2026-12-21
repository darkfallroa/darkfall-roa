// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class nxu
extends JPanel {
    nhv ajf = nhv.sgx();
    lqo bwdj = null;
    private nvt bwdk = null;
    private String bwdm = null;

    public nxu(String string) {
        nwx nwx2 = new nwx(string, false);
        nwx2.setControlButtonsAreShown(false);
        this.setLayout(new BorderLayout());
        this.add(nwx2);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    public String tey() {
        return this.bwdm;
    }

    public void bve(String string) {
        this.bwdm = string;
    }
}

