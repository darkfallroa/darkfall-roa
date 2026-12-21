// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exs
extends ecm {
    private SFGUID gQ = null;
    private int kS = 0;

    public exs() {
        super(2348);
    }

    public SFGUID cD() {
        return this.gQ;
    }

    public void m(SFGUID sFGUID) {
        this.gQ = sFGUID;
    }

    public int getAlignment() {
        return this.kS;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }
}

