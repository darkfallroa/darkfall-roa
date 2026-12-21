// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class npu
extends now {
    public npu(npv npv2) {
        super(npv2);
    }

    public final boolean sse() {
        return this.ssg();
    }

    public final boolean bqe(boolean bl) {
        if (!this.bqg(bl)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final void ssf() {
        this.bqe(!this.sse());
    }

    public final boolean aaa(npu npu2) {
        return this.sse() == npu2.sse();
    }

    @Override
    protected boolean aae(now now2) {
        return this.aab((npu)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof npu) {
            return this.aaa((npu)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        return this.bqg(sFPersistence.persist("Value", this.sse()));
    }

    @Override
    protected String qha() {
        return Boolean.toString(this.sse());
    }

    protected abstract boolean ssg();

    protected abstract void bqf(boolean var1);

    protected boolean aab(npu npu2) {
        return this.bqg(npu2.sse());
    }

    protected boolean bqg(boolean bl) {
        if (bl == this.sse()) {
            return false;
        }
        this.bqf(bl);
        return true;
    }
}

