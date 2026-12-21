// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class huh
extends huf {
    public static final huh aooq = new huh(0x20000001);
    public static final huh aoor = new huh(0x20000002);
    public static final huh aoos = new huh(0x20000003);
    public static final huh aoot = new huh(0x20000004);
    public static final huh aoou = new huh(0x20000005);
    public static final huh aoov = new huh(0x20000006);
    public static final huh aoow = new huh(0x20000007);
    public static final huh aoox = new huh(0x20000008);
    public static final huh aooy = new huh();
    public final int aooz;

    public huh() {
        this.aooz = 0;
    }

    public huh(int n) {
        n = n >= Integer.MIN_VALUE && n < -1879048192 || n >= 0x20000000 && n <= 0x40000000 ? n + 1 - 1 : n + 1 - 1;
        this.aooz = n;
    }

    public boolean aaa(huh huh2) {
        return this.aooz == huh2.aooz;
    }

    @Override
    public boolean aaa(huf huf2) {
        if (huf2 instanceof huh) {
            return this.aaa((huh)huf2);
        }
        return false;
    }

    public int hashCode() {
        return this.aooz;
    }

    @Override
    protected void aaj(SFPersistence sFPersistence) {
        assert (sFPersistence.isWriting());
        sFPersistence.persistHex("PersistentId", this.aooz);
    }

    protected static final huh aak(SFPersistence sFPersistence) {
        assert (sFPersistence.isReading());
        int n = sFPersistence.persistHex("PersistentId", 0);
        if (n == 0) {
            return null;
        }
        return new huh(n);
    }

    @Override
    public boolean moj() {
        return this.aooz == 0;
    }

    @Override
    public String moi() {
        return Integer.toHexString(this.aooz);
    }
}

