// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gqe
extends ifs {
    private boolean Initialized;
    private final csz hAD;

    public gqe(grc grc2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        this(grc2, string, sFPoint, sFSize, new csz(grc2, sFGUID));
    }

    private gqe(grc grc2, String string, SFPoint sFPoint, SFSize sFSize, csz csz2) {
        super(grc2, string, sFPoint, sFSize, csz2);
        this.hAD = csz2;
    }

    public final csz bhZ() {
        return (csz)this.eu();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void C(List list) {
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void cL() {
        super.cL();
        this.bCB();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

