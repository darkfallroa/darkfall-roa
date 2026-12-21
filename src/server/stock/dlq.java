// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class dlq
extends glt {
    public final String evk;

    public dlq() {
        this.evk = "";
    }

    public dlq(String string) {
        this.evk = string;
    }

    public boolean a(dlq dlq2) {
        return this.evk.equals(dlq2.evk);
    }

    @Override
    public boolean a(glt glt2) {
        if (glt2 instanceof dlq) {
            return this.a((dlq)glt2);
        }
        return false;
    }

    public int hashCode() {
        return this.evk.hashCode();
    }

    @Override
    protected void h(SFPersistence sFPersistence) {
        assert (sFPersistence.isWriting());
        sFPersistence.persist("Content", this.evk);
    }

    @Override
    public boolean aqX() {
        return this.evk.length() == 0;
    }

    protected static final dlq i(SFPersistence sFPersistence) {
        assert (sFPersistence.isReading());
        String string = sFPersistence.persist("Content", (String)null);
        if (string == null) {
            return null;
        }
        return new dlq(string);
    }

    @Override
    public String aqY() {
        return this.evk;
    }
}

