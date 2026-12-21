// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class jjp
extends SFMessageBase {
    private String Filename = null;

    jjp() {
        super(11520);
    }

    jjp(int n2) {
        super(n2);
    }

    public String ms() {
        return this.Filename;
    }

    public void aL(String string) {
        this.Filename = string;
    }
}

