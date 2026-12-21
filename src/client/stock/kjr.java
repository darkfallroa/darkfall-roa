// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjr
extends lay {
    private ndk ayuc = new kjs(this);
    private ixk aqby;
    private kag ayud;
    private kag ayue;
    private kag ayuf;
    private kag ayug;
    private kag ayuh;
    private kag ayui;
    private kag ayuj;
    private kag ayuk;
    private kag ayul;
    SFGuiDarkfall anzq;

    public kjr(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.aqby = new ixk(sFGuiDarkfall, "clanwindow Tab panel", SFPoint.ZERO, sFSize.aav(new SFSize(24, 48)), sFGuiDarkfall.axco, false, false);
        sFGuiDarkfall.mfz().aofz.oct();
        this.pht();
        this.ayul = new kju(this, sFGuiDarkfall);
        this.aqby.aaa(this.ayul);
        this.aal(this.aqby);
        this.aqby.czy(0);
    }

    void eeq() {
        boolean bl = this.anzq.mfz().aofz.oal();
        if (!bl) {
            this.ypz();
            this.aqby.aab(this.ayul);
            this.aqby.aaa(this.ayul);
            this.aqby.czy(0);
            return;
        }
        if (this.ayud == null) {
            this.aqby.aab(this.ayul);
            this.pht();
            this.aqby.aaa(this.ayul);
            this.aqby.czy(0);
        }
    }

    private void ypz() {
        if (this.ayud != null) {
            this.aqby.aab(this.ayud);
            this.ayud = null;
        }
        if (this.ayue != null) {
            this.aqby.aab(this.ayue);
            this.ayue = null;
        }
        if (this.ayuf != null) {
            this.aqby.aab(this.ayuf);
            this.ayuf = null;
        }
        if (this.ayug != null) {
            this.aqby.aab(this.ayug);
            this.ayug = null;
        }
        if (this.ayuh != null) {
            this.aqby.aab(this.ayuh);
            this.ayuh = null;
        }
        if (this.ayui != null) {
            this.aqby.aab(this.ayui);
            this.ayui = null;
        }
        if (this.ayuk != null) {
            this.aqby.aab(this.ayuk);
            this.ayuk = null;
        }
        if (this.ayuj != null) {
            this.aqby.aab(this.ayuj);
            this.ayuj = null;
        }
    }

    private void pht() {
        EnumSet enumSet = this.anzq.mfz().aofz.obg();
        if (enumSet.contains((Object)SFClanRole.MEMBER)) {
            this.ayud = new kjv(this);
            this.aqby.aaa(this.ayud);
            this.ayue = new kjw(this);
            this.aqby.aaa(this.ayue);
            this.ayuf = new kjx(this);
            this.aqby.aaa(this.ayuf);
            this.ayug = new kjy(this);
            this.aqby.aaa(this.ayug);
        }
        if (enumSet.contains((Object)SFClanRole.AUDITOR)) {
            this.ayuh = new kjz(this);
            this.aqby.aaa(this.ayuh);
        }
        if (enumSet.contains((Object)SFClanRole.VIEW_DIPLOMACY)) {
            this.ayui = new kka(this);
            this.aqby.aaa(this.ayui);
            this.ayuk = new kkb(this);
            this.aqby.aaa(this.ayuk);
        }
        if (enumSet.contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            this.ayuj = new kjt(this);
            this.aqby.aaa(this.ayuj);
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

    @Override
    public boolean cww(int n) {
        this.aqby.oxr().ddz(n);
        return super.cww(n);
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        return super.aad(sFSize);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.aqby.aak(this.ovl());
    }

    @Override
    public void mps() {
        super.mps();
    }

    private void bal(boolean bl) {
        this.anzq.mfz().aofz.oef().aaa(bl, this.ayuc);
    }
}

