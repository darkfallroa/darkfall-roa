// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentClanManagement;
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kny
extends kgd {
    private static final int azit = 34;
    private static final SFColorRGBA cgct = sjj.cwck;
    private static final SFColorRGBA cgcu = new SFColorRGBA(new Color(255, 244, 214));
    private final SFGuiDarkfall aziu;
    lfp cgcv;
    lfp cgcw;
    lfp aziw;
    lfp cgcx;
    lfp azix;
    private kvo cgcy;
    private kvo cgcz;
    private kvo cgda;
    private kvo cgdb;
    private kvo cgdc;
    private SFComponentClanRoster cgdd;
    private SFComponentClanManagement cgde;
    private klo aziz;
    private qob cgdf;
    private kvc azja;
    private final ndk cgdg = new knz(this);
    private final ndk cgdh = new koa(this);
    private final ndk azjc = new kob(this);
    private final ndk cgdi = new qnc(this);
    private final ndk azjd = new qnd(this);

    public kny(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aziu = sFGuiDarkfall;
        SFManagerForCharacter sFManagerForCharacter = sFGuiDarkfall.mfz().aofz;
        EnumSet enumSet = sFManagerForCharacter.obg();
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(sFManagerForCharacter.obd());
        boolean bl = enumSet.contains((Object)SFClanRole.PERSONNEL_AUDITING);
        boolean bl2 = sFClanAccessLevelType != null && sFClanAccessLevelType.canSeeClanControlsBannedPlayers();
        boolean bl3 = enumSet.contains((Object)SFClanRole.AUDITOR) || enumSet.contains((Object)SFClanRole.DIRECTOR);
        boolean bl4 = enumSet.contains((Object)SFClanRole.DIRECTOR);
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34);
        int n = 8;
        this.cgcy = this.ejv(n);
        this.cgcv = this.aax(nfb.cgny.fjh(), n);
        n += 124;
        this.cgdd = new SFComponentClanRoster(sFGuiDarkfall, "roster", sFSize2);
        this.aal(this.cgdd);
        this.cgdd.ahl(0, 34);
        if (bl) {
            this.cgcz = this.ejv(n);
            this.cgcw = this.aax(nfb.brzx.fjh(), n);
            n += 124;
            this.cgde = new SFComponentClanManagement(sFGuiDarkfall, "applications", sFSize2);
            this.aal(this.cgde);
            this.cgde.ahl(0, 34);
            this.cgde.bew(true);
        }
        if (bl2) {
            this.cgda = this.ejv(n);
            this.aziw = this.aax(nfb.bsfi.fjh(), n);
            n += 124;
            this.aziz = new klo(sFGuiDarkfall, "banned", sFSize2);
            this.aal(this.aziz);
            this.aziz.ahl(0, 34);
            this.aziz.bew(true);
        }
        if (bl3) {
            this.cgdc = this.ejv(n);
            this.azix = this.aax(nfb.cgoa.fjh(), n);
            n += 124;
            this.azja = new kvc(sFGuiDarkfall, "role management", sFSize2);
            this.aal(this.azja);
            this.azja.ahl(0, 34);
            this.azja.bew(true);
        }
        if (bl4) {
            this.cgdb = this.ejv(n);
            this.cgcx = this.aax(nfb.cgnz.fjh(), n);
            n += 124;
            this.cgdf = new qob(sFGuiDarkfall, "rank permissions", sFSize2);
            this.aal(this.cgdf);
            this.cgdf.ahl(0, 34);
            this.cgdf.bew(true);
        }
        this.cgdd.aaa(this);
        this.aaa(this.cgcv);
    }

    private kvo ejv(int n) {
        kvo kvo2 = new kvo((kbr)this.aziu, null, new SFPoint(n, 4), new SFSize(116, 26), this.aziu.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(cgct);
        kvo2.bew(true);
        return kvo2;
    }

    private lfp aax(String string, int n) {
        lfp lfp2 = new lfp((kbr)this.aziu, null, new SFPoint(n, 4), new SFSize(116, 26), SFControlButton$Mode.Click, this.aziu.awyx, string);
        this.aal(lfp2);
        return lfp2;
    }

    void aaa(lfp lfp2) {
        boolean bl;
        boolean bl2 = lfp2 == this.cgcv && this.cgdd != null && this.cgdd.ovr();
        boolean bl3 = lfp2 == this.cgcw && this.cgde != null && this.cgde.ovr();
        boolean bl4 = bl = lfp2 == this.aziw && this.aziz != null && this.aziz.ovr();
        if (this.cgdd != null) {
            this.cgdd.bew(lfp2 != this.cgcv);
        }
        if (this.cgde != null) {
            this.cgde.bew(lfp2 != this.cgcw);
        }
        if (this.aziz != null) {
            this.aziz.bew(lfp2 != this.aziw);
        }
        if (this.cgdf != null) {
            this.cgdf.bew(lfp2 != this.cgcx);
        }
        if (this.azja != null) {
            this.azja.bew(lfp2 != this.azix);
        }
        if (this.cgcv != null) {
            this.cgcv.bga(false);
        }
        if (this.cgcw != null) {
            this.cgcw.bga(false);
        }
        if (this.aziw != null) {
            this.aziw.bga(false);
        }
        if (this.cgcx != null) {
            this.cgcx.bga(false);
        }
        if (this.azix != null) {
            this.azix.bga(false);
        }
        this.aaa(this.cgcy, this.cgcv, lfp2);
        this.aaa(this.cgcz, this.cgcw, lfp2);
        this.aaa(this.cgda, this.aziw, lfp2);
        this.aaa(this.cgdb, this.cgcx, lfp2);
        this.aaa(this.cgdc, this.azix, lfp2);
        if (bl2) {
            this.cgdd.vck();
        }
        if (bl3) {
            this.cgde.vck();
        }
        if (bl) {
            this.aziz.vck();
        }
    }

    private void aaa(kvo kvo2, lfp lfp2, lfp lfp3) {
        if (kvo2 == null || lfp2 == null) {
            return;
        }
        boolean bl = lfp2 == lfp3;
        kvo2.bew(true);
        sjj.aaa(lfp2, bl);
    }

    public void vcz() {
        if (this.cgcw != null) {
            this.aaa(this.cgcw);
        }
    }

    public void vda() {
        if (this.aziw != null) {
            this.aaa(this.aziw);
        }
    }

    public void bqi(SFGUID sFGUID) {
        if (this.azix == null || this.azja == null) {
            return;
        }
        this.aaa(this.azix);
        this.azja.bqj(sFGUID);
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.aziu.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.aziu.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        if (this.cgdd != null) {
            this.cgdd.aak(sFSize2);
        }
        if (this.cgde != null) {
            this.cgde.aak(sFSize2);
        }
        if (this.aziz != null) {
            this.aziz.aak(sFSize2);
        }
        if (this.cgdf != null) {
            this.cgdf.aak(sFSize2);
        }
        if (this.azja != null) {
            this.azja.aak(sFSize2);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private void bal(boolean bl) {
        if (this.cgcv != null) {
            this.cgcv.pti().aaa(bl, this.cgdg);
        }
        if (this.cgcw != null) {
            this.cgcw.pti().aaa(bl, this.cgdh);
        }
        if (this.aziw != null) {
            this.aziw.pti().aaa(bl, this.azjc);
        }
        if (this.cgcx != null) {
            this.cgcx.pti().aaa(bl, this.cgdi);
        }
        if (this.azix != null) {
            this.azix.pti().aaa(bl, this.azjd);
        }
    }
}

