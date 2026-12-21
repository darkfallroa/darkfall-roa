// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cyb {
    private static void a(gng gng2) {
        SFGUID sFGUID = SFGUID.DUMMY_GUID;
        int n2 = 1;
        gng2.c(sFGUID);
        gng2.GUID = sFGUID;
        gng2.i(sFGUID);
        n2 |= 0x10;
        gng2.setType(n2 |= 0x200);
        gng2.I(new int[0]);
        gng2.gQ(true);
        gng2.gL(false);
        gng2.ky(false);
        gng2.wG(50);
        gng2.kz(false);
        gng2.kA(false);
        gng2.wH(10);
        gng2.gC(0.31415927f);
        gng2.setRadius(100.0f);
        gng2.aG(null);
        gng2.gD(100.0f);
    }

    public static gng alI() {
        gng gng2 = new gng();
        cyb.a(gng2);
        gng2.setRadius(25.0f);
        int n2 = 1;
        n2 |= 0x10;
        gng2.setType(n2 |= 0x200);
        return gng2;
    }

    public static gng alJ() {
        gng gng2 = new gng();
        cyb.a(gng2);
        gng2.gQ(false);
        int n2 = 1;
        n2 |= 0x10;
        gng2.setType(n2 |= 0x400);
        return gng2;
    }

    public static gng alK() {
        gng gng2 = new gng();
        cyb.a(gng2);
        gng2.gQ(true);
        gng2.kB(true);
        int n2 = 1;
        gng2.setType(n2 |= 0x100);
        return gng2;
    }

    public static gng alL() {
        gng gng2 = new gng();
        cyb.a(gng2);
        int[] nArray = new int[]{lft.laC};
        gng2.I(nArray);
        gng2.setRadius(50.0f);
        gng2.gQ(false);
        int n2 = 1;
        n2 |= 0x10;
        gng2.setType(n2 |= 0x400);
        return gng2;
    }

    public static gng alM() {
        gng gng2 = new gng();
        cyb.a(gng2);
        int[] nArray = new int[]{lft.laC, lft.laB, lft.lbo};
        gng2.I(nArray);
        gng2.setRadius(50.0f);
        gng2.gQ(false);
        int n2 = 1;
        n2 |= 0x10;
        gng2.setType(n2 |= 0x400);
        return gng2;
    }

    public static gng alN() {
        gng gng2 = new gng();
        cyb.a(gng2);
        gng2.setRadius(100.0f);
        int[] nArray = new int[]{lft.lfo};
        gng2.I(nArray);
        gng2.gQ(false);
        int n2 = 1;
        n2 |= 0x20;
        gng2.setType(n2 |= 0x400);
        return gng2;
    }
}

