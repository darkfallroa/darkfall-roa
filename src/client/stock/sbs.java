// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierSourceObject;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierType;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class sbs
extends kay {
    public static final int cuey = 30;
    private static final int cuez = 8;
    private static final int cufa = 16;
    private static final int cufb = 6;
    private static final int cufc = 12;
    private static final int cufd = 20;
    private static final nkh cufe = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private static final nkh cuff = new nkh(5, 5, "gui/button/row/edge_bottom.dds", true, true);
    private static final int[] cufg = new int[]{0, 3, 4, 5, 6, 7};
    static final nlg[] cufh = new nlg[]{nfb.clei, nfb.clel, nfb.cxuv, nfb.cxuw, nfb.cxux, nfb.cxuy};
    static final nlg[] cufi = new nlg[]{nfb.cyhr, nfb.cyhs, nfb.cyht, nfb.cyhu, nfb.cyhv, nfb.cyhw};
    private static final nkh[] cufj = new nkh[]{new nkh(32, 32, "gui/icons/territory/bonus_xp.dds", true, true), new nkh(32, 32, "gui/icons/territory/bonus_wheat.dds", true, true), new nkh(32, 32, "gui/crafting_mixing01.dds", true, true), new nkh(32, 32, "gui/icons/daynight/daynight_day.dds", true, true), new nkh(32, 32, "gui/icons/territory/bonus_leaf.dds", true, true), new nkh(32, 32, "gui/skills/extension_mana_shield.dds", true, true)};
    final SFGuiDarkfall cufk;
    private final ndk cufl;
    private final List cufm = new ArrayList();
    private final List cufn = new ArrayList();
    private final List cufo = new ArrayList();
    boolean apuf;
    private boolean cszf;
    boolean cufp;
    private int cufq;
    private final ndk cufr = new sbt(this);
    private static final int cufs = 3;
    private static final int cuft = 18;
    static final nlg[] cufu = new nlg[]{nfb.cyhx, nfb.cyhy, nfb.cyhz};
    static final nlg[] cufv = new nlg[]{nfb.cyia, nfb.cyib, nfb.cyic};

    public sbs(SFGuiDarkfall sFGuiDarkfall, ndk ndk2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
        this.cufk = sFGuiDarkfall;
        this.cufl = ndk2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
        this.cufq = this.yhb();
        this.wgb();
    }

    @Override
    public void cne() {
        this.bdb(false);
        super.cne();
    }

    private void bdb(boolean bl) {
        this.cufk.mfz().aogc.ojb().aaa(bl, this.cufr);
        this.cufk.mfz().cdri.usw().aaa(bl, this.cufr);
    }

    public final boolean yha() {
        return this.apuf;
    }

    public final void bzm(boolean bl) {
        if (bl == this.apuf) {
            return;
        }
        this.apuf = bl;
        this.nmu();
    }

    public final void bzn(boolean bl) {
        if (bl == this.cszf) {
            return;
        }
        this.cszf = bl;
        this.yhf();
    }

    public final int yhb() {
        return this.apuf ? 30 + this.fok(this.aab(this.yhc()).size() + sbs.aac(this.yhc())) : 30;
    }

    public final void aav(SFRectangle sFRectangle) {
        this.aai(sFRectangle);
        if (this.ouu()) {
            this.wgb();
        }
    }

    void nmu() {
        int n = this.yhb();
        if (n != this.cufq) {
            this.cufq = n;
            this.cufl.observeEvent();
        } else {
            this.wgb();
        }
    }

    private rbz yhc() {
        return this.cufk.mfz().aogc.wep();
    }

    int aaa(rbz rbz2, int n) {
        int n2 = cufg[n];
        return rbz2 == null || n2 < 0 || n2 >= rbz2.clea.length ? 0 : rbz2.clea[n2];
    }

    List aab(rbz rbz2) {
        int n;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (n = 0; n < cufg.length; ++n) {
            if (this.aaa(rbz2, n) == 0) continue;
            arrayList.add(n);
        }
        if (arrayList.isEmpty()) {
            for (n = 0; n < cufg.length; ++n) {
                arrayList.add(n);
            }
        }
        return arrayList;
    }

    private int fok(int n) {
        return 20 + (this.yhe().length() > 0 ? 18 : 0) + 12 + n * 20 + 18 + 60 + 6;
    }

    private float[] yhd() {
        int n;
        float f = 1.0f;
        float f2 = 1.0f;
        float f3 = 0.0f;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        SFTerritoryResourceType[] objectArray = SFTerritoryResourceType.values();
        int fArray = objectArray.length;
        for (n = 0; n < fArray; ++n) {
            SFTerritoryResourceType sFTerritoryResourceType = objectArray[n];
            List list = SFGamelogicInfo.sdl().aac(sFTerritoryResourceType);
            if (list == null) continue;
            for (SFEffectModifierInfo sFEffectModifierInfo : list) {
                hashSet.add(sFEffectModifierInfo.cjv());
            }
        }
        int[] nArray = this.cufk.mfz().aogc.oiz();
        float[] fArray2 = this.cufk.mfz().aogc.oja();
        for (n = 0; nArray != null && n < nArray.length; ++n) {
            SFEffectModifierInfo sFEffectModifierInfo;
            if (!hashSet.contains(nArray[n]) || (sFEffectModifierInfo = SFGamelogicInfo.sdl().app(nArray[n])) == null) continue;
            float f4 = sFEffectModifierInfo.acn(fArray2 != null && n < fArray2.length ? fArray2[n] : 0.0f);
            if (sFEffectModifierInfo.cjw() == SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_FLAT) {
                f3 += f4;
                continue;
            }
            if (sFEffectModifierInfo.cjx() == SFEffectModifierInfo$ModifierSourceObject.CAUSE_OBJECT) {
                f *= f4;
                continue;
            }
            f2 *= f4;
        }
        return new float[]{f, f2, f3};
    }

    private static String bgz(float f) {
        float f2 = (float)Math.round((f - 1.0f) * 1000.0f) / 10.0f;
        return (f2 > 0.0f ? "+" : "") + sbs.bha(f2) + "%";
    }

    private static String bha(float f) {
        return f == (float)Math.round(f) ? String.valueOf(Math.round(f)) : String.valueOf(f);
    }

    private int aaa(kay kay2, int n, int n2) {
        this.aaa(kay2, 8, n + 2, n2 - 16, 16, this.cufk.awtk.awix, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT, nfb.cyhq.fjh());
        n += 18;
        float[] fArray = this.yhd();
        String[] stringArray = new String[]{sbs.bgz(fArray[0]), sbs.bgz(fArray[1]), (fArray[2] > 0.0f ? "+" : "") + sbs.bha((float)Math.round(fArray[2] * 10.0f) / 10.0f)};
        boolean[] blArray = new boolean[]{fArray[0] != 1.0f, fArray[1] != 1.0f, fArray[2] != 0.0f};
        for (int i = 0; i < 3; ++i) {
            kay2.aal(new sbx(this, i, new SFPoint(8, n), n2 - 16, stringArray[i], blArray[i]));
            if (i < 2) {
                this.aab(kay2, n, n2);
            }
            n += 20;
        }
        return n;
    }

    private static int aac(rbz rbz2) {
        return rbz2 == null ? 0 : rbz2.cleb.size();
    }

    private static nfl fol(int n) {
        ngx ngx2 = SFGamelogicInfo.sbv().dxj(n);
        return ngx2 instanceof nfl ? (nfl)ngx2 : null;
    }

    private static String aaa(int n, nfl nfl2) {
        if (nfl2 != null && nfl2.getName() != null) {
            return new nmc(nfl2.getName()).fjh();
        }
        return String.valueOf(n);
    }

    private static nkh aab(nfl nfl2) {
        if (nfl2 == null || nfl2.sau() == null || nfl2.sau().length == 0) {
            return null;
        }
        return (nkh)bsb.mru.get(nfl2.sau()[0].AttributeType);
    }

    private static String bhb(float f) {
        String string = f == (float)Math.round(f) ? String.valueOf(Math.round(f)) : String.valueOf(f);
        return (f > 0.0f ? "+" : "") + string;
    }

    String yhe() {
        rbz rbz2 = this.yhc();
        if (rbz2 == null) {
            return "";
        }
        String string = sbs.fom(rbz2.cldz);
        String string2 = this.cufk.mfz().cdri.egy(rbz2.cldz);
        if (string2 == null || string2.length() == 0) {
            return string;
        }
        return nfb.cleh.aad(new nly(string2), new nly(string)).fjh();
    }

    String[] aad(rbz rbz2) {
        if (rbz2 == null || rbz2.cldz < 0 || !this.cufk.mfz().cdri.usx()) {
            return null;
        }
        String string = this.cufk.mfz().cdri.egy(rbz2.cldz);
        if (string == null || string.length() == 0) {
            String string2 = nfb.cyhl.fjh();
            return new String[]{string2, string2, null};
        }
        return new String[]{nfb.cyhm.aad(new nly(string)).fjh(), nfb.cyhn.fjh(), string};
    }

    private static String fom(int n) {
        String string = rbx.esf(n);
        if (string.length() == 0) {
            return string;
        }
        String string2 = SFGamelogicInfo.aai(new ngk(n % 32, n / 32)).getDisplayName();
        return string2 == null || string2.length() == 0 ? string : string2;
    }

    static String fon(int n) {
        return (n > 0 ? "+" : "") + n + "%";
    }

    private void wgb() {
        Object object2;
        if (!this.ouu()) {
            return;
        }
        for (Object object2 : this.cufm) {
            ((SFComponent)object2).ous();
        }
        this.cufm.clear();
        this.cufn.clear();
        this.cufo.clear();
        int n = this.ovt();
        object2 = this.yhc();
        if (n < 40 || this.ovu() < 30) {
            return;
        }
        int n2 = 0;
        boolean bl = true;
        int n3 = Integer.MIN_VALUE;
        for (int i = 0; i < cufg.length; ++i) {
            int n4 = this.aaa((rbz)object2, i);
            if (n4 == 0) continue;
            n2 = Math.max(n2, n4);
            if (n3 == Integer.MIN_VALUE) {
                n3 = n4;
                continue;
            }
            if (n4 == n3) continue;
            bl = false;
        }
        sbu sbu2 = new sbu(this, new SFSize(n, 30), (rbz)object2, n2, bl);
        this.abs(sbu2);
        if (this.apuf) {
            this.aaa((rbz)object2, 30, n);
        }
        this.yhf();
    }

    private void abs(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.cufm.add(sFComponent);
    }

    kvo aaa(kay kay2, SFPoint sFPoint, SFSize sFSize) {
        kvo kvo2 = new kvo((kbr)this.cufk, null, sFPoint, sFSize, cufe);
        kvo2.abi((float)sFSize.W / 32.0f, (float)sFSize.H / 32.0f);
        kay2.aal(kvo2);
        this.cufn.add(kvo2);
        return kvo2;
    }

    kvo aaa(kay kay2, int n, int n2, int n3, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cufk, null, new SFPoint(n, n2), new SFSize(n3, 1), cufe);
        kvo2.abi((float)n3 / 32.0f, 0.03125f);
        kvo2.abw(sFColorRGBA);
        kay2.aal(kvo2);
        this.cufo.add(kvo2);
        return kvo2;
    }

    private void aab(kay kay2, int n, int n2) {
        kvo kvo2 = new kvo((kbr)this.cufk, null, new SFPoint(8, n + 20 - 3), new SFSize(n2 - 16, 5), cuff);
        kvo2.abi((float)(n2 - 16) / 5.0f, 1.0f);
        kay2.aal(kvo2);
        this.cufo.add(kvo2);
    }

    kvo aaa(kay kay2, int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo((kbr)this.cufk, null, new SFPoint(n2, n3), new SFSize(n4, n4), cufj[n]);
        kvo2.abi((float)n4 / 32.0f, (float)n4 / 32.0f);
        kay2.aal(kvo2);
        return kvo2;
    }

    SFComponentText aaa(kay kay2, int n, int n2, int n3, int n4, kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.cufk, null, new SFPoint(n, n2), new SFSize(Math.max(1, n3), n4), new kxa(kbp2, sFColorRGBA, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE), string);
        kay2.aal(sFComponentText);
        return sFComponentText;
    }

    int aae(kbp kbp2, String string) {
        return this.cufk.aaa((kbp)kbp2, (String)string).W;
    }

    void yhf() {
        for (int i = 0; i < this.cufn.size(); ++i) {
            SFComponent sFComponent = (kvo)this.cufn.get(i);
            sFComponent.bew(this.cszf);
            boolean bl = i == 0;
            ((kuo)sFComponent).abw(bl && this.cufp ? sjj.cwcl : sjj.cwbs);
        }
        for (SFComponent sFComponent : this.cufo) {
            sFComponent.bew(this.cszf);
        }
    }

    private void aaa(rbz rbz2, int n, int n2) {
        kay kay2 = new kay(this.cufk, null, new SFPoint(0, n), new SFSize(n2, this.ovu() - n));
        this.abs(kay2);
        this.aaa(kay2, SFPoint.ZERO, new SFSize(n2, this.ovu() - n));
        int n3 = 6;
        this.aaa(kay2, 8, n3, n2 - 16, 14, this.cufk.awtk.awix, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT, nfb.cleg.fjh());
        n3 += 14;
        String string = this.yhe();
        if (string.length() > 0) {
            this.aaa(kay2, 8, n3, n2 - 16, 18, this.cufk.awtk.awiy, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, string);
            n3 += 18;
        }
        slr slr2 = new slr((kbr)this.cufk, null, new SFPoint(8, n3), n2 - 16);
        kay2.aal(slr2);
        this.cufo.add(slr2);
        n3 += 12;
        List list = this.aab(rbz2);
        int n4 = 0;
        int n5 = list.size() + sbs.aac(rbz2);
        Object object = list.iterator();
        while (object.hasNext()) {
            int n6 = (Integer)object.next();
            kay2.aal(new sbw(this, n6, this.aaa(rbz2, n6), new SFPoint(8, n3), n2 - 16));
            if (++n4 < n5) {
                this.aab(kay2, n3, n2);
            }
            n3 += 20;
        }
        object = rbz2 == null ? new HashMap() : rbz2.cleb;
        for (Map.Entry entry : object.entrySet()) {
            int n7 = (Integer)entry.getKey();
            nfl nfl2 = sbs.fol(n7);
            nkh nkh2 = sbs.aab(nfl2);
            if (nkh2 != null) {
                kvo kvo2 = new kvo((kbr)this.cufk, null, new SFPoint(8, n3 + 2), new SFSize(16, 16), nkh2);
                kvo2.abi(16.0f / (float)nkh2.btxx.W, 16.0f / (float)nkh2.btxx.H);
                kay2.aal(kvo2);
            }
            this.aaa(kay2, 32, n3, n2 - 16 - 16 - 8, 20, this.cufk.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, sbs.aaa(n7, nfl2));
            this.aaa(kay2, 8, n3, n2 - 16, 20, this.cufk.awtk.awit, sjj.cwby, SFComponentText$ALIGNMENT_X.RIGHT, sbs.bhb(((Float)entry.getValue()).floatValue()));
            if (++n4 < n5) {
                this.aab(kay2, n3, n2);
            }
            n3 += 20;
        }
        this.aaa(kay2, n3, n2);
    }
}

