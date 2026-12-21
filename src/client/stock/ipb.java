// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class ipb
extends kay
implements jzv,
jzw {
    private kvo arjc;
    private final SFComponentText arjd;
    private final SFComponentText arje;
    private final SFGuiDarkfall arjf;
    private int ResourceType = -1;
    private final ioy arjg;
    private int arjh = 0;
    private int arji = 0;

    public ipb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ioy ioy2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.arjg = ioy2;
        this.arjf = sFGuiDarkfall;
        this.arjd = new SFComponentText(this.axfv, null, SFPoint.ZERO, this.ovl(), this.arjf.awvm, "");
        this.arje = new SFComponentText(this.axfv, null, SFPoint.ZERO, this.ovl(), this.arjf.awvo, "");
        this.aal(this.arjd);
        this.aal(this.arje);
    }

    public void aai(int n) {
        ngx ngx2;
        if (this.ResourceType == n) {
            return;
        }
        this.ResourceType = n;
        if (this.arjc != null) {
            this.arjc.ous();
            this.arjc = null;
        }
        if ((ngx2 = SFGamelogicInfo.sby().dxj(this.ResourceType)) == null || !(ngx2 instanceof njb)) {
            this.ResourceType = -1;
            this.nfy();
            return;
        }
        njb njb2 = (njb)ngx2;
        hry hry2 = hry.cxk(this.ResourceType);
        if (hry2 == null) {
            this.ResourceType = -1;
            this.nfy();
            return;
        }
        nkh nkh2 = hry2.fja();
        this.arjc = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), hry2.fja());
        SFVector2 sFVector2 = new SFVector2((float)this.ovl().W / (float)nkh2.btxx.W, (float)this.ovl().H / (float)nkh2.btxx.H);
        this.arjc.aal(sFVector2);
        this.aal(this.arjc);
        this.arjc.ovy();
        this.nfy();
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    private boolean nfx() {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (njb2 == null) {
            return true;
        }
        return this.arjg.czi(this.getResourceType()) + this.arjg.czj(this.getResourceType()) == 0;
    }

    void nfy() {
        int n;
        int n2;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (njb2 == null) {
            this.arje.bdx("");
            this.arjd.bdx("");
            return;
        }
        if (njb2.fnz()) {
            n2 = 20;
            n = 10;
        } else {
            n2 = 5;
            n = 1;
        }
        this.arjh = this.arjg.czi(this.getResourceType());
        if (this.arjh < n2) {
            this.arje.aab(this.arjf.awvp);
        } else {
            this.arje.aab(this.arjf.awvo);
        }
        this.arje.bdx("" + this.arjh);
        if (!njb2.ftx()) {
            this.arjd.bdx("");
            return;
        }
        this.arji = this.arjg.czj(this.getResourceType());
        if (this.arji < n) {
            this.arjd.aab(this.arjf.awvn);
        } else {
            this.arjd.aab(this.arjf.awvm);
        }
        this.arjd.bdx("" + this.arji);
        this.nfz();
        this.arjd.ovx();
        this.arje.ovx();
    }

    public final boolean aae(ipi ipi2, boolean bl) {
        if (bl) {
            return true;
        }
        this.aai(ipi2.nga().Type);
        return false;
    }

    public final boolean aaa(ipb ipb2, boolean bl) {
        if (bl) {
            return true;
        }
        int n = this.ResourceType;
        int n2 = ipb2.getResourceType();
        this.aai(n2);
        ipb2.aai(n);
        return false;
    }

    private void nfz() {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.arjf.anuw.otu() && this.arjf.anuw.otn() == this) {
            if (!this.arjf.anuw.oto()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.arjf.annr.amrb);
            }
        } else if (this.own()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.arjf.awtk.awkl);
        } else if (this.nfx()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.arjf.awtk.awkj);
        }
        if (this.arjc != null) {
            this.arjc.abw(sFColorRGBA);
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.nfz();
    }

    @Override
    public void muh() {
        super.muh();
        this.nfz();
    }

    @Override
    public void lzu() {
        hry hry2;
        super.lzu();
        if (this.ResourceType != -1 && (hry2 = hry.cxk(this.ResourceType)) != null) {
            ArrayList arrayList = ner.rzj();
            this.arjf.aaa(null, hry2, (List)arrayList);
            kdu kdu2 = hry2.mjb() ? new kdu(this.arjf.axay, "Quantity: " + this.arji + " / " + this.arjh) : new kdu(this.arjf.axay, "Quantity: " + this.arjh);
            arrayList.add(kdu2);
            this.arjf.aaa(hry2.fja(), arrayList);
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.ResourceType != -1 && !this.axfv.paf()) {
            this.arjf.anuw.aaa(this, this.arjf.ozi());
        }
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof ipi || sFComponent instanceof ipb;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void lyn() {
        this.nfz();
    }

    @Override
    public void lyp() {
        this.nfz();
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (kay2 instanceof ipb) {
            return ((ipb)kay2).aaa(this, bl);
        }
        if (kay2 instanceof kom) {
            if (bl) {
                return true;
            }
            this.aai(-1);
            return false;
        }
        return false;
    }

    @Override
    public void lyo() {
        this.nfz();
    }
}

