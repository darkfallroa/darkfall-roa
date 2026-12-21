// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class duv
extends duw {
    protected String zlr = null;

    public duv() {
        this.ObjectType = 26;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
            mpt mpt2 = (mpt)this.MessageDelegator.aag(8);
            mpt2.ahm(this.GUID);
            mpt2.bmk(this.zlr);
            this.MessageDelegator.aaa(mpt2);
        }
    }

    public void asa(String string) {
        this.zlr = string;
    }

    public String jqz() {
        return this.zlr;
    }

    public void play() {
        mgq mgq2 = (mgq)this.MessageDelegator.aae(1281);
        mgq2.dow(1);
        mgq2.axr(false);
        mgq2.bme(this.GUID);
        mgq2.blu(this.GUID);
        this.MessageDelegator.aaa(mgq2);
    }
}

