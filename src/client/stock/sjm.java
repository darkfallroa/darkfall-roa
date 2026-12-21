// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule$State;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sjm
extends kay {
    private static final int cwgj = 18;
    private static final int cwgk = 24;
    private static final int cwgl = 30;
    private static final int cwgm = 60;
    private static final int cwgn = 82;
    private static final int cwgo = 18;
    private static final int cwgp = 5;
    private static final int cwgq = 14;
    private static final int cwgr = 131;
    private static final int cwgs = 8;
    private static final int cwgt = 12;
    private static final int cwgu = 18;
    private static final int cwgv = 230;
    private static final nkh cwgw = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private final SFGuiDarkfall cwgx;
    private final boolean cwgy;
    private final List cwgz = new ArrayList();
    private SFClanActivitySchedule cwha = new SFClanActivitySchedule(-1, -1);
    private final kwy cwhb;
    private final kwy cwhc;
    private final kwy cwhd;
    private final kwy cwhe;
    private final kwy cwhf;
    private final kwy cwhg;
    private final kwy cwhh;
    private final kwy cwhi;
    private final kwy cwhj;
    private SFComponentText cwhk;
    private SFComponentText cwhl;
    private SFComponentText aqaq;
    private SFComponentText cwhm;
    private SFComponentText cwhn;
    private kvo cwho;
    private kvo cwhp;
    private int cwhq = -1;
    private final ndk cwhr = new sjn(this);
    private static final nlg[] cwhs = new nlg[]{nfb.cxxc, nfb.cxxd, nfb.cxxe};
    private static final nlg[] cwht = new nlg[]{nfb.cxxf, nfb.cxxg, nfb.cxxh};

    public sjm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, new SFSize(n, 131));
        this.cwgx = sFGuiDarkfall;
        this.cwgy = bl;
        this.cwhb = sjm.aaa(sFGuiDarkfall.awtk.awin, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhc = sjm.aaa(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhd = sjm.aaa(sFGuiDarkfall.awtk.awim, sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER);
        this.cwhe = sjm.aaa(sFGuiDarkfall.awtk.awiu, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhf = sjm.aaa(sFGuiDarkfall.awtk.awit, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhg = sjm.aaa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhh = new kwz(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cwhi = sjm.aaa(sFGuiDarkfall.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT);
        this.cwhj = sjm.aaa(sFGuiDarkfall.awtk.awit, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT);
        this.build();
    }

    private static kwy aaa(kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return new kxa(kbp2, sFColorRGBA, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    public final void ary(int n, int n2) {
        this.cwha = new SFClanActivitySchedule(n, n2);
        this.build();
    }

    public final SFClanActivitySchedule yow() {
        return this.cwha;
    }

    private SFComponent abp(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.cwgz.add(sFComponent);
        return sFComponent;
    }

    private kvo aad(int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cwgx, null, new SFPoint(n, n2), new SFSize(Math.max(1, n3), Math.max(1, n4)), cwgw);
        kvo2.abi((float)Math.max(1, n3) / 32.0f, (float)Math.max(1, n4) / 32.0f);
        kvo2.abw(sFColorRGBA);
        return (kvo)this.abp(kvo2);
    }

    private SFComponentText aab(int n, int n2, int n3, int n4, kwy kwy2, String string) {
        return (SFComponentText)this.abp(new SFComponentText(this.cwgx, null, new SFPoint(n, n2), new SFSize(Math.max(1, n3), n4), kwy2, string));
    }

    private static SFColorRGBA aab(SFClanActivitySchedule$State sFClanActivitySchedule$State) {
        return sFClanActivitySchedule$State == SFClanActivitySchedule$State.ACTIVE ? sjj.cwdd : (sFClanActivitySchedule$State == SFClanActivitySchedule$State.PROTECTED ? sjj.cwde : sjj.cwdf);
    }

    private static SFColorRGBA aac(SFClanActivitySchedule$State sFClanActivitySchedule$State) {
        SFColorRGBA sFColorRGBA = sjm.aab(sFClanActivitySchedule$State);
        return new SFColorRGBA(sFColorRGBA.r * 0.8f, sFColorRGBA.g * 0.8f, sFColorRGBA.b * 0.8f, 0.95f);
    }

    private int yox() {
        return 0;
    }

    private int yoy() {
        return this.ovt();
    }

    private int aor(double d) {
        return this.yox() + (int)Math.round((double)this.yoy() * d / 24.0);
    }

    private void build() {
        String[] stringArray;
        for (SFComponent sFComponent : this.cwgz) {
            sFComponent.ous();
        }
        this.cwgz.clear();
        this.cwhq = -1;
        int n = this.ovt();
        boolean bl = this.ypa();
        this.aab(0, 0, n, 18, this.cwhb, (bl ? nfb.cxwx : nfb.cxww).fjh());
        String string = nfb.cxxa.fjh();
        int n2 = this.cwgx.aaa((kbp)this.cwgx.awtk.awin, (String)string).W;
        int n3 = 0;
        for (nlg nlg2 : new nlg[]{nfb.cxxi, nfb.cxxj, nfb.cxxk}) {
            n3 = Math.max(n3, this.cwgx.aaa((kbp)this.cwgx.awtk.awiu, (String)nlg2.fjh()).W);
        }
        int n4 = 10 + n2 + 8 + n3 + 10;
        this.cwhk = this.aab(0, 24, n - n4 - 8, 18, this.cwhc, "");
        this.cwhl = bl ? this.aab(0, 42, n - n4 - 8, 18, this.cwhc, "") : null;
        this.cwho = this.aad(n - n4, 26, n4, 30, sjj.cwbs);
        this.aqaq = this.aab(n - n4 + 10, 26, n2 + 2, 30, this.cwhi, string);
        this.cwhm = this.aab(n - n4 + 10 + n2 + 8, 26, n3 + 4, 30, this.cwhe, "");
        if (!this.cwha.dws()) {
            this.aab(0, 82, n, 20, this.cwhj, nfb.cxxb.fjh());
            this.ddx(131 + this.frb(n));
            this.tick();
            return;
        }
        this.aad(this.yox() - 1, 81, this.yoy() + 2, 20, sjj.cwbu);
        for (rht rht2 : this.cwha.wsj()) {
            this.aad(this.aor(rht2.cmwq), 82, this.aor(rht2.cmwq + rht2.cmwr) - this.aor(rht2.cmwq), 18, sjm.aac(rht2.cmwp));
        }
        for (int i = 0; i <= 24; ++i) {
            int n5 = i % 3 == 0 ? 1 : 0;
            int n6 = Math.min(this.aor(i), this.yox() + this.yoy() - 1);
            this.aad(n6, 101, 1, n5 != 0 ? 5 : 3, n5 != 0 ? sjj.cwce : sjj.cwbu);
            if (n5 == 0 || i >= 24) continue;
            stringArray = sjm.frc(i);
            int n7 = this.cwgx.aaa((kbp)this.cwgx.awtk.awim, (String)stringArray).W + 2;
            this.aab(sjm.acr(n6, n7, n), 106, n7, 14, this.cwhd, (String)stringArray);
        }
        this.cwhp = this.aad(this.yox(), 78, 2, 26, sjj.cwca);
        this.cwhn = this.aab(this.yox(), 62, 60, 14, this.cwhd, "");
        List list = this.cwha.aaa(SFClanActivitySchedule$State.INACTIVE);
        int[][] nArrayArray = new int[list.size()][];
        for (int i = 0; i < nArrayArray.length; ++i) {
            nArrayArray[i] = new int[]{((rht)list.get((int)i)).cmwq, ((rht)list.get((int)i)).cmwr};
        }
        int[][][] nArrayArray2 = new int[][][]{new int[][]{{this.cwha.wsf(), 6}}, new int[][]{{this.cwha.wsh(), 6}}, nArrayArray};
        stringArray = new String[3];
        String[] stringArray2 = new String[3];
        for (int i = 0; i < 3; ++i) {
            stringArray[i] = sjm.aaa(nArrayArray2[i]);
            stringArray2[i] = bl ? sjm.aab(nArrayArray2[i]) : null;
        }
        SFClanActivitySchedule$State[] sFClanActivitySchedule$StateArray = new SFClanActivitySchedule$State[]{SFClanActivitySchedule$State.ACTIVE, SFClanActivitySchedule$State.PROTECTED, SFClanActivitySchedule$State.INACTIVE};
        boolean bl2 = sjm.fra(n) >= 230;
        int n8 = this.adl(n, bl2);
        for (int i = 0; i < 3; ++i) {
            if (bl2) {
                this.aaa(i * (sjm.fra(n) + 12), 131, sjm.fra(n), n8, true, sFClanActivitySchedule$StateArray[i], cwhs[i], stringArray[i], stringArray2[i], cwht[i]);
                continue;
            }
            this.aaa(0, 131 + i * (n8 + 6), n, n8, false, sFClanActivitySchedule$StateArray[i], cwhs[i], stringArray[i], stringArray2[i], cwht[i]);
        }
        this.ddx(131 + this.frb(n));
        this.tick();
    }

    private static String aaa(int[][] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int[] nArray2 : nArray) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",  ");
            }
            stringBuilder.append(SFClanActivitySchedule.ana(nArray2[0], nArray2[1])).append(" UTC  (").append(nArray2[1]).append("h)");
        }
        return stringBuilder.toString();
    }

    private static String aab(int[][] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int[] nArray2 : nArray) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",  ");
            }
            stringBuilder.append(sjm.arz(nArray2[0], nArray2[1]));
        }
        return stringBuilder.toString();
    }

    public static boolean yoz() {
        long l = System.currentTimeMillis();
        return TimeZone.getDefault().getOffset(l) != ntt.bvrh.getOffset(l);
    }

    private boolean ypa() {
        return this.cwgy && sjm.yoz();
    }

    public static String arz(int n, int n2) {
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, (n % 24 + 24) % 24);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long l = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(l);
        String string = sjm.aae(calendar2);
        calendar2.setTimeInMillis(l + (long)n2 * 3600000L);
        return string + " - " + sjm.aae(calendar2) + " " + sjm.agb(l);
    }

    private static String agb(long l) {
        TimeZone timeZone = TimeZone.getDefault();
        return timeZone.getDisplayName(timeZone.inDaylightTime(new Date(l)), 0);
    }

    private static int acr(int n, int n2, int n3) {
        return Math.max(0, Math.min(n3 - n2, n - n2 / 2));
    }

    private static int fra(int n) {
        return (n - 24) / 3;
    }

    private int adk(int n, boolean bl) {
        return (bl ? sjm.fra(n) : n) - 24;
    }

    private int adl(int n, boolean bl) {
        int n2 = 0;
        for (nlg nlg2 : cwht) {
            n2 = Math.max(n2, this.cwgx.aaa(this.cwgx.awtk.awin, nlg2.fjh(), true, this.adk(n, bl), false));
        }
        return (bl ? 42 : 24) + (this.ypa() ? 18 : 0) + n2 + 10;
    }

    private int frb(int n) {
        boolean bl = sjm.fra(n) >= 230;
        int n2 = this.adl(n, bl);
        return bl ? n2 : 3 * n2 + 12;
    }

    private void aaa(int n, int n2, int n3, int n4, boolean bl, SFClanActivitySchedule$State sFClanActivitySchedule$State, nlg nlg2, String string, String string2, nlg nlg3) {
        int n5;
        this.aad(n, n2, n3, n4, sjj.cwbs);
        this.aad(n, n2, 3, n4, sjm.aab(sFClanActivitySchedule$State));
        this.aad(n + 12, n2 + 9, 8, 8, sjm.aab(sFClanActivitySchedule$State));
        String string3 = nlg2.fjh();
        int n6 = this.cwgx.aaa((kbp)this.cwgx.awtk.awiu, (String)string3).W + 4;
        SFComponentText sFComponentText = this.aab(n + 12 + 8 + 6, n2 + 2, bl ? n3 - 30 : n6, 22, this.cwhe, string3);
        sFComponentText.aab(new kxa(this.cwgx.awtk.awiu, sjm.aab(sFClanActivitySchedule$State), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE));
        if (bl) {
            this.aab(n + 12, n2 + 24, n3 - 18, 18, this.cwhf, string);
            n5 = n2 + 24 + 18;
            if (string2 != null) {
                this.aab(n + 12, n5, n3 - 18, 18, this.cwhg, string2);
                n5 += 18;
            }
        } else {
            int n7 = n + 12 + 8 + 6 + n6 + 12;
            this.aab(n7, n2 + 2, n + n3 - 10 - n7, 22, this.cwhf, string);
            n5 = n2 + 24;
            if (string2 != null) {
                this.aab(n7, n5 - 2, n + n3 - 10 - n7, 18, this.cwhg, string2);
                n5 += 18;
            }
        }
        this.aab(n + 12, n5 + 2, n3 - 24, n2 + n4 - n5 - 4, this.cwhh, nlg3.fjh());
    }

    private static String frc(int n) {
        int n2 = (n % 24 + 24) % 24;
        int n3 = n2 % 12 == 0 ? 12 : n2 % 12;
        return n3 + " " + (n2 < 12 ? "AM" : "PM");
    }

    void tick() {
        int n;
        Object object;
        long l = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        calendar.setTimeInMillis(l);
        int n2 = calendar.get(11) * 60 + calendar.get(12);
        if (n2 == this.cwhq) {
            return;
        }
        this.cwhq = n2;
        String string = sjm.aae(calendar);
        if (this.cwhk != null) {
            this.cwhk.bdx(nfb.bsgl.aad(new nly(string)).fjh());
        }
        if (this.cwhl != null) {
            object = Calendar.getInstance();
            object.setTimeInMillis(l);
            this.cwhl.bdx(nfb.bsgk.aad(new nly(sjm.aae(object) + " " + sjm.agb(l))).fjh());
        }
        object = this.cwha.exb(calendar.get(11));
        if (this.cwhm != null) {
            this.cwhm.bdx((object == SFClanActivitySchedule$State.ACTIVE ? nfb.cxxi : (object == SFClanActivitySchedule$State.PROTECTED ? nfb.cxxj : nfb.cxxk)).fjh());
            this.cwhm.aab(new kxa(this.cwgx.awtk.awiu, sjm.aab((SFClanActivitySchedule$State)((Object)object)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE));
            n = this.cwha.dws() ? 1 : 0;
            this.cwhm.bew(n == 0);
            this.aqaq.bew(n == 0);
            this.cwho.bew(n == 0);
        }
        if (this.cwhp != null) {
            n = Math.min(this.aor((double)n2 / 60.0), this.yox() + this.yoy() - 2);
            this.cwhp.ahl(n, this.cwhp.ovo());
            int n3 = this.cwgx.aaa((kbp)this.cwgx.awtk.awim, (String)string).W + 2;
            this.cwhn.bdx(string);
            this.cwhn.aak(new SFSize(n3, this.cwhn.ovu()));
            this.cwhn.ahl(sjm.acr(n + 1, n3, this.ovt()), this.cwhn.ovo());
        }
    }

    private static String aae(Calendar calendar) {
        int n = calendar.get(11);
        int n2 = calendar.get(12);
        int n3 = n % 12 == 0 ? 12 : n % 12;
        return n3 + ":" + (n2 < 10 ? "0" : "") + n2 + " " + (n < 12 ? "AM" : "PM");
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cwgx.axkj.rym().aaa(true, this.cwhr);
        this.tick();
    }

    @Override
    public void cne() {
        this.cwgx.axkj.rym().aaa(false, this.cwhr);
        super.cne();
    }
}

