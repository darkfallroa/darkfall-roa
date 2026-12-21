// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kgy
extends dt {
    private String bvD = "env_map.dds";

    public kgy() {
        this.ObjectType = 81;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.caG();
            this.Initialized = true;
        }
    }

    private void caG() {
        bbp bbp2 = (bbp)this.MessageDelegator.ef(1805);
        bbp2.gN(1);
        bbp2.dt("env_map.dds");
        bbp2.i(bvd.cVS);
        bbp2.nf(this.MessageDelegator.DT());
        this.MessageDelegator.a(bbp2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public String HZ() {
        return this.bvD;
    }

    public void dt(String string) {
        this.bvD = string;
    }

    @Override
    public Object C(int n2) {
        return null;
    }

    @Override
    public void a(int n2, Object object) {
    }
}

