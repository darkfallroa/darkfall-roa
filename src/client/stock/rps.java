// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.util.SFGUID;

final class rps
implements dfk {
    private final int cpnz;
    private final int cpoa;
    final /* synthetic */ rpr cpob;

    rps(rpr rpr2, int n, int n2) {
        this.cpob = rpr2;
        this.cpnz = n;
        this.cpoa = n2;
    }

    private boolean xkp() {
        return this.cpob.cpnu[this.cpnz] == this.cpoa;
    }

    @Override
    public void avo(SFGUID sFGUID) {
        if (this.xkp()) {
            this.cpob.abt(this.cpnz, sFGUID);
        }
    }

    @Override
    public void avp(SFGUID sFGUID) {
        if (this.xkp()) {
            this.cpob.abu(this.cpnz, sFGUID);
        }
    }

    @Override
    public void aas(Collection collection) {
        if (!this.xkp()) {
            return;
        }
        int n = this.cpnz;
        this.cpob.cpnu[n] = this.cpob.cpnu[n] + 1;
        this.cpob.cpnt[this.cpnz] = null;
        this.cpob.cpnv[this.cpnz] = Double.NaN;
        for (SFGUID sFGUID : this.cpob.cpnw.fkh(this.cpnz)) {
            this.cpob.bxb(sFGUID);
        }
        this.cpob.cdpl = true;
    }
}

