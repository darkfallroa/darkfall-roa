// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ljp
extends izh {
    protected String aAC = null;

    public ljp() {
        this.ObjectType = 26;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            aci aci2 = (aci)this.MessageDelegator.eh(8);
            aci2.c(this.GUID);
            aci2.bt(this.aAC);
            this.MessageDelegator.a(aci2);
        }
    }

    public void ce(String string) {
        this.aAC = string;
    }

    public String wR() {
        return this.aAC;
    }

    public void play() {
        aec aec2 = (aec)this.MessageDelegator.ef(1281);
        aec2.dn(1);
        aec2.aJ(false);
        aec2.gH(this.GUID);
        aec2.i(this.GUID);
        this.MessageDelegator.a(aec2);
    }
}

