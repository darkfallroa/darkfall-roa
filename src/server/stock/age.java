// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class age
extends jad {
    public SFGUID amv = null;
    public SFGUID amw = null;
    public SFGUID RelationGUID = null;
    public boolean V = false;

    age() {
    }

    public void a(age age2) {
        this.amv = age2.amv;
        this.amw = age2.amw;
        this.RelationGUID = age2.RelationGUID;
        this.V = age2.V;
        super.e(age2);
    }

    public SFGUID vj() {
        return this.amv;
    }

    public void bh(SFGUID sFGUID) {
        this.amv = sFGUID;
    }

    public SFGUID vk() {
        return this.amw;
    }

    public void bi(SFGUID sFGUID) {
        this.amw = sFGUID;
    }

    public SFGUID jh() {
        return this.RelationGUID;
    }

    public void G(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ObjectFromGUID=");
        stringBuilder.append(this.amv);
        stringBuilder.append(" ObjectToGUID=");
        stringBuilder.append(this.amw);
        stringBuilder.append(" RelationGUID=");
        stringBuilder.append(this.RelationGUID);
        return stringBuilder.toString();
    }
}

