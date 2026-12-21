// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lgj
extends dtj {
    public int bxN;
    private SFGUID lip;
    private SFGUID liq;

    lgj() {
        this.setMessageType(515);
    }

    public SFGUID clB() {
        return this.liq;
    }

    public void mE(SFGUID sFGUID) {
        this.liq = sFGUID;
    }

    public SFGUID clC() {
        return this.lip;
    }

    public void mF(SFGUID sFGUID) {
        this.lip = sFGUID;
    }
}

