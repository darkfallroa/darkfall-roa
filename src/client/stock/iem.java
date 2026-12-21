// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFCraftingQuestIndicator;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iem
extends kpb {
    kdw apvw = null;
    static final kuw apvx = new kuw(nfb.bqla);
    static final kuw apvy = new kuw(nfb.bqlb, false);
    jmy aofs;
    final ndk apvz;
    private final ndk apwa;
    private final SFComponentText[] apwb;
    private final SFComponentText[] apwc;
    private final nky apwd;
    private final nky apwe;
    private final nky apwf;
    final izz apwg;
    final izz apwh;
    private final lev apwi;
    private final lev apwj;
    private final kvo apwk;
    private final ifd apwl;
    private final SFComponentText apwm;
    private final SFComponentText apwn;
    private final SFComponentText apwo;
    private final SFComponentText ctdl;
    private final List apwp;
    private final SFComponentText apwq;
    private final lev apwr;
    private final izt apws;
    private final kuh apwt;
    private final kuh apwu;
    private final SFComponentText apwv;
    private final SFControlButton apww;
    private final SFComponentText apwx;
    final lft apwy;
    final lft apwz;
    private final SFControlButton apxa;
    private final lfp apxb;
    private final hsa apxc;
    private final hry apxd;
    private final hsf apxe;
    private final nkh apxf;
    private final List apxg;
    static izz apxh;
    boolean apxi;
    boolean apxj;
    int apxk;
    private deh ctdm;
    private int ctdn;
    int[] ctdo;
    private final SFComponentText ctdp;
    private final SFControlButton ctdq;
    private final SFControlButton ctdr;
    private final SFComponentText ctds;
    private final ndk ctdt;
    private final ndk ctdu;
    private final sdw ctdv;
    private final ndk apxl;
    private final ndk apxm;
    private final ndk apxn;
    private final ndk apxo;
    private final ndk apxp;
    private final ndk apxq;
    private final ndn apxr;
    private final ndk apxs;
    private final ndk apxt;
    private final ndk apxu;
    final ndk apxv;
    private final ndk apxw;
    private final ndk apxx;
    private final ndk apxy;
    private boolean Initialized;
    leg apgu;
    private sfi ctdw;
    private Set ctdx;

    void mxx() {
        if (!this.aofs.ohu().isEmpty()) {
            this.aofs.ohw();
        }
        if (this.aofs.ohm()) {
            this.aofs.ohq();
        }
    }

    final void aaa(izz izz2) {
        hry hry2 = (hry)izz2.prk();
        if (hry2 == null) {
            return;
        }
        if (izz2.bave.abc(hry2)) {
            boolean bl = izz2.bave.abd(hry2);
            izz2.aaa(hry2, !bl, true);
        } else {
            if (!this.myb().aofs.aaa(this.apxe, hry2)) {
                this.axfv.aaa(this.mya().awtk.awkh);
            }
            if (this.aofs.ohp().Type == SFResourceConstants.uqq) {
                if (this.aai(hry2)) {
                    this.axfv.aaa(this.mya().awtk.awkh);
                }
            } else {
                if (!this.aad(hry2)) {
                    this.axfv.aaa(this.mya().awtk.awkh);
                    return;
                }
                this.aab(hry2, 0);
            }
        }
    }

    boolean aad(hry hry2) {
        if (hry2 == null) {
            return false;
        }
        if (!this.aai(hry2)) {
            return true;
        }
        boolean bl = SFGamelogicInfo.sby().adz(this.myb().aofs.ohp().Type, SFResourceConstants.uyb);
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(this.myb().aofz.obe());
        return SFGamelogicInfo.aaa(sFGamelogicInfo$TileRating, bl);
    }

    private static kpe aaa(SFGuiDarkfall sFGuiDarkfall) {
        return new kpe(sFGuiDarkfall.anqu, SFPoint.ZERO, SFPoint.ZERO, SFSize.btwg);
    }

    public iem(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hsa hsa2, hry hry2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, new SFSize(sFGuiDarkfall.annr.andz, 0), iem.aaa(sFGuiDarkfall));
        int n;
        this.aofs = this.myb().aofs;
        this.apvz = new ien(this);
        this.apwa = new iev(this);
        this.apwd = new nky();
        this.apwe = new nky();
        this.apwf = new nky();
        this.apwp = ner.rzj();
        this.apxg = ner.rzj();
        this.apxi = false;
        this.apxj = false;
        this.apxk = 0;
        this.ctdm = null;
        this.ctdn = 0;
        this.ctdo = new int[0];
        this.ctdt = new iew(this);
        this.ctdu = new iex(this);
        this.ctdv = new iey(this);
        this.apxl = new iez(this);
        this.apxm = new ifa(this);
        this.apxn = new ifb(this);
        this.apxo = new ifc(this);
        this.apxp = new ieo(this);
        this.apxq = new iep(this);
        this.apxr = new ieq(this);
        this.apxs = new ier(this);
        this.apxt = new ies(this);
        this.apxu = new iet(this);
        this.apxv = new ieu(this);
        this.apxw = new ryd(this);
        this.apxx = new rye(this);
        this.apxy = new ryf(this);
        this.ctdx = Collections.emptySet();
        this.apxg.add("Display Name");
        this.apxg.add("Durability Max");
        this.apxc = hsa2;
        this.apxf = this.cyq(hsa2.Type);
        this.apxd = hry2;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.apwb = new SFComponentText[7];
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.apwc = new SFComponentText[7];
        this.apxe = this.myb().aofz.aag(this.apxc);
        assert (this.apxe != null);
        assert (this.apxe.mkr() > 0.0f);
        int n2 = sFGuiDarkfall.annr.andy.X;
        int n3 = 5;
        SFSize sFSize = new SFSize(this.ovt() - sFGuiDarkfall.annr.andy.X - n2, 16);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFGuiDarkfall.annr.andy.X * 2, n3), sFSize, sFGuiDarkfall.awvu, this.apxe.mia().fjh());
        this.aal(sFComponentText);
        n3 += sFComponentText.ovu();
        n3 += 16;
        this.apwi = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 25), new SFSize(sFGuiDarkfall.annr.andz, 87), sFGuiDarkfall.axad);
        n3 += this.apwi.ovu();
        n3 += sFGuiDarkfall.annr.andy.Y;
        this.aal(this.apwi);
        SFSize sFSize2 = new SFSize(375, 0);
        this.apwg = new izz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize2, this.apwd, this.apxe, sFGuiDarkfall.annr.amqy, sFGuiDarkfall.annr.amus);
        this.apwi.pvk().ouf().aaa(this.apwg);
        apxh = this.apwg;
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.apwi.ovt() - 180, 5), new SFSize(200, 26), sFGuiDarkfall.awwn, this.apxe.mia().fjh());
        this.apwi.aal(sFComponentText2);
        int n4 = 35;
        this.apwy = new lft((kbr)sFGuiDarkfall, "button", new SFPoint(this.apwi.ovt() - n4, 5), new SFSize(16, 16), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awsf);
        this.apwj = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 150), new SFSize(sFGuiDarkfall.annr.andz, 87), sFGuiDarkfall.axad);
        this.aal(this.apwj);
        SFComponentText sFComponentText3 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.apwi.ovt() - 230, 5), new SFSize(230, 26), sFGuiDarkfall.awwn, hsa2.miq().fjh() + " Mastery");
        this.apwj.aal(sFComponentText3);
        this.apwz = new lft((kbr)sFGuiDarkfall, "button", new SFPoint(this.apwj.ovt() - n4, 5), new SFSize(16, 16), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awsf);
        this.apwj.aal(this.apwz);
        this.apwh = new izz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize2, this.apwe, this.apxe, sFGuiDarkfall.annr.amqy, sFGuiDarkfall.annr.amus);
        this.apwj.pvk().ouf().aaa(this.apwh);
        this.apwu = new kuh(sFGuiDarkfall, null, new SFPoint(0, 190), new SFSize(sFGuiDarkfall.annr.andz, 140), sFGuiDarkfall.axar);
        this.aal(this.apwu);
        this.apwk = new ifd(this, sFGuiDarkfall, null, new SFPoint(n2, n2), new SFSize(64, 64), this.mya().annr.amuq);
        this.apwu.aal(this.apwk);
        this.apwl = new ifd(this, sFGuiDarkfall, null, new SFPoint(n2, n2), new SFSize(64, 64), nkh.btxu);
        this.apwu.aal(this.apwl);
        this.apwm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2 += 80, 6), new SFSize(sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n2, 26), sFGuiDarkfall.awwi, "");
        this.apwu.aal(this.apwm);
        Integer n5 = 6;
        for (n = 0; n < 7; ++n) {
            SFComponentText sFComponentText4 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, n5), new SFSize(sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n2, 26), sFGuiDarkfall.awwr, "");
            this.apwu.aal(sFComponentText4);
            this.apwp.add(sFComponentText4);
            n5 = n5 + 14;
        }
        this.apwn = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 22), new SFSize(sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n2 - 120, 110), sFGuiDarkfall.awwz, "");
        this.apwu.aal(this.apwn);
        n2 = sFGuiDarkfall.annr.andy.X;
        n3 = 25 + this.apwl.ovu();
        this.apwo = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFGuiDarkfall.annr.andy.X * 2, n3), new SFSize(sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n2 - 10, 110), sFGuiDarkfall.awwn, "");
        this.apwu.aal(this.apwo);
        int n6 = n2 + sFGuiDarkfall.annr.andy.X;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        n = n6 + 128 + 50;
        this.ctdl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n3), new SFSize(Math.max(1, sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n), 16), sFGuiDarkfall.awvu, "");
        this.apwu.aal(this.ctdl);
        n3 += 16;
        int n7 = 0;
        while (true) {
            Objects.requireNonNull(sFGuiDarkfall.annr);
            if (n7 >= 7) break;
            int n8 = n2 + sFGuiDarkfall.annr.andy.X;
            SFPoint sFPoint2 = new SFPoint(n8, n3);
            Objects.requireNonNull(sFGuiDarkfall.annr);
            this.apwb[n7] = new SFComponentText(sFGuiDarkfall, null, sFPoint2, new SFSize(128 + 50, 16), sFGuiDarkfall.awvu, "");
            this.apwu.aal(this.apwb[n7]);
            this.apwc[n7] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n8 += this.apwb[n7].ovt(), n3), new SFSize(sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - n8, 16), sFGuiDarkfall.awvu, "");
            this.apwu.aal(this.apwc[n7]);
            n3 += 15;
            ++n7;
        }
        n3 = 410;
        n2 = sFGuiDarkfall.annr.andy.X + 10;
        this.apwq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, n3), new SFSize(130, 16), sFGuiDarkfall.awwn, "");
        this.aal(this.apwq);
        int n9 = sFGuiDarkfall.annr.andz - sFGuiDarkfall.annr.andy.X - 10;
        this.ctdr = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n9 - 20, n3 - 2), new SFSize(20, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
        this.aal(this.ctdr);
        this.ctds = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n9 - 20 - 44, n3), new SFSize(44, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.ctds);
        this.ctdq = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n9 - 20 - 44 - 24, n3 - 2), new SFSize(20, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
        this.aal(this.ctdq);
        this.ctdp = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n9 - 20 - 44 - 24 - 100, n3), new SFSize(96, 16), sFGuiDarkfall.awwn, nfb.cxqa.fjh());
        this.aal(this.ctdp);
        this.byx(false);
        n3 += this.apwq.ovu();
        n9 = sFGuiDarkfall.annr.andz;
        this.apwr = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, this.apwq.ovo() + this.apwq.ovu()), new SFSize(n9, 155), sFGuiDarkfall.axae);
        this.aal(this.apwr);
        n3 += this.apwr.ovu();
        izy izy2 = new izy(sFGuiDarkfall.axch, 5, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awub, jze.awqm);
        this.apws = new izt(this.mya(), null, SFPoint.ZERO, SFSize.btwg, izy2, this.apwf);
        this.apwr.pvk().ouf().aaa(this.apws);
        this.apws.das(this.ovt() - 3);
        this.apwt = new kuh(sFGuiDarkfall, null, new SFPoint(0, n3 += sFGuiDarkfall.annr.andy.Y), new SFSize(sFGuiDarkfall.annr.andz, 80), sFGuiDarkfall.axar);
        this.aal(this.apwt);
        int n10 = 5;
        n3 += sFGuiDarkfall.annr.andy.Y;
        Object object = new SFComponentText(sFGuiDarkfall, null, new SFPoint(sFGuiDarkfall.annr.andy.X, n10 + 16), new SFSize(95, 16), sFGuiDarkfall.awwn, nfb.brch.fjh());
        this.apwt.aal((SFComponent)object);
        this.apwv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(((SFComponent)object).ovn() + ((SFComponent)object).ovt(), ((SFComponent)object).ovo() - 1), new SFSize(150, 16), sFGuiDarkfall.awvu, "");
        this.apwt.aal(this.apwv);
        n3 += ((SFComponent)object).ovu();
        n3 += 2;
        object = ((SFGuiDarkfall)this.axfv).cweq;
        this.apwx = new SFComponentText(this.axfv, null, new SFPoint(10, this.apwt.ovu() / 2 - 4), new SFSize(240, 40), (kwy)object, nfb.bsxn.fjh());
        this.apwt.aal(this.apwx);
        this.apwx.bew(true);
        this.apxa = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(10, this.apwt.ovu() - (sFGuiDarkfall.annr.andw.H / 2 + 20)), new SFSize(70, 25), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqyr.fjh());
        this.apwt.aal(this.apxa);
        this.apww = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(175, this.apwt.ovu() - (sFGuiDarkfall.annr.andw.H / 2 + 20)), new SFSize(70, 25), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqyq.fjh());
        this.apwt.aal(this.apww);
        this.apww.bga(true);
        this.apxb = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.apww.ovn() + 80, this.apww.ovo()), new SFSize(70, 25), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqli.fjh());
        this.apwt.aal(this.apxb);
        this.apgu = new leg(this.axfv, null, new SFPoint(this.apxa.ovn() + this.apxa.ovt() + 10, this.apwt.ovu() - 38), new SFSize(54, 32), sFGuiDarkfall.axbz, 1.0, 100.0, 1.0, 0, 1.0);
        this.apwt.aal(this.apgu);
        SFComponentText sFComponentText5 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(this.apwt.ovt() - 93, 0), new SFSize(100, 16), sFGuiDarkfall.awwn, "Output bag");
        this.apwt.aal(sFComponentText5);
        SFPoint sFPoint3 = new SFPoint(this.apwt.ovt() - 70, this.apwt.ovu() - 66);
        koe koe2 = new koe(sFGuiDarkfall, null, sFPoint3, this.mya().annr.amur.btxx, sFGuiDarkfall.anqy, this.myb().aofs.ohn(), null);
        this.apwt.aal(koe2);
        n3 += this.apww.ovu();
        n3 += sFGuiDarkfall.annr.andy.Y;
        this.ddx(n3 += 40);
        this.map();
        this.mxy();
    }

    private nkh cyq(int n) {
        String string = null;
        if (n == SFSkillConstants.wci) {
            string = "gui/crafting_staffcrafting.dds";
        } else if (n == SFSkillConstants.wgw) {
            string = "gui/crafting_weaponsmithing.dds";
        } else if (n == SFSkillConstants.wed) {
            string = "gui/crafting_taming.dds";
        } else if (n == SFSkillConstants.wdt) {
            string = "gui/crafting_mixing.dds";
        } else if (n == SFSkillConstants.wdu) {
            string = "gui/crafting_mixing.dds";
        } else if (n == SFSkillConstants.wgv) {
            string = "gui/crafting_armorsmithing.dds";
        } else if (n == SFSkillConstants.wcg) {
            string = "gui/crafting_alchemy.dds";
        } else if (n == SFSkillConstants.wcj) {
            string = "gui/crafting_scribing.dds";
        } else if (n == SFSkillConstants.wcv) {
            string = "gui/crafting_woodcutting.dds";
        } else if (n == SFSkillConstants.wcs) {
            string = "gui/crafting_tailoring.dds";
        } else if (n == SFSkillConstants.wcr) {
            string = "gui/crafting_smelting.dds";
        } else if (n == SFSkillConstants.wcq) {
            string = "gui/crafting_jewelsmithing.dds";
        } else if (n == SFSkillConstants.wco) {
            string = "gui/crafting_cooking.dds";
        } else if (n == SFSkillConstants.wcn) {
            string = "gui/crafting_construction.dds";
        } else if (n == SFSkillConstants.wcl) {
            string = "gui/crafting_bowyer.dds";
        } else if (n == SFSkillConstants.wck) {
            string = "gui/crafting_artillery.dds";
        } else if (n == SFSkillConstants.wcw) {
            string = "gui/crafting_warhulk_construction.dds";
        } else if (n == SFSkillConstants.wcx) {
            string = "gui/crafting_shipbuilding.dds";
        } else if (n == SFSkillConstants.wcz) {
            string = "gui/crafting_engineering.dds";
        } else {
            return nkh.btxu;
        }
        return new nkh(128, 128, string, true, true);
    }

    void mxy() {
        int n = this.ovu();
        this.apwu.ddv(n - 370);
        this.apwt.ddv(n - 80);
        this.apwr.ddx(275);
        this.apwr.ddv(n - 215);
        this.apwq.ddv(n - 229);
        this.ctdp.ddv(n - 229);
        this.ctds.ddv(n - 229);
        this.ctdq.ddv(n - 231);
        this.ctdr.ddv(n - 231);
        int n2 = n - 395;
        if (this.apxi) {
            this.apwi.ddx(0);
            this.apwj.ddx(n2);
            this.apwj.ddv(this.apwi.ovo());
        } else if (this.apxj) {
            this.apwj.ddx(0);
            this.apwi.ddx(n2);
        } else {
            this.apwi.ddx(n2 / 2);
            this.apwj.ddv(this.apwi.ovu() + this.apwi.ovo());
            this.apwj.ddx(n2 / 2);
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mxy();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.aby(null);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        super.lzv();
        this.map();
    }

    private void map() {
        int[] nArray = dhc.aad(this.apxc.Type, this.apxd.Type, false);
        assert (nArray != null);
        this.apwd.slr();
        this.apwe.slr();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            ngx ngx2 = sFListItemTree.dxj(nArray[i]);
            hry hry2 = hry.cxk(ngx2.getType());
            n += this.aaa(this.apwd, sFListItemTree, hry2, null);
            n += this.aab(this.apwe, sFListItemTree, hry2, null);
        }
        this.apwd.aaa((Object)null, new hrz(this.apxe.mkl().aod()), true);
        this.apwe.aaa((Object)null, new hrz(this.apxe.mkl().aod()), true);
        this.apwg.nrd();
        this.apwh.nrd();
        if (this.apwe.sls() == 0) {
            this.apxj = true;
        } else {
            this.apwi.aal(this.apwy);
        }
        this.myc();
    }

    void mxz() {
        boolean bl = this.myb().aofs.ohy();
        nlg nlg2 = nfb.bqli;
        this.apxb.setText(nlg2.fjh());
    }

    protected final SFGuiDarkfall mya() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall myb() {
        return this.mya().mfz();
    }

    private int aaa(nky nky2, SFListItemTree sFListItemTree, hry hry2, hry hry3) {
        if (hry2.miv() == null) {
            deh deh2 = hry2.cxl(this.apxe.mkl().aod());
            if (deh2 == null || !this.aaf(hry2) || this.aai(hry2)) {
                return 0;
            }
            nky2.aaa((Object)hry2, (Object)hry3, null);
            return 1;
        }
        nky2.aaa((Object)hry2, (Object)hry3, null);
        int n = 0;
        for (hry hry4 = (hry)hry2.miv(); hry4 != null; hry4 = (hry)hry4.miw()) {
            n += this.aaa(nky2, sFListItemTree, hry4, hry2);
        }
        if (n == 0) {
            nky2.acc(hry2);
        }
        return n;
    }

    private int aab(nky nky2, SFListItemTree sFListItemTree, hry hry2, hry hry3) {
        if (hry2.miv() == null) {
            deh deh2 = hry2.cxl(this.apxe.mkl().aod());
            if (deh2 == null || !this.aaf(hry2) || !this.aai(hry2)) {
                return 0;
            }
            nky2.aaa((Object)hry2, (Object)hry3, null);
            return 1;
        }
        nky2.aaa((Object)hry2, (Object)hry3, null);
        int n = 0;
        for (hry hry4 = (hry)hry2.miv(); hry4 != null; hry4 = (hry)hry4.miw()) {
            n += this.aab(nky2, sFListItemTree, hry4, hry2);
        }
        if (n == 0) {
            nky2.acc(hry2);
        }
        return n;
    }

    private int aac(nky nky2, SFListItemTree sFListItemTree, hry hry2, hry hry3) {
        nky2.aaa((Object)hry2, (Object)hry3, null);
        return 1;
    }

    private void aac(nky nky2, hry hry2) {
    }

    void myc() {
        Object object;
        int[] nArray;
        ddz[] ddzArray;
        Comparable comparable;
        int n;
        int n2;
        Object object2;
        Object object3;
        int n3;
        nkh nkh2;
        hry hry2 = (hry)apxh.prk();
        this.apwf.slr();
        if (hry2 == null) {
            nkh2 = this.apxf;
        } else if (hry2.miv() != null) {
            this.apwl.apyr = null;
            nkh2 = this.apxf;
        } else {
            this.apwl.apyr = hry2;
            nkh2 = hry2.fja();
        }
        this.apwl.aag(nkh2);
        this.apwl.aak(new SFSize(64, 64));
        nkh nkh3 = nkh2 = hry2 == null ? null : hry2.cxl(this.apxe.mkl().aod());
        if (nkh2 != this.ctdm) {
            this.ctdm = nkh2;
            this.ctdn = 0;
            this.ctdo = new int[nkh2 == null ? 0 : ((deh)((Object)nkh2)).fdg(0).length];
        }
        nlg nlg2 = hry2 == null ? nly.bube : hry2.miq();
        Object object4 = nlg2.fjh();
        if (nkh2 != null) {
            n3 = ((deh)((Object)nkh2)).byd();
            if (SFGamelogicInfo.sby().adz(((deh)((Object)nkh2)).getResourceType(), SFResourceConstants.ujp) && !SFGamelogicInfo.sby().adz(((deh)((Object)nkh2)).getResourceType(), SFResourceConstants.ujs)) {
                n3 = (int)((float)n3 + this.apxe.mkr() * 0.05f);
                object3 = hsa.cxo(SFSkillConstants.wcm);
                object2 = this.myb().aofz.aag((hsa)object3);
                if (object2 != null) {
                    n3 = (int)((float)n3 + ((hsf)object2).mkr() * 0.1f);
                }
            }
            object4 = (String)object4 + (String)(((deh)((Object)nkh2)).byd() > 1 ? " (x" + n3 + ")" : "");
        }
        this.apwm.bdx((String)object4);
        if (hry2 != null) {
            nlg2 = hry2.mir();
            object4 = this.aae(hry2);
            if (object4.size() > 1) {
                this.apwo.bdx("Requirements: ");
            } else {
                this.apwo.bdx("");
            }
            this.aav(hry2);
            for (n3 = 0; n3 < this.apwp.size(); ++n3) {
                ((SFComponentText)this.apwp.get(n3)).bdx("");
            }
            Integer n4 = 0;
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ujb) || SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ulo)) {
                float f = 0.0f;
                object2 = object4.iterator();
                while (object2.hasNext()) {
                    boolean bl;
                    nhz nhz2 = (nhz)object2.next();
                    if (nhz2.bszv == null || !(bl = ((String)nhz2.bszv).contains("Protection"))) continue;
                    f += Float.parseFloat((String)nhz2.bszw);
                }
                if (f > 0.0f) {
                    ((SFComponentText)this.apwp.get(n4)).bdx("Protection: " + String.format("%1.2f", Float.valueOf(f)));
                    object2 = n4;
                    n4 = n4 + 1;
                }
            }
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ukr)) {
                object3 = object4.iterator();
                while (object3.hasNext()) {
                    Integer n5;
                    object2 = (nhz)object3.next();
                    if (((nhz)object2).bszv == null) continue;
                    boolean bl = ((String)((nhz)object2).bszv).equals("Nourishment Duration");
                    if (bl) {
                        ((SFComponentText)this.apwp.get(n4)).bdx((String)((nhz)object2).bszw);
                        n5 = n4;
                        n4 = n4 + 1;
                    }
                    if (((nhz)object2).bszv == null) continue;
                    if (((String)((nhz)object2).bszv).contains(nfb.bqfs.fjh())) {
                        ((SFComponentText)this.apwp.get(n4)).bdx((String)((nhz)object2).bszv + " " + (String)((nhz)object2).bszw);
                        n5 = n4;
                        n4 = n4 + 1;
                    }
                    if (((String)((nhz)object2).bszv).contains(nfb.bqft.fjh())) {
                        ((SFComponentText)this.apwp.get(n4)).bdx((String)((nhz)object2).bszv + " " + (String)((nhz)object2).bszw);
                        n5 = n4;
                        n4 = n4 + 1;
                    }
                    if (!((String)((nhz)object2).bszv).contains(nfb.bqfu.fjh())) continue;
                    ((SFComponentText)this.apwp.get(n4)).bdx((String)((nhz)object2).bszv + " " + (String)((nhz)object2).bszw);
                    n5 = n4;
                    n4 = n4 + 1;
                }
            }
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ugx)) {
                object3 = object4.iterator();
                while (object3.hasNext()) {
                    int n6;
                    boolean bl;
                    object2 = (nhz)object3.next();
                    if (((nhz)object2).bszv == null) continue;
                    boolean bl2 = ((String)((nhz)object2).bszv).equals("Weapon Rank");
                    if (bl2) {
                        ((SFComponentText)this.apwp.get(n4)).bdx("Rank: " + (String)((nhz)object2).bszw);
                        Integer n7 = n4;
                        n4 = n4 + 1;
                    }
                    if (bl = ((String)((nhz)object2).bszv).equals("Weapon Basic Damage")) {
                        ((SFComponentText)this.apwp.get(n4)).bdx("Damage: " + (String)((nhz)object2).bszw);
                        Integer n8 = n4;
                        n4 = n4 + 1;
                    }
                    if ((n2 = ((String)((nhz)object2).bszv).equals("Attack Speed")) != 0) {
                        ((SFComponentText)this.apwp.get(n4)).bdx("Speed: " + String.format("%1.2f", Float.valueOf(Float.parseFloat((String)((nhz)object2).bszw))));
                        Integer n9 = n4;
                        n4 = n4 + 1;
                    }
                    if ((n = (int)(((String)((nhz)object2).bszv).equals("Base Durability") ? 1 : 0)) != 0) {
                        n6 = SFClientStateInfo.kaj().axs();
                        int n10 = SFResourceConstants.bso(n6);
                        deo deo2 = SFResourceConstants.bqn(n10);
                        DecimalFormat decimalFormat = new DecimalFormat("#.00");
                        ((SFComponentText)this.apwp.get(n4)).bdx("Durability: " + decimalFormat.format(Double.parseDouble((String)((nhz)object2).bszw) * (double)(deo2.fns() + 1.0f)));
                        comparable = n4;
                        n4 = n4 + 1;
                    }
                    if ((n6 = (int)(((String)((nhz)object2).bszv).equals("Weapon Critical Modifier") ? 1 : 0)) == 0) continue;
                    ((SFComponentText)this.apwp.get(n4)).bdx("Critical Hit: +" + nfu.bqz((String)((nhz)object2).bszw) * 10.0f + " Damage");
                    Integer n11 = n4;
                    n4 = n4 + 1;
                }
            }
            object3 = nlg2.fjh().substring(0, Math.min(nlg2.fjh().length(), 110));
            this.apwn.bdx((String)object3 + "...");
        } else {
            this.apwn.bdx("");
            this.apwo.bdx("Select an item above");
            this.ctdl.bdx("");
        }
        Objects.requireNonNull(this.mya().annr);
        int n12 = 7;
        object4 = this.aaj(hry2);
        int n13 = 0;
        boolean bl = this.apxe.aab(hry2);
        object2 = object4.iterator();
        while (object2.hasNext()) {
            nhz nhz3 = (nhz)object2.next();
            if (n13 == n12) break;
            this.apwb[n13].bdx((String)nhz3.bszv);
            this.apwc[n13].bdx((String)nhz3.bszw);
            if (!bl && !((String)nhz3.bszv).equals("Required Race:")) {
                this.apwb[n13].aab(this.mya().awvv);
                this.apwc[n13].aab(this.mya().awvv);
            } else {
                this.apwb[n13].aab(this.mya().awvu);
                this.apwc[n13].aab(this.mya().awvu);
            }
            ++n13;
        }
        if (n13 < n12) {
            for (int i = n13; i < n12; ++i) {
                this.apwb[i].bdx("");
                this.apwc[i].bdx("");
            }
        }
        this.apwb[n12 - 1].bdx("");
        this.apwc[n12 - 1].bdx("");
        if (nkh2 == null) {
            ddzArray = new ddz[]{};
            nArray = new int[]{};
        } else {
            ddzArray = this.aan((deh)((Object)nkh2));
            assert (ddzArray != null);
            nArray = this.aaa(ddzArray);
            assert (nArray != null);
            assert (nArray.length == ddzArray.length);
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        n2 = 0;
        this.apws.dat((int)this.apgu.pvh().oub());
        for (n = 0; n < ddzArray.length; ++n) {
            ngx ngx2 = sFListItemTree.dxj(ddzArray[n].ResourceType);
            hry hry3 = hry.cxk(ngx2.getType());
            hry3.cxm(ddzArray[n].gjm);
            hry3.cxn(nArray[n]);
            n2 += this.aac(this.apwf, sFListItemTree, hry3, null);
            if (ddzArray[n].gjm <= nArray[n]) continue;
            bl = false;
            if (ddzArray[n].ResourceType != SFResourceConstants.ukv) continue;
            bl = true;
        }
        String string = ddzArray.length > 0 ? nfb.bqyn.fjh() + " " + ddzArray.length : "";
        this.apwq.bdx(string);
        this.aao((deh)((Object)nkh2));
        this.apws.asxm.pwj();
        boolean bl3 = bl;
        this.apww.bga(!bl3);
        this.apxa.bga(!bl3);
        if (this.aofs.ohp().Type == SFResourceConstants.uqq) {
            if (this.aai(hry2)) {
                this.apwx.bew(false);
                this.apww.bga(true);
                this.apxa.bga(true);
                this.apww.bew(true);
                this.apxa.bew(true);
                this.apgu.bew(true);
            } else {
                this.apwx.bew(true);
                this.apww.bew(false);
                this.apxa.bew(false);
                this.apgu.bew(false);
            }
        } else if (hry2 != null && !this.aad(hry2)) {
            this.apwx.bew(false);
            this.apww.bga(true);
            this.apxa.bga(true);
            this.apww.bew(true);
            this.apxa.bew(true);
            this.apgu.bew(true);
        }
        if (nkh2 == null) {
            object = "";
        } else {
            double d = this.apxe.aah((deh)((Object)nkh2));
            comparable = new nlm(d);
            object = ((nlg)comparable).fjh();
            if (d < 1.0) {
                object = String.format("%.2f", nle.aac(d, 2)) + " seconds";
            }
        }
        this.apwv.bdx((String)object);
        this.ybt();
    }

    void aab(izz izz2) {
        if (izz2 == null) {
            return;
        }
        if (izz2.bavg.pca() >= 0) {
            apxh = izz2;
            if (apxh == this.apwg && this.apwg.bavg.pca() >= 0) {
                if (this.apwh.bavg.pca() >= 0) {
                    this.apwh.bavg.abl(this.apwh.bavg.pca(), false);
                }
            } else if (apxh == this.apwh && this.apwh.bavg.pca() >= 0 && this.apwg.bavg.pca() >= 0) {
                this.apwg.bavg.abl(this.apwg.bavg.pca(), false);
                this.apwg.bavg.pbp();
            }
        }
    }

    public void aby(Set set2) {
        boolean bl = this.apxe != null && this.apxe.mkl() != null;
        int n = bl ? this.apxe.mkl().aod() : 0;
        Set set3 = bl ? SFCraftingQuestIndicator.aad(n, set2) : Collections.emptySet();
        Set set4 = bl && set3.isEmpty() ? SFCraftingQuestIndicator.aad(dhc.bwg(n), set2) : Collections.emptySet();
        Set set5 = ner.rzl();
        set5.addAll(set3);
        set5.addAll(set4);
        this.ctdx = set5;
        if (this.apwg != null) {
            this.apwg.acc(SFCraftingQuestIndicator.abr(this.aaa(n, set3, true)));
        }
        if (this.apwh != null) {
            this.apwh.acc(SFCraftingQuestIndicator.abr(this.aaa(dhc.bwg(n), set4, false)));
        }
        this.ybt();
    }

    private Set aaa(int n, Set set2, boolean bl) {
        Set set3 = ner.rzl();
        set3.addAll(set2);
        for (Integer n2 : set2) {
            Set set4 = ner.rzl();
            Set set5 = ner.rzl();
            for (Integer n3 : SFCraftingQuestIndicator.apu(n, n2)) {
                hry hry2 = hry.cxk(n3);
                if (hry2 == null || !this.aaf(hry2) || bl && this.aai(hry2)) continue;
                set4.add(n3);
                if (!this.aah(hry2)) continue;
                set5.add(n3);
            }
            if (set5.size() == 1) {
                set3.addAll(set5);
                continue;
            }
            if (set4.size() != 1) continue;
            set3.addAll(set4);
        }
        return set3;
    }

    private void ybt() {
        boolean bl;
        hry hry2 = apxh == null ? null : (hry)apxh.prk();
        boolean bl2 = bl = hry2 != null && SFCraftingQuestIndicator.aac(this.ctdx, hry2.Type);
        if (this.ctdw == null) {
            this.ctdw = this.aac(this.apww);
        }
        if (this.ctdw != null) {
            this.ctdw.setActive(bl);
        }
    }

    private sfi aac(SFControlButton sFControlButton) {
        if (!(sFControlButton instanceof lfp)) {
            return null;
        }
        return new sfi(this.axfv, (lfp)sFControlButton, this.mya().awyx.bbug);
    }

    void aab(hry hry2, int n) {
        deh deh2 = hry2.cxl(this.apxe.mkl().aod());
        if (deh2 != null && deh2 == this.ctdm) {
            this.myb().aofs.aaa(this.apxc, hry2, n, this.ctdn, this.ctdo);
        } else {
            this.myb().aofs.aaa(this.apxc, hry2, n);
        }
    }

    private ddz[] aan(deh deh2) {
        if (deh2 == null) {
            return new ddz[0];
        }
        if (deh2 != this.ctdm) {
            return this.apxe.aae(deh2);
        }
        ddz[] ddzArray = deh2.fdg(this.ctdn);
        if (ddzArray == null) {
            return this.apxe.aae(deh2);
        }
        int[] nArray = new int[1 + ddzArray.length];
        nArray[0] = this.ctdn;
        for (int i = 0; i < ddzArray.length && i < this.ctdo.length; ++i) {
            nArray[1 + i] = ddzArray[i].fdd(this.ctdo[i]);
        }
        ddz[] ddzArray2 = deh2.adz(nArray);
        return ddzArray2 == null ? this.apxe.aae(deh2) : ddzArray2;
    }

    private int[] aaa(ddz[] ddzArray) {
        int[] nArray = new int[ddzArray.length];
        for (int i = 0; i < ddzArray.length; ++i) {
            nArray[i] = this.apxe.fld(ddzArray[i].ResourceType);
        }
        return nArray;
    }

    void fnw(int n) {
        if (this.ctdm == null) {
            return;
        }
        int n2 = this.ctdm.xfp();
        if (n2 <= 1) {
            return;
        }
        this.ctdn = ((this.ctdn + n) % n2 + n2) % n2;
        ddz[] ddzArray = this.ctdm.fdg(this.ctdn);
        this.ctdo = new int[ddzArray == null ? 0 : ddzArray.length];
        this.myc();
    }

    private void byx(boolean bl) {
        this.ctdp.bew(!bl);
        this.ctds.bew(!bl);
        this.ctdq.bew(!bl);
        this.ctdr.bew(!bl);
        this.ctdq.bga(!bl);
        this.ctdr.bga(!bl);
    }

    private void aao(deh deh2) {
        ddz[] ddzArray;
        int n = deh2 == null ? 1 : deh2.xfp();
        this.byx(n > 1);
        this.ctds.bdx((String)(n > 1 ? this.ctdn + 1 + " / " + n : ""));
        HashMap<Integer, sdy> hashMap = new HashMap<Integer, sdy>();
        ddz[] ddzArray2 = ddzArray = deh2 == null || deh2 != this.ctdm ? null : deh2.fdg(this.ctdn);
        if (ddzArray != null) {
            for (int i = 0; i < ddzArray.length && i < this.ctdo.length && i < 5; ++i) {
                int n2;
                int n3 = ddzArray[i].xfi();
                if (n3 <= 1) continue;
                int[] nArray = new int[n3];
                String[] stringArray = new String[n3];
                for (n2 = 0; n2 < n3; ++n2) {
                    nArray[n2] = ddzArray[i].fdd(n2);
                    hry hry2 = hry.cxk(nArray[n2]);
                    stringArray[n2] = hry2.miq().fjh() + " (" + this.apxe.fld(nArray[n2]) + ")";
                }
                n2 = this.ctdo[i];
                if (n2 < 0 || n2 >= n3) {
                    n2 = 0;
                }
                hashMap.put(nArray[n2], new sdy(i, nArray, stringArray, n2));
            }
        }
        this.apws.aaa(hashMap, this.ctdv);
    }

    void myd() {
        Object object;
        deh deh2;
        int n = (int)this.apgu.pvh().oub();
        this.apws.dat(n);
        this.apws.asxm.pwj();
        hry hry2 = (hry)apxh.prk();
        deh deh3 = deh2 = hry2 == null ? null : hry2.cxl(this.apxe.mkl().aod());
        if (deh2 == null) {
            object = "";
        } else {
            double d = this.apxe.aah(deh2);
            nlm nlm2 = new nlm(d *= (double)n);
            object = ((nlg)nlm2).fjh();
            if (d < 1.0) {
                object = String.format("%.2f", nle.aac(d, 2)) + " seconds";
            }
        }
        this.apwv.bdx((String)object);
    }

    List aae(hry hry2) {
        afm[] afmArray;
        ArrayList arrayList = ner.rzj();
        if (hry2 == null) {
            afmArray = new afm[]{};
        } else {
            afmArray = hry2.mjk();
            arrayList.add(new nhz("", ""));
            dex dex2 = (dex)SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(hry2.Type));
            if (dex2 != null) {
                nhz nhz2 = new nhz(nfb.bqen.fjh(), Float.toString(dex2.vkr));
                arrayList.add(nhz2);
                arrayList.add(new nhz("", ""));
            }
        }
        for (int i = 0; i < afmArray.length; ++i) {
            if (afmArray[i] == null) continue;
            int n = afmArray[i].getType();
            String string = SFAttributeTypes.adx(n);
            String string2 = n == 640 ? String.format("%.2f", Float.valueOf(Float.parseFloat(afmArray[i].toString()))) : afmArray[i].toString();
            if (this.apxg.contains(string)) continue;
            if (string.equals("Weapon Attack Time Multiplier")) {
                string = "Attack Speed";
            } else if (string.equals("Durability")) {
                string = "Base Durability";
            } else if (string.equals("Nourishment Duration")) {
                double d = ((Float)afmArray[i].anl()).doubleValue();
                nlm nlm2 = new nlm(d);
                string2 = ((nlg)nlm2).fjh();
            } else if (n == 416) {
                string2 = String.format("%.2f/s", Float.valueOf(((Float)afmArray[i].anl()).floatValue() / 30.0f * 1.25f));
            } else if (n == 464) {
                string2 = String.format("%.2f/s", Float.valueOf(((Float)afmArray[i].anl()).floatValue() / 30.0f * 1.875f));
            } else if (n == 448) {
                string2 = String.format("%.2f/s", Float.valueOf(((Float)afmArray[i].anl()).floatValue() / 200.0f * 2.5f));
            }
            arrayList.add(new nhz(string, string2));
        }
        return arrayList;
    }

    private boolean aaf(hry hry2) {
        return this.aag(hry2);
    }

    private boolean aag(hry hry2) {
        if (hry2 == null) {
            return false;
        }
        deh deh2 = hry2.cxl(this.apxe.mkl().aod());
        if (deh2 == null) {
            return false;
        }
        return !SFGamelogicInfo.sby().aak(deh2.iga(), SFResourceConstants.ucs, false) || SFGamelogicInfo.sby().adz(SFClientStateInfo.kaj().axs(), deh2.iga());
    }

    private boolean aah(hry hry2) {
        deh deh2 = hry2.cxl(this.apxe.mkl().aod());
        assert (deh2 != null);
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return true;
        }
        int n = dekArray.length;
        for (int i = 0; i < n; ++i) {
            hsa hsa2 = hsa.cxo(dekArray[i].SkillType);
            hsf hsf2 = this.myb().aofz.aag(hsa2);
            if (hsf2 == null) {
                return false;
            }
            if (!(hsf2.mkr() < dekArray[i].SkillLevel)) continue;
            return false;
        }
        return true;
    }

    private boolean aai(hry hry2) {
        if (hry2 == null) {
            return false;
        }
        deh deh2 = hry2.cxl(this.apxe.mkl().aod());
        assert (deh2 != null);
        if (deh2 == null) {
            return false;
        }
        dek[] dekArray = deh2.igb();
        if (dekArray == null) {
            return false;
        }
        boolean bl = false;
        int n = dekArray.length;
        for (int i = 0; i < n; ++i) {
            bl = dekArray[i].igg().contains("Mastery");
        }
        return bl;
    }

    int mye() {
        hry hry2 = (hry)apxh.prk();
        if (hry2 == null) {
            return 0;
        }
        int n = 0;
        deh deh2 = hry2.cxl(this.apxe.mkl().aod());
        if (deh2 != null && deh2 == this.ctdm && (this.ctdn != 0 || this.ybu())) {
            if (!this.apxe.aab(hry2)) {
                return 0;
            }
            if (deh2.igc() && !this.myb().aofs.agt(deh2.getResourceType())) {
                return 0;
            }
            ddz[] ddzArray = this.aan(deh2);
            int[] nArray = this.aaa(ddzArray);
            int n2 = Integer.MAX_VALUE;
            for (int i = 0; i < ddzArray.length; ++i) {
                if (SFGamelogicInfo.sby().adz(ddzArray[i].ResourceType, SFResourceConstants.urk)) {
                    if (nArray[i] >= ddzArray[i].gjm) continue;
                    return 0;
                }
                if (ddzArray[i].gjm <= 0) continue;
                n2 = Math.min(n2, nArray[i] / ddzArray[i].gjm);
            }
            return n2 == Integer.MAX_VALUE ? 0 : n2;
        }
        if (this.myb().aofs.aaa(this.apxe, hry2)) {
            ddz[] ddzArray = this.apxe.aae(deh2);
            int[] nArray = this.apxe.aaf(deh2);
            for (int i = 0; i < ddzArray.length; ++i) {
                if (SFGamelogicInfo.sby().adz(ddzArray[i].ResourceType, SFResourceConstants.urk)) continue;
                int n3 = (int)Math.floor(nArray[i] / ddzArray[i].gjm);
                if (n != 0 && n3 >= n) continue;
                n = n3;
            }
        }
        return n;
    }

    private boolean ybu() {
        for (int i = 0; i < this.ctdo.length; ++i) {
            if (this.ctdo[i] == 0) continue;
            return true;
        }
        return false;
    }

    List aaj(hry hry2) {
        Object object;
        ArrayList arrayList = ner.rzj();
        int n = this.apxe.mkl().aod();
        if (apxh == this.apwh) {
            object = String.format("%s Mastery", SFSkillConstants.bwq(n).getName());
            n = SFSkillConstants.aqr((String)object);
        }
        Object object2 = object = hry2 == null ? null : hry2.cxl(n);
        if (object != null) {
            String string;
            dek[] dekArray = ((deh)object).igb();
            if (dekArray != null) {
                int n2 = dekArray.length;
                for (int i = 0; i < n2; ++i) {
                    String string2 = hsa.cxo(dekArray[i].SkillType).miq().fjh();
                    nhz nhz2 = new nhz(string2, Float.toString(dekArray[i].SkillLevel));
                    arrayList.add(nhz2);
                }
            }
            if (SFGamelogicInfo.sby().aak(((deh)object).iga(), SFResourceConstants.ucs, false) && (string = SFResourceConstants.brt(((deh)object).iga())) != null) {
                nhz nhz3 = new nhz("Required Race:", string);
                arrayList.add(nhz3);
            }
        }
        return arrayList;
    }

    private void aav(hry hry2) {
        deh deh2 = this.aaw(hry2);
        if (deh2 == null || !deh2.igc() || this.apwo.pqo().length() == 0) {
            this.ctdl.bdx("");
            return;
        }
        boolean bl = SFClientStateInfo.kaj().agt(deh2.getResourceType());
        this.ctdl.aab(bl ? this.mya().awvw : this.mya().awvv);
        this.ctdl.bdx((bl ? nfb.cxnr : nfb.cxns).fjh());
    }

    private deh aaw(hry hry2) {
        if (hry2 == null) {
            return null;
        }
        int n = this.apxe.mkl().aod();
        if (apxh == this.apwh) {
            n = SFSkillConstants.aqr(String.format("%s Mastery", SFSkillConstants.bwq(n).getName()));
        }
        return hry2.cxl(n);
    }

    private boolean aaa(int n, hry hry2) {
        Object object;
        if (hry2 == null) {
            return false;
        }
        if (apxh == this.apwh) {
            object = String.format("%s Mastery", SFSkillConstants.bwq(n).getName());
            n = SFSkillConstants.aqr((String)object);
        }
        if ((object = dhc.aeb(n, hry2.Type)) == null) {
            return false;
        }
        return dhc.aae(this.apxe.mkl(), (deh)object);
    }

    private void bal(boolean bl) {
        this.apwy.pti().aaa(bl, this.apxs);
        this.apww.pti().aaa(bl, this.apxv);
        this.apxb.pti().aaa(bl, this.apwa);
        this.apwz.pti().aaa(bl, this.apxt);
        this.apxa.pti().aaa(bl, this.apxu);
        this.ctdq.pti().aaa(bl, this.ctdt);
        this.ctdr.pti().aaa(bl, this.ctdu);
        this.apgu.pvh().oua().aaa(bl, this.apxl);
        this.apwg.bavg.pbq().aaa(bl, this.apxn);
        this.apwh.bavg.pbq().aaa(bl, this.apxo);
        this.apwg.prj().aaa(bl, this.apxp);
        this.apwh.prj().aaa(bl, this.apxq);
        this.myb().aofs.ohs().aaa(bl, this.apxw);
        this.myb().aofz.aumq.mma().aaa(bl, this.apxx);
        this.apxe.mih().aaa(bl, this.apxy);
        this.aaa(bl, this.apxr, 27, SFKeyModifier.SetOfNone);
        this.myb().aofs.ohn().mma().aaa(bl, this.apxm);
    }
}

