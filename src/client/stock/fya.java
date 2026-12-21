// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class fya
extends SFMessageBase {
    private String Filename = null;

    fya() {
        super(11520);
    }

    public fya(int n) {
        super(n);
    }

    public String lfj() {
        return this.Filename;
    }

    public void avo(String string) {
        this.Filename = string;
    }
}

