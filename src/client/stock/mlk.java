// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class mlk
extends mfr {
    public SFGUID qqb = null;
    public SFGUID qqc = null;
    public SFGUID RelationGUID = null;
    public boolean njs = false;

    mlk() {
    }

    public void aaa(mlk mlk2) {
        this.qqb = mlk2.qqb;
        this.qqc = mlk2.qqc;
        this.RelationGUID = mlk2.RelationGUID;
        this.njs = mlk2.njs;
        super.aae(mlk2);
    }

    public SFGUID llg() {
        return this.qqb;
    }

    public void bim(SFGUID sFGUID) {
        this.qqb = sFGUID;
    }

    public SFGUID llh() {
        return this.qqc;
    }

    public void bin(SFGUID sFGUID) {
        this.qqc = sFGUID;
    }

    public SFGUID hlj() {
        return this.RelationGUID;
    }

    public void axs(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ObjectFromGUID=");
        stringBuilder.append(this.qqb);
        stringBuilder.append(" ObjectToGUID=");
        stringBuilder.append(this.qqc);
        stringBuilder.append(" RelationGUID=");
        stringBuilder.append(this.RelationGUID);
        return stringBuilder.toString();
    }
}

