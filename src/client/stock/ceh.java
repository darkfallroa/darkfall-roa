// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ceh {
    protected SFGUID GUID = null;
    protected cem oqo = null;
    private SFGUID gpc = null;

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final void ath(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final cem fqo() {
        return this.oqo;
    }

    public final void aab(cem cem2) {
        this.oqo = cem2;
    }

    public final SFGUID fqp() {
        return this.gpc;
    }

    public final void ati(SFGUID sFGUID) {
        this.gpc = sFGUID;
    }

    public boolean fly() {
        return true;
    }

    public abstract ceh flo();

    public final SFGUID cbp() {
        assert (this.oqo != null);
        if (this.oqo.fru() == null) {
            return null;
        }
        return this.oqo.fru().frw().getGUID();
    }

    public final SFGUID fqq() {
        assert (this.oqo != null);
        cem cem2 = this.oqo.fru();
        if (cem2 == null) {
            return null;
        }
        while (cem2.fru() != null) {
            cem2 = cem2.fru();
        }
        return cem2.frw().getGUID();
    }

    public String toString() {
        return this.getClass().getSimpleName() + ": GUID=" + String.valueOf(this.GUID);
    }
}

