// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGamelogicInfo;

final class rvj
implements rww {
    static final int csbb = 0;
    static final int csbc = 1;
    static final int csbd = 2;
    static final int csbe = 3;
    static final int csbf = 4;
    static final int csbg = 4;
    static final int csbh = 1;
    static final int csbi = 2;
    static final int csbj = 3;
    static final int csbk = 1;
    static final int csbl = 2;
    static final int csbm = 3;
    static final int csbn = 2;
    static final int csbo = 2;
    private static final int csbp = -3;
    private static final int csbq = 0;
    private static final int csbr = 1;
    static final String csbs = "gui/resources/slayer_soul_rising.dds";
    static final String csbt = "gui/resources/slayer_talisman_immaculate.dds";
    static final String csbu = "gui/resources/slayer_talisman_fine.dds";
    static final String csbv = "gui/resources/slayer_cache_key_01.dds";
    static final rwv csbw = new rwv(-3, 0, "Reach Slayer level {nextLevel}", "Reach Slayer level {nextLevel}", "Every kill earns Slayer XP and finished contracts add more. Harder contracts pay more Slayer Points and better talisman odds, and each harder tier opens as your Slayer level grows.", "gui/resources/slayer_soul_rising.dds", 0);
    static final rwv csbx = new rwv(-3, 0, "Finish a Slayer contract", "Finish a Slayer contract", "Every contract you finish pays a sealed talisman, {firstTier} up to {cacheTier}. Higher tiers roll more lines, and a few, like {gated}, only roll on {gateTier}.", "gui/resources/slayer_talisman_immaculate.dds", 0);
    static final rwv csby = new rwv(-3, 0, "Finish a Slayer contract", "Finish a Slayer contract", "Every contract you finish pays a sealed talisman, {firstTier} up to {cacheTier}. Higher tiers roll more lines and bigger numbers.", "gui/resources/slayer_talisman_immaculate.dds", 0);
    static final rwv csbz = new rwv(-3, 0, "Reach Slayer level {slotLevel}", "Reach Slayer level {slotLevel}", "Aero sells a second talisman slot at Slayer level {slotLevel} and a third at {thirdLevel}, for {slotCost} and {thirdCost} Slayer Points.", "gui/resources/slayer_talisman_fine.dds", 0);
    static final rwv csca = new rwv(-3, 0, "Reach Slayer level {slotLevel}", "Reach Slayer level {slotLevel}", "Aero sells a second talisman slot at Slayer level {slotLevel}, for {slotCost} Slayer Points.", "gui/resources/slayer_talisman_fine.dds", 0);
    static final rwv cscb = new rwv(-3, 0, "Save {slotCost} Slayer Points", "Save {slotCost} Slayer Points", "Your level is high enough. Aero sells a second talisman slot for {slotCost} Slayer Points.", "gui/resources/slayer_talisman_fine.dds", 0);
    static final rwv cscc = new rwv(-3, 0, "Buy a talisman slot from Aero", "Buy a talisman slot from Aero", "You have enough Slayer Points for a second talisman slot. Buy it from Slayer Master Aero.", "gui/resources/slayer_talisman_fine.dds", 1);
    static final rwv cscd = new rwv(-3, 0, "Save {keyCost} Slayer Points", "Save {keyCost} Slayer Points", "Aero sells a Slayer Cache Key for {keyCost} Slayer Points. The Slayer Cache in his camp takes the key and always gives a sealed {cacheTier} talisman.", "gui/resources/slayer_cache_key_01.dds", 0);
    static final rwv csce = new rwv(-3, 0, "Buy a key from Aero", "Buy a key from Aero", "You have enough Slayer Points for a Slayer Cache Key. Buy one from Aero and open the Slayer Cache in his camp for a sealed {cacheTier} talisman.", "gui/resources/slayer_cache_key_01.dds", 1);
    static final rwv cscf = new rwv(-3, 0, "Open the Slayer Cache", "Open the Slayer Cache", "Take your key to the Slayer Cache in Aero's camp. The cache takes the key and gives you a sealed {cacheTier} talisman.", "gui/resources/slayer_cache_key_01.dds", 1);
    static final String cscg = "Slayer Progression  Step {n} of {m}";
    static final String csch = "{next}  {have}/{span} XP";
    static final String csci = "{next}  Level {level}/{slotLevel}";
    static final String cscj = "{next}  {points}/{cost}";
    static final String csck = " XP";
    static final String cscl = "Level ";
    static final double cscm = 5.0;
    static final double cscn = 30.0;
    static final double csco = 1.0;
    static final double cscp = 30.0;
    static final String cscq = "slayer_progress_levels";
    static final String cscr = "slayer_progress_tiers";
    static final String cscs = "slayer_progress_slots";
    static final String csct = "slayer_progress_key";
    private final SFGuiDarkfall cscu;
    private nox crsn;
    private now cscv;
    private now cscw;
    private now crsq;
    private now cscx;
    private now cscy;
    private now crss;
    private int crta;
    private boolean ado;
    private int cscz = 0;
    private double crtc;
    private double crtd = -1.0;
    private double crtt;
    private boolean csda;
    private int csdb;
    private boolean csdc;
    private int csdd;
    private int csde;
    private int csdf = -1;
    private int crte = -1;
    private int crtf = -1;
    private int crtg = 0;
    private int csdg;
    private rwv crth;
    private String crti;
    private rwv crtl;
    private String crtm;
    private boolean csdh;
    private boolean csdi;
    private boolean csdj;
    private boolean csdk;
    private int cruc = -1;
    private int crud;
    private int crue;
    private int csdl;
    private String cruf;
    private int crug;
    private double cruh;
    private static int crui = -1;
    private static int cruj;
    private static rwv cruk;
    private static String crul;

    static boolean aaa(boolean bl, int n, int n2, boolean bl2, boolean bl3) {
        return bl && bl2 && bl3 && n == n2;
    }

    static int aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, boolean bl5, boolean bl6, boolean bl7) {
        if (!bl && !bl2) {
            return 1;
        }
        if (!bl3) {
            return 2;
        }
        if (!bl4 && n < 1 && bl5) {
            return 3;
        }
        if (!bl6 && bl7) {
            return 4;
        }
        return 0;
    }

    static boolean acj(int n, int n2, int n3) {
        return n >= n3 || n > n2;
    }

    static int aap(int[] nArray, int n) {
        if (nArray == null || nArray.length == 0 || n <= 1) {
            return 0;
        }
        return nArray[Math.min(n - 1, nArray.length) - 1];
    }

    static int aaq(int[] nArray, int n) {
        return nArray == null || n < 1 || n > nArray.length ? 0 : nArray[n - 1];
    }

    static boolean aqn(int n, int n2) {
        return n > 0 && n2 > n;
    }

    static boolean aqo(int n, int n2) {
        return n >= 0 && n2 > n;
    }

    static int abk(int n, int n2, int n3, int n4) {
        if (n < n2) {
            return 1;
        }
        return n3 < n4 ? 2 : 3;
    }

    static int ack(int n, int n2, int n3) {
        if (n > 0) {
            return 3;
        }
        return n2 >= n3 ? 2 : 1;
    }

    static int aaa(boolean bl, int n, int n2) {
        return n2 > 0 || !bl ? 0 : n + 1;
    }

    static boolean fmx(int n) {
        return n >= 2;
    }

    static int ael(int[] nArray) {
        int n = 1;
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            if (nArray[i] <= n) continue;
            n = nArray[i];
        }
        return n;
    }

    static int[] aac(int[] nArray, int n, int n2) {
        int n3 = 0;
        for (int i = 0; nArray != null && n > 1 && i < nArray.length && n3 < n2; ++i) {
            if (nArray[i] != n) continue;
            ++n3;
        }
        int[] nArray2 = new int[n3];
        n3 = 0;
        int n4 = 0;
        while (n3 < nArray2.length) {
            if (nArray[n4] == n) {
                nArray2[n3++] = n4;
            }
            ++n4;
        }
        return nArray2;
    }

    static String acq(String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; stringArray != null && i < stringArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(i == stringArray.length - 1 ? " and " : ", ");
            }
            stringBuilder.append(stringArray[i]);
        }
        return stringBuilder.toString();
    }

    static String aad(int n, String[] stringArray) {
        int n2 = stringArray.length - 1;
        return n >= n2 ? stringArray[n2] : stringArray[n] + " or better";
    }

    static boolean aaa(double d, double d2, double d3, boolean bl) {
        return bl || d2 >= 0.0 && d >= d2 + d3;
    }

    static int aqp(int n, int n2) {
        return n * 1000 + n2;
    }

    static rwv aad(int n, int n2, boolean bl, boolean bl2) {
        switch (n) {
            case 1: {
                return csbw;
            }
            case 2: {
                return bl ? csbx : csby;
            }
            case 3: {
                return n2 == 3 ? cscc : (n2 == 2 ? cscb : (bl2 ? csbz : csca));
            }
        }
        return n2 == 3 ? cscf : (n2 == 2 ? csce : cscd);
    }

    rvj(SFGuiDarkfall sFGuiDarkfall) {
        this.cscu = sFGuiDarkfall;
    }

    boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (d < this.cruh) {
            return false;
        }
        try {
            return this.aao(sFGuiManagerDarkfall, d);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(d, "isRunning", runtimeException);
            return false;
        }
    }

    rwv aaf(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (d < this.cruh) {
            return null;
        }
        try {
            return this.aah(sFGuiManagerDarkfall, d);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(d, "card", runtimeException);
            return null;
        }
    }

    boolean aaf(double d, boolean bl) {
        return rvj.aaa(d, this.crtd, 30.0, bl);
    }

    boolean aaa(rwv rwv2) {
        return rwv2 != null && rwv2 == this.crtl;
    }

    boolean aaa(rwt rwt2, rub rub2) {
        if (!this.ado || this.crth == null || rwt2 == null || rwt2.xzk() != this.crth || this.cruc != this.crtf) {
            return false;
        }
        if (this.crtg == 1 && this.csdl > 0) {
            return rub2.aaa(Math.max(0, this.crue), this.csdl, false, "", csck);
        }
        if (this.crtg == 3 && this.csdg == 1) {
            return rub2.aaa(this.crud, this.crue, false, cscl, "");
        }
        if (this.crtg == 3 && this.csdg == 2 || this.crtg == 4 && this.csdg == 1) {
            return rub2.aaa(this.crud, this.crue, false, "", "");
        }
        return false;
    }

    String xwd() {
        return this.crti;
    }

    String xwf() {
        return this.cruf != null ? this.cruf : (this.crth != null ? this.crth.csrz : null);
    }

    int xwg() {
        return this.crug;
    }

    @Override
    public rwv flm(int n) {
        try {
            SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
            if (!this.ado || this.crth == null || sFSlayerConfig == null || n < 1 || n >= this.crtg) {
                return null;
            }
            int n2 = n;
            int n3 = n2 == 1 ? Math.max(1, this.csde) + 1 : (n2 == 3 ? 1 : (n2 == 4 ? 1 : 0));
            return rvj.aaa(n2, n3, sFSlayerConfig);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(this.cscu.axkj.ryj(), "pageCard", runtimeException);
            return null;
        }
    }

    @Override
    public String fln(int n) {
        return rvj.fmz(n);
    }

    void clear() {
        this.crsn = null;
        this.crss = null;
        this.cscy = null;
        this.cscx = null;
        this.crsq = null;
        this.cscw = null;
        this.cscv = null;
        this.crta = 0;
        this.ado = false;
        this.cscz = 0;
        this.crtc = 0.0;
        this.crtd = -1.0;
        this.crtt = 0.0;
        this.csda = false;
        this.csdb = 0;
        this.csdc = false;
        this.csdd = 0;
        this.csde = 0;
        this.csdf = -1;
        this.xwh();
        this.crtm = null;
        this.cruh = 0.0;
    }

    private boolean aao(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        boolean bl;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            this.ado = false;
            return false;
        }
        this.aaa(sFGuiManagerDarkfall.aofz.auoo);
        int n = sFGuiManagerDarkfall.aofz.aumo;
        if (n != this.crta) {
            this.crta = n;
            this.crtc = d + 5.0;
            this.crtd = d;
            this.crtt = 0.0;
            this.csdc = false;
            this.csdd = 0;
            this.csde = 0;
            this.csdf = -1;
            this.xwh();
        }
        if (this.crtd < 0.0) {
            this.crtd = d;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (d >= this.crtt) {
            this.crtt = d + 1.0;
            this.abg(sFGuiManagerDarkfall);
        }
        if (!(bl = rvj.aaa(this.cscv instanceof nra, rvj.aal(this.cscv), 100, sFSlayerConfig != null && sFSlayerConfig.isSystemEnabled(), this.csda))) {
            this.ado = false;
            return false;
        }
        this.xxy();
        int[] nArray = sFSlayerConfig.getXpTable();
        int n2 = sFSlayerConfig.getLevelForXp(rvj.aal(this.cscw));
        boolean bl2 = rvj.acj(n2, nArray == null ? 0 : nArray.length, 100);
        if (d >= this.crtc) {
            if (!this.csdh && !bl2) {
                if (this.csde <= 0) {
                    this.csde = n2;
                } else if (rvj.aqn(this.csde, n2)) {
                    this.csdh = this.coj(cscq);
                }
            }
            if (!this.csdi && this.cscz == 2) {
                if (this.csdf < 0) {
                    this.csdf = rvj.aal(this.cscy);
                } else if (rvj.aqo(this.csdf, rvj.aal(this.cscy))) {
                    this.csdi = this.coj(cscr);
                }
            }
            if (!this.csdk && rvj.fmx(this.csdd)) {
                this.csdk = this.coj(csct);
            }
        }
        this.cscz = rvj.aaa(this.csdh, bl2, this.csdi, this.csdj, rvj.aal(this.cscx), sFSlayerConfig.getBuyableTalismanSlots() > 0, this.csdk, sFSlayerConfig.getCacheKeyPointCost() > 0);
        this.ado = this.cscz != 0;
        return this.ado;
    }

    private rwv aah(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        int n;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!this.ado || d < this.crtc || sFSlayerConfig == null || this.cscz == 0) {
            return null;
        }
        int n2 = this.cscz;
        int n3 = rvj.aal(this.cscw);
        int n4 = sFSlayerConfig.getLevelForXp(n3);
        int n5 = this.aaa(n2, n4, n = rvj.aal(this.crsq), sFSlayerConfig);
        int n6 = rvj.aqp(n2, n5);
        if (n6 != this.crte) {
            this.crte = n6;
            return this.crth;
        }
        if (n6 != this.crtf) {
            if (this.crth != null && this.fmy(this.crtg)) {
                this.crtl = this.crth;
            }
            this.crth = this.aac(n6, n2, n5, sFSlayerConfig);
            this.crtf = n6;
            this.crtg = n2;
            this.csdg = n5;
        }
        this.aab(n3, n4, n, sFSlayerConfig);
        return this.crth;
    }

    private int aaa(int n, int n2, int n3, SFSlayerConfig sFSlayerConfig) {
        if (n == 1) {
            return Math.max(1, this.csde) + 1;
        }
        if (n == 3) {
            return rvj.abk(n2, sFSlayerConfig.getTalismanSlotLevel(0), n3, sFSlayerConfig.getTalismanSlotPointCost(0));
        }
        if (n == 4) {
            return rvj.ack(this.csdb, n3, sFSlayerConfig.getCacheKeyPointCost());
        }
        return 0;
    }

    private void xwh() {
        this.crte = -1;
        this.crtf = -1;
        this.crtg = 0;
        this.csdg = 0;
        this.crth = null;
        this.crti = null;
        this.crtl = null;
        this.cruc = -1;
        this.cruf = null;
    }

    private void aaa(nox nox2) {
        if (nox2 == this.crsn) {
            return;
        }
        this.crsn = nox2;
        this.cscv = nox2.btz(SFManagerForCharacter.cviy.auuh);
        this.cscw = nox2.btz(SFManagerForCharacter.cvip.auuh);
        this.crsq = nox2.btz(SFManagerForCharacter.cviq.auuh);
        this.cscx = nox2.btz(SFManagerForCharacter.cvja.auuh);
        this.cscy = nox2.btz(SFManagerForCharacter.cviv.auuh);
    }

    private static int aal(now now2) {
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    private void abg(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.csda = rva.abd(sFGuiManagerDarkfall);
        jnv jnv2 = sFGuiManagerDarkfall.aogg;
        this.csdb = jnv2 == null || SFResourceConstants.conm <= 0 ? 0 : jnv2.cye(SFResourceConstants.conm);
        this.csdd = rvj.aaa(this.csdc, this.csdd, this.csdb);
        if (this.csdb > 0) {
            this.csdc = true;
        }
    }

    private void xxy() {
        String string;
        if (this.crss == null) {
            this.crss = this.cscu.anvb.btz("SeenTutorialTopics");
        }
        String string2 = string = this.crss instanceof nrt ? ((nrt)this.crss).suf() : null;
        if (string == this.crtm && string != null) {
            return;
        }
        this.crtm = string;
        this.csdh = ruu.afx(string, cscq);
        this.csdi = ruu.afx(string, cscr);
        this.csdj = ruu.afx(string, cscs);
        this.csdk = ruu.afx(string, csct);
    }

    private boolean coj(String string) {
        this.cscu.anvb.ayy(string);
        return true;
    }

    private boolean fmy(int n) {
        return n == 1 ? this.csdh : (n == 2 ? this.csdi : (n == 3 ? this.csdj || rvj.aal(this.cscx) >= 1 : n == 4 && this.csdk));
    }

    private void aab(int n, int n2, int n3, SFSlayerConfig sFSlayerConfig) {
        int n4 = this.crtg;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        if (n4 == 1) {
            int[] nArray = sFSlayerConfig.getXpTable();
            int n8 = rvj.aap(nArray, n2);
            n5 = n2;
            n6 = n - n8;
            n7 = rvj.aaq(nArray, n2) - n8;
        } else if (n4 == 3 && this.csdg == 1) {
            n5 = n2;
            n6 = sFSlayerConfig.getTalismanSlotLevel(0);
        } else if (n4 == 3 && this.csdg == 2) {
            n5 = n3;
            n6 = sFSlayerConfig.getTalismanSlotPointCost(0);
        } else if (n4 == 4 && this.csdg == 1) {
            n5 = n3;
            n6 = sFSlayerConfig.getCacheKeyPointCost();
        }
        if (this.crtf == this.cruc && n5 == this.crud && n6 == this.crue && n7 == this.csdl) {
            return;
        }
        this.cruc = this.crtf;
        this.crud = n5;
        this.crue = n6;
        this.csdl = n7;
        this.cruf = n4 == 1 && n7 > 0 ? ruu.aad(csch, new String[]{"{next}", this.crth.csrz, "{have}", rwt.flv(Math.max(0, n6)), "{span}", rwt.flv(n7)}) : (n4 == 3 && this.csdg == 1 ? ruu.aad(csci, new String[]{"{next}", this.crth.csrz, "{level}", rwt.flv(n5), "{slotLevel}", rwt.flv(n6)}) : (n4 == 3 && this.csdg == 2 || n4 == 4 && this.csdg == 1 ? ruu.aad(cscj, new String[]{"{next}", this.crth.csrz, "{points}", rwt.flv(n5), "{cost}", rwt.flv(n6)}) : this.crth.csrz));
        ++this.crug;
    }

    private void aaa(double d, String string, RuntimeException runtimeException) {
        this.cruh = d + 30.0;
        this.ado = false;
        nhv.aav(5, "SFSlayerProgressGuide", string + "() failed, the Slayer Progression guide rests for 30 s: " + String.valueOf(runtimeException));
    }

    private rwv aac(int n, int n2, int n3, SFSlayerConfig sFSlayerConfig) {
        int n4 = this.crta;
        if (n == crui && n4 == cruj && cruk != null) {
            this.crti = crul;
            return cruk;
        }
        rwv rwv2 = rvj.aaa(n2, n3, sFSlayerConfig);
        crui = n;
        cruj = n4;
        cruk = rwv2;
        this.crti = crul = rvj.fmz(n2);
        return rwv2;
    }

    private static String fmz(int n) {
        return ruu.aad(cscg, new String[]{"{n}", String.valueOf(n), "{m}", String.valueOf(4)});
    }

    private static rwv aaa(int n, int n2, SFSlayerConfig sFSlayerConfig) {
        String[] stringArray = n == 2 ? rvj.aac(sFSlayerConfig) : null;
        rwv rwv2 = rvj.aad(n, n2, stringArray != null, sFSlayerConfig.getBuyableTalismanSlots() >= 2);
        String[] stringArray2 = rvj.aaa(n == 1 ? n2 : 0, stringArray, sFSlayerConfig);
        return new rwv(-3, n, ruu.aad(rwv2.csry, stringArray2), ruu.aad(rwv2.csrz, stringArray2), ruu.aad(rwv2.cssa, stringArray2), rwv2.cssb, rwv2.cssc);
    }

    private static String[] aaa(int n, String[] stringArray, SFSlayerConfig sFSlayerConfig) {
        String[] stringArray2 = rnv.cosx;
        return new String[]{"{nextLevel}", String.valueOf(n), "{firstTier}", stringArray2[1], "{gated}", stringArray == null ? "" : stringArray[0], "{gateTier}", stringArray == null ? "" : stringArray[1], "{slotLevel}", String.valueOf(sFSlayerConfig.getTalismanSlotLevel(0)), "{thirdLevel}", String.valueOf(sFSlayerConfig.getTalismanSlotLevel(1)), "{slotCost}", rwt.flv(sFSlayerConfig.getTalismanSlotPointCost(0)), "{thirdCost}", rwt.flv(sFSlayerConfig.getTalismanSlotPointCost(1)), "{keyCost}", rwt.flv(sFSlayerConfig.getCacheKeyPointCost()), "{cacheTier}", stringArray2[stringArray2.length - 1]};
    }

    private static String[] aac(SFSlayerConfig sFSlayerConfig) {
        Object[] objectArray;
        int n;
        int[] nArray = rnv.covs;
        String[] stringArray = rnv.cosx;
        int n2 = stringArray.length - 1;
        int[] nArray2 = new int[nArray.length];
        for (n = 0; n < nArray.length; ++n) {
            objectArray = sFSlayerConfig.getTalismanBand(nArray[n], n2);
            nArray2[n] = sFSlayerConfig.getStatWeight(nArray[n]) > 0 && objectArray != null && objectArray.length > 1 && objectArray[1] > 0.0f ? sFSlayerConfig.getStatMinTier(nArray[n]) : 0;
        }
        n = rvj.ael(nArray2);
        objectArray = rvj.aac(nArray2, n, 2);
        if (objectArray.length == 0) {
            return null;
        }
        String[] stringArray2 = new String[objectArray.length];
        for (int i = 0; i < objectArray.length; ++i) {
            stringArray2[i] = rnv.feu(nArray[objectArray[i]]);
        }
        return new String[]{rvj.acq(stringArray2), rvj.aad(n, stringArray)};
    }
}

