// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class jbb
extends kay
implements rbk {
    private static final int cksu = 8;
    private static final int cksv = 3;
    private static final int atcu = 24;
    private static final int cksw = 128;
    private static final int cksx = 10;
    private static final int cksy = 316;
    private static final boolean cksz = false;
    private static final int atcv = 8;
    private static final int atcw = 15;
    private static final int ckta = 18;
    private static final int cktb = 4;
    private static final int cktc = 2;
    private static final int cktd = 5;
    private static final int ckte = 6;
    private static final SFColorRGBA cktf = sjj.cwca;
    private static final SFColorRGBA cktg = sjj.cwcc;
    private static final SFColorRGBA ckth = sjj.cwci;
    private static final SFColorRGBA ckti = sjj.cwch;
    private static final SFColorRGBA cktj = sjj.cwca;
    private static final SFColorRGBA cktk = sjj.cwcf;
    private static final SFColorRGBA cktl = sjj.cwce;
    private static final SFColorRGBA cktm = new SFColorRGBA(0.45f, 0.85f, 0.45f, 1.0f);
    private static final SFColorRGBA cktn = new SFColorRGBA(0.8f, 0.36f, 0.28f, 1.0f);
    private static final SFColorRGBA ckto = new SFColorRGBA(0.3f, 0.44f, 0.3f, 1.0f);
    private static final SFColorRGBA[] cktp = jbb.wbz();
    private static final SFColorRGBA cktq = sjj.cwbu;
    private final kvo atdc;
    private SFComponentBorder cuyo;
    private final SFComponentText ckts;
    private final SFComponentText atdd;
    private final SFComponentText cktt;
    private final kvo cktu;
    private final SFComponentText cktv;
    private final SFComponentText[] cktw = new SFComponentText[24];
    private final kvo[] cktx = new kvo[24];
    private final lfp ckty;
    private final lfp cktz;
    private final lfp ckua;
    private final lfp ckub;
    private final lfp ckuc;
    private final lfp ckud;
    private final kxa ckue;
    private final kxa ckuf;
    private final kxa ckug;
    private final kxa ckuh;
    private final kxa ckui;
    private final kxa ckuj;
    private final kxa ckuk;
    private final List ckul = new ArrayList();
    private final SFGUID[] ckum = new SFGUID[24];
    private final String[] cuyp = new String[24];
    private final List ckun = new ArrayList();
    private static final int ckuo = 0;
    private static final int ckup = 1;
    private static final int ckuq = 2;
    int ckur = 0;
    private int ckus;
    private int ckut = 1;
    int ckuu;
    private int cecx = 1;
    private kef ckuv;
    private boolean Initialized;
    ndk ckuw;
    private final ndk atdm = new jbc(this);
    private final ndk ckux = new rbc(this);
    private final ndk ckuy = new rbd(this);
    private final ndk ckuz = new rbe(this);
    private final ndk ckva = new rbf(this);
    private final ndk ckvb = new rbg(this);
    private SFHideBackgroundBinding csfh;

    private static SFColorRGBA[] wbz() {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[6];
        for (int i = 0; i < sFColorRGBAArray.length; ++i) {
            float f = (float)i / (float)(sFColorRGBAArray.length - 1);
            sFColorRGBAArray[i] = new SFColorRGBA(jbb.ckto.r + (jbb.cktm.r - jbb.ckto.r) * f, jbb.ckto.g + (jbb.cktm.g - jbb.ckto.g) * f, jbb.ckto.b + (jbb.cktm.b - jbb.ckto.b) * f, 1.0f);
        }
        return sFColorRGBAArray;
    }

    public void aal(ndk ndk2) {
        this.ckuw = ndk2;
    }

    public void aaa(kef kef2) {
        this.ckuv = kef2;
    }

    public jbb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atdc = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
        this.atdc.abw(qyi.ckbm);
        this.aal(this.atdc);
        this.cuyo = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.axcr);
        this.aal(this.cuyo);
        this.cktu = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), sFGuiDarkfall.annr.awhl);
        this.cktu.abw(cktq);
        this.aal(this.cktu);
        this.ckue = jbb.aaa(sFGuiDarkfall, cktf);
        this.ckuf = jbb.aaa(sFGuiDarkfall, cktg);
        this.ckug = jbb.aaa(sFGuiDarkfall, ckth);
        this.ckuh = jbb.aaa(sFGuiDarkfall, ckti);
        this.ckui = jbb.aaa(sFGuiDarkfall, cktj);
        this.ckuj = jbb.aaa(sFGuiDarkfall, cktk);
        this.ckuk = new kxa(sFGuiDarkfall.awtk.awim, cktl, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.ckts = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 15), this.ckue, "Voice");
        this.aal(this.ckts);
        this.atdd = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 15), this.ckuf, "");
        this.aal(this.atdd);
        this.cktv = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 15), this.ckuk, "");
        this.aal(this.cktv);
        this.cktt = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 15), this.ckuf, "No one speaking nearby");
        this.aal(this.cktt);
        for (int i = 0; i < 24; ++i) {
            this.cktx[i] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(5, 5), sFGuiDarkfall.annr.awhl);
            this.cktx[i].abw(cktm);
            this.aal(this.cktx[i]);
            this.cktw[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 15), this.ckui, "");
            this.aal(this.cktw[i]);
        }
        this.ckty = this.aaa(sFGuiDarkfall, "Deafen");
        this.cktz = this.aaa(sFGuiDarkfall, "Muted");
        this.ckua = this.aaa(sFGuiDarkfall, "Recent");
        this.ckub = this.aaa(sFGuiDarkfall, "Options");
        this.ckuc = null;
        this.ckud = null;
        this.ckty.pti().aaa(true, this.ckux);
        this.cktz.pti().aaa(true, this.ckuy);
        this.ckua.pti().aaa(true, this.ckuz);
        if (this.ckud != null) {
            this.ckud.pti().aaa(true, this.ckva);
        }
        this.ckub.pti().aaa(true, new rbh(this));
        if (this.ckuc != null) {
            this.ckuc.pti().aaa(true, this.ckvb);
        }
        this.mzt();
    }

    private lfp aaa(SFGuiDarkfall sFGuiDarkfall, String string) {
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(60, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string);
        this.aal(lfp2);
        return lfp2;
    }

    private static kxa aaa(SFGuiDarkfall sFGuiDarkfall, SFColorRGBA sFColorRGBA) {
        return new kxa(sFGuiDarkfall.awtk.awim, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.lyt().axkj.rym().aaa(true, this.atdm);
        if (this.csfh == null) {
            this.csfh = new SFHideBackgroundBinding(this.lyt(), SFDocumentOptionsGui$HideBackgroundWindow.Voice).abz(this.atdc).abz(this.cuyo).aca(this.ckts).aca(this.ckty).aca(this.cktz).aca(this.ckua).aca(this.ckub);
        }
        this.csfh.bdb(true);
        this.mzt();
        this.imx();
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.csfh != null && this.ckts != null && this.ovk().Y < this.ckts.ovo() + this.ckts.ovu()) {
            this.csfh.xrs();
        }
    }

    @Override
    public void cne() {
        if (this.csfh != null) {
            this.csfh.bdb(false);
        }
        this.lyt().axkj.rym().aaa(false, this.atdm);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mzt();
    }

    @Override
    public void lyq() {
        SFPoint sFPoint = this.ovk();
        for (int i = 0; i < this.ckul.size() && i < this.ckus; ++i) {
            SFRectangle sFRectangle = (SFRectangle)this.ckul.get(i);
            if (sFPoint.X < sFRectangle.X || sFPoint.X >= sFRectangle.X + sFRectangle.W || sFPoint.Y < sFRectangle.Y || sFPoint.Y >= sFRectangle.Y + sFRectangle.H) continue;
            this.ers(i);
            return;
        }
        super.lyq();
    }

    @Override
    public boolean cww(int n) {
        aku aku2;
        int n2;
        if (this.ckur != 1 && n != 0 && (n2 = this.yjt()) >= 0 && this.ckum[n2] != null && (aku2 = aku.bgw()) != null) {
            aku2.ade(this.ckum[n2], n > 0 ? 1 : -1);
            this.imx();
            return true;
        }
        return super.cww(n);
    }

    private int yjt() {
        SFPoint sFPoint = this.ovk();
        for (int i = 0; i < this.ckul.size() && i < this.ckus; ++i) {
            SFRectangle sFRectangle = (SFRectangle)this.ckul.get(i);
            if (sFPoint.X < sFRectangle.X || sFPoint.X >= sFRectangle.X + sFRectangle.W || sFPoint.Y < sFRectangle.Y || sFPoint.Y >= sFRectangle.Y + sFRectangle.H) continue;
            return i;
        }
        return -1;
    }

    private void ers(int n) {
        aku aku2 = aku.bgw();
        if (aku2 == null) {
            return;
        }
        if (this.ckur == 1) {
            rav rav2;
            if (n < this.ckun.size() && (rav2 = (rav)this.ckun.get(n)) != null) {
                if (rav2.lkt != null) {
                    aku2.aaa(rav2.lkt, false, rav2.atcz);
                } else {
                    aku2.aad(rav2.aidc, rav2.atda);
                }
            }
        } else {
            SFGUID sFGUID = this.ckum[n];
            if (sFGUID != null) {
                aku2.abo(sFGUID, this.cuyp[n]);
            }
        }
        this.imx();
    }

    void imx() {
        if (!this.Initialized) {
            return;
        }
        aku aku2 = aku.bgw();
        long l = System.currentTimeMillis();
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        ArrayList<Boolean> arrayList3 = new ArrayList<Boolean>();
        this.ckun.clear();
        if (this.ckur == 1) {
            if (aku2 != null) {
                for (Object object3 : aku2.wbu()) {
                    arrayList.add(((rav)object3).lkt);
                    arrayList2.add(((rav)object3).atcz == null ? "(unknown)" : ((rav)object3).atcz);
                    arrayList3.add(Boolean.TRUE);
                    this.ckun.add(object3);
                }
            }
        } else {
            Object object;
            Object object2 = object = this.ckur == 2 ? alb.bib().aae(l, 24) : alb.bib().aab(l, 24);
            if (object != null) {
                Object object3;
                object3 = object.iterator();
                while (object3.hasNext()) {
                    ale ale2 = (ale)object3.next();
                    arrayList.add(ale2.eqz);
                    arrayList2.add(ale2.era);
                    arrayList3.add(aku2 != null && aku2.bsy(ale2.eqz));
                }
            }
        }
        if (this.ckuu > 0 && this.ckur == 0) {
            for (int i = 0; i < this.ckuu; ++i) {
                arrayList.add(null);
                arrayList2.add("Test Speaker " + (i + 1));
                arrayList3.add(i % 4 == 3);
            }
        }
        this.ckus = Math.min(arrayList.size(), 24);
        this.cecx = Math.max(1, Math.min(3, (Math.max(1, this.ckus) + 8 - 1) / 8));
        this.ckut = Math.max(1, (Math.max(1, this.ckus) + this.cecx - 1) / this.cecx);
        this.wcc();
        this.mzt();
        this.ert(arrayList.size());
        this.aaa(aku2);
        this.aab(aku2);
        for (int i = 0; i < 24; ++i) {
            boolean bl = i < this.ckus;
            this.cktw[i].bew(!bl);
            this.cktx[i].bew(!bl);
            if (!bl) {
                this.ckum[i] = null;
                this.cuyp[i] = null;
                this.cktw[i].bdx("");
                continue;
            }
            boolean bl2 = (Boolean)arrayList3.get(i);
            this.ckum[i] = (SFGUID)arrayList.get(i);
            this.cuyp[i] = (String)arrayList2.get(i);
            int n = aku2 != null && arrayList.get(i) != null && this.ckur != 1 ? aku2.bty((SFGUID)arrayList.get(i)) : 100;
            this.cktw[i].bdx((String)(n == 100 ? (String)arrayList2.get(i) : (String)arrayList2.get(i) + " " + n + "%"));
            this.cktw[i].aab(bl2 ? this.ckuj : this.ckui);
            SFColorRGBA sFColorRGBA = cktm;
            if (bl2) {
                sFColorRGBA = cktn;
            } else if (arrayList.get(i) != null) {
                float f = alb.bib().aah((SFGUID)arrayList.get(i), l);
                int n2 = (int)(f * (float)(cktp.length - 1) + 0.5f);
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > cktp.length - 1) {
                    n2 = cktp.length - 1;
                }
                sFColorRGBA = cktp[n2];
            }
            this.cktx[i].abw(sFColorRGBA);
        }
        this.cktt.bew(this.ckus > 0);
        this.cktt.bdx(this.wca());
    }

    private String wca() {
        if (this.ckur == 1) {
            return "No muted players";
        }
        if (this.ckur == 2) {
            return "No one heard recently";
        }
        return "No one speaking nearby";
    }

    private void ert(int n) {
        String string = this.ckur == 1 ? "Muted" : (this.ckur == 2 ? "Recent" : "Voice");
        this.ckts.bdx((String)(n > 0 ? string + "  " + n : string));
    }

    private void aaa(aku aku2) {
        Object object;
        if (this.ckur == 1) {
            this.atdd.aab(this.ckuf);
            this.atdd.bdx("Click a player to unmute");
            return;
        }
        if (this.ckur == 2) {
            this.atdd.aab(this.ckuf);
            this.atdd.bdx("Heard in the last 2 minutes");
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        try {
            if (aku2 != null) {
                bl = aku2.bhc();
                bl2 = aku2.bha();
                bl3 = aku2.nsc();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!bl) {
            this.atdd.aab(this.ckug);
            this.atdd.bdx("OFF");
            return;
        }
        String string = this.wcb();
        Object object2 = object = string == null ? "PTT unbound" : "Hold " + string;
        if (bl3) {
            this.atdd.aab(this.ckuh);
            this.atdd.bdx("TRANSMITTING");
            return;
        }
        if (bl2) {
            this.atdd.aab(this.ckug);
            this.atdd.bdx("DEAFENED - " + (String)object);
            return;
        }
        this.atdd.aab(this.ckuf);
        this.atdd.bdx("ON - " + (String)object);
    }

    private void aab(aku aku2) {
        int n;
        boolean bl = aku2 != null && aku2.bha();
        this.ckty.setText(bl ? "Undeafen" : "Deafen");
        int n2 = n = aku2 == null ? 0 : aku2.wbu().size();
        this.cktz.setText((String)(this.ckur == 1 ? "Back" : (n > 0 ? "Muted " + n : "Muted")));
        this.ckua.setText(this.ckur == 2 ? "Back" : "Recent");
        if (this.ckuc != null) {
            this.ckuc.setText(aku2 != null && aku2.wbs() ? "Mic On" : "Mic Off");
        }
        if (this.ckud != null) {
            this.ckud.setText((String)(this.ckuu > 0 ? "Fake " + this.ckuu : "Fake"));
        }
        this.cktv.bdx(this.ckus > 0 && this.ckur != 1 ? "Click a name to mute" : "");
    }

    private String wcb() {
        try {
            String string;
            lmn lmn2;
            if (SFGuiDarkfall.anuk != null && (lmn2 = SFGuiDarkfall.anuk.aaj(lll.bdeh)) != null && (string = lmn2.qgx().fjh()) != null && string.length() > 0) {
                return string;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private void mzt() {
        int n;
        int n2;
        int n3;
        int n4;
        if (this.atdc == null || this.ckts == null || this.ckub == null || this.cuyo == null) {
            return;
        }
        SFSize sFSize = this.ovl();
        int n5 = Math.max(0, sFSize.W - 16);
        qyi.aaa(this.atdc, sFSize.W, sFSize.H);
        this.cuyo.aak(sFSize);
        this.ckts.aaj(8, 7, n5, 15);
        int n6 = Math.min(140, Math.max(0, n5 - 90));
        this.atdd.aaj(8, 22, Math.max(0, n5 - n6 - 6), 15);
        this.cktv.aaj(8 + n5 - n6, 22, n6, 15);
        this.cktu.aaj(8, 39, n5, 1);
        int n7 = this.wcd();
        int n8 = this.cecx > 1 ? 128 : n5;
        this.ckul.clear();
        for (n4 = 0; n4 < 24; ++n4) {
            n3 = n4 / this.ckut;
            n2 = n4 % this.ckut;
            n = 8 + n3 * 138;
            int n9 = n7 + n2 * 15;
            this.cktx[n4].aaj(n + 1, n9 + 5, 5, 5);
            this.cktw[n4].aaj(n + 5 + 6, n9, Math.max(0, n8 - 5 - 6), 15);
            this.ckul.add(new SFRectangle(n, n9, n8, 15));
        }
        this.cktt.aaj(19, n7, Math.max(0, n5 - 5 - 6), 15);
        n4 = Math.max(0, sFSize.H - 8 - 18);
        n3 = 4;
        if (this.ckuc != null) {
            ++n3;
        }
        if (this.ckud != null) {
            ++n3;
        }
        n2 = Math.max(30, (n5 - 4 * (n3 - 1)) / n3);
        n = 8;
        if (this.ckuc != null) {
            this.ckuc.aaj(n, n4, n2, 18);
            n += n2 + 4;
        }
        if (this.ckud != null) {
            this.ckud.aaj(n, n4, n2, 18);
            n += n2 + 4;
        }
        this.ckty.aaj(n, n4, n2, 18);
        this.cktz.aaj(n += n2 + 4, n4, n2, 18);
        this.ckua.aaj(n += n2 + 4, n4, n2, 18);
        this.ckub.aaj(n += n2 + 4, n4, Math.max(30, 8 + n5 - n), 18);
    }

    private void wcc() {
        if (this.ckuv == null) {
            return;
        }
        int n = 16 + this.cecx * 128 + (this.cecx - 1) * 10;
        int n2 = Math.max(316, n);
        int n3 = this.wcd() + Math.max(1, this.ckut) * 15 + 4 + 18 + 8;
        SFRectangle sFRectangle = this.ckuv.getClientRect();
        SFSize sFSize = this.ckuv.ovl();
        int n4 = n2 + Math.max(0, sFSize.W - sFRectangle.W);
        int n5 = n3 + Math.max(0, sFSize.H - sFRectangle.H);
        if (sFSize.W == n4 && sFSize.H == n5) {
            return;
        }
        this.ckuv.aak(new SFSize(n4, n5));
    }

    @Override
    public boolean acs(SFPoint sFPoint) {
        return sFPoint.Y < this.wcd() - 4;
    }

    private int wcd() {
        return 45;
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

