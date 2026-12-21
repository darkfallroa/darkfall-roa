// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DWorldPosition;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cqg
extends cqf
implements cgj {
    private Map qsd = ner.rzk();
    private SFSpecialEffect2DWorldPosition qse;
    private int adp = 0;
    private static volatile SFGUID cnpo = null;
    private static volatile SFGUID cnpp = null;
    private final rld[] cnpq = new rld[5];
    private final rld cnpr = new rld(this, 6);
    private SFGUID cnps;
    private int cnpt;
    private SFGUID cnpu;
    private int cnpv;
    private boolean cnpw;
    private boolean qsh;
    private boolean qsi;
    public boolean qsj;
    private final Map aojr;
    private String[] cnpx;
    private int[] cnpy;
    private SFGUID[] cnpz;
    private boolean[] cnqa;
    private int[] cnqb;
    private boolean cnqc;
    private static final int aojt = 1000000;
    private static final String aokf = ".dds";
    private static final int aokg = 64;
    private static final int aokm = 16;
    private static final String aoko = "gui/targeticons/take.dds";
    private int aotp;
    private List gpz;
    private SFGUID apef;
    private SFGUID cidt;
    private final Map apeg;
    private boolean aqkk;
    private boolean cgzl;
    private int cnqd;

    public static SFGUID wxx() {
        return cnpo;
    }

    public cqg() {
        for (int i = 0; i < this.cnpq.length; ++i) {
            this.cnpq[i] = new rld(this, smv.fsl((int)(i + 1)));
        }
        this.cnps = null;
        this.cnpt = Integer.MIN_VALUE;
        this.cnpu = null;
        this.cnpv = Integer.MIN_VALUE;
        this.cnpw = false;
        this.qsh = false;
        this.qsi = false;
        this.qsj = false;
        this.aojr = ner.rzk();
        this.cnpx = null;
        this.cnpy = null;
        this.cnpz = null;
        this.cnqa = null;
        this.cnqb = null;
        this.cnqc = false;
        this.aotp = 1;
        this.gpz = ner.rzj();
        this.apef = null;
        this.cidt = null;
        this.apeg = ner.rzk();
        this.aqkk = false;
        this.cgzl = false;
        this.cnqd = 1;
    }

    public final void cleanUp() {
        assert (net.bpgc != null);
        super.cleanUp();
        for (rld rld2 : this.cnpq) {
            this.aaa(rld2);
        }
        this.aaa(this.cnpr);
        this.wyc();
        if (cnpp != null && cnpp.equals((Object)this.GUID)) {
            cnpo = null;
            cnpp = null;
        }
        this.vem();
        if (!this.qsi) {
            return;
        }
        for (cqj cqj2 : this.qsd.values()) {
            if (cqj2.qss.qsa == null) continue;
            this.aaa(cqj2.qss);
        }
        gfv gfv2 = (gfv)this.MessageDelegator.aap(17943, this.GUID, net.bpct);
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.aogl.avjj.aah((Object)gfv2);
        }
        gfm gfm2 = (gfm)this.MessageDelegator.aap(17950, this.GUID, net.bpbz);
        gfm2.afsn = false;
        gfm2.ajak = true;
        gfm2.eiy = null;
        this.MessageDelegator.abd((SFMessageBase)gfm2);
        net.bpgc = null;
    }

    public final void doTick(SFGameTime sFGameTime) {
        if (this.aqkk) {
            this.aqkk = false;
            this.ven();
        }
        if (!this.qsi) {
            return;
        }
        if (SFGuiManagerDarkfall.aoff == null) {
            return;
        }
        if (this.cgzl) {
            this.cgzl = false;
            SFGuiManagerDarkfall.aoff.aogl.bkr(this.GUID);
        }
        if (this.cnqc) {
            this.cnqc = false;
            this.wxy();
        }
        if (this.qsh) {
            this.guo();
            this.qsh = false;
            this.qsj = false;
        }
        for (rld rld2 : this.cnpq) {
            if (rld2.Position == null || rld2.cnqf) continue;
            this.aad(rld2);
        }
        if (this.cnpr.Position != null && !this.cnpr.cnqf) {
            this.aad(this.cnpr);
        }
        if (this.cnpw) {
            this.wyc();
        }
        for (qow qow2 : this.aojr.values()) {
            if (!qow2.cnqe || qow2.cnqf) continue;
            this.aab(qow2);
        }
        this.vel();
    }

    private void vel() {
        if (this.aojr.isEmpty()) {
            return;
        }
        SFVector3 sFVector3 = SFGuiManagerDarkfall.aoff.aofz.obb();
        if (sFVector3 == null) {
            return;
        }
        for (qow qow2 : this.aojr.values()) {
            SFVector3 sFVector32 = qow2.qss.Position;
            if (sFVector32 == null) continue;
            float f = sFVector32.getX() - sFVector3.getX();
            float f2 = sFVector32.getY() - sFVector3.getY();
            float f3 = sFVector32.getZ() - sFVector3.getZ();
            int n = (int)Math.sqrt(f * f + f2 * f2 + f3 * f3);
            SFGuiManagerDarkfall.aoff.aogl.ale(qow2.aqkl, n);
        }
    }

    public final void initialize() {
        assert (net.bpgc == null);
        super.initialize();
        ggn ggn2 = (ggn)this.MessageDelegator.aap(17946, this.GUID, net.bowd);
        this.MessageDelegator.abd((SFMessageBase)ggn2);
        this.aqkk = true;
    }

    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11009: {
                this.aaa((gwt)sFMessageBase);
                break;
            }
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            case 17945: {
                this.aaa((ggs)sFMessageBase);
                break;
            }
            case 17979: {
                this.aaa((rsx)sFMessageBase);
                break;
            }
            case 17947: {
                this.aaa((ggo)sFMessageBase);
                break;
            }
            case 2574: {
                this.aab((fpz)sFMessageBase);
                break;
            }
            case 17968: {
                this.aaa((rah)sFMessageBase);
                break;
            }
            case 17953: {
                this.aaa((qpb)sFMessageBase);
                break;
            }
            case 17954: {
                this.bqm(((qpj)sFMessageBase).cgxp);
                break;
            }
            case 17955: {
                this.aao(((qpk)sFMessageBase).citu, ((qpk)sFMessageBase).cqxk);
                break;
            }
            case 17956: {
                this.aaa((qpl)sFMessageBase);
                break;
            }
            case 17978: {
                rst rst2 = (rst)sFMessageBase;
                if (rst2.ajyf == 1) {
                    this.ezf(rst2.gbz);
                    break;
                }
                if (rst2.ajyf == 3) {
                    this.wya();
                    break;
                }
                this.aaa(rst2);
                break;
            }
            case 17957: {
                this.aaa((qpa)sFMessageBase);
                break;
            }
            case 17958: {
                this.aab((qpg)sFMessageBase);
                break;
            }
            case 17969: {
                this.eze(((rsv)sFMessageBase).ajyf);
                break;
            }
            case 17970: {
                rsw rsw2 = (rsw)sFMessageBase;
                if (SFGuiManagerDarkfall.aoff == null) break;
                SFGuiManagerDarkfall.aoff.aogl.aac(rsw2.Enabled, rsw2.cqxw);
                break;
            }
            case 17959: {
                this.aaa((qph)sFMessageBase);
                break;
            }
            case 17974: {
                rss rss2 = (rss)sFMessageBase;
                SFGuiManagerDarkfall.aoff.aogl.aab(rss2.cqxb, rss2.cnra, rss2.cnrb, rss2.Description);
                break;
            }
            case 17973: {
                rso rso2 = (rso)sFMessageBase;
                SFGuiManagerDarkfall.aoff.aogl.aaa(rso2.cqwn, rso2.cqwo, rso2.cqwp);
                break;
            }
            case 17964: {
                this.aaa((qpc)sFMessageBase);
                break;
            }
            case 17965: {
                this.cdu(((qpm)sFMessageBase).cgxr);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(qpb qpb2) {
        this.apef = qpb2.apef == null ? null : net.acu((SFGUID)qpb2.apef, (int)this.GUID.getNodeID());
        this.qsh = true;
    }

    private void aaa(rah rah2) {
        this.cidt = rah2.ckpo == null ? null : net.acu((SFGUID)rah2.ckpo, (int)this.GUID.getNodeID());
        SFGuiManagerDarkfall.aoff.aogl.bsu(this.cidt);
    }

    private void aaa(qpl qpl2) {
        if (qpl2.abnx == null) {
            return;
        }
        SFGUID sFGUID = net.acu((SFGUID)qpl2.abnx, (int)this.GUID.getNodeID());
        int n = rli.exq((int)qpl2.cqxk) ? rli.ano((int)qpl2.cqxk, (int)qpl2.cgxq) : qpl2.cgxq;
        this.apeg.put(sFGUID, n);
        this.qsh = true;
    }

    private void aaa(qpa qpa2) {
        if (qpa2.stv == null) {
            this.acb(qpa2.axzb, qpa2.gjm);
            return;
        }
        this.apeg.clear();
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.aogl.acd(qpa2.axzb, qpa2.gjm);
        }
    }

    private void aab(qpg qpg2) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = sFGUID = qpg2.cgxm == null ? null : net.acu((SFGUID)qpg2.cgxm, (int)this.GUID.getNodeID());
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.aogl.aaa(qpg2.cgxl, sFGUID, qpg2.cgxn, qpg2.axzb, qpg2.cgxo, qpg2.gjm);
        }
    }

    private void aaa(qph qph2) {
        if (qph2.stv == null) {
            this.btl(qph2.Enabled);
            return;
        }
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.aogl.btp(qph2.Enabled);
        }
    }

    private void aaa(qpc qpc2) {
        this.cnpx = qpc2.cgww == null ? new String[]{} : qpc2.cgww;
        this.cnpy = qpc2.cgwx == null ? new int[]{} : qpc2.cgwx;
        this.cnpz = qpc2.cgwy == null ? new SFGUID[]{} : qpc2.cgwy;
        this.cnqa = qpc2.cgwz == null ? new boolean[]{} : qpc2.cgwz;
        this.cnqb = qpc2.cgxa == null ? new int[]{} : qpc2.cgxa;
        this.aaa(this.cnpx, this.cnqb, this.cnpz, this.wxz());
        if (SFGuiManagerDarkfall.aoff == null) {
            this.cnqc = true;
            return;
        }
        this.cnqc = false;
        this.wxy();
    }

    private void wxy() {
        SFGuiManagerDarkfall.aoff.aogl.aaa(this.cnpx, this.cnpy, this.cnpz, this.cnqa, this.cnqb, this.wxz());
    }

    private SFGUID wxz() {
        return net.abd((int)this.adp, (SFGUID)this.GUID);
    }

    private void aaa(String[] stringArray, int[] nArray, SFGUID[] sFGUIDArray, SFGUID sFGUID) {
        Set set = ner.rzl();
        if (nArray.length == 0 && this.aotp != 1) {
            this.aotp = 1;
            this.qsh = true;
        }
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID2;
            int n2 = nArray[i];
            if (n2 <= 0) continue;
            SFGUID sFGUID3 = sFGUID2 = i < sFGUIDArray.length ? sFGUIDArray[i] : null;
            if (sFGUID2 != null && sFGUID != null && sFGUID2.equalsWithoutNodeID(sFGUID)) {
                if (this.aotp == n2) continue;
                this.aotp = n2;
                this.qsh = true;
                continue;
            }
            Integer n3 = n2;
            set.add(n3);
            String string = i < stringArray.length && stringArray[i] != null ? stringArray[i] : "";
            qow qow2 = (qow)this.aojr.get(n3);
            if (qow2 == null) {
                cqe cqe2 = new cqe();
                cqe2.qsa = null;
                cqe2.Position = new SFVector3(0.0f, 0.0f, 0.0f);
                cqe2.Texture = new nkh(16, 16, "gui/mapindicator/mm_marker_party_" + n2 + aokf);
                cqe2.qsb = new nly(string);
                this.aojr.put(n3, new qow(n2, string, cqe2));
                continue;
            }
            qow2.cezd = string;
            qow2.qss.qsb = new nly(string);
        }
        Iterator iterator = this.aojr.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (set.contains(entry.getKey())) continue;
            this.aaa((qow)entry.getValue());
            iterator.remove();
        }
    }

    private void aaa(cqj cqj2) {
        String string;
        if (cqj2.qss == null || cqj2.eiy == null) {
            return;
        }
        boolean bl = this.apef != null && this.apef.equalsWithoutNodeID(cqj2.eiy);
        String string2 = string = bl ? "gui/mapindicator/mm_marker_party_" + this.aotp + aokf : aoko;
        if (cqj2.qss.Texture != null && string.equals(cqj2.qss.Texture.btxv)) {
            return;
        }
        cqj2.qss.Texture = new nkh(16, 16, string);
        if (cqj2.qss.qsa != null && this.qsi) {
            this.aaa(cqj2.qss);
        }
    }

    private void aaa(qow qow2) {
        if (qow2.qss.qsa == null) {
            return;
        }
        if (this.qsi && qow2.cnqf) {
            this.aaa(qow2.qss);
        } else {
            this.MessageDelegator.bel(qow2.qss.qsa);
            qow2.qss.qsa = null;
        }
        qow2.cnqf = false;
    }

    private void vem() {
        for (qow qow2 : this.aojr.values()) {
            this.aaa(qow2);
        }
        this.aojr.clear();
    }

    private void aab(qow qow2) {
        assert (this.qsi);
        cqe cqe2 = qow2.qss;
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        if (cqe2.qsa == null) {
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage.OPERATION.CREATE;
            cqe2.qsa = this.MessageDelegator.kbu();
        } else {
            sFGuiMarkerRequestMessage.ahxr = !qow2.cnqf ? SFGuiMarkerRequestMessage.OPERATION.CREATE : SFGuiMarkerRequestMessage.OPERATION.MODIFY;
        }
        sFGuiMarkerRequestMessage.lkt = cqe2.qsa;
        sFGuiMarkerRequestMessage.ahxs = cqe2.qsb;
        sFGuiMarkerRequestMessage.Texture = cqe2.Texture;
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uoo;
        sFGuiMarkerRequestMessage.ahxt = cqe2.Position;
        sFGuiMarkerRequestMessage.Rotation = cqe2.Rotation;
        sFGuiMarkerRequestMessage.qsc = cqe2.qsc;
        this.MessageDelegator.abd((SFMessageBase)sFGuiMarkerRequestMessage);
        qow2.cnqf = true;
    }

    private boolean aab(gwt gwt2) {
        if (gwt2.gqs < 1000000) {
            return false;
        }
        qow qow2 = (qow)this.aojr.get(gwt2.gqs - 1000000);
        if (qow2 == null) {
            return true;
        }
        for (asq asq2 : gwt2.ajzz) {
            nip nip2;
            if (asq2.dhv != 5 || (nip2 = ((asp)asq2).gls) == null) continue;
            qow2.qss.Position = nip2.shh();
            qow2.cnqe = true;
            if (!this.qsi || SFGuiManagerDarkfall.aoff == null) continue;
            this.aab(qow2);
        }
        return true;
    }

    private void cdu(String string) {
        if (net.dgh == null) {
            return;
        }
        qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        qpm2.stv = net.dgh;
        qpm2.cgxr = string;
        this.MessageDelegator.abd((SFMessageBase)qpm2);
    }

    private void eze(int n) {
        if (net.dgh == null) {
            return;
        }
        rsv rsv2 = (rsv)this.MessageDelegator.aap(17969, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        rsv2.stv = net.dgh;
        rsv2.ajyf = n;
        this.MessageDelegator.abd((SFMessageBase)rsv2);
    }

    private void btl(boolean bl) {
        if (net.dgh == null) {
            return;
        }
        qph qph2 = (qph)this.MessageDelegator.aap(17959, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        qph2.stv = net.dgh;
        qph2.Enabled = bl;
        this.MessageDelegator.abd((SFMessageBase)qph2);
    }

    private void acb(String string, int n) {
        if (net.dgh == null) {
            return;
        }
        qpa qpa2 = (qpa)this.MessageDelegator.aap(17957, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        qpa2.stv = net.dgh;
        qpa2.axzb = string;
        qpa2.gjm = n;
        this.MessageDelegator.abd((SFMessageBase)qpa2);
    }

    private void ven() {
        gfx gfx2 = (gfx)this.MessageDelegator.aap(17940, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        this.MessageDelegator.abd((SFMessageBase)gfx2);
    }

    public void veo() {
        this.bup(false);
    }

    public void ezf(int n) {
        if (net.dgh == null) {
            return;
        }
        rst rst2 = (rst)this.MessageDelegator.aap(17978, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        rst2.ajyf = 1;
        rst2.stv = net.dgh;
        rst2.gbz = n;
        this.MessageDelegator.abd((SFMessageBase)rst2);
    }

    public void wya() {
        if (net.dgh == null) {
            return;
        }
        rst rst2 = (rst)this.MessageDelegator.aap(17978, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        rst2.ajyf = 3;
        rst2.stv = net.dgh;
        this.MessageDelegator.abd((SFMessageBase)rst2);
    }

    private void aaa(rst rst2) {
        SFGUID[] sFGUIDArray = this.abl(rst2.cqxo);
        SFGUID[] sFGUIDArray2 = this.abl(rst2.cqxq);
        SFGuiManagerDarkfall.aoff.aogl.aaa(rst2.gbz, rst2.aivu, sFGUIDArray, rst2.cqxp, sFGUIDArray2);
    }

    private SFGUID[] abl(SFGUID[] sFGUIDArray) {
        SFGUID[] sFGUIDArray2 = sFGUIDArray == null ? new SFGUID[]{} : sFGUIDArray;
        SFGUID[] sFGUIDArray3 = new SFGUID[sFGUIDArray2.length];
        for (int i = 0; i < sFGUIDArray2.length; ++i) {
            sFGUIDArray3[i] = sFGUIDArray2[i] == null ? null : net.acu((SFGUID)sFGUIDArray2[i], (int)this.GUID.getNodeID());
        }
        return sFGUIDArray3;
    }

    public void aao(boolean bl, int n) {
        this.cnqd = rli.exq((int)n) ? n : 1;
        this.bup(bl);
    }

    public void bup(boolean bl) {
        if (net.dgh == null) {
            return;
        }
        qpk qpk2 = (qpk)this.MessageDelegator.aap(17955, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        qpk2.stv = net.dgh;
        qpk2.citu = bl;
        qpk2.cqxk = this.cnqd;
        this.MessageDelegator.abd((SFMessageBase)qpk2);
    }

    public void bqm(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (net.dgh == null) {
            return;
        }
        qpj qpj2 = (qpj)this.MessageDelegator.aap(17954, this.GUID, net.abd((int)this.adp, (SFGUID)this.GUID));
        qpj2.stv = net.dgh;
        qpj2.cgxp = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)qpj2);
    }

    private void aab(fpz fpz2) {
        if (this.qsi == fpz2.qsi) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)"handleGuiStateChangedMessage() GuiCreated has not changed.");
            return;
        }
        this.qsi = fpz2.qsi;
        if (this.qsi) {
            if (SFGuiManagerDarkfall.aoff != null) {
                SFGuiManagerDarkfall.aoff.aogl.bkr(this.GUID);
            } else {
                this.cgzl = true;
            }
            this.qsh = true;
            this.qsj = true;
            for (rld rld2 : this.cnpq) {
                rld2.cnqf = false;
            }
            this.cnpr.cnqf = false;
            this.cnpw = true;
            if (this.cnpx != null) {
                this.cnqc = true;
            }
            for (qow qow2 : this.aojr.values()) {
                qow2.cnqf = false;
            }
        }
    }

    private void aaa(ggo ggo2) {
        this.qsi = ggo2.qsi;
        if (!this.qsi) {
            return;
        }
        if (SFGuiManagerDarkfall.aoff != null) {
            SFGuiManagerDarkfall.aoff.aogl.bkr(this.GUID);
        } else {
            this.cgzl = true;
        }
    }

    private SFVector3 wyb() {
        SFGamelogicActionHandler sFGamelogicActionHandler = (SFGamelogicActionHandler)this.MessageDelegator.kbw().kbs().aad(net.bpbg);
        if (sFGamelogicActionHandler == null || sFGamelogicActionHandler.qis() == null || sFGamelogicActionHandler.qis().qje() == null || sFGamelogicActionHandler.qis().qje().gdz() == null) {
            return null;
        }
        return sFGamelogicActionHandler.qis().qje().gdz().gav();
    }

    private void aaa(ggs ggs2) {
        SFGamelogicActionHandler sFGamelogicActionHandler;
        if (ggs2.agtj && ggs2.gta == null) {
            SFVector3 sFVector3;
            sFGamelogicActionHandler = (SFGamelogicActionHandler)this.MessageDelegator.kbw().kbs().aad(net.bpbg);
            if (sFGamelogicActionHandler == null) {
                nhv.aav((int)5, (String)"SFPartyClient", (String)"handlePartyWaypointMessage: ActionHandler is null");
                this.MessageDelegator.abg((SFMessageBase)ggs2);
                return;
            }
            if (sFGamelogicActionHandler.qis() == null) {
                nhv.aav((int)5, (String)"SFPartyClient", (String)"handlePartyWaypointMessage: PlayerMovementHandler is null");
                this.MessageDelegator.abg((SFMessageBase)ggs2);
                return;
            }
            if (sFGamelogicActionHandler.qis().qje() == null) {
                nhv.aav((int)5, (String)"SFPartyClient", (String)"handlePartyWaypointMessage: PlayerObject is null");
                this.MessageDelegator.abg((SFMessageBase)ggs2);
                return;
            }
            if (sFGamelogicActionHandler.qis().qje().gdz() == null) {
                nhv.aav((int)5, (String)"SFPartyClient", (String)"handlePartyWaypointMessage: getMeshObject is null");
                this.MessageDelegator.abg((SFMessageBase)ggs2);
                return;
            }
            if (sFGamelogicActionHandler.qis().qje().gdz().gav() == null) {
                nhv.aav((int)5, (String)"SFPartyClient", (String)"handlePartyWaypointMessage: getMeshObject Position is null");
                this.MessageDelegator.abg((SFMessageBase)ggs2);
                return;
            }
            ggs2.gta = sFVector3 = sFGamelogicActionHandler.qis().qje().gdz().gav();
        }
        if (ggs2.agtj && ggs2.gta != null && ggs2.gta.y == -9000000.0f && (sFGamelogicActionHandler = this.wyb()) != null) {
            ggs2.gta = new SFVector3(ggs2.gta.x, -9000000.0f + ((SFVector3)sFGamelogicActionHandler).y, ggs2.gta.z);
        }
        ggs2.aal(this.GUID);
        ggs2.bfa(net.abd((int)this.adp, (SFGUID)this.GUID));
        this.MessageDelegator.abd((SFMessageBase)ggs2);
    }

    private void guo() {
        assert (this.qsi);
        this.gpz.clear();
        for (cqj cqj2 : this.qsd.values()) {
            if (!cqj2.plc) {
                if (!cqj2.guw()) continue;
                cqj2.plc = true;
            }
            this.aaa(cqj2);
            this.gpz.add(cqj2.gux());
            this.aab(cqj2.qss);
        }
        if (!this.gpz.isEmpty()) {
            cqj cqj2;
            cqk[] cqkArray = this.gpz.toArray(new cqk[this.gpz.size()]);
            cqj2 = (ggr)this.MessageDelegator.aap(17944, this.GUID, net.bpct);
            cqj2.ajcl = cqkArray;
            cqj2.fxu = this.apef;
            cqj2.ckpp = this.cidt;
            cqj2.apeg = new HashMap(this.apeg);
            SFGuiManagerDarkfall.aoff.aogl.avji.aah((Object)cqj2);
        }
    }

    private void aab(int n, SFGUID sFGUID, int n2, int n3) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (n3 > 0);
        if (this.qsd.containsKey(n)) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)("createPartyMember() MemberInfo for member " + n + " already exists."));
            return;
        }
        cqe cqe2 = new cqe();
        cqe2.qsa = null;
        cqe2.Position = new SFVector3(0.0f, 0.0f, 0.0f);
        cqe2.Texture = new nkh(16, 16, aoko);
        cqe2.qsb = null;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n3);
        nkh nkh2 = new nkh(64, 64, njb2.sav());
        cqj cqj2 = new cqj();
        cqj2.gpk = n;
        cqj2.eiy = net.acu((SFGUID)sFGUID, (int)this.GUID.getNodeID());
        cqj2.ResourceType = n3;
        cqj2.ozw = nkh2;
        cqj2.Color = new SFColorRGBA(Color.pink);
        cqj2.dak = n2;
        cqj2.qss = cqe2;
        cqj2.plc = false;
        this.qsd.put(cqj2.gpk, cqj2);
        this.qsh = true;
        gfm gfm2 = (gfm)this.MessageDelegator.aap(17950, this.GUID, net.bpbz);
        gfm2.afsn = true;
        gfm2.eiy = cqj2.eiy;
        this.MessageDelegator.abd((SFMessageBase)gfm2);
    }

    private void aaa(rsx rsx2) {
        rld[] rldArray;
        boolean bl = rsx2.ccrg == 1;
        SFGUID sFGUID = rsx2.cqyc;
        if (bl) {
            if (sFGUID != null && sFGUID.equals((Object)this.cnpu) && rsx2.tnt <= this.cnpv) {
                return;
            }
            this.cnpu = sFGUID;
            this.cnpv = rsx2.tnt;
        } else {
            if (sFGUID != null && sFGUID.equals((Object)this.cnps) && rsx2.tnt <= this.cnpt) {
                return;
            }
            this.cnps = sFGUID;
            this.cnpt = rsx2.tnt;
        }
        if (bl) {
            rld[] rldArray2 = new rld[1];
            rldArray = rldArray2;
            rldArray2[0] = this.cnpr;
        } else {
            rldArray = this.cnpq;
        }
        rld[] rldArray3 = rldArray;
        boolean[] blArray = rsx2.cqyd == null ? new boolean[]{} : rsx2.cqyd;
        SFGUID[] sFGUIDArray = rsx2.cqye == null ? new SFGUID[]{} : rsx2.cqye;
        String[] stringArray = rsx2.cqyf == null ? new String[]{} : rsx2.cqyf;
        float[] fArray = rsx2.cqyg == null ? new float[]{} : rsx2.cqyg;
        for (int i = 0; i < rldArray3.length; ++i) {
            boolean bl2;
            boolean bl3 = bl2 = i < blArray.length && blArray[i] && i < sFGUIDArray.length && sFGUIDArray[i] != null && i * 3 + 2 < fArray.length;
            if (!bl2) {
                this.aaa(rldArray3[i]);
                continue;
            }
            SFGUID sFGUID2 = net.acu((SFGUID)sFGUIDArray[i], (int)this.GUID.getNodeID());
            String string = i < stringArray.length && stringArray[i] != null ? stringArray[i] : "";
            this.aaa(rldArray3[i], sFGUID2, string, new SFVector3(fArray[i * 3], fArray[i * 3 + 1], fArray[i * 3 + 2]));
        }
        if (!bl) {
            this.wyc();
        }
    }

    private void aaa(rld rld2, SFGUID sFGUID, String string, SFVector3 sFVector3) {
        boolean bl;
        boolean bl2 = rld2.Position == null || rld2.Position.x != sFVector3.x || rld2.Position.y != sFVector3.y || rld2.Position.z != sFVector3.z;
        boolean bl3 = bl = !sFGUID.equals((Object)rld2.saj) || !string.equals(rld2.ceaa);
        if (!bl2 && !bl) {
            return;
        }
        rld2.Position = sFVector3;
        rld2.saj = sFGUID;
        rld2.ceaa = string;
        if (bl2) {
            this.aac(rld2);
            this.aab(rld2);
        } else {
            ron.aab((SFGUID)rld2.cnqh, (int)rld2.cnqg, (String)rld2.getLabel(), (SFGUID)rld2.saj);
            ron.aab((SFGUID)rld2.cnqi, (int)rld2.cnqg, (String)rld2.getLabel(), (SFGUID)rld2.saj);
        }
        if (this.qsi) {
            this.aad(rld2);
        }
    }

    private void aaa(rld rld2) {
        this.aac(rld2);
        if (rld2.cnqf && this.qsi) {
            SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage.OPERATION.DELETE;
            sFGuiMarkerRequestMessage.lkt = rld2.pjv;
            this.MessageDelegator.abd((SFMessageBase)sFGuiMarkerRequestMessage);
        }
        rld2.cnqf = false;
        rld2.Position = null;
        rld2.saj = null;
        rld2.ceaa = "";
    }

    private void aab(rld rld2) {
        rld2.cnqh = this.MessageDelegator.azx(net.bpfw);
        ron.aab((SFGUID)rld2.cnqh, (int)rld2.cnqg, (String)rld2.getLabel(), (SFGUID)rld2.saj);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfd;
        gsk2.hjp = rld2.cnqh;
        gsk2.TargetPosition = rld2.Position;
        this.MessageDelegator.abd((SFMessageBase)gsk2);
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null || !SFGuiManagerDarkfall.aoff.mkz().anvb.mee().sse()) {
            return;
        }
        rld2.cnqi = this.MessageDelegator.azx(net.bpfw);
        ron.aab((SFGUID)rld2.cnqi, (int)rld2.cnqg, (String)rld2.getLabel(), (SFGUID)rld2.saj);
        gsk gsk3 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk3.SpecialEffectType = SFSpecialEffectConstants.yfe;
        gsk3.hjp = rld2.cnqi;
        gsk3.TargetPosition = rld2.Position;
        this.MessageDelegator.abd((SFMessageBase)gsk3);
    }

    private void aac(rld rld2) {
        rld2.cnqh = this.bvm(rld2.cnqh);
        rld2.cnqi = this.bvm(rld2.cnqi);
    }

    private SFGUID bvm(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        ron.bwr((SFGUID)sFGUID);
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gsm2);
        return null;
    }

    private void aad(rld rld2) {
        if (!this.qsi || rld2.Position == null) {
            return;
        }
        if (rld2.pjv == null) {
            rld2.pjv = this.MessageDelegator.kbu();
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = rld2.cnqf ? SFGuiMarkerRequestMessage.OPERATION.MODIFY : SFGuiMarkerRequestMessage.OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = rld2.pjv;
        sFGuiMarkerRequestMessage.ahxs = new nly(rld2.getLabel());
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, aoko);
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uop;
        sFGuiMarkerRequestMessage.cquh = rld2.cnqg;
        sFGuiMarkerRequestMessage.ahxt = rld2.Position;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd((SFMessageBase)sFGuiMarkerRequestMessage);
        rld2.cnqf = true;
    }

    private void wyc() {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.aogl == null) {
            this.cnpw = true;
            return;
        }
        this.cnpw = false;
        Map map = ner.rzk();
        for (rld rld2 : this.cnpq) {
            if (rld2.Position == null || rld2.saj == null) continue;
            map.put(rld2.saj, rld2.cnqg);
        }
        SFGuiManagerDarkfall.aoff.aogl.acp(map);
    }

    private void aaa(cqe cqe2) {
        assert (this.qsi);
        assert (cqe2 != null);
        assert (cqe2.qsa != null);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage.OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = cqe2.qsa;
        this.MessageDelegator.abd((SFMessageBase)sFGuiMarkerRequestMessage);
        this.MessageDelegator.bel(cqe2.qsa);
        cqe2.qsa = null;
    }

    private void bhf(int n) {
        assert (n > 0);
        cqj cqj2 = (cqj)this.qsd.remove(n);
        if (cqj2 == null) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)("removePartyMemberInfo() Could not find memberinfo for member " + n));
            return;
        }
        if (cqj2.plc && cqj2.qss.qsa != null && this.qsi) {
            this.aaa(cqj2.qss);
        }
        this.qsh = true;
        gfm gfm2 = (gfm)this.MessageDelegator.aap(17950, this.GUID, net.bpbz);
        gfm2.afsn = false;
        gfm2.eiy = cqj2.eiy;
        this.MessageDelegator.abd((SFMessageBase)gfm2);
    }

    private void aab(cqe cqe2) {
        assert (this.qsi);
        assert (cqe2 != null);
        assert (cqe2.qsb != null);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        if (cqe2.qsa == null) {
            sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage.OPERATION.CREATE;
            cqe2.qsa = this.MessageDelegator.kbu();
        } else {
            sFGuiMarkerRequestMessage.ahxr = this.qsj ? SFGuiMarkerRequestMessage.OPERATION.CREATE : SFGuiMarkerRequestMessage.OPERATION.MODIFY;
        }
        sFGuiMarkerRequestMessage.lkt = cqe2.qsa;
        sFGuiMarkerRequestMessage.ahxs = cqe2.qsb;
        sFGuiMarkerRequestMessage.Texture = cqe2.Texture;
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uoo;
        sFGuiMarkerRequestMessage.ahxt = cqe2.Position;
        sFGuiMarkerRequestMessage.Rotation = cqe2.Rotation;
        sFGuiMarkerRequestMessage.qsc = cqe2.qsc;
        this.MessageDelegator.abd((SFMessageBase)sFGuiMarkerRequestMessage);
    }

    private void adf(int n, int n2) {
        assert (this.qsi);
        assert (n > 0);
        cqj cqj2 = (cqj)this.qsd.get(n);
        if (cqj2 == null) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)("updatePartyMemberInfo() Could not find memberinfo for member " + n));
            return;
        }
        cqj2.dak = n2;
        this.qsh = true;
    }

    private void aaa(atr atr2) {
        assert (atr2 != null);
        assert (atr2.dhv > 0);
        assert (atr2.goz > 0);
        if ((atr2.goz & 1) > 0) {
            this.aab(atr2.gpk, atr2.eiy, atr2.dak, atr2.ResourceType);
        }
        if ((atr2.goz & 2) > 0 && !this.qsd.containsKey(atr2.gpk)) {
            this.aab(atr2.gpk, atr2.eiy, atr2.dak, atr2.ResourceType);
        }
        if ((atr2.goz & 8) > 0) {
            this.adf(atr2.gpk, atr2.dak);
        }
        if ((atr2.goz & 4) > 0) {
            this.bhf(atr2.gpk);
        }
    }

    private void aaa(gwt gwt2) {
        assert (this.Initialized);
        if (gwt2.gqs <= 0) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)"handleSystemCompositeUpdateMessage() StateObjectID is invalid.");
            return;
        }
        if (gwt2.ajzz == null) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)"handleSystemCompositeUpdateMessage() PropertyUpdates array is null.");
            return;
        }
        if (this.aab(gwt2)) {
            return;
        }
        cqj cqj2 = (cqj)this.qsd.get(gwt2.gqs);
        if (cqj2 == null) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)("handleSystemCompositeUpdateMessage() Could not find memberinfo for member " + gwt2.gqs));
            return;
        }
        cqe cqe2 = cqj2.qss;
        assert (cqe2 != null);
        boolean bl = false;
        block13: for (asq asq2 : gwt2.ajzz) {
            switch (asq2.dhv) {
                case 5: {
                    SFVector3 sFVector3;
                    nip nip2 = ((asp)asq2).gls;
                    if (nip2 == null) {
                        nhv.aav((int)5, (String)"SFPartyClient", (String)"handleSystemCompositeUpdateMessage() DataArray is null.");
                        continue block13;
                    }
                    cqe2.Position = sFVector3 = nip2.shh();
                    continue block13;
                }
                case 1: {
                    cqj2.FirstName = ((asu)asq2).Value;
                    bl = true;
                    continue block13;
                }
                case 2: {
                    cqj2.LastName = ((asu)asq2).Value;
                    bl = true;
                    continue block13;
                }
                case 3: {
                    cqj2.fjk = ((asu)asq2).Value;
                    continue block13;
                }
                case 4: {
                    cqj2.han = ((asu)asq2).Value;
                    continue block13;
                }
                case 352: {
                    ate ate2 = (ate)asq2;
                    cqj2.jhb = ate2.cxp;
                    cqj2.MaxHealth = ate2.gnw;
                    continue block13;
                }
                case 400: {
                    ate ate3 = (ate)asq2;
                    cqj2.jia = ate3.cxp;
                    cqj2.bjdg = ate3.gnw;
                    continue block13;
                }
                case 384: {
                    ate ate4 = (ate)asq2;
                    cqj2.jhk = ate4.cxp;
                    cqj2.cezg = ate4.gnw;
                    continue block13;
                }
                case 6: {
                    continue block13;
                }
                case 7: {
                    continue block13;
                }
                case 4103: {
                    cqj2.cnre = ((atn)asq2).Value;
                    continue block13;
                }
                default: {
                    int n = cqg.ezg(asq2.dhv);
                    if (n > 0 && asq2 instanceof atn) {
                        cqj2.cnrf[n] = ((atn)asq2).Value;
                        continue block13;
                    }
                    nhv.aav((int)5, (String)"SFPartyClient", (String)("handleSystemCompositeUpdateMessage() Unhandled propertyupdate received: " + String.valueOf(asq2)));
                    continue block13;
                }
            }
        }
        if (bl) {
            cqe2.qsb = new nly(cqj2.FirstName + " " + cqj2.LastName);
        }
        this.qsh = true;
    }

    private void aab(gze gze2) {
        if (gze2.ajzz == null) {
            nhv.aav((int)5, (String)"SFPartyClient", (String)"handleSystemSubscriptionEventMessage() PropertyUpdates array is null.");
            return;
        }
        if (!this.Initialized) {
            this.adp = gze2.aej().getNodeID();
            cnpo = net.abd((int)this.adp, (SFGUID)this.GUID);
            cnpp = this.GUID;
        }
        asq[] asqArray = gze2.ajzz;
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i].dhv == 1) continue;
            if (asqArray[i] instanceof atr) {
                this.aaa((atr)asqArray[i]);
                continue;
            }
            nhv.aav((int)5, (String)"SFPartyClient", (String)("handleSystemSubscriptionEventMessage() Unhandled propertyupdate received: " + asqArray[i].getClass().getName()));
            nhv.aav((int)5, (String)"SFPartyClient", (String)("handleSystemSubscriptionEventMessage() PropertyID=" + asqArray[i].dhv));
        }
    }

    private static int ezg(int n) {
        for (int i = 1; i <= 7; ++i) {
            if (qsz.elk((int)i) != n) continue;
            return i;
        }
        return 0;
    }
}

