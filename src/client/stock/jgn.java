// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgn
extends hpd {
    public jhm attq;
    private final ndk attr = new jgo(this);
    public jek atts;
    private kay attt;
    private String attu;
    public SFMarketConstants attv = new SFMarketConstants();
    private amh attw = new amh();

    protected final SFGuiDarkfall nvr() {
        return this.amlx;
    }

    public jgn(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "MARKETGLOBALWINDOW", 212, null);
    }

    @Override
    protected hus mfr() {
        if (!this.amlx.mfz().aoft.omm()) {
            return null;
        }
        SFSize sFSize = new SFSize(1200, 840);
        SFPoint sFPoint = this.amlx.aae(new SFPoint((SFDarkfallConfig.bpja - sFSize.W) / 2, (SFDarkfallConfig.bpjb - sFSize.H) / 2), sFSize);
        hus hus2 = new hus(this.amlx, null, sFPoint, sFSize, this.amlx.anoz, new hvc(nfb.brmf), new kec(this.attr), new hvd(false));
        this.atts = new jek(this.amlx, null, SFPoint.ZERO, sFSize, this.attr);
        hus2.aaz(this.atts);
        return hus2;
    }

    @Override
    protected void bax(boolean bl) {
        if (bl) {
            this.attq = new jhm(this.amlx);
        } else {
            this.amlx.mfz().aoft.olp();
        }
        super.bax(bl);
    }

    public final void nvs() {
        if (this.nvr().anto.mfm()) {
            this.nvr().anto.mfp();
        }
        if (this.attq != null) {
            this.attq.mfp();
            this.attq = null;
        }
        this.mfp();
    }

    public final void aab(kay kay2) {
        jgg jgg2;
        if (kay2 instanceof jep && (jgg2 = (jep)kay2) != null) {
            if (this.attt != null) {
                if (this.attt instanceof jep) {
                    ((jep)this.attt).bdm(false);
                } else if (this.attt instanceof jer) {
                    ((jer)this.attt).bdm(false);
                }
            }
            ((jep)jgg2).bdm(true);
            this.attt = kay2;
            this.attu = ((jep)this.attt).nue();
        }
        if (kay2 instanceof jer && (jgg2 = (jer)kay2) != null) {
            if (this.attt != null) {
                if (this.attt instanceof jer) {
                    ((jer)this.attt).bdm(false);
                    this.attv.exz = ((jer)jgg2).nuf();
                } else if (this.attt instanceof jep) {
                    ((jep)this.attt).bdm(false);
                    this.attv.exz = ((jer)jgg2).nuf();
                }
            }
            ((jer)jgg2).bdm(true);
            this.attt = kay2;
            this.attu = ((jer)this.attt).nue();
        }
    }

    public final boolean nvt() {
        return false;
    }

    public final float nvu() {
        return SFMarketConstants.exw.floatValue();
    }

    public final float nvv() {
        return SFMarketConstants.exv.floatValue();
    }

    public amh aaa(BigDecimal bigDecimal, BigDecimal bigDecimal2, int n, float f, String string, String string2) {
        this.attw = new amh(bigDecimal, bigDecimal2, n, f, string, string2);
        return this.attw;
    }

    public void nvw() {
        this.attw.clear();
        this.nvx();
    }

    public void nvx() {
        this.amlx.mfz().aoft.aaa(false, this.attw, this.attu);
    }

    public amh nvy() {
        return this.attw;
    }

    public void nvz() {
        if (this.atts == null) {
            return;
        }
        this.atts.atmy.nyd();
    }

    public void aaa(azu azu2) {
        this.atts.atmx.nxz().aab(azu2);
    }

    public void aad(gap gap2) {
        this.attq.aad(gap2);
    }

    public void aaa(ipi ipi2, SFIObserverForItemsMarket$Type sFIObserverForItemsMarket$Type) {
        if (this.attq.mfm()) {
            this.attq.mfp();
        }
        this.attq.aab(ipi2, sFIObserverForItemsMarket$Type);
    }

    public void aaa(String string, SFSize sFSize, int n) {
        this.attq.aab(string, sFSize, n);
    }

    public void aaa(String string, SFSize sFSize, int n, ipi ipi2) {
        this.attq.aab(string, sFSize, n, ipi2);
    }

    public kay nwa() {
        return this.attt;
    }
}

