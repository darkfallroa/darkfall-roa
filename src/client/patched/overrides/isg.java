// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public class isg
extends kay {
    private static final SFColorRGBA artz = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.7f);
    private static final SFColorRGBA ctwk = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private final huc arua;
    private final kvo arub;
    private final kyo aruc;
    private final kyo arud;
    private final ndk arue = new ish(this);
    final ndk ctwl = new isi(this);
    private final ndk aruf = new sba(this);
    boolean Initialized;
    private nkh ctwm;
    boolean ctwn;
    private SFColorRGBA ctwo;
    private int arug;
    private int aruh;
    private boolean ctwp = true;
    private String ctwq = "";
    private String ctwr = "";
    private static final nkh[] ctws = new nkh[]{new nkh(32, 32, "gui//mapindicator//mm_marker_clan_hamlet_alfar.dds"), new nkh(32, 32, "gui//mapindicator//mm_marker_clan_hamlet_human.dds"), new nkh(32, 32, "gui//mapindicator//mm_marker_clan_hamlet_wolf.dds")};
    private static final nkh[] ctwt = new nkh[]{new nkh(32, 32, "gui//mapindicator//mm_marker_clan_city_alfar.dds"), new nkh(32, 32, "gui//mapindicator//mm_marker_clan_city_human.dds"), new nkh(32, 32, "gui//mapindicator//mm_marker_clan_city_wolf.dds")};

    public isg(SFGuiDarkfall sFGuiDarkfall, String string, huc huc2, boolean bl) {
        super((kbr)((Object)sFGuiDarkfall), string, SFPoint.ZERO, SFSize.btwg);
        this.arua = huc2;
        this.arub = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, this.nku());
        this.aal(this.arub);
        this.arub.abw(artz);
        this.aruc = new kyo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, this.nkz(), "");
        this.aruc.aaa(bl ? SFComponent.ClipToParentEnum.INHERIT : SFComponent.ClipToParentEnum.OFF);
        this.aal((SFComponent)this.aruc);
        this.aruc.aaa(ctwk, ctwk);
        this.arud = new kyo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, this.nkz(), "");
        this.arud.aaa(bl ? SFComponent.ClipToParentEnum.INHERIT : SFComponent.ClipToParentEnum.OFF);
        this.aal((SFComponent)this.arud);
        this.arud.aaa(ctwk, ctwk);
    }

    public final void nkn() {
        boolean bl = this.nky().njc();
        this.aruc.aaa(bl ? SFComponent.ClipToParentEnum.INHERIT : SFComponent.ClipToParentEnum.OFF);
        this.arud.aaa(bl ? SFComponent.ClipToParentEnum.INHERIT : SFComponent.ClipToParentEnum.OFF);
    }

    public final void nko() {
        this.nks();
    }

    public final void nkp() {
        this.nkv();
    }

    final void uvg() {
        this.nkv();
    }

    public final void bcr(boolean bl) {
        this.ctwp = !bl;
        boolean bl2 = !bl && !this.ygf();
        this.aruc.bew(!bl2);
        this.arud.bew(!bl2 || this.ctwr.length() == 0);
        this.ygg();
    }

    private boolean ygf() {
        kay kay2 = this.ovj();
        return kay2 instanceof irm && ((irm)kay2).yga();
    }

    private void ygg() {
        if (this.Initialized && this.ovj() instanceof irm) {
            ((irm)this.ovj()).ygc();
        }
    }

    public final boolean ygh() {
        return this.ctwp && this.ctwq.length() > 0;
    }

    public final String ygi() {
        return this.ctwq;
    }

    public final String ygj() {
        return this.ctwr;
    }

    public final huc ygk() {
        return this.arua;
    }

    public final SFColorRGBA ygl() {
        if (this.ctwo != null) {
            return this.ctwo;
        }
        if (this.ctwn) {
            return sfh.aaa((SFColorRGBA)SFColorRGBA.COLORSHIFT_NEUTRAL, (nde)this.axfv.axkj);
        }
        return null;
    }

    public final SFRectangle ygm() {
        return new SFRectangle(this.ovn() + this.arub.ovn(), this.ovo() + this.arub.ovo(), this.arub.ovt(), this.arub.ovu());
    }

    final void aar(nkh nkh2) {
        if (nkh2 == this.ctwm) {
            return;
        }
        this.ctwm = nkh2;
        if (this.Initialized) {
            this.nks();
        }
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.nks();
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.ctwn = false;
        super.cne();
        this.Initialized = false;
    }

    protected void nkq() {
        assert (this.Initialized);
        this.nks();
    }

    protected void nkr() {
        assert (this.Initialized);
        this.nkv();
    }

    private final void nks() {
        int n;
        int n2;
        nkh nkh2 = this.nku();
        SFSize sFSize = nkh2.btxx;
        kyp kyp2 = this.nkz();
        kbp kbp2 = kyp2.batz;
        Object object = this.arua.azj(this.arua.mnl().fjh());
        nlg nlg2 = this.arua.mnm();
        boolean bl = nlg2 != null && nlg2.fjh().length() > 0;
        String string = this.arua.mnv();
        if (string != null && string.isEmpty()) {
            string = null;
        }
        int n3 = bl ? 2 : 0;
        SFSize sFSize2 = SFJNIUtils.bvkt.getSinglelineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, (String)object);
        if (!bl && string != null) {
            object = (String)object + " (" + string + ")";
            sFSize2 = SFJNIUtils.bvkt.getSinglelineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, (String)object);
        }
        int n4 = sFSize2.H + kyp2.bauf.H + 2;
        SFSize sFSize3 = SFSize.btwg;
        int n5 = 0;
        String string2 = "";
        if (bl) {
            string2 = nlg2.fjh();
            sFSize3 = SFJNIUtils.bvkt.getSinglelineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, string2);
            n5 = sFSize3.H + kyp2.bauf.H + 2;
        }
        this.ctwq = object;
        this.ctwr = bl ? string2 : "";
        int n6 = Math.max(sFSize2.W, sFSize3.W);
        this.arug = n6 + kyp2.bauf.W + 2;
        this.aruh = n4 + n3 + n5;
        boolean bl2 = this.ygf();
        int n7 = n2 = bl2 ? sFSize.W : Math.max(sFSize.W, this.arug);
        if (bl2) {
            n = sFSize.H;
        } else {
            int n8 = sFSize.H;
            Objects.requireNonNull(this.nkw().annr);
            n = n8 + -2 + this.aruh;
        }
        int n9 = n;
        this.ahm(n2, n9);
        this.arub.aaj((n2 - sFSize.W) / 2, 0, sFSize.W, sFSize.H);
        this.arub.aag(nkh2);
        this.arub.ats(this.arua.mns());
        this.arub.aal(this.arua.mnt());
        this.ygn();
        int n10 = n9 - this.aruh;
        this.aruc.aaj(0, n9 - this.aruh, n2, this.aruh);
        if (bl) {
            this.aruc.bdy((String)object);
            this.arud.bew(false);
            this.arud.aaj(0, n10 + n4 + n3, n2, n5);
            this.arud.bdy(string2);
        } else {
            this.aruc.bdy((String)object);
            this.arud.bew(true);
            this.arud.bdy("");
            this.arud.aaj(0, n10 + n4 + n3, n2, 0);
        }
        if (bl2) {
            this.aruc.bew(true);
            this.arud.bew(true);
        }
        this.nkv();
        this.ygg();
    }

    public void aaa(boolean bl, SFColorRGBA sFColorRGBA) {
        this.ctwo = bl ? sFColorRGBA : null;
        this.ygo();
    }

    public final void bzg(boolean bl) {
        if (bl == this.ctwn) {
            return;
        }
        this.ctwn = bl;
        this.ygn();
        this.ygo();
        if (bl) {
            this.axfv.axkj.aag(this.ctwl);
        }
    }

    void ygn() {
        SFColorRGBA sFColorRGBA = this.nkt();
        this.arub.abw(this.ctwn ? sfh.aaa((SFColorRGBA)sFColorRGBA, (nde)this.axfv.axkj) : sFColorRGBA);
    }

    void ygo() {
        SFColorRGBA sFColorRGBA = this.ctwo != null ? this.ctwo : (this.ctwn ? sfh.aaa((SFColorRGBA)ctwk, (nde)this.axfv.axkj) : ctwk);
        this.aruc.aaa(sFColorRGBA, sFColorRGBA);
        this.arud.aaa(sFColorRGBA, sFColorRGBA);
    }

    private SFColorRGBA nkt() {
        if (this.arua.xwc()) {
            return this.arua.flj(230);
        }
        return artz;
    }

    private nkh ygp() {
        nkh[] nkhArray;
        int n = this.arua.aonn.Type;
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uon)) {
            nkhArray = ctws;
        } else if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uom)) {
            nkhArray = ctwt;
        } else {
            return null;
        }
        SFRaceAlliance sFRaceAlliance = this.arua.eae();
        if (sFRaceAlliance == null) {
            return null;
        }
        switch (sbb.ctww[sFRaceAlliance.ordinal()]) {
            case 1: {
                return nkhArray[0];
            }
            case 2: {
                return nkhArray[1];
            }
            case 3: {
                return nkhArray[2];
            }
        }
        return null;
    }

    private nkh nku() {
        if (this.arua.xwc()) {
            return huc.crqf;
        }
        nkh nkh2 = this.ygp();
        if (nkh2 != null) {
            return nkh2;
        }
        if (this.ctwm != null) {
            return this.ctwm;
        }
        if (this.arua.chak != null) {
            return this.arua.chak;
        }
        return this.arua.aonn.fja();
    }

    private void nkv() {
        boolean bl;
        SFVector2 sFVector2 = this.arua.mnr();
        SFPoint sFPoint = this.nky().aak(sFVector2);
        int n = this.ovt();
        SFSize sFSize = this.nku().btxx;
        int n2 = sFPoint.X - n / 2;
        int n3 = sFPoint.Y - sFSize.H / 2;
        if (this.arua.aonn.Type == SFResourceConstants.cebo || this.arua.aonn.Type == SFResourceConstants.cebp) {
            bl = this.arua.aonn.Type == SFResourceConstants.cebo;
            int n4 = bl ? SFResourceConstants.cebp : SFResourceConstants.cebo;
            boolean bl2 = this.nky().aab(n4, sFVector2);
            n3 -= sFSize.H / 2 + 2;
            if (bl2) {
                int n5 = sFSize.W / 4 + 1;
                n2 += bl ? -n5 : n5;
            }
        }
        bl = this.ovn() != n2 || this.ovo() != n3;
        this.ahl(n2, n3);
        if (bl) {
            this.ygg();
        }
    }

    protected final SFGuiDarkfall nkw() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall nkx() {
        return this.nkw().mfz();
    }

    protected final irm nky() {
        return (irm)this.ovj();
    }

    private kyp nkz() {
        int n = this.arua.aonn.Type;
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uox)) {
            return this.nkw().awve;
        }
        if (n == SFResourceConstants.upc) {
            return this.nkw().awvd;
        }
        return this.nkw().awvb;
    }

    private void bal(boolean bl) {
        this.arua.mnj().aaa(bl, (ndm)this.arue);
        this.arua.mnk().aaa(bl, (ndm)this.aruf);
    }
}

