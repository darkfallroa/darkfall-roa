// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.util.SFGUID;

public final class rbv {
    private rbv() {
    }

    public static int[] wei() {
        return new int[]{SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_MENU.ordinal(), SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE.ordinal()};
    }

    public static int[] wej() {
        return new int[]{SFContextConstants$ContextCommandTypes.BIND_TO_CHAOS_STONE.ordinal(), SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_MENU.ordinal(), SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE.ordinal()};
    }

    public static boolean ery(int n) {
        return n == SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_ATTACK.ordinal() || n == SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE.ordinal();
    }

    public static int[] aab(int[] nArray, boolean bl) {
        if (bl || nArray == null || nArray.length == 0) {
            return nArray;
        }
        int n = 0;
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            if (rbv.eti(nArray[i])) continue;
            nArray2[n++] = nArray[i];
        }
        if (n == nArray.length) {
            return nArray;
        }
        int[] nArray3 = new int[n];
        System.arraycopy(nArray2, 0, nArray3, 0, n);
        return nArray3;
    }

    public static boolean bxk(boolean bl) {
        return !bl;
    }

    public static nlg xfr() {
        return nfb.cydf;
    }

    public static boolean eti(int n) {
        return n == SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE.ordinal();
    }

    public static boolean aaa(boolean bl, boolean bl2, int n) {
        if (!bl) {
            return false;
        }
        if (!bl2) {
            return true;
        }
        return rbv.eti(n);
    }

    public static int[] adu(int[] nArray) {
        if (nArray == null || nArray.length == 0) {
            return nArray;
        }
        int n = 0;
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            if (rbv.ery(nArray[i])) continue;
            nArray2[n++] = nArray[i];
        }
        if (n == nArray.length) {
            return nArray;
        }
        int[] nArray3 = new int[n];
        System.arraycopy(nArray2, 0, nArray3, 0, n);
        return nArray3;
    }

    public static int[] aea(int[] nArray) {
        int n;
        if (nArray == null || nArray.length == 0) {
            return nArray;
        }
        boolean bl = false;
        boolean bl2 = false;
        for (n = 0; n < nArray.length; ++n) {
            if (rbv.eti(nArray[n])) {
                bl = true;
                continue;
            }
            if (nArray[n] != SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_MENU.ordinal()) continue;
            bl2 = true;
        }
        if (!bl || !bl2) {
            return nArray;
        }
        n = 0;
        int[] nArray2 = new int[nArray.length - 1];
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] == SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_MENU.ordinal()) continue;
            nArray2[n++] = nArray[i];
        }
        return nArray2;
    }

    public static fbq aaa(fbq fbq2, SFGUID sFGUID) {
        fbq2.blt(bpb.cdhg);
        fbq2.bgu(sFGUID);
        fbq2.ahp(sFGUID);
        return fbq2;
    }
}

