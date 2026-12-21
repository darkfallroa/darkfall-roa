// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class jui
extends gcu
implements lct {
    protected elt ayf = null;
    protected ld vO = null;

    public jui(boolean bl2) {
        super(bl2);
    }

    @Override
    protected void q() {
        super.q();
        elt elt2 = (elt)hsj.bwB().get(new Integer(this.br()));
        if (elt2 == null) {
            assert (false);
            return;
        }
        this.a(elt2);
        ld ld2 = (ld)hsj.bwx().get(this.br());
        if (ld2 == null) {
            assert (false);
            return;
        }
        this.a(ld2);
    }

    public elt bUY() {
        return this.ayf;
    }

    public void a(elt elt2) {
        this.ayf = elt2;
    }

    public ld jE() {
        return this.vO;
    }

    public void a(ld ld2) {
        this.vO = ld2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

