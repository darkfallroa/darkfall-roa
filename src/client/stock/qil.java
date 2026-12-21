// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qil
extends kay {
    private static final int cfby = 8;
    private static final int cfbz = 18;
    private static final int cfca = 2;
    private static final int cfcb = 20;
    private static final int cfcc = 4;
    private static final int cfcd = 12;
    private static final int cfce = 20;
    private static final int cfcf = 22;
    private static final int cfcg = 6;
    static final String[] cfch = new String[]{"AOE", "Bolt", "Channel", "Field", "Other", "Ray", "Self"};
    private static final String cfci = "Buffs";
    private static final String cfcj = "Debuffs";
    private static final String cfck = "Heal";
    private static final String cfcl = "Kinetics";
    private static final String[] cfcm = new String[]{"Buffs", "Debuffs", "Heal", "Kinetics"};
    static final String[] cfcn = new String[]{"Field", "Power", "Ray", "Whirlwind"};
    private static final String[] cfco = new String[0];
    private static final String cfcp = "Hide Locked";
    private lez cfcq;
    private final Map cfcr = new LinkedHashMap();
    private final Map cfcs = new LinkedHashMap();
    private static final SFColorRGBA cfct = new SFColorRGBA(sjj.cwbs.r, sjj.cwbs.g, sjj.cwbs.b, 1.0f);
    private static final SFColorRGBA cfcu = sjj.cwbt;
    private static final int cfcv = 1;
    final nfo cfcw = new nfo();
    private final kwy cfcx;

    public qil(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, lfa lfa2, lfq lfq2) {
        super(sFGuiDarkfall, string, sFPoint, SFSize.btwg);
        this.cfcx = lfq2.bbug;
        int n = cfch.length + cfcm.length;
        int n2 = this.aaa(sFGuiDarkfall, lfa2, "Type", cfch, cfcm);
        int n3 = this.aaa(sFGuiDarkfall, lfa2, "Cooldown Group", cfcn, cfco);
        int n4 = 36;
        int n5 = Math.max(20 + n * 24, 20 + cfcn.length * 24);
        SFSize sFSize = sFGuiDarkfall.aaa(lfq2.bbug.bapz, "Clear All");
        int n6 = lfq2.aaq((SFSize)sFSize).W;
        int n7 = lez.aaa((kbr)sFGuiDarkfall, (lfa)lfa2, (String)cfcp).W;
        int n8 = n6 + 6 + n7;
        int n9 = 8 + Math.max(n8, n2 + 20 + n3) + 8;
        int n10 = n4 + n5 + 8;
        this.ahm(n9, n10);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n9, n10), jze.awjn);
        kvo2.abw(cfct);
        this.aal(kvo2);
        this.aac(sFGuiDarkfall, n9, n10);
        qim qim2 = new qim(this);
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(8, 8), new SFSize(n6, 22), SFControlButton$Mode.Click, lfq2, "Clear All");
        lfp2.pti().aaa(true, new qin(this));
        this.aal(lfp2);
        int n11 = 9;
        this.cfcq = this.aaa(sFGuiDarkfall, lfa2, cfcp, 8 + n6 + 6, n11, qim2);
        this.cfcq.bgn(false);
        int n12 = 8;
        int n13 = this.aaa(sFGuiDarkfall, lfa2, "Type", cfch, cfcm, this.cfcr, n12, n4, qim2);
        this.aaa(sFGuiDarkfall, lfa2, "Cooldown Group", cfcn, cfco, this.cfcs, n12 += n13 + 20, n4, qim2);
    }

    private int aaa(SFGuiDarkfall sFGuiDarkfall, lfa lfa2, String string, String[] stringArray, String[] stringArray2, Map map2, int n, int n2, ndk ndk2) {
        int n3;
        int n4 = this.aaa(sFGuiDarkfall, lfa2, string, stringArray, stringArray2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n4, 18), this.cfcx, string);
        this.aal(sFComponentText);
        int n5 = n2 + 18 + 2;
        for (n3 = 0; n3 < stringArray.length; ++n3) {
            map2.put(stringArray[n3], this.aaa(sFGuiDarkfall, lfa2, stringArray[n3], n + 12, n5, ndk2));
            n5 += 24;
        }
        for (n3 = 0; n3 < stringArray2.length; ++n3) {
            map2.put(stringArray2[n3], this.aaa(sFGuiDarkfall, lfa2, stringArray2[n3], n + 12, n5, ndk2));
            n5 += 24;
        }
        return n4;
    }

    private void aac(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        this.aaa(sFGuiDarkfall, 0, 0, n, 1);
        this.aaa(sFGuiDarkfall, 0, n2 - 1, n, 1);
        this.aaa(sFGuiDarkfall, 0, 0, 1, n2);
        this.aaa(sFGuiDarkfall, n - 1, 0, 1, n2);
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, n4), sFGuiDarkfall.annr.awhl);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
        kvo2.abw(cfcu);
        this.aal(kvo2);
    }

    private int aaa(SFGuiDarkfall sFGuiDarkfall, lfa lfa2, String string, String[] stringArray, String[] stringArray2) {
        int n;
        int n2;
        int n3 = sFGuiDarkfall.aaa((kbp)this.cfcx.bapz, (String)string).W;
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            n = 12 + lez.aaa((kbr)sFGuiDarkfall, (lfa)lfa2, (String)stringArray[n2]).W;
            if (n <= n3) continue;
            n3 = n;
        }
        for (n2 = 0; n2 < stringArray2.length; ++n2) {
            n = 12 + lez.aaa((kbr)sFGuiDarkfall, (lfa)lfa2, (String)stringArray2[n2]).W;
            if (n <= n3) continue;
            n3 = n;
        }
        return n3;
    }

    private lez aaa(SFGuiDarkfall sFGuiDarkfall, lfa lfa2, String string, int n, int n2, ndk ndk2) {
        SFSize sFSize = lez.aaa(sFGuiDarkfall, lfa2, string);
        lez lez2 = new lez((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W, 20), lfa2, string);
        lez2.pti().aaa(true, new qio(this, lez2, ndk2));
        this.aal(lez2);
        return lez2;
    }

    public final boolean bdl(String string) {
        return this.aaj(this.cfcr, string);
    }

    public final boolean bdm(String string) {
        return this.aaj(this.cfcs, string);
    }

    private boolean aaj(Map map2, String string) {
        lez lez2 = (lez)map2.get(string);
        return lez2 != null && lez2.ptk();
    }

    public final boolean uyb() {
        return this.abr(this.cfcr) || this.abr(this.cfcs);
    }

    public final boolean aag(SFAbilityEntry sFAbilityEntry) {
        int n;
        if (this.cfcq.ptk() && sFAbilityEntry.cfaj) {
            return false;
        }
        for (n = 0; n < cfch.length; ++n) {
            boolean bl;
            String string = cfch[n];
            if (!this.bdl(string)) continue;
            boolean bl2 = bl = sFAbilityEntry.cfab.contains(string) || string.equals("Field") && sFAbilityEntry.cfac.contains("Field");
            if (bl) continue;
            return false;
        }
        if (this.bdl(cfci) && !sFAbilityEntry.cezz.contains("Buff")) {
            return false;
        }
        if (this.bdl(cfcj) && !sFAbilityEntry.cezz.contains("Debuff")) {
            return false;
        }
        if (this.bdl(cfck) && !sFAbilityEntry.cezz.contains(cfck)) {
            return false;
        }
        if (this.bdl(cfcl) && !sFAbilityEntry.cezz.contains(cfcl)) {
            return false;
        }
        for (n = 0; n < cfcn.length; ++n) {
            if (!this.bdm(cfcn[n]) || sFAbilityEntry.cfac.contains(cfcn[n])) continue;
            return false;
        }
        return true;
    }

    private boolean abr(Map map2) {
        for (lez lez2 : map2.values()) {
            if (!lez2.ptk()) continue;
            return true;
        }
        return false;
    }

    void uyc() {
        boolean bl = this.abs(this.cfcr) | this.abs(this.cfcs);
        if (this.cfcq.ptk()) {
            this.cfcq.bgn(false);
            bl = true;
        }
        if (bl) {
            this.cfcw.say();
        }
    }

    private boolean abs(Map map2) {
        boolean bl = false;
        for (lez lez2 : map2.values()) {
            if (!lez2.ptk()) continue;
            lez2.bgn(false);
            bl = true;
        }
        return bl;
    }

    public final ndi uyd() {
        return this.cfcw;
    }
}

