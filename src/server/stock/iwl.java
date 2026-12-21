// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class iwl
extends cgv
implements rw {
    protected final xt jkq;

    public iwl(boolean bl2) {
        super(bl2);
        this.ObjectType = 112;
        this.jkq = this.ServerObject ? new bun((imz)this) : new xi((aun)this);
    }

    public final xt bKQ() {
        return this.jkq;
    }

    public abstract ked ED();

    public abstract void a(ked var1);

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
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.jkq.doTick(sFGameTime);
    }

    @Override
    public final bga iH() {
        return this.jkq;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jkq.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jkq);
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
        this.jkq.setActive(false);
        this.MessageDelegator.bv(this.jkq.getGUID());
    }

    @Override
    public final void e(boolean bl2) {
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        iwl iwl2 = (iwl)gcu2;
        this.jkq.b(iwl2.iH());
    }

    public void eU() {
        this.atN();
    }

    public void s(boolean bl2) {
        this.fD(bl2);
    }

    public void bzh() {
        this.atO();
    }

    public void bzi() {
        this.atQ();
    }

    public void bzj() {
        this.atR();
    }
}

