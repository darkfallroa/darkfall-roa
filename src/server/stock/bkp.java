// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class bkp
extends JPanel {
    dkh Ua = dkh.aqz();
    jtz cAm = null;
    private frh fx = null;
    private String cAn = null;

    public bkp(String string) {
        krn krn2 = new krn(string, false);
        krn2.setControlButtonsAreShown(false);
        this.setLayout(new BorderLayout());
        this.add(krn2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    public String Ql() {
        return this.cAn;
    }

    public void ec(String string) {
        this.cAn = string;
    }
}

