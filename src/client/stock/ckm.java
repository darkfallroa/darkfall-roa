// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class ckm {
    private static void aaa(mjj mjj2) {
        SFGUID sFGUID = SFGUID.DUMMY_GUID;
        int n = 1;
        mjj2.ahm(sFGUID);
        mjj2.GUID = sFGUID;
        mjj2.blu(sFGUID);
        n |= 0x10;
        mjj2.setType(n |= 0x200);
        mjj2.acw(new int[0]);
        mjj2.anc(true);
        mjj2.ang(false);
        mjj2.bml(false);
        mjj2.dqq(50);
        mjj2.bmm(false);
        mjj2.bmn(false);
        mjj2.dqr(10);
        mjj2.awt(0.31415927f);
        mjj2.setRadius(100.0f);
        mjj2.aeb(null);
        mjj2.awu(100.0f);
    }

    public static mjj gfc() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        mjj2.setRadius(25.0f);
        int n = 1;
        n |= 0x10;
        mjj2.setType(n |= 0x200);
        return mjj2;
    }

    public static mjj gfd() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        mjj2.anc(false);
        int n = 1;
        n |= 0x10;
        mjj2.setType(n |= 0x400);
        return mjj2;
    }

    public static mjj gfe() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        mjj2.anc(true);
        mjj2.bmo(true);
        int n = 1;
        mjj2.setType(n |= 0x100);
        return mjj2;
    }

    public static mjj gff() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        int[] nArray = new int[]{SFResourceConstants.ulk};
        mjj2.acw(nArray);
        mjj2.setRadius(50.0f);
        mjj2.anc(false);
        int n = 1;
        n |= 0x10;
        mjj2.setType(n |= 0x400);
        return mjj2;
    }

    public static mjj gfg() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        int[] nArray = new int[]{SFResourceConstants.ulk, SFResourceConstants.ulj, SFResourceConstants.uni};
        mjj2.acw(nArray);
        mjj2.setRadius(50.0f);
        mjj2.anc(false);
        int n = 1;
        n |= 0x10;
        mjj2.setType(n |= 0x400);
        return mjj2;
    }

    public static mjj gfh() {
        mjj mjj2 = new mjj();
        ckm.aaa(mjj2);
        mjj2.setRadius(100.0f);
        int[] nArray = new int[]{SFResourceConstants.vbm};
        mjj2.acw(nArray);
        mjj2.anc(false);
        int n = 1;
        n |= 0x20;
        mjj2.setType(n |= 0x400);
        return mjj2;
    }
}

