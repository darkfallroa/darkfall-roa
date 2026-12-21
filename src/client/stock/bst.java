// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bst {
    protected SFGUID GUID = null;
    protected String Name = null;
    protected float mut = 0.0f;
    protected boolean muu = false;
    protected boolean muv = false;

    public SFGUID getGUID() {
        return this.GUID;
    }

    void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public String getName() {
        return this.Name;
    }

    void setName(String string) {
        this.Name = string;
    }

    public float eyh() {
        return this.mut;
    }

    void agq(float f) {
        this.mut = f;
    }

    public boolean eyi() {
        return this.muu;
    }

    void ajl(boolean bl) {
        this.muu = bl;
    }

    public boolean eyj() {
        return this.muv;
    }

    void ajm(boolean bl) {
        this.muv = bl;
    }

    public bst() {
    }

    bst(SFGUID sFGUID, String string, float f, boolean bl) {
        this.GUID = sFGUID;
        this.Name = string;
        this.mut = f;
        this.muu = bl;
    }

    void aaa(float f, SFGUID sFGUID, String string, boolean bl) {
        if (!this.GUID.equals(sFGUID)) {
            return;
        }
        this.mut += f;
        this.muu |= bl;
    }

    public bst eyk() {
        return new bst(this.GUID, this.Name, this.mut, this.muu);
    }

    public /* synthetic */ Object clone() {
        return this.eyk();
    }
}

