// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class hyo
extends cgv {
    protected final gxo iFY;

    public hyo(boolean bl2) {
        super(bl2);
        this.ObjectType = 125;
        this.iFY = this.ServerObject ? new geg((akr)this) : new jlz((era)this);
    }

    public final gxo bzg() {
        return this.iFY;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.iFY.doTick(sFGameTime);
    }

    @Override
    public final bga iH() {
        return this.iFY;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.iFY.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iFY);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.iFY.setActive(false);
        this.MessageDelegator.bv(this.iFY.getGUID());
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        hyo hyo2 = (hyo)gcu2;
        this.iFY.b(hyo2.iH());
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

