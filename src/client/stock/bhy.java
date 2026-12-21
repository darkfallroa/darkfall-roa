// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bhy
extends bhr {
    final SFGUID jpf;

    public bhy(bho bho2, SFGUID sFGUID) {
        super(bho2, 5);
        this.jpf = sFGUID;
    }

    @Override
    public void bmb() {
        if (this.jpf != null) {
            String string = "Call DeleteClan(" + this.jpf.getGUID() + ")";
            this.aaa(new bht(this, string));
            return;
        }
        this.ate(-1);
    }

    @Override
    protected void drz() {
        this.ate(0);
    }

    @Override
    protected void aaa(bhs bhs2, int n) {
        this.ate(n);
    }
}

