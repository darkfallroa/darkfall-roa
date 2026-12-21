// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$ChatMessages;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderBy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;
import spenefett.gui.darkfall.SFIObserverForNotificationsMarket$Type;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class jpf {
    public static final int avhg = 1;
    public static final int avhh = 2;
    public static final int avhi = 3;
    public static final int avhj = 4;
    public static final int cvkn = 5;
    public static final int cvko = 6;
    public static final nhw avhk = hhq.akxy;
    private int nhn = 0;
    private int avhl = -1;
    boolean avhm = false;
    private boolean cvgg = false;
    private String cloh = "";
    public static final int cloi = 200;
    private Map avhn = ner.rzk();
    private Map avho = ner.rzk();
    private Map avhp = ner.rzk();
    private Map avhq = ner.rzk();
    private TreeSet avhr = ner.rzu();
    private Set avhs = ner.rzl();
    private Set avht = ner.rzl();
    private final njj avhu;
    private final SFManagerForCharacter avhv;
    private final jon avhw;
    private final nfo avhx = new nfo();
    private final nfo avhy = new nfo();
    private final nfo avhz = new nfo();
    private final nfo avia = new nfo();
    private final nfo avib = new nfo();
    private final nfo avic = new nfo();
    private final nfo avid = new nfo();
    private final nfo avie = new nfo();
    private final hov avif = new hov();
    private final hot avig = new hot();
    private final ndf avih = new jpg(this);
    double avii = 0.0;
    private final ndk avij = new jph(this);
    private final ndk avik = new jpi(this);
    SFGuiManagerDarkfall auqq;
    private SFGUID avil;
    private boolean avim = false;
    private boolean avin = false;
    private boolean avio = false;
    double avip = 0.0;
    private jfw atqp;

    public jpf(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFManagerForCharacter sFManagerForCharacter, jon jon2) {
        this.auqq = sFGuiManagerDarkfall;
        this.avhu = njj2;
        this.avhv = sFManagerForCharacter;
        this.avhw = jon2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public final boolean aaf(gko gko2) {
        if (this.avil == null) {
            return false;
        }
        if (!gko2.aej().equals(this.avil)) {
            return false;
        }
        this.avil = null;
        this.avhn.clear();
        this.avho.clear();
        this.avhp.clear();
        this.avhq.clear();
        if (this.atqp != null) {
            this.atqp.nva();
            this.atqp = null;
        }
        this.avhl = -1;
        this.cloh = "";
        this.cvgg = false;
        this.avia.say();
        this.ben(false);
        return true;
    }

    public final void olp() {
        this.avhu.btqb.aah(gkp.aaq(this.avhu.btqa, this.avil));
    }

    public final ndi olq() {
        return this.avic;
    }

    public final ndi olr() {
        return this.avid;
    }

    public final ndi ols() {
        return this.avie;
    }

    public final ndi olt() {
        return this.avib;
    }

    public final ndi olu() {
        return this.avhx;
    }

    public final ndi olv() {
        return this.avhy;
    }

    public final ndi olw() {
        return this.avhz;
    }

    public final ndi olx() {
        return this.avia;
    }

    public final ndi oly() {
        return this.avig;
    }

    public final ndi olz() {
        return this.avif;
    }

    public void aac(ipi ipi2) {
        this.avig.aaa(SFIObserverForItemsMarket$Type.View, ipi2);
    }

    public void bcm(String string) {
        SFMarketConstants$ChatMessages sFMarketConstants$ChatMessages = SFMarketConstants$ChatMessages.valueOf(string.toUpperCase());
        if (sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.BUY_ORDER_CANCEL_SUCCESS) || sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.SELL_ORDER_CANCEL_SUCCESS)) {
            this.avif.aaa(SFIObserverForNotificationsMarket$Type.Cancel, true);
        } else if (sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.ORDER_CANCEL_FAILED)) {
            this.avif.aaa(SFIObserverForNotificationsMarket$Type.Cancel, false);
            this.omf();
        } else if (!sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.ORDER_UPDATE_SUCCESS)) {
            if (sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.ORDER_UPDATE_FAIL)) {
                this.omc();
            } else if (sFMarketConstants$ChatMessages.equals((Object)SFMarketConstants$ChatMessages.MARKET_REFRESH)) {
                this.oma();
            }
        }
    }

    public void aad(ipi ipi2) {
        this.avig.aaa(SFIObserverForItemsMarket$Type.Buy, ipi2);
    }

    public void aae(ipi ipi2) {
        this.avig.aaa(SFIObserverForItemsMarket$Type.Sell, ipi2);
    }

    public final void aaa(int n, int n2, BigDecimal bigDecimal) {
        gam gam2 = (gam)this.chs(29956);
        gam2.bfa(net.dgh);
        gam2.hir = n;
        gam2.gjm = n2;
        gam2.aiqs = bigDecimal.toString();
        this.aca(gam2);
    }

    public final void aab(cet[] cetArray) {
        gai gai2 = (gai)this.chs(29972);
        gai2.bfa(net.dgh);
        gai2.oro = cetArray;
        this.aca(gai2);
    }

    public final void aad(int n, SFGUID sFGUID, int n2) {
        gau gau2 = (gau)this.chs(29957);
        gau2.bfa(net.dgh);
        gau2.hir = n;
        gau2.ili = sFGUID;
        gau2.gjm = n2;
        this.aca(gau2);
    }

    public final void aaa(hsc hsc2, int n, String string, String[] stringArray, int n2) {
        if (hsc2 == null) {
            return;
        }
        gah gah2 = (gah)this.chs(29955);
        gah2.bfa(net.dgh);
        gah2.aiqm = n;
        gah2.ili = hsc2.aobr;
        gah2.gjm = n2;
        gah2.hil = string;
        gah2.aiqn = stringArray;
        this.aca(gah2);
    }

    public final void aaa(int n, int n2, String string, String[] stringArray, int n3) {
        gah gah2 = (gah)this.chs(29955);
        gah2.bfa(net.dgh);
        gah2.aiql = true;
        gah2.ResourceType = n;
        gah2.aiqm = n2;
        gah2.hil = string;
        gah2.gjm = n3;
        gah2.aiqn = stringArray;
        this.aca(gah2);
    }

    public final void bem(boolean bl) {
        this.avhm = bl;
        this.auqq.bcal.rym().aaa(this.avhm, this.avij);
    }

    public final void oma() {
        if (!this.omm()) {
            return;
        }
        this.aaa((jfw)null);
        String string = SFGamelogicInfo.sby().dww(this.avhl);
        if (string == null) {
            string = "";
        }
        this.aaa(string, new String[]{string}, 200, string.equals("") ? SFMarketConstants$OrderBy.START_DATE : SFMarketConstants$OrderBy.PRICE, true, null, null, null, 1, Float.valueOf(0.0f), null, false);
        this.avhy.say();
    }

    public final void omb() {
        this.dcu(this.avhl);
    }

    public final void aaa(boolean bl, amh amh2, String string) {
        String string2 = string;
        if (string2 == null) {
            string2 = "";
        }
        this.aaa(string2, new String[]{string2}, bl ? 10 : 200, SFMarketConstants$OrderBy.PRICE, true, amh2.bkk(), amh2.bkf(), amh2.bkg(), amh2.bkh(), amh2.bki(), amh2.bkj(), bl);
    }

    public final void aaa(String string, String[] stringArray, int n, SFMarketConstants$OrderBy sFMarketConstants$OrderBy, boolean bl, String string2, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer n2, Float f, String string3, boolean bl2) {
        this.aaa(this.bzz(bl2), string, stringArray, n, sFMarketConstants$OrderBy, bl, string2, bigDecimal, bigDecimal2, n2, f, string3, bl2);
    }

    private int bzz(boolean bl) {
        return !bl && this.cvgg ? 6 : 2;
    }

    public final void aaa(int n, String string, String[] stringArray, int n2, SFMarketConstants$OrderBy sFMarketConstants$OrderBy, boolean bl, String string2, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer n3, Float f, String string3, boolean bl2) {
        this.aaa(n, string, stringArray, n2, sFMarketConstants$OrderBy, bl, string2, bigDecimal, bigDecimal2, n3, f, string3, bl2, 0, 0.0f, 0.0f);
    }

    public final void aaa(int n, String string, String[] stringArray, int n2, SFMarketConstants$OrderBy sFMarketConstants$OrderBy, boolean bl, String string2, BigDecimal bigDecimal, BigDecimal bigDecimal2, Integer n3, Float f, String string3, boolean bl2, int n4, float f2, float f3) {
        String string4 = null;
        String string5 = null;
        if (bigDecimal != null && bigDecimal.compareTo(new BigDecimal("0")) > 0) {
            string4 = bigDecimal.toString();
        }
        if (bigDecimal2 != null && bigDecimal2.compareTo(new BigDecimal("0")) > 0) {
            string5 = bigDecimal2.toString();
        }
        if (string == null) {
            string = "";
        }
        gao gao2 = (gao)this.chs(29958);
        gao2.blt(n);
        gao2.bfa(net.dgh);
        gao2.ResourceName = string;
        gao2.aiqx = stringArray;
        gao2.aiqu = n2;
        gao2.aiqv = sFMarketConstants$OrderBy.ordinal();
        gao2.aiqw = bl;
        gao2.aiqy = string2;
        gao2.aiqz = string4;
        gao2.aira = string5;
        gao2.ngo = n3 == null ? 1 : n3;
        gao2.airb = f == null ? 0.0f : f.floatValue() / 100.0f;
        gao2.eyq = string3;
        gao2.airc = bl2;
        gao2.aird = n4;
        gao2.aire = f2;
        gao2.airf = f3;
        this.aca(gao2);
    }

    private final void omc() {
        this.aaa("", null, 200, SFMarketConstants$OrderBy.ID, false, null, null, null, 1, Float.valueOf(0.0f), this.auqq.aofz.obq(), true);
    }

    public final void omd() {
        gao gao2 = (gao)this.chs(29958);
        gao2.blt(3);
        gao2.bfa(net.dgh);
        this.aca(gao2);
    }

    public final void dcq(int n) {
        gat gat2 = (gat)this.chs(29969);
        gat2.bfa(net.dgh);
        gat2.hir = n;
        this.aca(gat2);
        if (this.omm()) {
            this.dcs(n);
        }
    }

    public final void ome() {
        gar gar2 = (gar)this.chs(29960);
        gar2.bfa(net.dgh);
        this.aca(gar2);
    }

    public final void aaa(azu azu2, String string) {
        gag gag2 = (gag)this.chs(29961);
        gag2.hir = azu2.ID;
        gag2.hil = string;
        gag2.bfa(net.dgh);
        this.aca(gag2);
        if (azu2.cie() == 0) {
            ((azu)this.avhp.get((Object)Integer.valueOf((int)azu2.ID))).hil = string;
            this.avic.say();
        } else {
            ((azu)this.avho.get((Object)Integer.valueOf((int)azu2.ID))).hil = string;
            this.avid.say();
        }
    }

    public final void dcr(int n) {
        gaf gaf2 = (gaf)this.chs(29962);
        gaf2.hir = n;
        gaf2.bfa(net.dgh);
        this.aca(gaf2);
        if (this.omm()) {
            this.dcs(n);
        }
    }

    public final void aaa(azv azv2) {
        this.avhn.put(azv2.ID, azv2);
    }

    public final void aaa(azu azu2, boolean bl) {
        if (azu2.him < 0L) {
            this.avhq.put(azu2.ID, azu2);
            this.avio = true;
        } else if (bl) {
            this.avhp.put(azu2.ID, azu2);
            this.avim = true;
        } else {
            this.avho.put(azu2.ID, azu2);
            this.avin = true;
        }
    }

    public final void dcs(int n) {
        if (this.avhp.remove(n) != null) {
            this.avic.say();
        } else if (this.avho.remove(n) != null) {
            this.avid.say();
        } else if (this.avhq.remove(n) != null) {
            this.avie.say();
        }
    }

    public final void omf() {
        if (this.avim) {
            this.avic.say();
            this.avim = false;
        }
        if (this.avin) {
            this.avid.say();
            this.avin = false;
        }
        if (this.avio) {
            this.avie.say();
            this.avio = false;
        }
    }

    public final void omg() {
        this.avib.say();
    }

    public final List omh() {
        return new ArrayList(this.avhn.values());
    }

    public final List omi() {
        return new ArrayList(this.avhp.values());
    }

    public final List omj() {
        return new ArrayList(this.avho.values());
    }

    public final List omk() {
        return new ArrayList(this.avhq.values());
    }

    public final void dct(int n) {
        this.avhn.remove(n);
        gas gas2 = (gas)this.chs(29968);
        gas2.ID = n;
        gas2.bfa(net.dgh);
        this.aca(gas2);
        this.avib.say();
    }

    private synchronized void oml() {
        gaq gaq2 = (gaq)this.chs(29967);
        gaq2.airi = new azv[0];
        gaq2.bfa(net.bpct);
        this.aca(gaq2);
    }

    public final boolean omm() {
        return this.avil != null;
    }

    public void aac(gar gar2) {
        boolean bl = false;
        for (int i = 0; i < gar2.airj.length; ++i) {
            if (gar2.aghq[i] == 0) {
                this.avhs.remove(gar2.airj[i]);
                this.avht.remove(gar2.airj[i]);
                if (!this.avhr.add(gar2.airj[i])) continue;
                bl = true;
                continue;
            }
            if (gar2.aghq[i] == 2) {
                this.avhs.remove(gar2.airj[i]);
                if (this.avhr.add(gar2.airj[i])) {
                    bl = true;
                }
                if (!this.avht.add(gar2.airj[i])) continue;
                bl = true;
                continue;
            }
            this.avhr.remove(gar2.airj[i]);
            this.avht.remove(gar2.airj[i]);
            if (!this.avhs.add(gar2.airj[i])) continue;
            bl = true;
        }
        if (bl) {
            this.avhx.say();
        }
    }

    void aam(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        this.ben(true);
        this.avil = sFGUID;
        this.cloh = "";
        this.cvgg = false;
        this.omc();
        this.omd();
        this.ome();
        this.avia.say();
    }

    public final void dcu(int n) {
        if (this.avhl == n) {
            if (this.auqq.bcal.ryj() <= this.avip) {
                return;
            }
            this.avip = this.auqq.bcal.ryj() + 10.0;
        }
        this.aaa((jfw)null);
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            string = "";
        }
        this.aaa(string, new String[]{string}, 200, string.equals("") ? SFMarketConstants$OrderBy.START_DATE : SFMarketConstants$OrderBy.PRICE, true, null, null, null, 1, Float.valueOf(0.0f), null, false);
        this.avhl = n;
        this.avhy.say();
    }

    public TreeSet omn() {
        return this.avhr;
    }

    public Set omo() {
        return this.avhs;
    }

    public Set omp() {
        return this.avht;
    }

    public final int omq() {
        return this.avhl;
    }

    public final void chj(String string) {
        this.cloh = string == null ? "" : string.trim().toLowerCase();
    }

    public final String wgr() {
        return this.cloh;
    }

    public final void caa(boolean bl) {
        this.cvgg = bl;
    }

    public final boolean ylq() {
        return this.cvgg;
    }

    public final void aaa(jfw jfw2) {
        if (this.atqp != null) {
            this.atqp.nva();
        }
        this.atqp = jfw2;
        if (this.atqp != null) {
            this.atqp.nuz();
        }
        this.avhz.say();
    }

    public final jfw omr() {
        return this.atqp;
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.avhu.btqa.atl(n);
    }

    public final void aca(SFMessageBase sFMessageBase) {
        this.avhu.btqb.aah(sFMessageBase);
    }

    private int fgl() {
        return this.nhn++;
    }

    void oms() {
    }

    private void bal(boolean bl) {
        this.avhu.btpz.aab(bl, gkd.class, this.avih);
    }

    private void ben(boolean bl) {
        this.avhv.aumq.mma().aaa(bl, this.avik);
    }
}

