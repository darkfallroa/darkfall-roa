// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Motion;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Size;
import spenefett.util.SFGamelogicInfo;

public final class SFChatTextModifier {
    private static final int ciqy = 4;
    public static final int ciqz = 64;
    public final SFChatTextModifier$Motion cira;
    public final String cirb;
    public final boolean circ;
    public final boolean cird;
    public final boolean cmrl;
    public final SFChatTextModifier$Size cire;
    public final String cirf;
    private static final String[] cirg = new String[]{"red", "orange", "yellow", "green", "cyan", "blue", "purple"};

    private SFChatTextModifier(SFChatTextModifier$Motion sFChatTextModifier$Motion, String string, boolean bl, boolean bl2, boolean bl3, SFChatTextModifier$Size sFChatTextModifier$Size, String string2) {
        this.cira = sFChatTextModifier$Motion;
        this.cirb = string;
        this.circ = bl;
        this.cird = bl2;
        this.cmrl = bl3;
        this.cire = sFChatTextModifier$Size;
        this.cirf = string2;
    }

    public boolean vlz() {
        return this.cirb != null;
    }

    public boolean vma() {
        return this.cira != SFChatTextModifier$Motion.NONE;
    }

    public boolean vmb() {
        return this.cira == SFChatTextModifier$Motion.NONE && this.cirb == null && !this.circ && !this.cird && !this.cmrl && this.cire == SFChatTextModifier$Size.NORMAL;
    }

    public static SFChatTextModifier ceo(String string) {
        int n;
        if (string == null) {
            return new SFChatTextModifier(SFChatTextModifier$Motion.NONE, null, false, false, false, SFChatTextModifier$Size.NORMAL, "");
        }
        SFChatTextModifier$Motion sFChatTextModifier$Motion = SFChatTextModifier$Motion.NONE;
        String string2 = null;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        SFChatTextModifier$Size sFChatTextModifier$Size = SFChatTextModifier$Size.NORMAL;
        String string3 = string;
        for (int i = 0; i < 4 && (n = string3.indexOf(58)) > 0; ++i) {
            String string4 = string3.substring(0, n).trim();
            String string5 = string3.substring(n + 1);
            boolean bl4 = false;
            SFChatTextModifier$Motion sFChatTextModifier$Motion2 = SFChatTextModifier.cep(string4);
            if (sFChatTextModifier$Motion2 != null && sFChatTextModifier$Motion == SFChatTextModifier$Motion.NONE) {
                sFChatTextModifier$Motion = sFChatTextModifier$Motion2;
                bl4 = true;
            } else if (!bl && string4.equalsIgnoreCase("rainbow")) {
                bl = true;
                bl4 = true;
            } else if (!bl2 && string4.equalsIgnoreCase("bold")) {
                bl2 = true;
                bl4 = true;
            } else if (!bl3 && string4.equalsIgnoreCase("italic")) {
                bl3 = true;
                bl4 = true;
            } else if (sFChatTextModifier$Size == SFChatTextModifier$Size.NORMAL && string4.equalsIgnoreCase("big")) {
                sFChatTextModifier$Size = SFChatTextModifier$Size.BIG;
                bl4 = true;
            } else if (sFChatTextModifier$Size == SFChatTextModifier$Size.NORMAL && string4.equalsIgnoreCase("small")) {
                sFChatTextModifier$Size = SFChatTextModifier$Size.SMALL;
                bl4 = true;
            } else if (string2 == null && SFChatTextModifier.ceq(string4)) {
                string2 = string4;
                bl4 = true;
            }
            if (!bl4) break;
            string3 = string5;
        }
        if (string3.trim().length() == 0) {
            return new SFChatTextModifier(SFChatTextModifier$Motion.NONE, null, false, false, false, SFChatTextModifier$Size.NORMAL, string);
        }
        return new SFChatTextModifier(sFChatTextModifier$Motion, string2, bl, bl2, bl3, sFChatTextModifier$Size, string3);
    }

    private static SFChatTextModifier$Motion cep(String string) {
        if (string.equalsIgnoreCase("flash")) {
            return SFChatTextModifier$Motion.FLASH;
        }
        if (string.equalsIgnoreCase("wave")) {
            return SFChatTextModifier$Motion.WAVE;
        }
        if (string.equalsIgnoreCase("shake")) {
            return SFChatTextModifier$Motion.SHAKE;
        }
        if (string.equalsIgnoreCase("scroll")) {
            return SFChatTextModifier$Motion.SCROLL;
        }
        if (string.equalsIgnoreCase("scroll2")) {
            return SFChatTextModifier$Motion.SCROLL2;
        }
        return null;
    }

    private static boolean ceq(String string) {
        if (string.length() == 0 || SFGamelogicInfo.btdi == null) {
            return false;
        }
        for (hyi hyi2 : SFGamelogicInfo.btdi) {
            if (hyi2.apcl == null || !hyi2.apcl.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static String[] vmc() {
        return cirg;
    }

    public static String[] vmd() {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        arrayList.add("colour  - " + SFChatTextModifier.vme());
        arrayList.add("rainbow - cycles colours (chat window and overhead)");
        arrayList.add("bold    - heavier text (chat window and overhead)");
        arrayList.add("italic  - slanted text (chat window and overhead)");
        arrayList.add("big     - larger text (overhead only)");
        arrayList.add("small   - smaller text (overhead only)");
        arrayList.add("flash   - pulses (overhead only)");
        arrayList.add("wave    - rides up and down (overhead only)");
        arrayList.add("shake   - jitters (overhead only)");
        arrayList.add("scroll  - lines march upward and loop (overhead only)");
        arrayList.add("scroll2 - text slides sideways and loops (overhead only)");
        return arrayList.toArray(new String[arrayList.size()]);
    }

    private static String vme() {
        if (SFGamelogicInfo.btdi == null) {
            return "(none loaded)";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (hyi hyi2 : SFGamelogicInfo.btdi) {
            if (hyi2.apcl == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(hyi2.apcl);
        }
        return stringBuilder.toString();
    }
}

