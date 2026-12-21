// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DropTarget;
import javax.swing.JTable;

public class pqw
extends JTable
implements pwd {
    private prd cbcr = null;

    public pqw() {
    }

    public pqw(prd prd2) {
        super(prd2);
        this.cbcr = prd2;
        pwj pwj2 = new pwj();
        new DropTarget(this, 1, pwj2, true);
    }

    @Override
    public void aaa(String string, double d, double d2) {
        nhv.aav(0, this.getClass().getName(), "dropString called with String: " + string);
        lqo lqo2 = new lqo(string);
        this.cbcr.acc(lqo2);
    }

    public lqo ubi() {
        nhv.aav(0, this.getClass().getName(), "Getting selected object!");
        return this.cbcr.edv(this.getSelectedRow());
    }
}

