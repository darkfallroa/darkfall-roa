// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class hui
extends huf {
    public final String aopb;

    public hui() {
        this.aopb = "";
    }

    public hui(String string) {
        this.aopb = string;
    }

    public boolean aaa(hui hui2) {
        return this.aopb.equals(hui2.aopb);
    }

    @Override
    public boolean aaa(huf huf2) {
        if (huf2 instanceof hui) {
            return this.aaa((hui)huf2);
        }
        return false;
    }

    public int hashCode() {
        return this.aopb.hashCode();
    }

    @Override
    protected void aaj(SFPersistence sFPersistence) {
        assert (sFPersistence.isWriting());
        sFPersistence.persist("Content", this.aopb);
    }

    @Override
    public boolean moj() {
        return this.aopb.length() == 0;
    }

    protected static final hui aal(SFPersistence sFPersistence) {
        assert (sFPersistence.isReading());
        String string = sFPersistence.persist("Content", (String)null);
        if (string == null) {
            return null;
        }
        return new hui(string);
    }

    @Override
    public String moi() {
        return this.aopb;
    }
}

