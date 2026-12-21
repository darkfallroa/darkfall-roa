// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qkq
extends kay {
    private static final int cfml = 24;
    private static final int cfmm = 20;
    private static final int cfmn = 4;
    private static final int cfmo = 18;
    private static final int cfmp = 2;
    private static final int cfmq = 4;
    private static final int cfmr = 12;
    private static final int cfms = 20;
    private static final int cfmt = 8;
    final lfp cfmu;
    private final lfp cfmv;
    private final kay cfmw;
    private final lfq cfmx;
    private final Map cfmy = new LinkedHashMap();
    private final Map cfmz = new LinkedHashMap();
    private final Map cfna = new LinkedHashMap();
    private final Map cfnb = new LinkedHashMap();
    private final Map cfnc = new LinkedHashMap();
    private final Map cfnd = new LinkedHashMap();
    private final Map cfne = new LinkedHashMap();
    private int cfnf = 0;
    private int cfng = 0;
    private boolean cfnh = false;
    final nfo cfni = new nfo();
    static final String[] cfnj = new String[]{"Bow", "Combat", "Crafting", "General", "Harvesting", "Magic", "Mastery", "Racial", "Recall"};
    static final String[] cfnk = new String[]{"Air", "Arcane", "Cold", "Earth", "Fire", "Greater", "Lesser", "Necromancy", "Spell Chanting", "Water", "Witchcraft"};
    static final String[] cfnl = new String[]{"Axe", "Club", "Greataxe", "Greatclub", "Greatsword", "Knife", "Polearm", "Sithra", "Sword"};
    static final String[] cfnm = new String[]{"Blind", "Buff", "Damage", "Debuff", "Defense", "Disable", "Heal", "Kinetics", "Misc", "Recall", "Transfer"};
    static final String[] cfnn = new String[]{"Acid", "Arcane", "Arrow", "Bludgeoning", "Bow", "Cold", "Fire", "Health", "Holy", "Infliction", "Lightning", "Mana", "Melee", "Piercing", "Slashing", "Stamina", "Unholy"};
    static final String[] cfno = new String[]{"AOE", "Bolt", "Channel", "Field", "Other", "Ray", "Self"};
    private static final String[] cfnp = new String[]{"Active", "Passive", "Shared Cooldown", "Available", "Unavailable", "Hide Untrained"};

    public qkq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lfq lfq2) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(sFSize.W, 24));
        this.cfmx = lfq2;
        SFSize sFSize2 = sFGuiDarkfall.aaa(lfq2.bbug.bapz, "Filters");
        int n = lfq2.aaq((SFSize)sFSize2).W;
        this.cfmu = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, 24), SFControlButton$Mode.Toggle, lfq2, "Filters");
        this.cfmu.pti().aaa(true, new qkr(this));
        this.aal(this.cfmu);
        SFSize sFSize3 = sFGuiDarkfall.aaa(lfq2.bbug.bapz, "Clear All");
        int n2 = lfq2.aaq((SFSize)sFSize3).W;
        this.cfmv = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n + 8, 0), new SFSize(n2, 24), SFControlButton$Mode.Click, lfq2, "Clear All");
        this.cfmv.pti().aaa(true, new qks(this));
        this.aal(this.cfmv);
        this.cfmw = new kay(sFGuiDarkfall, null, new SFPoint(0, 28), new SFSize(sFSize.W, 0));
        this.aal(this.cfmw);
        qkt qkt2 = new qkt(this);
        int n3 = 0;
        n3 += this.aaa(sFGuiDarkfall, "Category", cfnj, this.cfmy, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "School", cfnk, this.cfmz, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "Weapon", cfnl, this.cfna, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "Effect", cfnm, this.cfnb, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "Type", cfnn, this.cfnc, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "Target", cfno, this.cfnd, n3, qkt2) + 20;
        n3 += this.aaa(sFGuiDarkfall, "Other", cfnp, this.cfne, n3, qkt2) + 20;
        this.cfng = n3 - 20;
        this.cfmw.ddw(Math.max(this.cfmw.ovt(), this.cfng));
    }

    private int aaa(SFGuiDarkfall sFGuiDarkfall, String string, String[] stringArray, Map map2, int n, ndk ndk2) {
        int n2 = this.aaa(sFGuiDarkfall, string, stringArray);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(n2, 18), this.cfmx.bbug, string);
        this.cfmw.aal(sFComponentText);
        int n3 = 20;
        for (String string2 : stringArray) {
            map2.put(string2, this.aaa(sFGuiDarkfall, string2, n + 12, n3, ndk2));
            n3 += 24;
        }
        if (n3 > this.cfnf) {
            this.cfnf = n3;
        }
        return n2;
    }

    private int aaa(SFGuiDarkfall sFGuiDarkfall, String string, String[] stringArray) {
        int n = sFGuiDarkfall.aaa((kbp)this.cfmx.bbug.bapz, (String)string).W;
        for (String string2 : stringArray) {
            int n2 = 12 + lez.aaa((kbr)sFGuiDarkfall, (lfa)sFGuiDarkfall.awys, (String)string2).W;
            if (n2 <= n) continue;
            n = n2;
        }
        return n;
    }

    private lez aaa(SFGuiDarkfall sFGuiDarkfall, String string, int n, int n2, ndk ndk2) {
        lfa lfa2 = sFGuiDarkfall.awys;
        SFSize sFSize = lez.aaa(sFGuiDarkfall, lfa2, string);
        lez lez2 = new lez((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W, 20), lfa2, string);
        lez2.pti().aaa(true, new qku(this, lez2, ndk2));
        this.cfmw.aal(lez2);
        return lez2;
    }

    public final boolean cdc(String string) {
        return this.aaj(this.cfmy, string);
    }

    public final boolean cdd(String string) {
        return this.aaj(this.cfmz, string);
    }

    public final boolean cde(String string) {
        return this.aaj(this.cfna, string);
    }

    public final boolean cdf(String string) {
        return this.aaj(this.cfnb, string);
    }

    public final boolean cdg(String string) {
        return this.aaj(this.cfnc, string);
    }

    public final boolean cdh(String string) {
        return this.aaj(this.cfnd, string);
    }

    public final boolean vaa() {
        return this.abr(this.cfmy);
    }

    public final boolean vab() {
        return this.abr(this.cfmz);
    }

    public final boolean vac() {
        return this.abr(this.cfna);
    }

    public final boolean vad() {
        return this.abr(this.cfnb);
    }

    public final boolean vae() {
        return this.abr(this.cfnc);
    }

    public final boolean vaf() {
        return this.abr(this.cfnd);
    }

    public final boolean vag() {
        return this.aaj(this.cfne, "Active");
    }

    public final boolean vah() {
        return this.aaj(this.cfne, "Passive");
    }

    public final boolean vai() {
        return this.aaj(this.cfne, "Shared Cooldown");
    }

    public final boolean vaj() {
        return this.aaj(this.cfne, "Available");
    }

    public final boolean vak() {
        return this.aaj(this.cfne, "Unavailable");
    }

    public final boolean val() {
        return this.aaj(this.cfne, "Hide Untrained");
    }

    private boolean aaj(Map map2, String string) {
        lez lez2 = (lez)map2.get(string);
        return lez2 != null && lez2.ptk();
    }

    private boolean abr(Map map2) {
        for (lez lez2 : map2.values()) {
            if (!lez2.ptk()) continue;
            return true;
        }
        return false;
    }

    public final ndi vam() {
        return this.cfni;
    }

    public final boolean van() {
        return this.abr(this.cfmy) || this.abr(this.cfmz) || this.abr(this.cfna) || this.abr(this.cfnb) || this.abr(this.cfnc) || this.abr(this.cfnd) || this.abr(this.cfne);
    }

    void uyc() {
        boolean bl = this.abs(this.cfmy) | this.abs(this.cfmz) | this.abs(this.cfna) | this.abs(this.cfnb) | this.abs(this.cfnc) | this.abs(this.cfnd) | this.abs(this.cfne);
        if (bl) {
            this.cfni.say();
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

    void bfy(boolean bl) {
        if (bl == this.cfnh) {
            return;
        }
        this.cfnh = bl;
        int n = bl ? this.cfnf : 0;
        int n2 = 24 + (bl ? 4 + n : 0);
        this.ahm(this.ovt(), n2);
        this.cfmw.ahm(this.cfmw.ovt(), n);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.cfmw.ddw(Math.max(this.ovt(), this.cfng));
    }
}

