// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class jku
extends cgv {
    protected final fzz jHS;

    public jku(boolean bl2) {
        super(bl2);
        this.ObjectType = 111;
        this.jHS = this.ServerObject ? new dnl((exk)this) : new ggt((gn)this);
    }

    public final fzz bSf() {
        return this.jHS;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.jHS.doTick(sFGameTime);
    }

    @Override
    public final bga iH() {
        return this.jHS;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jHS.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jHS);
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.jHS.setActive(false);
        this.MessageDelegator.bv(this.jHS.getGUID());
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        jku jku2 = (jku)gcu2;
        this.jHS.b(jku2.iH());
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

