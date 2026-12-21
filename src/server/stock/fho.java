// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class fho
extends glt {
    public static final fho gcF = new fho(0x20000001);
    public static final fho gcG = new fho(0x20000002);
    public static final fho gcH = new fho(0x20000003);
    public static final fho gcI = new fho();
    public final int gcJ;

    public fho() {
        this.gcJ = 0;
    }

    public fho(int n2) {
        n2 = n2 >= Integer.MIN_VALUE && n2 < -1879048192 || n2 >= 0x20000000 && n2 <= 0x40000000 ? n2 + 1 - 1 : n2 + 1 - 1;
        this.gcJ = n2;
    }

    public boolean a(fho fho2) {
        return this.gcJ == fho2.gcJ;
    }

    @Override
    public boolean a(glt glt2) {
        if (glt2 instanceof fho) {
            return this.a((fho)glt2);
        }
        return false;
    }

    public int hashCode() {
        return this.gcJ;
    }

    @Override
    protected void h(SFPersistence sFPersistence) {
        assert (sFPersistence.isWriting());
        sFPersistence.persistHex("PersistentId", this.gcJ);
    }

    protected static final fho k(SFPersistence sFPersistence) {
        assert (sFPersistence.isReading());
        int n2 = sFPersistence.persistHex("PersistentId", 0);
        if (n2 == 0) {
            return null;
        }
        return new fho(n2);
    }

    @Override
    public boolean aqX() {
        return this.gcJ == 0;
    }

    @Override
    public String aqY() {
        return Integer.toHexString(this.gcJ);
    }
}

