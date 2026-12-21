// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cgk
extends cgf
implements cgj {
    private Map oxn = ner.rzk();
    private Set oxo = ner.rzl();
    private Set oxp = ner.rzl();
    private Set oxq = ner.rzl();
    private Set oxr = ner.rzl();
    private Set oxs = ner.rzl();
    private Map oxt = ner.rzk();
    private Map oxu = ner.rzk();
    private Map oxv = ner.rzk();
    private Map oxw = ner.rzk();
    private cgs oxx = null;
    private cuv oxy = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        agi agi2;
        afm afm2;
        String string;
        cqy cqy2;
        Iterator iterator;
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        if (!this.oxo.isEmpty()) {
            iterator = this.oxo.iterator();
            while (iterator.hasNext()) {
                cqy2 = (cre)iterator.next();
                if (cqy2 == null || cqy2.gdz() == null || cqy2.gdz().gaw() == null) continue;
                iterator.remove();
                string = "";
                afm2 = cqy2.gvy().acx(1328);
                if (afm2 != null && afm2 instanceof agi) {
                    agi2 = (agi)afm2;
                    string = agi2.aqc();
                }
                this.aaa(cqy2.getGUID(), cqy2.gdz().gav(), SFResourceConstants.upv, string);
            }
        }
        if (!this.oxp.isEmpty()) {
            iterator = this.oxp.iterator();
            while (iterator.hasNext()) {
                cqy2 = (crc)iterator.next();
                if (cqy2 == null || cqy2.gdz() == null || cqy2.gdz().gaw() == null) continue;
                iterator.remove();
                string = "";
                afm2 = cqy2.gvy().acx(1328);
                if (afm2 != null && afm2 instanceof agi) {
                    agi2 = (agi)afm2;
                    string = agi2.aqc();
                }
                this.aaa(cqy2.getGUID(), cqy2.gdz().gav(), SFResourceConstants.upu, string);
            }
        }
        if (!this.oxq.isEmpty()) {
            iterator = this.oxq.iterator();
            while (iterator.hasNext()) {
                cqy2 = (crk)iterator.next();
                if (cqy2 == null || cqy2.gdz() == null || cqy2.gdz().gaw() == null) continue;
                iterator.remove();
                string = "";
                afm2 = cqy2.gvy().acx(1328);
                if (afm2 != null && afm2 instanceof agi) {
                    agi2 = (agi)afm2;
                    string = agi2.aqc();
                }
                this.aaa(cqy2.getGUID(), cqy2.gdz().gav(), SFResourceConstants.upu, string);
            }
        }
        if (!this.oxr.isEmpty()) {
            iterator = this.oxr.iterator();
            while (iterator.hasNext()) {
                cqy2 = (crm)iterator.next();
                if (cqy2 == null || cqy2.gdz() == null || cqy2.gdz().gaw() == null) continue;
                iterator.remove();
                string = "";
                afm2 = cqy2.gvy().acx(1328);
                if (afm2 != null && afm2 instanceof agi) {
                    agi2 = (agi)afm2;
                    string = agi2.aqc();
                }
                this.aaa(cqy2.getGUID(), cqy2.gdz().gav(), SFResourceConstants.upu, string);
            }
        }
    }

    public void aaa(cgs cgs2) {
        this.oxx = cgs2;
    }

    public cuv fvk() {
        return this.oxy;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
        this.oxx.aaa(this.oxy);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.oxx = new cgs();
            this.oxx.setGUID(net.bpbu);
            this.MessageDelegator.aaa(this.oxx);
            this.Initialized = true;
        }
    }

    public void aaa(cqy cqy2) {
        assert (cqy2 != null);
        switch (cqy2.getObjectType()) {
            case 101: {
                this.aaa((cre)cqy2);
                break;
            }
            case 100: {
                this.oxx.aaa((crg)cqy2);
                break;
            }
            case 159: {
                this.aaa((cri)cqy2);
                break;
            }
            case 148: {
                this.aaa((crc)cqy2);
                break;
            }
            case 102: {
                this.aaa((crk)cqy2);
                break;
            }
            case 147: {
                this.aaa((crm)cqy2);
                break;
            }
            case 139: {
                break;
            }
            default: {
                nhv.aav(5, "SFBindStoneManagement", "notifyBindStoneCreated() Invalid bindstone provided: '" + bbi.aqq(cqy2.getObjectType()) + "'");
                return;
            }
        }
    }

    public void aab(cqy cqy2) {
        this.aao(cqy2.getObjectType(), cqy2.getGUID());
    }

    public void aao(int n, SFGUID sFGUID) {
        assert (sFGUID != null);
        switch (n) {
            case 101: {
                this.aua(sFGUID);
                break;
            }
            case 100: {
                this.oxx.aui(sFGUID);
                break;
            }
            case 159: {
                this.auc(sFGUID);
                break;
            }
            case 148: {
                this.aud(sFGUID);
                break;
            }
            case 102: {
                this.aub(sFGUID);
                break;
            }
            case 147: {
                this.aue(sFGUID);
                break;
            }
            case 139: {
                break;
            }
            default: {
                nhv.aav(5, "SFBindStoneManagement", "notifyBindStoneRemoved() Invalid bindstone provided: '" + bbi.aqq(n) + "'");
                return;
            }
        }
    }

    private void aaa(cri cri2) {
        cgx cgx2 = (cgx)this.oxw.get(cri2.getGUID());
        if (cgx2 != null) {
            return;
        }
        cgx2 = new cgx();
        cgx2.ozx = cri2;
        this.oxw.put(cri2.getGUID(), cgx2);
    }

    private void aaa(cre cre2) {
        assert (cre2 != null);
        cgm cgm2 = (cgm)this.oxn.get(cre2.getGUID());
        if (cgm2 != null) {
            nhv.aav(5, "SFBindStoneManagement", "handleChaosStoneCreated() ChaosStoneInfo for chaosstone " + String.valueOf(cre2.getGUID()) + " already exists.");
            return;
        }
        cgm2 = new cgm();
        cgm2.oyb = cre2;
        this.oxn.put(cgm2.oyb.getGUID(), cgm2);
    }

    public void abq(cdi cdi2) {
        cgm cgm2 = this.fvl();
        if (cgm2 == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("No glyphs found within range!"));
            return;
        }
        fgq fgq2 = (fgq)this.MessageDelegator.aap(19975, this.getGUID(), net.dgh);
        fgq2.jmw = cgm2.oyb.getGUID();
        fgq2.esv = cdi2.getGUID();
        fgq2.ahiq = true;
        this.MessageDelegator.abc(fgq2);
    }

    public void unw() {
        cgm cgm2 = this.fvl();
        if (cgm2 == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("No glyphs found within range!"));
            return;
        }
        qcl qcl2 = (qcl)this.MessageDelegator.aap(20028, this.getGUID(), net.dgh);
        qcl2.jmw = cgm2.oyb.getGUID();
        gxx gxx2 = (gxx)this.MessageDelegator.aap(11078, this.getGUID(), net.dgh);
        gxx2.akcd = qcl2;
        this.MessageDelegator.abc(gxx2);
    }

    private void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    public SFGUID wwk() {
        if (this.oxy == null || this.oxy.gdz() == null) {
            return null;
        }
        float f = Float.MAX_VALUE;
        SFGUID sFGUID = null;
        for (cgx cgx2 : this.oxw.values()) {
            if (cgx2 == null || cgx2.ozx == null || cgx2.ozx.dxc() == null) continue;
            SFVector3 sFVector3 = this.oxy.gdz().gav();
            sFVector3.subtract(cgx2.ozx.dxc());
            float f2 = sFVector3.length();
            if (!(f2 <= cgx2.ozx.dxb()) || !(f2 < f)) continue;
            f = f2;
            sFGUID = cgx2.ozx.getGUID();
        }
        return sFGUID;
    }

    public cgm fvl() {
        float f = Float.MAX_VALUE;
        cgm cgm2 = null;
        Collection collection = this.oxn.values();
        for (cgm cgm3 : collection) {
            if (cgm3.oyb.gwv() == null || this.aab(cgm3.oyb)) continue;
            SFVector3 sFVector3 = this.oxy.gdz().gav();
            sFVector3.subtract(cgm3.oyb.gdz().gaw());
            float f2 = sFVector3.length();
            if (!(f2 < 10.0f) || !(f2 < f)) continue;
            f = f2;
            cgm2 = cgm3;
        }
        return cgm2;
    }

    private boolean aab(cre cre2) {
        if (cre2 == null || cre2.gvy() == null) {
            return false;
        }
        afm afm2 = cre2.gvy().acx(1328);
        if (!(afm2 instanceof agi)) {
            return false;
        }
        return SFDarkfallConfig.cbl(((agi)afm2).aqc());
    }

    private void aaa(crc crc2) {
        assert (crc2 != null);
        cgl cgl2 = (cgl)this.oxu.get(crc2.getGUID());
        if (cgl2 != null) {
            nhv.aav(5, "SFBindStoneManagement", "handleCapitalStoneCreated() CapitalStone for greaterstone " + String.valueOf(crc2.getGUID()) + " already exists.");
            return;
        }
        cgl2 = new cgl();
        cgl2.oya = crc2;
        this.oxu.put(cgl2.oya.getGUID(), cgl2);
        this.oxp.add(crc2);
    }

    private void aaa(crk crk2) {
        assert (crk2 != null);
        cgy cgy2 = (cgy)this.oxt.get(crk2.getGUID());
        if (cgy2 != null) {
            nhv.aav(5, "SFBindStoneManagement", "handleGreaterStoneCreated() GreaterStoneInfo for greaterstone " + String.valueOf(crk2.getGUID()) + " already exists.");
            return;
        }
        cgy2 = new cgy();
        cgy2.ozy = crk2;
        this.oxt.put(cgy2.ozy.getGUID(), cgy2);
        this.oxq.add(crk2);
    }

    private void aaa(crm crm2) {
        assert (crm2 != null);
        chc chc2 = (chc)this.oxv.get(crm2.getGUID());
        if (chc2 != null) {
            nhv.aav(5, "SFBindStoneManagement", "handleMinorStoneCreated() MinorStoneInfo for minorstone " + String.valueOf(crm2.getGUID()) + " already exists.");
            return;
        }
        chc2 = new chc();
        chc2.pag = crm2;
        this.oxv.put(chc2.pag.getGUID(), chc2);
        this.oxr.add(crm2);
    }

    private void aua(SFGUID sFGUID) {
        assert (sFGUID != null);
        cgm cgm2 = (cgm)this.oxn.remove(sFGUID);
        if (cgm2 == null) {
            nhv.aav(5, "SFBindStoneManagement", "handleChaosStoneRemoved() Could not find chaosstoneinfo for chaosstone " + String.valueOf(sFGUID));
            return;
        }
        this.oxo.remove(cgm2.oyb);
        if (cgm2.oyb != null && this.oxs.contains(cgm2.oyb.getGUID())) {
            this.auf(cgm2.oyb.getGUID());
        }
    }

    private void aub(SFGUID sFGUID) {
        assert (sFGUID != null);
        cgy cgy2 = (cgy)this.oxt.remove(sFGUID);
        if (cgy2 == null) {
            nhv.aav(5, "SFBindStoneManagement", "handleGreaterStoneRemoved() Could not find greaterstoneinfo for greaterstone " + String.valueOf(sFGUID));
            return;
        }
        this.oxq.remove(cgy2.ozy);
        if (cgy2.ozy != null && this.oxs.contains(cgy2.ozy.getGUID())) {
            this.auf(cgy2.ozy.getGUID());
        }
        nhv.aav(0, "SFBindStoneManagement", "handleGreaterStoneRemoved() Removed " + String.valueOf(cgy2));
    }

    private void auc(SFGUID sFGUID) {
        cgx cgx2 = (cgx)this.oxw.remove(sFGUID);
        if (cgx2 == null) {
            return;
        }
        if (cgx2.ozx == null) {
            return;
        }
    }

    private void aud(SFGUID sFGUID) {
        assert (sFGUID != null);
        cgl cgl2 = (cgl)this.oxu.remove(sFGUID);
        if (cgl2 == null) {
            nhv.aav(5, "SFBindStoneManagement", "handleMinorStoneRemoved() Could not find minorstoneinfo for minorstone " + String.valueOf(sFGUID));
            return;
        }
        this.oxr.remove(cgl2.oya);
        if (cgl2.oya != null && this.oxs.contains(cgl2.oya.getGUID())) {
            this.auf(cgl2.oya.getGUID());
        }
        nhv.aav(0, "SFBindStoneManagement", "handleGreaterStoneRemoved() Removed " + String.valueOf(cgl2));
    }

    private void aue(SFGUID sFGUID) {
        assert (sFGUID != null);
        chc chc2 = (chc)this.oxv.remove(sFGUID);
        if (chc2 == null) {
            nhv.aav(5, "SFBindStoneManagement", "handleMinorStoneRemoved() Could not find minorstoneinfo for minorstone " + String.valueOf(sFGUID));
            return;
        }
        this.oxr.remove(chc2.pag);
        if (chc2.pag != null && this.oxs.contains(chc2.pag.getGUID())) {
            this.auf(chc2.pag.getGUID());
        }
        nhv.aav(0, "SFBindStoneManagement", "handleGreaterStoneRemoved() Removed " + String.valueOf(chc2));
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, int n, String string) {
        if (this.oxs.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = n;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.oxs.add(sFGUID);
    }

    private void auf(SFGUID sFGUID) {
        if (!this.oxs.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.oxs.remove(sFGUID);
    }
}

