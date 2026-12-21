// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fqu
extends fqw
implements ekp {
    private int nhn = -1;
    public SFGUID acko = null;
    public cvu ahyu = null;

    fqu() {
        super(23810);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID ldh() {
        return this.acko;
    }

    public final void bhp(SFGUID sFGUID) {
        this.acko = sFGUID;
    }

    public final cvu ldi() {
        return this.ahyu;
    }

    public final void aaa(cvu cvu2) {
        this.ahyu = cvu2;
    }
}

