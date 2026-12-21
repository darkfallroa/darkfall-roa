// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class sie {
    static final int cvxa = 24;
    static final int cvxb = 8;
    static final int cvxc = 1;
    static final int cvxd = 20;
    static final int cvxe = 24;
    private static final String[] cvxf = new String[]{null, "berserker", "cutthroat", "vanguard", "elementalist", "oracle", "blightcaller", "deadeye"};
    private static final boolean[] cvxg = new boolean[]{false, true, true, true, false, true, false, true};

    private sie() {
    }

    static kwy aax(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT);
    }

    static kwy aay(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.CENTER);
    }

    static kwy aaz(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awit, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT);
    }

    static kwy aba(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT);
    }

    static kwy abb(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.RIGHT);
    }

    static kwy abc(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT);
    }

    static kwy abd(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER);
    }

    static kwy abe(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.RIGHT);
    }

    static kwy abf(SFGuiDarkfall sFGuiDarkfall) {
        return sie.aaa(sFGuiDarkfall.awtk.awim, sjj.cwcd, SFComponentText$ALIGNMENT_X.LEFT);
    }

    static kwy aac(SFGuiDarkfall sFGuiDarkfall, SFColorRGBA sFColorRGBA) {
        return sie.aaa(sFGuiDarkfall.awtk.awin, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT);
    }

    private static kwy aaa(kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return new kxa(kbp2, sFColorRGBA, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    static SFComponentText aaa(SFGuiDarkfall sFGuiDarkfall, kay kay2, kwy kwy2, String string) {
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), kwy2, string == null ? "" : string);
        kay2.aal(sFComponentText);
        return sFComponentText;
    }

    static kvo aaa(SFGuiDarkfall sFGuiDarkfall, kay kay2, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), sFGuiDarkfall.awtk.awhl);
        kvo2.abw(sFColorRGBA);
        kay2.aal(kvo2);
        return kvo2;
    }

    static void aaa(kvo kvo2, int n, int n2, int n3, int n4) {
        n3 = Math.max(1, n3);
        n4 = Math.max(1, n4);
        kvo2.aaj(n, n2, n3, n4);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
    }

    static nkh fqq(int n) {
        if (!qsz.elf(n)) {
            return null;
        }
        boolean bl = cvxg[n];
        int n2 = bl ? 32 : 64;
        return new nkh(n2, n2, "gui//resources//mastery_emblem_" + cvxf[n] + (bl ? "_32" : "") + ".dds");
    }

    static String fls(int n) {
        return hhp.akxx.ayf(qsz.elj(n));
    }

    static List ynp() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        for (int i = 1; i <= 7; ++i) {
            if (sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(i)) continue;
            arrayList.add(i);
        }
        return arrayList;
    }

    static String fqr(int n) {
        return hhp.akxx.ayf(rle.cnqr[n]);
    }

    static String fqs(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < rle.cnqs; ++i) {
            if ((n & 1 << i) == 0) continue;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(sie.fqr(i));
        }
        return stringBuilder.toString();
    }

    static String fqt(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 7; ++i) {
            if ((n & 1 << i) == 0) continue;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : ", ").append(sie.fls(i));
        }
        return stringBuilder.toString();
    }

    static lez aaa(SFGuiDarkfall sFGuiDarkfall, kay kay2, String string, int n, int n2) {
        lez lez2 = new lez((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, n), n2), sFGuiDarkfall.awys, string);
        kay2.aal(lez2);
        lez2.pti().aaa(true, new sif(lez2));
        return lez2;
    }
}

