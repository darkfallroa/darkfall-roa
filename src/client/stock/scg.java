// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class scg
extends kgd {
    public static final SFSize cuil = new SFSize(700, 560);
    private static final int cuim = 40;
    private static final int cuin = 76;
    private static final int cuio = 660;
    private static final int cuip = 10;
    private static final int cuiq = 6;
    private static final int cuir = 8;
    private static final int cuis = 126;
    private static final int cuit = 104;
    private static final int cuiu = 24;
    private static final int cuiv = 100;
    private static final int cuiw = 28;
    private static final int cuix = 56;
    private static final int aytl = 155;
    private static final int cuiy = 160;
    private static final int cuiz = 100;
    private static final int cuja = 76;
    private static final int cujb = 8;
    private static final int cujc = 34;
    private static final int cujd = 380;
    private static final Set cuje = new HashSet();
    private final SFGuiDarkfall cujf;
    private final SFComponentText cujg;
    private final kgb cujh;
    final lez cuji;
    private final lev cujj;
    private laz cujk;
    private kay cujl;
    private lfp cujm;
    private final String[] cujn;
    private final Map cujo;
    private final Map cujp;
    private final List cujq = new ArrayList();
    private String cujr;
    igy cujs;
    String cujt;
    String cuju;
    private final ndk cujv = new sch(this);
    private final ndk cujw = new sci(this);
    private final ndk cujx = new scj(this);
    private final ndk cujy = new sck(this);
    private final ndk cujz = new scl(this);

    public scg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.cujf = sFGuiDarkfall;
        this.cujn = qbt.wyw();
        this.cujo = new HashMap();
        this.cujp = new HashMap();
        for (int i = 0; i < this.cujn.length; ++i) {
            int n = qbt.cla(this.cujn[i]);
            this.cujo.put(this.cujn[i], n);
            this.cujp.put(this.cujn[i], scg.fos(n));
        }
        this.cujg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 4), new SFSize(155, 24), sFGuiDarkfall.awvu, "");
        this.aal(this.cujg);
        this.cujh = new kgb(sFGuiDarkfall, null, new SFPoint(270, 0), new SFSize(230, 32));
        this.cujh.aaj(new nmc("pet_collection_search"));
        this.aal(this.cujh);
        this.cuji = new lez((kbr)sFGuiDarkfall, null, new SFPoint(510, 8), new SFSize(150, 16), sFGuiDarkfall.awys, new nmc("pet_collection_owned_only").fjh());
        this.aal(this.cuji);
        this.cujj = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 40), scg.abl(sFSize), sFGuiDarkfall.axaf);
        this.aal(this.cujj);
        this.wgb();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.cujf.mfz().crkl.abe(0, "", "");
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.cujj != null) {
            this.cujj.aak(scg.abl(this.ovl()));
        }
    }

    private static SFSize abl(SFSize sFSize) {
        return new SFSize(sFSize.W, Math.max(118, sFSize.H - 40 - 76));
    }

    private void bal(boolean bl) {
        rll.cntb.aaa(bl, this.cujv);
        this.cujh.pen().aaa(bl, this.cujw);
        this.cuji.pti().aaa(bl, this.cujx);
    }

    /*
     * WARNING - void declaration
     */
    void wgb() {
        int n2;
        String[] stringArray = this.cujn;
        int n3 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            if (!rll.cgr(stringArray[i])) continue;
            ++n3;
        }
        this.cujg.bdx(new nmd("pet_collection_progress", new nlg[]{new nls(n3), new nls(stringArray.length)}).fjh());
        this.yhn();
        String string = this.cujh.getText();
        string = string == null ? "" : string.trim().toLowerCase(Locale.ROOT);
        boolean bl = this.cuji.ptk();
        String string2 = scg.cgy("pet_collection_unknown");
        boolean[] blArray = new boolean[stringArray.length];
        String[] stringArray2 = new String[stringArray.length];
        int n4 = 0;
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            boolean n = rll.cgr(stringArray[n2]);
            if (bl && !n) continue;
            if (n) {
                stringArray2[n2] = scg.cqc(stringArray[n2]);
                if (string.length() > 0 && stringArray2[n2].toLowerCase(Locale.ROOT).indexOf(string) < 0) {
                    continue;
                }
            } else {
                if (string.length() > 0) continue;
                stringArray2[n2] = string2;
            }
            blArray[n2] = true;
            ++n4;
        }
        this.cujq.clear();
        if (this.cujk != null) {
            this.cujk.ous();
        }
        n2 = (n4 + 6 - 1) / 6;
        this.cujk = new laz(this.cujf, null, SFPoint.ZERO, new SFSize(660, Math.max(118, n2 * 126)), laz.bbdj);
        this.cujj.pvk().ouf().aaa(this.cujk);
        boolean bl2 = false;
        for (int i = 0; i < stringArray.length; ++i) {
            void var10_13;
            if (!blArray[i]) continue;
            String string3 = stringArray[i];
            SFPoint sFPoint = new SFPoint(10 + var10_13 % 6 * 104, (int)(var10_13 / 6 * 126));
            scq scq2 = new scq(this.cujf, null, sFPoint, string3, (nkh)this.cujp.get(string3), stringArray2[i], rll.cgr(string3));
            scq2.aap(string3.equals(this.cujr));
            scq2.pti().aaa(true, new scm(this, string3));
            this.cujk.aal(scq2);
            this.cujq.add(scq2);
            ++var10_13;
        }
        this.yhl();
    }

    void cqa(String string) {
        this.cujr = string;
        for (int i = 0; i < this.cujq.size(); ++i) {
            scq scq2 = (scq)this.cujq.get(i);
            scq2.aap(scq2.yho().equals(string));
        }
        this.yhl();
    }

    private void yhl() {
        if (this.cujl != null) {
            this.cujl.ous();
        }
        this.cujl = new kay(this.cujf, null, new SFPoint(0, this.ovu() - 76), new SFSize(this.ovt(), 76));
        this.aal(this.cujl);
        String string = this.cujr;
        if (string == null) {
            return;
        }
        nkh nkh2 = (nkh)this.cujp.get(string);
        if (nkh2 != null) {
            this.cujl.aal(new kvo((kbr)this.cujf, null, new SFPoint(10, 10), new SFSize(56, 56), nkh2));
        }
        this.aaa(this.cujl, scg.cqc(string), 76, 8, 380, this.cujf.awvu);
        if (!rll.cgr(string)) {
            Integer n = (Integer)this.cujo.get(string);
            int n2 = n == null ? 0 : n;
            nlg nlg2 = n2 > 0 ? SFResourceConstants.brs(n2) : null;
            String string2 = nlg2 != null ? new nmd("pet_collection_locked_hint", new nlg[]{nlg2}).fjh() : scg.cgy("pet_collection_locked");
            this.aaa(this.cujl, string2, 76, 34, 380, this.cujf.awts);
            return;
        }
        this.aaa(this.cujl, rll.ckv(string), 76, 34, 380, this.cujf.awts);
        boolean bl = string.equals(rll.wyv());
        int n = 24;
        lfp lfp2 = this.aaa(this.cujl, bl ? "pet_collection_dismiss" : "pet_collection_summon", this.ovt() - 200 - 20, 24);
        lfp2.pti().aaa(true, new scn(this, bl, string));
        lfp lfp3 = this.aaa(this.cujl, "pet_collection_rename", this.ovt() - 100 - 10, 24);
        lfp3.pti().aaa(true, new sco(this, string));
    }

    void cqb(String string) {
        if (this.cujs != null) {
            return;
        }
        String string2 = rll.ckv(string);
        SFRectangle sFRectangle = new SFRectangle(new SFPoint(76, this.ovu() - 76 + 34), 380, 24);
        sFRectangle = this.axfv.ozp().aaa((SFComponent)this, sFRectangle);
        this.cujs = new igy(this.cujf, null, sFRectangle.getLocation(), sFRectangle.getSize(), new nly(string2), this.cujy, this.cujf.awzo);
        this.cujt = string;
        this.cuju = string2;
        this.cujs.oux().aaa(true, this.cujz);
        this.axfv.aaa("pet nickname modality", (SFComponent)this.cujs);
        this.cujs.owt();
    }

    void yhm() {
        if (this.cujs == null) {
            return;
        }
        String string = this.cujs.mzq();
        String string2 = string = string == null ? "" : string.trim();
        if (!string.equals(this.cuju)) {
            this.abe(3, this.cujt, string);
        }
        this.axfv.aav(this.cujs);
    }

    private void yhn() {
        boolean bl;
        boolean bl2 = bl = rll.wyv().length() > 0;
        if (!bl) {
            if (this.cujm != null) {
                this.cujm.ous();
                this.cujm = null;
            }
            return;
        }
        if (this.cujm != null) {
            return;
        }
        this.cujm = new lfp((kbr)this.cujf, null, new SFPoint(160, 6), new SFSize(100, 28), SFControlButton$Mode.Click, this.cujf.awyx, scg.cgy("pet_collection_dismiss"));
        this.aal(this.cujm);
        this.cujm.pti().aaa(true, new scp(this));
    }

    private static nkh fos(int n) {
        if (n <= 0 || SFGamelogicInfo.sby() == null) {
            return null;
        }
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        return ((njb)ngx2).fja();
    }

    private static String cqc(String string) {
        String string2;
        Object object;
        int n;
        int n2 = n = string == null ? 0 : SFResourceConstants.aql(string);
        if (n > 0 && (object = SFResourceConstants.brs(n)) != null && (string2 = ((nlg)object).fjh()) != null && string2.length() > 0) {
            return string2;
        }
        Object object2 = object = string == null ? "" : string;
        if (cuje.add(object)) {
            nhv.aav(4, "SFComponentPetCollection", "petDisplayName() '" + (String)object + "' does not resolve in the resource tree; the tile shows its resource name instead.");
        }
        return object;
    }

    void abe(int n, String string, String string2) {
        this.cujf.mfz().crkl.abe(n, string, string2);
    }

    private static String cgy(String string) {
        return new nmc(string).fjh();
    }

    private void aaa(kay kay2, String string, int n, int n2, int n3, kwy kwy2) {
        kay2.aal(new SFComponentText(this.cujf, null, new SFPoint(n, n2), new SFSize(n3, 24), kwy2, string));
    }

    private lfp aaa(kay kay2, String string, int n, int n2) {
        lfp lfp2 = new lfp((kbr)this.cujf, null, new SFPoint(n, n2), new SFSize(100, 28), SFControlButton$Mode.Click, this.cujf.awyx, scg.cgy(string));
        kay2.aal(lfp2);
        return lfp2;
    }
}

