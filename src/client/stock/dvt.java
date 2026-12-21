// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dvt
extends dvk {
    private String zso = "env_map.dds";

    public dvt() {
        this.ObjectType = 81;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.juv();
            this.Initialized = true;
        }
    }

    private void juv() {
        mhx mhx2 = (mhx)this.MessageDelegator.aae(1805);
        mhx2.dpt(1);
        mhx2.asd("env_map.dds");
        mhx2.blu(net.boyt);
        mhx2.bmg(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(mhx2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public String juw() {
        return this.zso;
    }

    public void asd(String string) {
        this.zso = string;
    }

    @Override
    public Object aqk(int n) {
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
    }
}

