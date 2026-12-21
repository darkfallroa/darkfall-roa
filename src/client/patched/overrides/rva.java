// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentPaperdollTab;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public final class rva {
    private static final double crwg = 0.25;
    final SFGuiDarkfall crwh;
    private boolean afns;
    private double crwi;
    private int cmox = -1;
    private boolean crwj;
    private lfl crwk;
    private sfi crwl;
    private boolean crwm;
    private boolean crwn;
    private boolean crwo;
    private double crwp;
    private static final double crwq = 90.0;
    private rwq crwr;
    private rwo crws;
    private rwd crwt;
    private boolean crwu;
    private rwg crwv;
    private boolean crww;
    private int crwx = -1;
    private static String crwy;
    private static final double crwz = 30.0;
    private double crxa;
    private final ruc crxb = new ruc();
    private final qxr crxc = new qxr("slayer_step_card.xml");
    private int crug;
    private rwt crxd;
    private int crxe;
    private int crxf;
    private double crxg;
    private String crxh;
    private int[][] crxi = new int[0][];
    private rwt crxj;
    private int crxk;
    private int crxl;
    private String crxm;
    private double crxn;
    private static final double crxo = 1.0;
    private rux crxp;
    private double crxq;
    private String crxr;
    private String crxs;
    private boolean crxt;
    private double crxu = -1.0;
    private static final double crxv = 60.0;
    private int crxw = 0;
    private int crxx = 0;
    private String crxy = ruw.aqf((int)0, (int)0);
    private int crxz;
    private static String crya;
    private static String cryb;
    private static final Map cryc;
    private static final Set cryd;
    private static String crye;
    private final Map cryf = new HashMap();
    private double cryg;
    private rwt[] cryh = new rwt[0];
    private boolean[] cryi = new boolean[0];
    private boolean cryj;
    boolean cryk;
    private final ndk cryl = new rvb(this);
    private static final Map crym;
    private final rvg[] cryn;
    private final String[] cryo;
    private final int[] cryp;
    private final boolean[] cryq;
    private final boolean[] cryr;
    private final boolean[] crys;
    private final boolean[] cryt;
    private final rug cryu = new rug("guide_selection.xml");
    private int cijl = 0;
    private int cryv;
    private final rub cryw = new rub();
    private rwt cryx;
    private static rwv cryy;
    private static rwv cryz;
    private static String crza;
    private static boolean crzb;
    private double crzc;
    private int crsy;
    private int crzd;
    private int crta;
    private int crze;
    private int crzf;
    private int crzg;
    private int crzh;
    private double crtc;
    private static final double crzi = 2.0;
    private static final double crzj = 1.8;
    private static final float crzk = 0.6f;
    private kau crzl;
    private SFComponent crzm;
    private static final int crzn = 32;
    private static final SFColorRGBA[] crzo;

    public rva(SFGuiDarkfall sFGuiDarkfall) {
        int n;
        this.crwh = sFGuiDarkfall;
        rua[] ruaArray = ruf.aaa((rva)this, (SFGuiDarkfall)sFGuiDarkfall);
        this.cryn = new rvg[ruaArray.length];
        this.cryo = new String[ruaArray.length];
        this.cryp = new int[ruaArray.length];
        for (n = 0; n < ruaArray.length; ++n) {
            this.cryn[n] = new rvg(ruaArray[n], n + 1);
            this.cryo[n] = ruaArray[n].xup();
            this.cryp[n] = ruaArray[n].xuq();
        }
        this.cryq = new boolean[ruaArray.length];
        this.cryr = new boolean[ruaArray.length];
        this.crys = new boolean[ruaArray.length];
        this.cryt = new boolean[ruaArray.length];
        Arrays.fill(this.crys, true);
        n = rug.aab((String[])this.cryo, (int[])this.cryp);
        if (n >= 0) {
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("guide " + (n + 1) + " (" + this.cryo[n] + ") repeats an id or an old number, or has none - its pick is not kept apart"));
        }
    }

    public void bal(boolean bl) {
        if (this.afns == bl) {
            return;
        }
        this.afns = bl;
        this.crwh.axkj.rym().aaa(bl, (ndm)this.cryl);
        if (!bl) {
            this.xxw();
        }
    }

    public boolean xwo() {
        return this.crwm;
    }

    public boolean xwp() {
        return this.crwn;
    }

    static rvf col(String string) {
        rvf rvf2 = (rvf)crym.get(string);
        if (rvf2 == null) {
            rvf2 = new rvf();
            crym.put(string, rvf2);
        }
        return rvf2;
    }

    public int xwq() {
        return this.cryn.length;
    }

    public int xwg() {
        int n = this.crug;
        for (int i = 0; i < this.cryn.length; ++i) {
            n += this.cryn[i].csab.xur();
        }
        return n;
    }

    private rvg fly(int n) {
        return n >= 1 && n <= this.cryn.length ? this.cryn[n - 1] : null;
    }

    private rwt flz(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null ? null : rvg2.csae;
    }

    public boolean fma(int n) {
        for (int i = 0; i < this.cryn.length; ++i) {
            this.cryr[i] = this.cryn[i].csae != null && this.crys[i];
        }
        return rug.aaa((int)n, (boolean[])this.cryr, (int)this.cijl, (int)3);
    }

    public String fmb(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null || rvg2.csae == null ? null : rvg2.csab.aaa(rvg2.csae);
    }

    public String fmc(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null || rvg2.csae == null ? null : rvg2.csab.aab(rvg2.csae);
    }

    public String fmd(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null || rvg2.csae == null ? "" : rvg2.csab.aac(rvg2.csae);
    }

    public String fme(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null || rvg2.csae == null ? null : rvg2.csab.xus();
    }

    public int fmf(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 == null ? 0 : rvg2.csab.xut();
    }

    public String fmg(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? null : rwt2.xzo();
    }

    public boolean fmh(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 != null && rwt2.xzp();
    }

    public float fmi(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? 0.0f : rwt2.xzq();
    }

    public float fmj(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? 0.0f : rwt2.xzr();
    }

    public float fmk(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? 0.0f : rwt2.xzs();
    }

    public String fml(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? "" : rwt2.xzt();
    }

    public boolean fmm(int n) {
        return n != 0 && n == this.xwr();
    }

    public boolean fmn(int n) {
        return this.flz(n) != null;
    }

    public String fmo(int n) {
        return n >= 1 && n <= this.cryo.length ? this.cryo[n - 1] : null;
    }

    public int com(String string) {
        for (int i = 0; string != null && i < this.cryo.length; ++i) {
            if (!string.equals(this.cryo[i])) continue;
            return i + 1;
        }
        return 0;
    }

    public String fmp(int n) {
        rwt rwt2 = this.flz(n);
        return rwt2 == null ? null : rwt2.getText();
    }

    public boolean fmq(int n) {
        return n >= 1 && n <= this.crys.length && this.crys[n - 1];
    }

    public void ade(int n, boolean bl) {
        rvg rvg2 = this.fly(n);
        if (rvg2 == null) {
            return;
        }
        String string = SFClientStateInfo.kaj().awb();
        if (string == null) {
            return;
        }
        this.cryu.aal(string, this.cryo[n - 1], bl);
        this.crys[n - 1] = bl;
        try {
            if (!bl && rvg2.csae != null && rvg2.csae.nhm()) {
                rvg2.csae.xzw();
            }
        }
        catch (RuntimeException runtimeException) {
            this.aaa(rvg2, this.crwh.axkj.ryj(), "untrack", runtimeException);
        }
        ++this.crug;
        this.crwi = 0.0;
    }

    public boolean fmr(int n) {
        rvg rvg2 = this.fly(n);
        return rvg2 != null && rvg2.csae != null && this.crys[n - 1] && rug.abn((boolean)rva.aab(rvg2, rvg2.csae.xzk()), (this.xwr() == n ? 1 : 0) != 0);
    }

    private int xwr() {
        return rug.aqa((int)this.crxw, (int)this.cijl);
    }

    public void fms(int n) {
        rwt rwt2;
        int n2 = this.xwr();
        rwt rwt3 = this.flz(n);
        int n3 = rug.aaa((int)n, (rwt3 != null ? 1 : 0) != 0, (int)n2, ((rwt2 = this.flz(n2)) != null && rwt2.nhm() ? 1 : 0) != 0, (int)this.cryn.length);
        if (n3 == 0) {
            return;
        }
        this.fmu(n);
        try {
            if (n3 == 2) {
                rwt3.xzw();
                return;
            }
            if (n3 == 3) {
                this.cryu.aah(SFClientStateInfo.kaj().awb(), this.cryo[n - 1], this.cryp[n - 1]);
                this.cijl = n;
                ++this.crug;
                this.xws();
            }
            this.fmv(n);
        }
        catch (RuntimeException runtimeException) {
            this.aaa(this.fly(n), this.crwh.axkj.ryj(), "expand", runtimeException);
        }
    }

    public void fmt(int n) {
        if (this.fmr(n)) {
            this.fmu(n);
            ++this.crug;
        }
    }

    private void fmu(int n) {
        rvg rvg2 = this.fly(n);
        if (rvg2 != null) {
            rvg2.csad.crzy = null;
        }
    }

    private void fmv(int n) {
        rwt rwt2 = this.flz(n);
        if (rwt2 != null) {
            this.aaf(rwt2);
        }
    }

    private void aai(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        int n;
        for (n = 0; n < this.cryn.length; ++n) {
            rvg rvg2 = this.cryn[n];
            if (rvg2.csae != null && !rvg2.csae.aai((kay)this.crwh.anux)) {
                rvg2.csae = null;
                ++this.crug;
            }
            this.cryq[n] = rvg2.ado = rvg2.csab.aaa(sFGuiManagerDarkfall, d);
        }
        this.nvb();
        n = this.xxj() ? 1 : 0;
        for (int i = 0; i < this.cryn.length; ++i) {
            this.aaa(this.cryn[i], sFGuiManagerDarkfall, d, n != 0);
        }
    }

    private void nvb() {
        int n;
        String string = SFClientStateInfo.kaj().awb();
        boolean bl = false;
        for (n = 0; n < this.cryn.length; ++n) {
            boolean bl2 = this.cryu.afw(string, this.cryo[n]);
            if (bl2 != this.crys[n]) {
                this.crys[n] = bl2;
                bl = true;
            }
            this.cryt[n] = this.cryq[n] && bl2;
        }
        if (bl) {
            ++this.crug;
        }
        if ((n = rug.aab((int)this.cryu.aab(string, this.cryo, this.cryp), (boolean[])this.cryt)) != this.cijl) {
            this.cijl = n;
            ++this.crug;
        }
        this.xws();
    }

    private void xws() {
        int n;
        String string = SFClientStateInfo.kaj().awb();
        int n2 = this.cryu.coe(string);
        int n3 = this.cryu.cof(string);
        this.crxz = n = qyy.abl((SFGuiManagerDarkfall)this.crwh.mfz());
        int n4 = rug.abg((int)n2, (int)n3, (int)this.cijl, (int)n);
        int n5 = rug.abh((int)n2, (int)n3, (int)this.cijl, (int)n);
        if (n4 == this.crxw && n5 == this.crxx) {
            return;
        }
        this.crxw = n4;
        this.crxx = n5;
        this.crxy = ruw.aqf((int)n4, (int)n5);
        ++this.crug;
    }

    private void aaa(rvg rvg2, SFGuiManagerDarkfall sFGuiManagerDarkfall, double d, boolean bl) {
        rwv rwv2;
        rwv rwv3 = rwv2 = rvg2.ado ? rvg2.csab.aab(sFGuiManagerDarkfall, d) : null;
        if (rwv2 == null) {
            this.aaa(rvg2);
            return;
        }
        if ((rvg2.csae == null || rvg2.csae.xzk() != rwv2) && d >= rvg2.csaf) {
            rwv rwv4 = rvg2.csae == null ? null : rvg2.csae.xzk();
            this.aaa(rvg2);
            if (!rva.aaa(rvg2, rwv2)) {
                rvg2.csad.crzw = null;
            }
            this.aaa(rvg2, rwv2, d, !rva.aaa(rvg2, rwv2), rwv4 != null && rvg2.csab.aaa(rwv4, d));
        }
        if (rvg2.csae != null) {
            try {
                if (rva.aab(rvg2, rwv2) && this.xwr() == rvg2.csac && !this.xxd() && rug.aai((boolean)rvg2.csab.aoh(d), (boolean)rvg2.csad.csaa, (boolean)this.crxb.aoj(d))) {
                    rvg2.csad.crzy = null;
                    this.fmv(rvg2.csac);
                }
                rvg2.csae.aaa(sFGuiManagerDarkfall, d, bl);
                this.aaa(rvg2, sFGuiManagerDarkfall);
                rva.aaa(rvg2, rwv2, !rvg2.csae.nhm() && !rva.aab(rvg2, rwv2));
                rvg2.csab.aaa(rvg2.csae, d);
            }
            catch (RuntimeException runtimeException) {
                this.aaa(rvg2, d, "tick", runtimeException);
            }
        }
    }

    private void aaa(rvg rvg2, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        int n = rvg2.csae.xzy();
        if (n <= 0) {
            boolean bl = rvg2.csab.aaa(rvg2.csae, this.cryw);
            if (bl ? rvg2.csae.aab(this.cryw.crld, this.cryw.cozi, this.cryw.crle, this.cryw.crlf, this.cryw.crlg) : rvg2.csae.aao(0, 0, false)) {
                ++this.crug;
            }
            return;
        }
        int[] nArray = this.aaa(sFGuiManagerDarkfall, n);
        if (rvg2.csae.aao(nArray == null ? 0 : Math.max(0, nArray[2] - nArray[1]), rva.aei(nArray), false)) {
            ++this.crug;
        }
    }

    private static boolean aaa(rvg rvg2, rwv rwv2) {
        rvf rvf2 = rvg2.csad;
        return rwv2 == rvf2.crzw && rvf2.crzx != null && rvf2.crzx.equals(SFClientStateInfo.kaj().awb());
    }

    private static void aaa(rvg rvg2, rwv rwv2, boolean bl) {
        if (bl == rva.aaa(rvg2, rwv2)) {
            return;
        }
        rvg2.csad.crzw = bl ? rwv2 : null;
        rvg2.csad.crzx = bl ? SFClientStateInfo.kaj().awb() : null;
    }

    private static boolean aab(rvg rvg2, rwv rwv2) {
        rvf rvf2 = rvg2.csad;
        return rwv2 != null && rwv2 == rvf2.crzy && rvf2.crzz != null && rvf2.crzz.equals(SFClientStateInfo.kaj().awb());
    }

    private void aaa(rvg rvg2, rwv rwv2, double d, boolean bl, boolean bl2) {
        rwt rwt2 = null;
        try {
            rvf rvf2 = rvg2.csad;
            boolean bl3 = rug.aah((boolean)bl, (boolean)rvg2.csab.aog(d), (boolean)bl2);
            String string = SFClientStateInfo.kaj().awb();
            boolean bl4 = bl && rwv2 == rvf2.crzy && rvf2.crzz != null && rvf2.crzz.equals(string);
            boolean bl5 = bl2 || bl4 && rvf2.csaa;
            int n = rug.abm((bl4 || bl3 ? 1 : 0) != 0, (this.xwr() == rvg2.csac ? 1 : 0) != 0);
            boolean bl6 = n == 1 && !this.xxd() && rug.aai((boolean)rvg2.csab.aae(d, bl4), (boolean)bl5, (boolean)this.crxb.aoj(d));
            rvf2.crzy = n != 0 && !bl6 ? rwv2 : null;
            rvf2.crzz = rvf2.crzy == null ? null : string;
            rvf2.csaa = rvf2.crzy != null && bl5;
            rwt2 = rvg2.csab.aaa(this.crwh, rwv2, this.crxc, bl6);
            this.crwh.anux.aal((SFComponent)rwt2);
            rwt2.aac(this.cos(rvg2.csab.xup()));
            rvg2.csae = rwt2;
            ++this.crug;
            if (rwt2.nhm()) {
                this.aaf(rwt2);
            }
        }
        catch (RuntimeException runtimeException) {
            rvg2.csaf = d + 30.0;
            if (rwt2 != null && rwt2.ovj() != null) {
                rwt2.ous();
            }
            rvg2.csae = null;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("openGuideCard() " + rvg2.csab.xup() + " " + rwv2.csry + " failed, retrying in 30 s: " + String.valueOf(runtimeException)));
        }
    }

    void xwt() {
        for (int i = 0; i < this.cryn.length; ++i) {
            rvg rvg2 = this.cryn[i];
            if (rvg2.csae == null) continue;
            try {
                rvg2.csae.abj(this.crwh.mfz());
                continue;
            }
            catch (RuntimeException runtimeException) {
                this.aaa(rvg2, this.crwh.axkj.ryj(), "updateArrow", runtimeException);
            }
        }
    }

    private void aaa(rvg rvg2, double d, String string, RuntimeException runtimeException) {
        rvg2.csaf = d + 30.0;
        try {
            this.aaa(rvg2);
        }
        catch (RuntimeException runtimeException2) {
            rvg2.csae = null;
        }
        nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("guide card " + rvg2.csab.xup() + " " + string + "() failed, card down for 30 s: " + String.valueOf(runtimeException)));
    }

    private void aaa(rvg rvg2) {
        if (rvg2.csae == null) {
            return;
        }
        ++this.crug;
        if (rvg2.csae.ouu() && rvg2.csae.ovj() != null) {
            rvg2.csae.ous();
        }
        rvg2.csae = null;
    }

    private void xwu() {
        int n = 0;
        for (int i = 1; i <= this.cryn.length; ++i) {
            if (!this.fmr(i)) continue;
            n |= 1 << i - 1;
        }
        if (n == this.cryv) {
            return;
        }
        this.cryv = n;
        ++this.crug;
    }

    private int xwv() {
        rvg rvg2 = this.fly(this.xwr());
        return rvg2 == null || !rvg2.ado ? 0 : rvg2.csab.aad(rvg2.csae);
    }

    private rwv aac(rwv rwv2) {
        for (int i = 0; i < this.cryn.length; ++i) {
            rwv2 = this.cryn[i].csab.aaa(rwv2, this.cryn[i].ado);
        }
        return rwv2;
    }

    private void xww() {
        for (int i = 0; i < this.cryn.length; ++i) {
            this.cryn[i].csab.clear();
            this.aaa(this.cryn[i]);
            this.cryn[i].csaf = 0.0;
            this.cryn[i].ado = false;
            this.cryq[i] = false;
        }
        this.cijl = 0;
        this.cryv = 0;
    }

    public String xwx() {
        return this.crxd == null ? null : this.crxd.xzo();
    }

    public boolean xwy() {
        return this.crxd != null && this.crxd.xzp();
    }

    public float xwz() {
        return this.crxd == null ? 0.0f : this.crxd.xzq();
    }

    public float xxa() {
        return this.crxd == null ? 0.0f : this.crxd.xzr();
    }

    public float xxb() {
        return this.crxd == null ? 0.0f : this.crxd.xzs();
    }

    public String xxc() {
        return this.crxd == null ? "" : this.crxd.xzt();
    }

    public boolean aqh(int n, int n2) {
        return rug.flf((int)n) && rug.abi((int)n, (int)n2, (int)this.crxw, (int)this.crxx);
    }

    public boolean aqi(int n, int n2) {
        return rug.abn((boolean)rva.coo(ruw.aqf((int)n, (int)n2)), (boolean)this.aqh(n, n2));
    }

    public void aqj(int n, int n2) {
        if (this.aqi(n, n2)) {
            this.coq(ruw.aqf((int)n, (int)n2));
        }
    }

    public void aqk(int n, int n2) {
        try {
            SFGuiManagerDarkfall sFGuiManagerDarkfall = this.crwh.mfz();
            int n3 = qyy.abl((SFGuiManagerDarkfall)sFGuiManagerDarkfall);
            boolean bl = ruw.aci((int)this.crxw, (int)this.crxx, (int)n3);
            int n4 = ruw.aaa((int)n, (int)n2, (int)(bl ? this.crxw : 0), (int)this.crxx, (bl && this.crxj != null && this.crxj.nhm() ? 1 : 0) != 0, (int)n3, (this.crxd != null && this.crxd.nhm() ? 1 : 0) != 0);
            String string = SFClientStateInfo.kaj().awb();
            if (n4 == 3) {
                if (this.crxd != null) {
                    this.cryu.aax(string, n, n2);
                    this.xws();
                    this.coq(this.crxy);
                    this.aaf(this.crxd);
                    rva.abo(this.crxy, true);
                }
            } else if (n4 == 4) {
                this.crxd.xzw();
            } else if (n4 == 2) {
                this.crxj.xzw();
            } else if (n4 == 1) {
                this.cryu.aax(string, n, n2);
                this.xws();
                this.coq(this.crxy);
                this.aaf(null);
                rva.abo(this.crxy, true);
                this.crxp = null;
                this.xxr();
                this.crxr = this.crxy;
                this.crxs = string;
                this.crxt = true;
                this.crxu = -1.0;
                this.crwi = 0.0;
            }
        }
        catch (RuntimeException runtimeException) {
            this.aac(this.crwh.axkj.ryj(), "showObjective", runtimeException);
        }
    }

    public void fmw(int n) {
        String string = SFClientStateInfo.kaj().awb();
        int n2 = this.crxz;
        if (n > 0) {
            this.cryu.aax(string, 1, n);
            this.xws();
            this.coq(this.crxy);
            this.aaf(this.crxd != null && this.crxe / 2 == n ? this.crxd : null);
            rva.abo(this.crxy, true);
        } else if (n2 > 0 && this.cryu.coe(string) == 1 && this.cryu.cof(string) == n2) {
            this.cryu.aax(string, 0, 0);
            this.xws();
        }
        this.crwi = 0.0;
    }

    private void aaf(rwt rwt2) {
        for (int i = 0; i < this.cryn.length; ++i) {
            rva.aaa(this.cryn[i].csae, rwt2);
        }
        if (rva.aaa(this.crxd, rwt2) | rva.aaa(this.crxj, rwt2)) {
            crya = null;
        }
        if (this.cryx != null && this.cryx != rwt2 && this.cryx.nhm()) {
            cryy = null;
            crzb = false;
            this.xxt();
        }
        if (rwt2 != null && !rwt2.nhm()) {
            rwt2.pho();
        }
    }

    private static boolean aaa(rwt rwt2, rwt rwt3) {
        if (rwt2 == null || rwt2 == rwt3 || !rwt2.nhm()) {
            return false;
        }
        rwt2.xzw();
        return true;
    }

    private boolean xxd() {
        return this.cryx != null && this.cryx.nhm();
    }

    private int xxe() {
        int n = this.cryn.length;
        if (this.crxw == 0) {
            return this.cijl >= 1 && this.cijl <= n ? this.cijl - 1 : -1;
        }
        if (this.crxw == 1 && this.crxx == qyy.abl((SFGuiManagerDarkfall)this.crwh.mfz())) {
            return n;
        }
        return n + 1;
    }

    private void xxf() {
        rwt rwt2;
        rwt rwt3 = rwt2 = rug.flf((int)this.crxw) ? this.xxg() : null;
        if (rwt2 != null && (rwt2 == this.crxd ? this.crxe / 2 == this.crxx : this.crxy.equals(this.crxr))) {
            rva.abo(this.crxy, rwt2.nhm());
        }
    }

    private rwt xxg() {
        int n = this.xxe();
        int n2 = this.cryn.length;
        return n < 0 ? null : (n < n2 ? this.cryn[n].csae : (n == n2 ? this.crxd : this.crxj));
    }

    private void xxh() {
        int n;
        int n2 = this.cryn.length;
        if (this.cryh.length != n2 + 3) {
            this.cryh = new rwt[n2 + 3];
            this.cryi = new boolean[n2 + 3];
        }
        for (n = 0; n < n2; ++n) {
            this.cryh[n] = this.cryn[n].csae;
        }
        this.cryh[n2] = this.crxd;
        this.cryh[n2 + 1] = this.crxj;
        this.cryh[n2 + 2] = this.cryx;
        for (n = 0; n < this.cryh.length; ++n) {
            this.cryi[n] = this.cryh[n] != null && this.cryh[n].nhm();
        }
        n = rug.aaa((boolean[])this.cryi, (int)this.xxe(), (int)(n2 + 2));
        for (int i = 0; i < this.cryh.length; ++i) {
            if (!this.cryi[i] || i == n) continue;
            this.cryh[i].xzw();
            if (i < n2) {
                rva.aab(this.cryn[i]);
            } else if (i == n2) {
                this.cop(ruw.aqf((int)1, (int)(this.crxe / 2)));
            } else if (i == n2 + 1) {
                this.cop(this.crxy);
            }
            if (this.cryj) continue;
            this.cryj = true;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("a second big card was up (card " + i + " of " + this.cryh.length + ", main " + this.crxy + ") - docked, its row flashes"));
        }
    }

    private static void aab(rvg rvg2) {
        rvg2.csad.crzy = rvg2.csae.xzk();
        rvg2.csad.crzz = SFClientStateInfo.kaj().awb();
        rvg2.csad.csaa = false;
    }

    private static boolean coo(String string) {
        String string2 = SFClientStateInfo.kaj().awb();
        return string2 != null && string2.equals(crye) && cryd.contains(string);
    }

    private void cop(String string) {
        String string2 = SFClientStateInfo.kaj().awb();
        if (string2 != null && string2.equals(crye) && cryd.add(string)) {
            ++this.crug;
        }
        if (this.crxy.equals(string)) {
            this.crxq = 0.0;
        }
    }

    private void coq(String string) {
        if (cryd.remove(string)) {
            ++this.crug;
        }
    }

    private void aaj(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        String string = SFClientStateInfo.kaj().awb();
        if (string == null) {
            return;
        }
        if (!string.equals(crye)) {
            cryc.clear();
            cryd.clear();
            crye = string;
            ++this.crug;
        }
        if (d < this.cryg) {
            return;
        }
        this.cryg = d + 1.0;
        this.cryf.clear();
        try {
            qyy.aaa((SFGuiDarkfall)this.crwh, (SFGuiManagerDarkfall)sFGuiManagerDarkfall, (Map)this.cryf);
        }
        catch (RuntimeException runtimeException) {
            this.cryg = d + 30.0;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("reading the tracker's steps failed, retrying in 30 s: " + String.valueOf(runtimeException)));
            return;
        }
        if (this.cryf.isEmpty() && !cryc.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.cryf.entrySet()) {
            if (!rug.afu((String)((String)cryc.get(entry.getKey())), (String)((String)entry.getValue()))) continue;
            this.cop((String)entry.getKey());
        }
        if (cryd.retainAll(this.cryf.keySet())) {
            ++this.crug;
        }
        cryc.clear();
        cryc.putAll(this.cryf);
    }

    private void aaa(rwt rwt2, boolean bl, double d) {
        boolean bl2 = rva.coo(this.crxy);
        if (rug.aaa((boolean)bl2, (boolean)bl, (!rwt2.nhm() ? 1 : 0) != 0, (boolean)this.crxb.aoj(d), (boolean)this.xxd())) {
            this.aaf(rwt2);
        }
        if (bl2 && bl && rwt2.nhm()) {
            this.coq(this.crxy);
        }
    }

    private static boolean cor(String string) {
        String string2 = SFClientStateInfo.kaj().awb();
        return string.equals(crya) && cryb != null && cryb.equals(string2);
    }

    private static void abo(String string, boolean bl) {
        if (bl == rva.cor(string)) {
            return;
        }
        crya = bl ? string : null;
        cryb = bl ? SFClientStateInfo.kaj().awb() : null;
    }

    public static boolean aba(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        int n = rva.abb(sFGuiManagerDarkfall);
        return n == 1 || n == 0;
    }

    public static int abb(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled() || !sFSlayerConfig.isGuideEnabled()) {
            return 100;
        }
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            return 100;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cviy.auuh);
        return now2 instanceof nra ? ((nra)now2).sti() : 100;
    }

    public static boolean abc(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !sFSlayerConfig.isSystemEnabled() || !rva.abd(sFGuiManagerDarkfall) || sFGuiManagerDarkfall.aofz.auoo == null) {
            return false;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        now now3 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cviw.auuh);
        return rnv.aaa((String)(now2 instanceof nrt ? ((nrt)now2).suf() : null), (int)(now3 instanceof nra ? ((nra)now3).sti() : 0), (SFSlayerConfig)sFSlayerConfig, (int)rva.abb(sFGuiManagerDarkfall));
    }

    static boolean xxi() {
        SFVector3 sFVector3 = SFManagerForCharacter.cbw();
        return sFVector3 != null && !SFDarkfallConstants.ayl((String)SFDarkfallConfig.ajj((SFVector3)sFVector3));
    }

    static boolean abd(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (SFGamelogicInfo.sbz() == null || sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return false;
        }
        int n = SFGamelogicInfo.sbz().arm("s_Slayer");
        if (n <= 0) {
            return false;
        }
        hsa hsa2 = hsa.cxo((int)n);
        return hsa2 != null && sFGuiManagerDarkfall.aofz.aag(hsa2) != null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void tick() {
        lfl lfl2;
        iok iok2;
        boolean bl;
        boolean bl2;
        boolean bl3;
        double d = this.crwh.axkj.ryj();
        if (d < this.crwi) {
            return;
        }
        this.crwi = d + 0.25;
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.crwh.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return;
        }
        int n = rva.abb(sFGuiManagerDarkfall);
        if (n != this.cmox) {
            if (n == 100 && rnv.fev((int)this.cmox)) {
                this.crwj = true;
                this.crwo = true;
                this.crwp = d;
            }
            this.cmox = n;
        }
        boolean bl4 = sFGuiManagerDarkfall.aofx != null && sFGuiManagerDarkfall.aofx.ojx() && sFGuiManagerDarkfall.aofx.yln() != null;
        boolean bl5 = bl3 = n == 1 && bl4;
        if (this.aag(bl3, d)) {
            bl3 = false;
        }
        if (this.crwr != null && !rva.abn((SFComponent)this.crwr)) {
            this.crwr = null;
        }
        if (bl3 && this.crwr == null && d >= this.crxa) {
            rwq rwq2 = new rwq(this.crwh);
            if (this.aaa("Slayer path", (SFComponent)rwq2, d)) {
                this.crwr = rwq2;
            }
        } else if (!bl3 && this.crwr != null) {
            this.abo((SFComponent)this.crwr);
            this.crwr = null;
        }
        if (this.crwr != null) {
            this.crwr.aej(d);
        }
        this.aaa(sFGuiManagerDarkfall, n, bl4, this.crwr != null, d);
        boolean bl6 = bl2 = n == 7;
        if (this.crws != null && !rva.abn((SFComponent)this.crws)) {
            this.crws = null;
        }
        if (bl2 && this.crws == null && d >= this.crxa) {
            rwo rwo2 = new rwo(this.crwh);
            if (this.aaa("Slayer lesson", (SFComponent)rwo2, d)) {
                this.crws = rwo2;
            }
        } else if (!bl2 && this.crws != null) {
            this.abo((SFComponent)this.crws);
            this.crws = null;
        }
        if (this.crws != null) {
            this.crws.aej(d);
        }
        boolean bl7 = this.crwh.anru.mfm();
        boolean bl8 = this.crwh.anst.mfm();
        boolean bl9 = bl = n == 6;
        if (this.crwh.xtx().contains(SFComponentPaperdollTab.QuestTrimTarget.TALISMAN) != bl) {
            this.crwh.aaa(SFComponentPaperdollTab.QuestTrimTarget.TALISMAN, bl);
        }
        this.abl((SFComponent)(n == 5 && bl7 ? this.abf(sFGuiManagerDarkfall) : null));
        iok iok3 = iok2 = bl8 ? this.crwh.anst.osb() : null;
        if (this.crwj && iok2 != null && iok2.yea()) {
            this.crwj = false;
        }
        lfl lfl3 = lfl2 = this.crwj && iok2 != null ? iok2.ydz() : null;
        if (lfl2 != this.crwk) {
            if (this.crwl != null) {
                this.crwl.setActive(false);
            }
            this.crwk = lfl2;
            sfi sfi2 = this.crwl = lfl2 == null ? null : new sfi((kbr)((Object)this.crwh), (lfp)lfl2, lfl2.bbtq.bbtw.bbug);
            if (this.crwl != null) {
                this.crwl.setActive(true);
            }
        }
        this.crwm = n == 5 && !bl7 || n == 6 && !bl8 || this.crwj && !bl8;
        this.crwn = !this.crwm && this.xwv() == 1;
        this.crxb.aac(sFGuiManagerDarkfall, d);
        try {
            this.aaj(sFGuiManagerDarkfall, d);
            this.aai(sFGuiManagerDarkfall, d);
            this.xwu();
            this.aak(sFGuiManagerDarkfall, d);
            this.aal(sFGuiManagerDarkfall, d);
            this.aam(sFGuiManagerDarkfall, d);
        }
        finally {
            this.xxh();
        }
    }

    private boolean xxj() {
        return this.crwr != null || this.crws != null || this.crwt != null || this.crwv != null;
    }

    ruc xxk() {
        return this.crxb;
    }

    boolean aok(double d) {
        return this.crwj && d < this.crwp + 90.0;
    }

    boolean xxl() {
        return this.crwo;
    }

    private void aak(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        rof rof2;
        if (this.crxd != null && !this.crxd.aai((kay)this.crwh.anux)) {
            this.crxd = null;
            this.crxe = 0;
            ++this.crug;
        }
        int[] nArray = this.abe(sFGuiManagerDarkfall);
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof3 = rof2 = nArray == null || sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(nArray[0]);
        if (rof2 == null) {
            this.xxn();
            return;
        }
        boolean bl = nArray[1] <= 0;
        int n = rva.adf(nArray[0], bl);
        boolean bl2 = this.aqh(1, nArray[0]);
        if ((this.crxd == null || this.crxe != n || this.crxf != rva.aej(nArray)) && d >= this.crxg) {
            this.xxf();
            this.xxn();
            this.aaa(nArray, bl, n, sFSlayerConfig, d, bl2 && rva.cor(this.crxy));
        }
        if (this.crxd != null) {
            try {
                this.aaa(this.crxd, bl2, d);
                this.crxd.aaa(sFGuiManagerDarkfall, d, this.xxj());
                if (bl2) {
                    rva.abo(this.crxy, this.crxd.nhm());
                }
                this.crxd.aao(Math.max(0, nArray[2] - nArray[1]), rva.aei(nArray), false);
            }
            catch (RuntimeException runtimeException) {
                this.aab(d, "tick", runtimeException);
            }
        }
    }

    private static int adf(int n, boolean bl) {
        return n * 2 + (bl ? 1 : 0);
    }

    private int[] abe(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        int n = qyy.abl((SFGuiManagerDarkfall)sFGuiManagerDarkfall);
        return this.aaa(sFGuiManagerDarkfall, n);
    }

    private int[] aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        String string;
        if (n <= 0 || sFGuiManagerDarkfall.aofz.auoo == null) {
            return null;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        String string2 = string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        if (string != this.crxh) {
            this.crxh = string;
            this.crxi = rnv.cmd((String)string);
        }
        for (int i = 0; i < this.crxi.length; ++i) {
            if (this.crxi[i].length <= 2 || this.crxi[i][0] != n) continue;
            return this.crxi[i];
        }
        return null;
    }

    static int aei(int[] nArray) {
        if (nArray == null) {
            return 0;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null || !rnv.aed((int[])nArray) || nArray[1] <= 0) {
            return nArray[2];
        }
        int[] nArray2 = sFSlayerConfig.getStageThresholds(nArray[0], nArray[2]);
        int n = SFSlayerConfig.stageAt((int[])nArray2, (int)Math.max(0, nArray[2] - nArray[1]));
        return n < nArray2.length ? nArray2[n] : nArray[2];
    }

    static int aej(int[] nArray) {
        if (nArray == null || nArray[1] <= 0 || !rnv.aed((int[])nArray)) {
            return 0;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            return 0;
        }
        int[] nArray2 = sFSlayerConfig.getStageThresholds(nArray[0], nArray[2]);
        int n = SFSlayerConfig.stageAt((int[])nArray2, (int)Math.max(0, nArray[2] - nArray[1]));
        return n < nArray2.length ? n : 0;
    }

    static rwv aek(int[] nArray) {
        return nArray[1] <= 0 ? rwt.csof : (rva.aej(nArray) > 0 ? rwt.csoe : rwt.csod);
    }

    void xxm() {
        if (this.crxd == null) {
            return;
        }
        try {
            this.crxd.abj(this.crwh.mfz());
        }
        catch (RuntimeException runtimeException) {
            this.aab(this.crwh.axkj.ryj(), "updateArrow", runtimeException);
        }
    }

    private void aab(double d, String string, RuntimeException runtimeException) {
        this.crxg = d + 30.0;
        try {
            this.xxn();
        }
        catch (RuntimeException runtimeException2) {
            this.crxd = null;
            this.crxe = 0;
        }
        nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("contract card " + string + "() failed, card down for 30 s: " + String.valueOf(runtimeException)));
    }

    private void aaa(int[] nArray, boolean bl, int n, SFSlayerConfig sFSlayerConfig, double d, boolean bl2) {
        rwt rwt2 = null;
        try {
            rwt2 = new rwt(this.crwh, rva.aek(nArray), this.crxc, bl2, nArray[0], rva.aei(nArray), bl ? "" : qyy.aaa((SFSlayerConfig)sFSlayerConfig, (int[])nArray));
            this.crwh.anux.aal((SFComponent)rwt2);
            rwt2.aac(this.xxp());
            this.crxd = rwt2;
            this.crxf = rva.aej(nArray);
            this.crxe = n;
            ++this.crug;
            if (rwt2.nhm()) {
                this.aaf(rwt2);
            }
        }
        catch (RuntimeException runtimeException) {
            this.crxg = d + 30.0;
            if (rwt2 != null && rwt2.ovj() != null) {
                rwt2.ous();
            }
            this.crxd = null;
            this.crxe = 0;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("openContractCard() contract " + nArray[0] + " failed, retrying in 30 s: " + String.valueOf(runtimeException)));
        }
    }

    private void xxn() {
        if (this.crxd == null) {
            return;
        }
        ++this.crug;
        if (this.crxd.ouu() && this.crxd.ovj() != null) {
            this.crxd.ous();
        }
        this.crxd = null;
        this.crxe = 0;
    }

    private void aal(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        boolean bl;
        if (this.crxj != null && !this.crxj.aai((kay)this.crwh.anux)) {
            this.crxj = null;
            this.crxk = 0;
            this.crxm = null;
        }
        if (SFClientStateInfo.kaj().awb() == null) {
            this.xxr();
            return;
        }
        if (this.crxj == null && d < this.crxn) {
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int[] nArray = null;
        int n = 0;
        rux rux2 = null;
        try {
            if (!ruw.aci((int)this.crxw, (int)this.crxx, (int)qyy.abl((SFGuiManagerDarkfall)sFGuiManagerDarkfall))) {
                this.xxo();
                return;
            }
            String string = SFClientStateInfo.kaj().awb();
            if (!this.crxy.equals(this.crxr) || !string.equals(this.crxs)) {
                this.xxr();
                this.crxr = this.crxy;
                this.crxs = string;
                this.crxp = null;
                this.crxt = false;
                this.crxu = -1.0;
            }
            if (this.crxw == 1) {
                nArray = this.aaa(sFGuiManagerDarkfall, this.crxx);
                if (nArray == null || sFSlayerConfig == null || sFSlayerConfig.getTaskById(nArray[0]) == null) {
                    if (nArray == null && sFGuiManagerDarkfall.aofz.auoo != null && this.crxh != null) {
                        this.crxt = true;
                    }
                    this.aol(d);
                    return;
                }
                n = rva.adf(nArray[0], nArray[1] <= 0);
            } else {
                if (this.crxp == null || d >= this.crxq) {
                    this.crxq = d + 1.0;
                    rux rux3 = this.crxp = this.crxw == 2 ? qyy.aab((SFGuiManagerDarkfall)sFGuiManagerDarkfall, (int)this.crxx) : qyy.aaf((SFGuiDarkfall)this.crwh, (int)this.crxx);
                }
                if ((rux2 = this.crxp) == null) {
                    this.aol(d);
                    return;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            this.aac(d, "read", runtimeException);
            return;
        }
        this.crxt = true;
        this.crxu = -1.0;
        boolean bl2 = this.crxj == null || (nArray != null ? this.crxk != n || this.crxl != rva.aej(nArray) : !rux2.crvy.equals(this.crxm)) ? true : (bl = false);
        if (bl && d >= this.crxn && (this.crxj == null || !this.crxj.xzx())) {
            this.xxf();
            this.xxr();
            this.aaa(nArray, n, rux2, sFSlayerConfig, d, rva.cor(this.crxy));
        }
        if (this.crxj != null) {
            try {
                this.aaa(this.crxj, true, d);
                this.crxj.aaa(sFGuiManagerDarkfall, d, this.xxj());
                if (nArray != null) {
                    this.crxj.aao(Math.max(0, nArray[2] - nArray[1]), rva.aei(nArray), false);
                } else {
                    this.crxj.aao(rux2.crvu, rux2.crvv, rux2.crvw);
                }
                rva.abo(this.crxy, this.crxj.nhm());
            }
            catch (RuntimeException runtimeException) {
                this.aac(d, "tick", runtimeException);
            }
        }
    }

    private void xxo() {
        this.crxr = null;
        this.crxs = null;
        this.crxp = null;
        this.crxt = false;
        this.crxu = -1.0;
        this.xxr();
    }

    private void aol(double d) {
        this.xxr();
        if (!this.crxt && this.crxu < 0.0) {
            this.crxu = d + 60.0;
            return;
        }
        if (!this.crxt && d < this.crxu) {
            return;
        }
        this.xxo();
        this.cryu.aax(SFClientStateInfo.kaj().awb(), 0, 0);
        this.xws();
    }

    private void aaa(int[] nArray, int n, rux rux2, SFSlayerConfig sFSlayerConfig, double d, boolean bl) {
        rwt rwt2 = null;
        try {
            if (nArray != null) {
                boolean bl2 = nArray[1] <= 0;
                rwt2 = new rwt(this.crwh, rva.aek(nArray), this.crxc, nArray[0], rva.aei(nArray), bl2 ? "" : qyy.aaa((SFSlayerConfig)sFSlayerConfig, (int[])nArray), bl);
            } else {
                rwt2 = new rwt(this.crwh, rux2, this.crxc, bl, this.aaa(rux2));
            }
            this.crxl = rva.aej(nArray);
            this.crwh.anux.aal((SFComponent)rwt2);
            if (nArray != null) {
                rwt2.aac(this.xxp());
            }
            this.crxj = rwt2;
            this.crxk = n;
            String string = this.crxm = rux2 == null ? null : rux2.crvy;
            if (rwt2.nhm()) {
                this.aaf(rwt2);
            }
        }
        catch (RuntimeException runtimeException) {
            this.crxn = d + 30.0;
            if (rwt2 != null && rwt2.ovj() != null) {
                rwt2.ous();
            }
            this.crxj = null;
            this.crxk = 0;
            this.crxm = null;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("openObjectiveCard() " + this.crxy + " failed, retrying in 30 s: " + String.valueOf(runtimeException)));
        }
    }

    private Runnable aaa(rux rux2) {
        int n = rux2.crvm;
        int n2 = rux2.crvn;
        if (n != 2 && n != 3) {
            return null;
        }
        return new rvc(this, n, n2);
    }

    private Runnable cos(String string) {
        return new rvd(this, string);
    }

    private Runnable xxp() {
        return new rve(this);
    }

    void xxq() {
        if (this.crxj == null) {
            return;
        }
        try {
            this.crxj.abj(this.crwh.mfz());
        }
        catch (RuntimeException runtimeException) {
            this.aac(this.crwh.axkj.ryj(), "updateArrow", runtimeException);
        }
    }

    private void aac(double d, String string, RuntimeException runtimeException) {
        this.crxn = d + 30.0;
        try {
            this.xxr();
        }
        catch (RuntimeException runtimeException2) {
            this.crxj = null;
            this.crxk = 0;
            this.crxm = null;
        }
        nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("objective card " + string + "() failed, card down for 30 s: " + String.valueOf(runtimeException)));
    }

    private void xxr() {
        if (this.crxj == null) {
            return;
        }
        if (this.crxj.ouu() && this.crxj.ovj() != null) {
            this.crxj.ous();
        }
        this.crxj = null;
        this.crxk = 0;
        this.crxm = null;
    }

    private ipi abf(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        SFComponentInventory sFComponentInventory = this.crwh.anru.ory();
        htr htr2 = sFGuiManagerDarkfall.aofz.aumr;
        if (sFComponentInventory == null || htr2 == null) {
            return null;
        }
        for (hrv hrv2 : htr2.mmo()) {
            ipi ipi2;
            if (!(hrv2 instanceof hsc) || !rny.fge((int)hrv2.aobs.Type) || (ipi2 = sFComponentInventory.acd((hsc)hrv2)) == null) continue;
            return ipi2;
        }
        return null;
    }

    private void aam(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        rwt rwt2;
        String string;
        if (this.cryx != null && !this.cryx.aai((kay)this.crwh.anux)) {
            this.cryx = null;
        }
        if ((string = SFClientStateInfo.kaj().awb()) == null) {
            return;
        }
        if (!string.equals(crza)) {
            this.xxt();
            cryy = null;
            cryz = null;
            crzb = false;
            crza = string;
        }
        rwv rwv2 = this.aan(sFGuiManagerDarkfall, d);
        if ((rwv2 = this.aac(rwv2)) != null) {
            cryz = rwv2;
        }
        if (cryz != null && this.crxb.aoj(d)) {
            rwt2 = this.xxg();
            crzb = cryy != null && crzb || rwt2 != null && rwt2.nhm();
            this.xxt();
            cryy = cryz;
            cryz = null;
        }
        if (this.cryx == null && cryy != null && d >= this.crzc) {
            this.aab(cryy, d);
        }
        if (this.cryx != null) {
            try {
                this.cryx.aaa(sFGuiManagerDarkfall, d, this.xxj());
                if (!this.cryx.nhm()) {
                    cryy = null;
                    this.xxt();
                    rwt2 = this.xxg();
                    if (crzb && rwt2 != null) {
                        this.aaf(rwt2);
                    }
                    crzb = false;
                }
            }
            catch (RuntimeException runtimeException) {
                this.aad(d, "tick", runtimeException);
            }
        }
    }

    private rwv aan(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        int n;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n2 = rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.ciot.auuh);
        int n3 = n = qsz.elf((int)n2) ? rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cipk[n2 - 1].auuh) : 0;
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isSystemEnabled() || n < 1) {
            this.crsy = 0;
            this.crze = 0;
            return null;
        }
        int n4 = sFPveMasteryConfig.getLevelForMp(rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cipj[n2 - 1].auuh));
        int n5 = sFGuiManagerDarkfall.aofz.aumo;
        if (n2 != this.crze || n4 != this.crzf || n != this.crzg || n5 != this.crzh) {
            this.crze = n2;
            this.crzf = n4;
            this.crzg = n;
            this.crzh = n5;
            return null;
        }
        if (n2 != this.crsy || n5 != this.crta) {
            this.crtc = d + 2.0;
        }
        int n6 = d < this.crtc ? 0 : rwt.aaa((int)this.crsy, (int)this.crzd, (int)n2, (int)n4, (int)n, (boolean)qsz.elt((int)n2), (int)2, (int)10, (int)5);
        this.crsy = n2;
        this.crzd = n4;
        this.crta = n5;
        if (n6 == 2) {
            return rwt.aqr((int)n2, (int)n);
        }
        if (n6 == 1) {
            return rwt.fnj((int)n2);
        }
        return null;
    }

    private static int aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, String string) {
        now now2 = sFGuiManagerDarkfall.aofz.auoo == null ? null : sFGuiManagerDarkfall.aofz.auoo.btz(string);
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    void xxs() {
        if (this.cryx == null) {
            return;
        }
        try {
            this.cryx.abj(this.crwh.mfz());
        }
        catch (RuntimeException runtimeException) {
            this.aad(this.crwh.axkj.ryj(), "updateArrow", runtimeException);
        }
    }

    private void aad(double d, String string, RuntimeException runtimeException) {
        this.crzc = d + 30.0;
        try {
            this.xxt();
        }
        catch (RuntimeException runtimeException2) {
            this.cryx = null;
        }
        nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("milestone card " + string + "() failed, card down for 30 s: " + String.valueOf(runtimeException)));
    }

    private void aab(rwv rwv2, double d) {
        rwt rwt2 = null;
        try {
            rwt2 = new rwt(this.crwh, rwv2, this.crxc, "Mastery");
            this.crwh.anux.aal((SFComponent)rwt2);
            this.cryx = rwt2;
            if (rwt2.nhm()) {
                this.aaf(rwt2);
            }
        }
        catch (RuntimeException runtimeException) {
            this.crzc = d + 30.0;
            if (rwt2 != null && rwt2.ovj() != null) {
                rwt2.ous();
            }
            this.cryx = null;
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("openMilestoneCard() " + rwv2.csry + " failed, retrying in 30 s: " + String.valueOf(runtimeException)));
        }
    }

    private void xxt() {
        if (this.cryx == null) {
            return;
        }
        if (this.cryx.ouu() && this.cryx.ovj() != null) {
            this.cryx.ous();
        }
        this.cryx = null;
    }

    private void abl(SFComponent sFComponent) {
        if (sFComponent == this.crzm) {
            return;
        }
        this.xxv();
        if (sFComponent == null) {
            return;
        }
        this.crzm = sFComponent;
        this.crzl = new kau(null);
        this.abm(sFComponent);
    }

    private void abm(SFComponent sFComponent) {
        if (sFComponent instanceof kuo) {
            this.crzl.aaa(true, (kuo)sFComponent);
        }
        if (sFComponent instanceof kay) {
            for (SFComponent sFComponent2 : ((kay)sFComponent).oxp()) {
                this.abm(sFComponent2);
            }
        }
    }

    private static SFColorRGBA[] xxu() {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[33];
        for (int i = 0; i <= 32; ++i) {
            sFColorRGBAArray[i] = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f + 0.39999998f * (float)i / 32.0f, true);
        }
        return sFColorRGBAArray;
    }

    void aom(double d) {
        if (this.crzl == null) {
            return;
        }
        double d2 = 0.5 + 0.5 * Math.cos(d * 2.0 * Math.PI / 1.8);
        int n = (int)Math.round(d2 * 32.0);
        this.crzl.abn(crzo[Math.max(0, Math.min(32, n))]);
    }

    private void xxv() {
        if (this.crzl != null) {
            this.crzl.abn(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f, true));
            this.crzl.ouq();
        }
        this.crzl = null;
        this.crzm = null;
    }

    private static boolean abn(SFComponent sFComponent) {
        return sFComponent.ouu() && sFComponent.ovj() instanceof koo;
    }

    private boolean aaa(String string, SFComponent sFComponent, double d) {
        try {
            this.crwh.aaa(string, sFComponent);
            return true;
        }
        catch (RuntimeException runtimeException) {
            this.crxa = d + 30.0;
            if (sFComponent.ovj() instanceof koo) {
                sFComponent.ovj().ous();
            }
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("openModal() " + string + " failed, retrying in 30 s: " + String.valueOf(runtimeException)));
            return false;
        }
    }

    private void abo(SFComponent sFComponent) {
        if (rva.abn(sFComponent)) {
            this.crwh.aav(sFComponent);
        }
    }

    private boolean aag(boolean bl, double d) {
        try {
            boolean bl2;
            if (this.crwt != null && !rva.abn((SFComponent)this.crwt)) {
                this.crwt = null;
            }
            if (this.crwt != null && this.crwt.cyn()) {
                this.abo((SFComponent)this.crwt);
                this.crwt = null;
                this.crwu = rwd.aar((SFGuiDarkfall)this.crwh);
            }
            boolean bl3 = bl2 = bl && !this.crwu && rwd.aar((SFGuiDarkfall)this.crwh);
            if (bl2 && this.crwt == null && d >= this.crxa) {
                rwd rwd2 = new rwd(this.crwh);
                if (this.aaa("Mastery lesson", (SFComponent)rwd2, d)) {
                    this.crwt = rwd2;
                } else {
                    this.crwu = true;
                }
            } else if (!bl2 && this.crwt != null) {
                this.abo((SFComponent)this.crwt);
                this.crwt = null;
            }
            if (this.crwt != null) {
                this.crwt.aej(d);
            }
            return bl2 && !this.crwu;
        }
        catch (RuntimeException runtimeException) {
            this.crwu = true;
            rwd rwd3 = this.crwt;
            this.crwt = null;
            try {
                if (rwd3 != null) {
                    this.abo((SFComponent)rwd3);
                }
            }
            catch (RuntimeException runtimeException2) {
                // empty catch block
            }
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("the mastery lesson failed and is skipped this session - the path window opens: " + String.valueOf(runtimeException)));
            return false;
        }
    }

    private void xxw() {
        this.xxv();
        if (this.crwr != null) {
            this.abo((SFComponent)this.crwr);
        }
        this.crwr = null;
        if (this.crws != null) {
            this.abo((SFComponent)this.crws);
        }
        this.crws = null;
        if (this.crwt != null) {
            this.abo((SFComponent)this.crwt);
        }
        this.crwt = null;
        if (this.crwv != null) {
            this.abo((SFComponent)this.crwv);
        }
        this.crwv = null;
        this.crwx = -1;
        if (this.crwl != null) {
            this.crwl.setActive(false);
        }
        this.crwl = null;
        this.crwk = null;
        this.crwj = false;
        this.crwm = false;
        this.crwn = false;
        this.crwo = false;
        this.crwp = 0.0;
        this.cmox = -1;
        this.xxf();
        this.xww();
        this.xxn();
        this.crxg = 0.0;
        this.xxr();
        this.crxn = 0.0;
        this.crxp = null;
        this.crxr = null;
        this.crxs = null;
        this.crxt = false;
        this.crxu = -1.0;
        this.cryf.clear();
        this.cryg = 0.0;
        this.xxt();
        this.crzc = 0.0;
        this.crsy = 0;
        this.crze = 0;
        this.crxb.clear();
        if (this.crwh.xtx().contains(SFComponentPaperdollTab.QuestTrimTarget.TALISMAN)) {
            this.crwh.aaa(SFComponentPaperdollTab.QuestTrimTarget.TALISMAN, false);
        }
    }

    private void aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n, boolean bl, boolean bl2, double d) {
        try {
            boolean bl3;
            String string = SFClientStateInfo.kaj().awb();
            if (string != null && rwg.abl((int)this.crwx, (int)n, (int)1, (int)100)) {
                crwy = string;
            }
            this.crwx = n;
            if (this.crwv != null && !rva.abn((SFComponent)this.crwv)) {
                this.crwv = null;
            }
            if (this.crwv != null && this.crwv.cyn()) {
                this.abo((SFComponent)this.crwv);
                this.crwv = null;
                crwy = null;
                this.crww = rwg.aar((SFGuiDarkfall)this.crwh);
            }
            boolean bl4 = string != null && string.equals(crwy);
            int n2 = bl4 ? rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cviz.auuh) : 0;
            int n3 = bl4 ? rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.ciot.auuh) : 0;
            int n4 = bl4 && qsz.elf((int)n2) ? rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cipk[n2 - 1].auuh) : 0;
            boolean bl5 = bl3 = bl4 && !this.crww && rwg.aar((SFGuiDarkfall)this.crwh) && rwg.aaa((boolean)bl, (boolean)bl2, (int)n2, (int)n3, (int)n4);
            if (bl3 && this.crwv == null && d >= this.crxa) {
                SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
                int n5 = sFPveMasteryConfig == null ? 0 : sFPveMasteryConfig.getLevelForMp(rva.aaa(sFGuiManagerDarkfall, SFManagerForCharacter.cipj[n2 - 1].auuh));
                rwg rwg2 = new rwg(this.crwh, n2, n5);
                if (this.aaa("Mastery path lesson", (SFComponent)rwg2, d)) {
                    this.crwv = rwg2;
                } else {
                    this.crww = true;
                }
            } else if (!bl3 && this.crwv != null) {
                this.abo((SFComponent)this.crwv);
                this.crwv = null;
            }
            if (this.crwv != null) {
                this.crwv.aej(d);
            }
        }
        catch (RuntimeException runtimeException) {
            this.crww = true;
            rwg rwg3 = this.crwv;
            this.crwv = null;
            try {
                if (rwg3 != null) {
                    this.abo((SFComponent)rwg3);
                }
            }
            catch (RuntimeException runtimeException2) {
                // empty catch block
            }
            nhv.aav((int)5, (String)"SFSlayerGuideClient", (String)("the path lesson failed and is skipped this session: " + String.valueOf(runtimeException)));
        }
    }

    static {
        cryc = new HashMap();
        cryd = new HashSet();
        crym = new HashMap();
        crzo = rva.xxu();
    }
}

