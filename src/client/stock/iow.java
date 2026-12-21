// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iow
extends kay
implements jzw {
    private final kau arij = new kau(null);
    public final kvo arik;
    private final boolean aril;
    private final nkh arim;
    protected final SFComponentText arin;
    private boolean Initialized;
    private int ResourceType = 0;

    protected iow(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, SFRectangle sFRectangle, boolean bl, int n) {
        this(sFGuiDarkfall, string, sFPoint, sFSize == null ? iow.aab(n, sFRectangle.getSize()) : sFSize, nkh2, sFRectangle, bl, true);
        this.ResourceType = n;
    }

    private iow(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, SFRectangle sFRectangle, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        assert (bl2);
        assert (sFSize != null);
        this.aril = bl;
        this.arim = nkh2;
        this.arik = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, nkh2);
        iow.aaa(this.arik, sFRectangle, sFSize);
        this.aal(this.arik);
        this.arin = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.nfr(), "");
        this.aal(this.arin);
    }

    public final void abf(SFColorRGBA sFColorRGBA) {
        this.arik.abw(sFColorRGBA);
    }

    public static final boolean foi(int n) {
        return n > 0 && SFGamelogicInfo.sby().adz(n, SFResourceConstants.utb);
    }

    public static final SFSize aab(int n, SFSize sFSize) {
        if (!iow.foi(n)) {
            return sFSize;
        }
        int n2 = 64;
        if (sFSize == null || sFSize.W <= 0 || sFSize.H <= 0 || sFSize.W <= 64 && sFSize.H <= 64) {
            return sFSize;
        }
        float f = Math.min(64.0f / (float)sFSize.W, 64.0f / (float)sFSize.H);
        return new SFSize(Math.max(1, Math.round((float)sFSize.W * f)), Math.max(1, Math.round((float)sFSize.H * f)));
    }

    public static final void aaa(kvo kvo2, SFRectangle sFRectangle, SFSize sFSize) {
        nkh nkh2 = kvo2.pph();
        assert (sFRectangle.X >= 0 && sFRectangle.X <= nkh2.btxx.W);
        assert (sFRectangle.Y >= 0 && sFRectangle.Y <= nkh2.btxx.H);
        float f = (float)sFSize.W / (float)sFRectangle.W;
        float f2 = (float)sFSize.H / (float)sFRectangle.H;
        float f3 = Math.min(f, f2);
        f3 = Math.min(f3, 1.0f);
        int n = (int)((float)sFRectangle.X * f3);
        int n2 = (int)((float)sFRectangle.Y * f3);
        int n3 = (int)((float)sFRectangle.W * f3);
        int n4 = (int)((float)sFRectangle.H * f3);
        int n5 = (sFSize.W - n3) / 2;
        int n6 = (sFSize.H - n4) / 2;
        kvo2.aaj(-(n -= n5), -(n2 -= n6), n3 += sFRectangle.X, n4 += sFRectangle.Y);
        kvo2.abi(f3, f3);
    }

    @Override
    public final void lyn() {
        assert (this.aril);
        assert (this.Initialized);
        this.nfm();
        this.nfu();
    }

    @Override
    public final void lyo() {
        assert (this.aril);
        assert (this.Initialized);
        this.nfu();
        this.ovj().oxs();
    }

    @Override
    public final boolean aaa(kay kay2, boolean bl) {
        assert (this.aril);
        assert (this.Initialized);
        return this.aab(kay2, bl);
    }

    @Override
    public final void lyp() {
        assert (this.aril);
        assert (this.Initialized);
        this.nfn();
    }

    public final boolean nfl() {
        return this.nfo();
    }

    public final void adm(List list) {
        this.adl(list);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.nfu();
        this.mrg();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (!this.axfv.paf()) {
            this.ovx();
            if (this.aril && this.nfl()) {
                this.nfs().anuw.aaa(this, this.axfv.ozi());
            }
        }
    }

    @Override
    public void lyr() {
        super.lyr();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        this.ovx();
        LinkedList linkedList = new LinkedList();
        this.adl(linkedList);
        this.axfv.aaa(this.arim, linkedList);
        if (this.yeb()) {
            this.axfv.aad(new rzu(this));
        }
    }

    protected boolean yeb() {
        return false;
    }

    @Override
    public void mug() {
        assert (this.Initialized);
        this.nfu();
    }

    @Override
    public void muh() {
        assert (this.Initialized);
        this.nfu();
    }

    @Override
    public boolean agi(int n, int n2) {
        assert (this.Initialized);
        if (!super.agi(n, n2)) {
            return false;
        }
        return n >= this.arik.ovn() && n < this.arik.ovn() + this.arik.ovt() && n2 >= this.arik.ovo() && n2 < this.arik.ovo() + this.arik.ovu();
    }

    protected void nfm() {
    }

    protected boolean aab(kay kay2, boolean bl) {
        assert (this.aril);
        assert (this.Initialized);
        assert (nfe.ahn(kay2));
        assert (nfe.bpc(bl));
        return true;
    }

    protected void nfn() {
        this.nfu();
    }

    protected boolean nfo() {
        return true;
    }

    protected void adl(List list) {
    }

    protected nlg nfp() {
        return null;
    }

    protected void mrg() {
        nlg nlg2 = this.nfp();
        String string = nlg2 == null ? "" : nlg2.fjh();
        kwy kwy2 = this.cpu(string);
        if (this.arin.pqp() != kwy2) {
            if (this.arin.ouu()) {
                this.arin.aab(kwy2);
            } else {
                kwy2 = this.arin.pqp();
            }
        }
        this.arin.bdx(string);
        int n = string.length() == 0 ? 0 : this.axfv.aaa(kwy2.bapz, string, true, this.ovt(), true);
        int n2 = iow.aab((int)this.ResourceType, (SFSize)this.arim.btxx).H;
        this.ddx(n2 + n);
        this.arin.ahl(0, n2);
        this.arin.ahm(this.ovt(), n);
    }

    protected final SFRectangle nfq() {
        return this.arin.ovv();
    }

    private kwy nfr() {
        return this.nfs().awzf;
    }

    private kwy cpu(String string) {
        kwy kwy2 = this.nfr();
        int n = this.ovt();
        for (String string2 : string.trim().split(" +")) {
            if (string2.length() <= 0 || this.axfv.aaa((kbp)kwy2.bapz, (String)string2).W <= n) continue;
            return this.nfs().cwfc;
        }
        return kwy2;
    }

    protected final SFGuiDarkfall nfs() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nft() {
        return this.nfs().mfz();
    }

    protected final void nfu() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.nfl()) {
            if (this.nfs().anuw.otu() && this.nfs().anuw.otn() == this) {
                if (!this.nfs().anuw.oto()) {
                    sFColorRGBA = sFColorRGBA.newShiftedBy(this.nfs().annr.amrb);
                }
            } else if (this.own()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.nfs().awtk.awkl);
            }
        } else {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.nfs().awtk.awkj);
        }
        this.arij.abn(sFColorRGBA);
    }

    private void bal(boolean bl) {
        this.arij.aaa(bl, this.arik);
    }
}

