// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class bbx
extends clk {
    public bbx(dow dow2, SFGUID sFGUID) {
        super(dow2, sFGUID, ob.IR);
        this.dJe = new fho(this.hashCode());
    }

    @Override
    protected hbe kY() {
        return this.hWb.aDl();
    }

    @Override
    protected glt Ir() {
        return this.dJe;
    }

    @Override
    protected void G(List list) {
        assert (kax.bz(list));
    }

    @Override
    protected boolean b(fbg fbg2) {
        assert (kax.bz(fbg2));
        assert (false);
        return false;
    }
}

