// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class jah {
    boolean amkw;
    protected final int aszj;
    protected final kvo aszk;
    protected final SFComponentText aszl;
    protected final SFComponentText aszm;
    protected kvo aswu;
    protected final SFComponentText aszn;
    protected final kvp cuxe;
    protected hry apyr;
    protected hsc aoly;
    private final ndk aszo = new jai(this);
    static final /* synthetic */ boolean aszp;
    final /* synthetic */ jaf aszq;

    public jah(jaf jaf2, int n, kwy kwy2, kwy kwy3) {
        this.aszq = jaf2;
        this.aszj = n;
        this.aszk = new kvo(jaf2.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        jaf2.aal(this.aszk);
        this.aszl = new SFComponentText(jaf2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy2, "");
        jaf2.aal(this.aszl);
        this.aszm = new SFComponentText(jaf2.axfv, null, SFPoint.ZERO, SFSize.btwg, kwy3, "");
        jaf2.aal(this.aszm);
        this.aszn = new SFComponentText(jaf2.axfv, null, SFPoint.ZERO, SFSize.btwg, jaf2.aszd.atac, "");
        jaf2.aal(this.aszn);
        this.cuxe = sfk.aaa((SFGuiDarkfall)jaf2.axfv, null, 22);
        this.cuxe.bew(true);
        jaf2.aal(this.cuxe);
        this.amkw = true;
    }

    public void dispose() {
        if (!aszp && !this.amkw) {
            throw new AssertionError();
        }
        if (this.aoly != null) {
            this.bdh(false);
            this.aoly = null;
        }
        this.aszn.ous();
        this.cuxe.ous();
        this.aszk.ous();
        this.aswu.ous();
        this.aszl.ous();
        this.aszm.ous();
        this.amkw = false;
    }

    private void bdh(boolean bl) {
        if (bl != this.aoly.mih().aaa(this.aszo)) {
            this.aoly.mih().aaa(bl, this.aszo);
        }
    }

    public final void aab(hry hry2, int n, int n2, int n3, int[] nArray, int n4, int n5) {
        if (!aszp && !this.amkw) {
            throw new AssertionError();
        }
        if (!aszp && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        if (!nle.aaj(hry2, this.apyr) || !nle.aaj(this.apyr, hry2)) {
            if (this.aoly != null) {
                this.bdh(false);
            }
            this.apyr = hry2;
            this.aoly = (hsc)hry2.aaa(null, SFGUID.DUMMY_GUID);
            this.aszl.bdx(hry2.miq().fjh());
            this.aszm.bdx(hry2.mir().fjh());
            if (this.aswu != null) {
                this.aswu.ous();
            }
            float f = 32.0f;
            SFSize sFSize = new SFSize((int)f, (int)f);
            this.aswu = new kvo((kbr)this.aszq.nri(), null, SFPoint.ZERO, sFSize, this.apyr.fja());
            if (this.apyr.fja().btxx.W > (int)f) {
                float f2 = f / (float)this.apyr.fja().btxx.W;
                float f3 = f / (float)this.apyr.fja().btxx.H;
                this.aswu.abi(f2, f3);
            }
            if (this instanceof jaj) {
                this.aswu.aag(nkh.btxu);
            }
            this.aszq.aal(this.aswu);
        }
        ndu ndu2 = SFColorRGBA.COLORSHIFT_NEUTRAL;
        ndu2 = new SFRectangle(n2, n3, n4, n5);
        this.aae((SFRectangle)ndu2);
        ((SFRectangle)ndu2).Y -= 2;
        this.aszk.aai((SFRectangle)ndu2);
        if (this instanceof jak) {
            this.aszk.aag(this.aszq.prk() == hry2 ? this.aszq.aszd.atad : jze.awqi);
            ((SFRectangle)ndu2).W = 0;
            for (int i = 0; i < nArray.length; ++i) {
                ((SFRectangle)ndu2).X += ((SFRectangle)ndu2).W - 6;
                ((SFRectangle)ndu2).Y -= 7;
                ((SFRectangle)ndu2).W = nArray[i];
                this.aaa(i, new SFRectangle((SFRectangle)ndu2));
            }
        } else {
            this.aszk.aag(this.aszq.prk() == hry2 ? jze.awqj : jze.awqj);
            ((SFRectangle)ndu2).W = 0;
            for (int i = 0; i < nArray.length; ++i) {
                ((SFRectangle)ndu2).X += ((SFRectangle)ndu2).W + 16;
                ((SFRectangle)ndu2).Y += 0;
                ((SFRectangle)ndu2).W = nArray[i];
                this.aaa(i, new SFRectangle((SFRectangle)ndu2));
            }
        }
    }

    protected final void abj(SFColorRGBA sFColorRGBA) {
        if (!aszp && !this.amkw) {
            throw new AssertionError();
        }
        this.aszk.abw(sFColorRGBA);
        this.aswu.abw(sFColorRGBA);
        this.aszl.abw(sFColorRGBA);
        this.aszm.abw(sFColorRGBA);
    }

    private String fpl(int n) {
        int n2 = SFSlayerConfig.getSlayerBuyKind(n);
        if (n2 == 4) {
            return "Owned";
        }
        if (n2 == 3 || n2 == 5) {
            return "All bought";
        }
        return "Not for sale";
    }

    protected final void aaa(hrv hrv2, SFRectangle sFRectangle) {
        SFFactionQuartermasterEntry sFFactionQuartermasterEntry = ijx.abk(this.aszq.nrj());
        if (sFFactionQuartermasterEntry != null) {
            SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow = ijx.aac(hrv2, this.aszq.nrj());
            int n = ijx.aaa(this.aszq.nrj(), SFManagerForCharacter.cvis);
            this.abj(sFFactionQuartermasterStockRow == null || n < sFFactionQuartermasterStockRow.MinRank || ijx.aaa(sFFactionQuartermasterEntry, this.aszq.nrj()) || ijx.aab(sFFactionQuartermasterStockRow) ? jaf.cuxd : SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.cuxe.bew(true);
            this.aszn.aai(sFRectangle);
            this.aszn.bdx(sFFactionQuartermasterStockRow == null ? "-" : nfb.cygy.aad(new nly(ijx.afz(sFFactionQuartermasterStockRow.aqwa))).fjh());
            return;
        }
        if (!SFSlayerConfig.isSoldForPoints(hrv2.aobs.Type)) {
            this.abj(SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.cuxe.bew(true);
            this.aszn.bdx(new nlv(hrv2.mid()).fjh());
            return;
        }
        int n = ijx.aaa(hrv2, this.aszq.nrj());
        int n2 = SFSlayerConfig.getSlayerBuyKind(hrv2.aobs.Type);
        boolean bl = SFSlayerConfig.isUnlockToken(n2);
        if (bl) {
            this.aszl.bdx(this.apyr.miq().fjh() + this.fpm(n2));
        }
        boolean bl2 = ijx.aab(hrv2, this.aszq.nrj()) > 0;
        this.abj(bl && (n <= 0 || bl2) ? jaf.cuxd : SFColorRGBA.COLORSHIFT_NEUTRAL);
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle);
        sFRectangle2.W -= 26;
        this.aszn.aai(sFRectangle2);
        this.aszn.bdx(n > 0 ? ijx.afz(n) : this.fpl(hrv2.aobs.Type));
        this.cuxe.ahl(sFRectangle.X + sFRectangle.W - 22, sfk.aaa((SFGuiDarkfall)this.aszq.axfv, this.aszn, 22));
        this.cuxe.bew(n <= 0);
    }

    private String fpm(int n) {
        int n2;
        if (n == 5) {
            return this.yjk();
        }
        if (n == 4) {
            int n3 = ijx.aaa(this.aszq.nrj(), SFManagerForCharacter.cvix);
            return (n3 & 1) != 0 ? "  (owned)" : "";
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            return "";
        }
        int n4 = sFSlayerConfig.getBuyableSlots();
        int n5 = Math.max(0, n4 - (n2 = ijx.aaa(this.aszq.nrj(), SFManagerForCharacter.cviw)));
        return n5 > 0 ? "  (" + n5 + " of " + n4 + " left)" : "  (all " + n4 + " bought)";
    }

    private String yjk() {
        int n;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            return "";
        }
        int n2 = sFSlayerConfig.getBuyableTalismanSlots();
        int n3 = Math.max(0, n2 - (n = ijx.aaa(this.aszq.nrj(), SFManagerForCharacter.cvja)));
        if (n3 <= 0) {
            return "  (all " + n2 + " bought)";
        }
        int n4 = sFSlayerConfig.getTalismanSlotLevel(n);
        int n5 = sFSlayerConfig.getLevelForXp(ijx.aaa(this.aszq.nrj(), SFManagerForCharacter.cvip));
        if (n5 < n4) {
            return "  (needs level " + n4 + ")";
        }
        return "  (" + n3 + " of " + n2 + " left)";
    }

    protected void aae(SFRectangle sFRectangle) {
        if (!aszp && !this.amkw) {
            throw new AssertionError();
        }
        if (!aszp && !nfe.ahn(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void aaa(int var1, SFRectangle var2);

    static {
        aszp = !jaf.class.desiredAssertionStatus();
    }
}

