// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ecy
implements evu {
    public final em ffv;
    public final String ffw;
    public final boolean ffx;
    public final boolean ffy;
    private bxp ffz = null;
    private boolean ffA = false;
    public boolean ffB = true;
    private String ffC;
    private SFPoint ffD = null;
    private SFChatHighlightLevel ffE = SFChatHighlightLevel.LEVEL_NONE;
    private String DisplayName;
    private String ffF;
    private byd ffG;
    private List hu = kvs.cgD();
    private List ffH = kvs.cgD();
    private List ffI = kvs.cgD();
    private boolean ffJ = false;

    ecy(em em2, SFPersistence sFPersistence) {
        this.ffv = em2;
        this.ffw = sFPersistence.persist("Identifier", "").toLowerCase().replaceAll(" ", "_");
        this.ffC = sFPersistence.persist("WindowID", "").toLowerCase();
        this.DisplayName = sFPersistence.persist("DisplayName", "");
        this.ffF = sFPersistence.persist("DefaultCommand", "");
        this.ffJ = sFPersistence.persist("Attached", false);
        if (this.ffw.isEmpty()) {
            throw new iyg("Invalid chat view persistence: No identifier");
        }
        if (this.DisplayName.isEmpty()) {
            throw new iyg("Invalid chat view persistence: No DisplayName");
        }
        if (this.ffF.isEmpty()) {
            throw new iyg("Invalid chat view persistence: No DefaultCommand");
        }
        if (this.ffw.equals("system")) {
            this.ffx = false;
            this.ffy = false;
        } else {
            this.ffx = true;
            this.ffy = true;
        }
    }

    ecy(em em2, String string, String string2, String string3, String string4, boolean bl2, boolean bl3) {
        this.ffv = em2;
        this.ffw = string.toLowerCase().replaceAll(" ", "_");
        this.ffF = string3;
        this.DisplayName = string4;
        this.ffx = bl2;
        this.ffy = bl3;
        this.ffC = string2.toLowerCase();
        assert (this.ffw != null);
        assert (this.ffF != null);
        assert (this.DisplayName != null);
        assert (this.ffC != null);
        assert (this.ffv != null);
    }

    void aAK() {
        if (this.ffJ && !this.aAO()) {
            this.gG(false);
        }
    }

    public String toString() {
        return "[View '" + this.ffw + "' WindowID '" + this.ffC + "' DefaultCommand '" + this.ffF + "' HighlightLevel " + (Object)((Object)this.ffE) + " Visible " + this.isVisible() + " Attached " + this.aAO();
    }

    void hR(String string) {
        avz avz2 = new avz(System.currentTimeMillis(), string, "System", "", SFChatConstants$ChatMessageTarget.CHATTARGET_USER, null, 0, null);
        avz2.blY = string;
        lew lew2 = new lew();
        lew2.kWr = SFChatHighlightLevel.LEVEL_NONE;
        this.a(false, avz2, lew2);
    }

    public void a(boolean bl2, avz avz2, lew lew2) {
        assert (lew2 != null);
        assert (avz2 != null);
        if (bl2 && !this.ffv.hj.nh(this.ffw)) {
            return;
        }
        this.ffH.add(new ihc(this, avz2, lew2));
        this.ffv.a(this);
    }

    public boolean isVisible() {
        return this.ffG != null;
    }

    public SFChatHighlightLevel aAL() {
        return this.ffE;
    }

    public String aAM() {
        return this.ffC;
    }

    public void kl(int n2) {
        if (!this.isVisible()) {
            return;
        }
        this.ffG.kl(n2);
    }

    void e(SFPersistence sFPersistence) {
        sFPersistence.persist("Identifier", this.ffw);
        sFPersistence.persist("WindowID", this.ffC);
        sFPersistence.persist("DisplayName", this.DisplayName);
        sFPersistence.persist("DefaultCommand", this.ffF);
        boolean bl2 = this.aAO();
        sFPersistence.persist("Attached", bl2);
    }

    private void a(SFChatHighlightLevel sFChatHighlightLevel) {
        assert (sFChatHighlightLevel != null);
        SFChatHighlightLevel sFChatHighlightLevel2 = this.ffv.hj.ne(this.ffw);
        if (sFChatHighlightLevel.ordinal() > sFChatHighlightLevel2.ordinal()) {
            sFChatHighlightLevel = sFChatHighlightLevel2;
        }
        if (this.aAO()) {
            sFChatHighlightLevel2 = this.ffv.hj.na(this.ffC);
            if (sFChatHighlightLevel.ordinal() > sFChatHighlightLevel2.ordinal()) {
                sFChatHighlightLevel = sFChatHighlightLevel2;
            }
        }
        if (this.isVisible()) {
            sFChatHighlightLevel = SFChatHighlightLevel.LEVEL_NONE;
        }
        if (sFChatHighlightLevel.ordinal() > this.ffE.ordinal() && !this.aAO() && this.ffv.hj.nd(this.ffw)) {
            this.gG(false);
        }
        if (this.isVisible()) {
            sFChatHighlightLevel = SFChatHighlightLevel.LEVEL_NONE;
        }
        this.ffE = sFChatHighlightLevel;
        if (this.aAO()) {
            this.ffv.v(this.ffC).d(this);
        }
    }

    public void t(SFPoint sFPoint) {
        this.ffD = sFPoint;
        this.ffv.a(this);
    }

    public void ju() {
        this.a(SFChatHighlightLevel.LEVEL_NONE);
        this.ffv.v(this.ffC).h(this);
    }

    void cY() {
        if (this.ffD != null) {
            this.ffA = true;
            this.aAN();
            this.ffC = this.ffv.cQ();
            this.gG(false);
            this.ffC = this.ffC.toLowerCase();
            this.ffv.v(this.ffC).N(this.ffD);
            this.ffD = null;
            this.ffA = false;
        }
        if (!this.ffH.isEmpty()) {
            if (!this.aAO() && this.ffv.hj.nc(this.ffw) && this.ffB) {
                this.gG(false);
            }
            int n2 = this.hu.size();
            int n3 = this.ffv.hj.nf(this.ffw);
            SFChatHighlightLevel sFChatHighlightLevel = null;
            for (ihc ihc2 : this.ffH) {
                ++n2;
                this.hu.add(ihc2);
                if (this.ffG != null) {
                    this.ffI.add(ihc2);
                }
                if (ihc2.iSe.kWr.ordinal() <= this.ffE.ordinal()) continue;
                sFChatHighlightLevel = ihc2.iSe.kWr;
            }
            if (n2 > n3) {
                for (int i2 = n2 - n3; i2 > 0; --i2) {
                    this.hu.remove(0);
                }
            }
            this.ffH.clear();
            if (sFChatHighlightLevel != null) {
                this.a(sFChatHighlightLevel);
            }
            if (this.ffG != null) {
                this.ffG.km(500);
            }
        }
        if (!this.ffI.isEmpty()) {
            for (ihc ihc3 : this.ffI) {
                this.a(ihc3);
            }
            this.ffI.clear();
        }
    }

    void a(ihc ihc2) {
        if (this.ffG == null) {
            return;
        }
        if (ihc2.bpL.bD != null && !ihc2.bpL.bD.equals("")) {
            this.ffG.a(ihc2.bpL.blY, em.a(ihc2.iSe.kWo, SFColorRGBA.BRIGHT_WHITE), ihc2.bpL.blX);
        }
    }

    public void gG(boolean bl2) {
        if (!this.ffv.hj.nh(this.ffw) && !this.ffA) {
            this.hu.clear();
        }
        this.ffv.v(this.ffC).a(this, bl2);
        this.ffv.v(this.ffC).d(this);
        this.ffv.c(this);
    }

    public void r(String string, int n2) {
        if (this.aAO()) {
            this.aAN();
        }
        this.ffC = string;
        this.ffv.v(this.ffC).a(this, true, n2);
        this.ffv.v(this.ffC).d(this);
        this.ffv.c(this);
    }

    public void aAN() {
        this.ffv.v(this.ffC).g(this);
        this.ffv.b(this);
    }

    public boolean aAO() {
        return this.ffv.v(this.ffC).rc(this.ffw) != null;
    }

    public String aAP() {
        return this.ffF;
    }

    public void aAQ() {
        if (this.aAO()) {
            this.aAN();
        }
    }

    @Override
    public eqi a(SFPoint sFPoint, SFSize sFSize) {
        this.ffG = new byd(this, sFPoint, sFSize);
        this.ffI.clear();
        this.ffI.addAll(this.hu);
        this.ffv.a(this);
        return this.ffG;
    }

    @Override
    public String zL() {
        return this.DisplayName;
    }

    public void l(eqi eqi2) {
        if (eqi2 == this.ffG) {
            this.ffG = null;
        }
    }

    public void aAR() {
        if (this.ffz == null) {
            this.ffz = new bxp(this);
        }
        this.ffz.hA(true);
    }

    public egc aAS() {
        fkr fkr2 = this.ffv.aK.byJ;
        SFSize sFSize = this.ffv.aK.byg.khf;
        SFPoint sFPoint = this.ffv.aK.e(this.ffv.aK.byg.khe, sFSize);
        egc egc2 = new egc(this.ffv.aK, (String)null, sFPoint, sFSize, fkr2, new et(this.ffv.aK.byg.khg, this.ffv.aK.byg.khh), new kfn(eab.eSq.a(new fsj(this.DisplayName))), new coz(this.ffz.dem), new pi(true), new kwl(true));
        kzw kzw2 = new kzw((hnf)this.ffv.aK, (String)null, SFPoint.ZERO, egc2.bWC(), this.ffv.aK.kEA, true, true, true, true, this.ffz.dem, eab.eVL.h());
        this.ffv.aK.byg.getClass();
        koo koo2 = new koo(this, kzw2, SFPoint.ZERO, 464);
        egc2.y(kzw2);
        kzw2.a(koo2);
        kzw2.a(koo2);
        return egc2;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }
}

