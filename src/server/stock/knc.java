// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class knc
extends drx
implements rw {
    public static int fXk = 0;
    protected final lyl acE;

    public knc(boolean bl2) {
        super(bl2);
        this.ObjectType = 114;
        this.acE = this.ServerObject ? new ksu((beo)this) : new kui((dll)this);
    }

    public final lyl cdd() {
        return this.acE;
    }

    public abstract ked ED();

    public abstract void a(ked var1);

    public abstract jdx KM();

    @Override
    public final void addRelation(abg abg2) {
        if (abg2 == null) {
            return;
        }
        if (abg2.rG().equals(this.GUID) && abg2.rH().equals(this.GUID)) {
            return;
        }
        switch (abg2.getRelationType()) {
            case 1034: {
                kof kof2 = this.MessageDelegator.br(abg2.rH());
                if (kof2 == null) {
                    return;
                }
                if (!(kof2 instanceof ked)) {
                    return;
                }
                if (this.ED() == null) {
                    this.a((ked)kof2);
                    this.ED().a(this);
                    break;
                }
                if (this.ED().getGUID().equals(kof2.getGUID())) {
                    return;
                }
                this.a((ked)kof2);
                this.ED().a(this);
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (hip.bqy()) {
            --fXk;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.eR() != null) {
            this.eR().aKh().doTick(sFGameTime);
        }
        this.acE.doTick(sFGameTime);
    }

    public final dhv cde() {
        return (dhv)((Object)this.eQ());
    }

    @Override
    public final bga iH() {
        return this.acE;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.acE.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.acE);
        if (hip.bqy()) {
            ++fXk;
        }
    }

    @Override
    public final boolean bbf() {
        return this.aup().pr(10928);
    }

    @Override
    public final boolean bbg() {
        return true;
    }

    @Override
    public final void removeRelation(abg abg2) {
        if (abg2 == null) {
            return;
        }
        if (abg2.rG().equals(this.GUID) && abg2.rH().equals(this.GUID)) {
            return;
        }
        switch (abg2.getRelationType()) {
            case 1034: {
                if (this.ED() == null) {
                    return;
                }
                if (!this.ED().getGUID().equals(abg2.rH())) {
                    return;
                }
                this.a((ked)null);
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.acE.setActive(false);
        this.MessageDelegator.bv(this.acE.getGUID());
    }

    @Override
    public void e(boolean bl2) {
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        knc knc2 = (knc)gcu2;
        this.acE.b(knc2.cdd());
    }

    @Override
    protected void eT() {
        super.eT();
        if (!this.ServerObject) {
            ((kui)this.acE).bEA();
        }
    }

    public void KD() {
        this.atN();
    }

    public void cn(boolean bl2) {
        this.fD(bl2);
    }

    public void KE() {
        this.atO();
    }

    public void KF() {
        this.atP();
    }

    public void aqU() {
        this.atQ();
    }

    public void KH() {
        this.atR();
    }
}

