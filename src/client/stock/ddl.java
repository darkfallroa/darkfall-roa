// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ddl
extends cgf
implements cgj {
    private final double tvx = 10.0;
    private final Map tvy = ner.rzk();
    private static final int chze = 0;
    private final Map tvz = ner.rzk();
    private final Map twa = ner.rzk();
    private int dah = 1;
    private final Map twb = SFGamelogicInfo.sea();
    private final SFListItemTree twc = SFGamelogicInfo.sby();
    private dfb twd = null;
    private dff twe = null;
    private dut twf = null;
    protected List mua = ner.rzj();
    private int qcl = 0;

    private static SFGUID bsl(SFGUID sFGUID) {
        assert (sFGUID != null);
        return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
    }

    @Override
    public void initialize() {
        super.initialize();
        if (nju.cjmg) {
            nhv.aav(3, "SFChestManager", "initialize() instance node - dynamic chests, dynamic loot and world events are not spawned on a satellite.");
            return;
        }
        this.twd = new dfb(this);
        this.twd.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.twd);
        this.twe = new dff(this);
        this.twe.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.twe);
        this.twf = new dut(this);
        this.twf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.twf);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6152: {
                this.aaa((gol)sFMessageBase);
                break;
            }
            case 7982: {
                this.aae((fxa)sFMessageBase);
                break;
            }
            case 9251: {
                this.aab((fov)sFMessageBase);
                break;
            }
            case 6170: {
                got got2 = (got)sFMessageBase;
                if (this.twf == null) break;
                if (got2.cqyn != -1) {
                    this.twf.acy(got2.ziw, got2.cqyn == 1);
                    break;
                }
                if (got2.ziw == -2) {
                    this.twf.cep(got2.aej().getNodeID());
                    break;
                }
                this.twf.ceo(got2.ziw);
                break;
            }
            case 6173: {
                if (this.twf == null) break;
                this.twf.aaa((qam)sFMessageBase);
                break;
            }
            case 6174: {
                this.aaa((qhh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gol gol2) {
        double d;
        double d2;
        gom gom2 = (gom)this.MessageDelegator.aap(6153, this.GUID, gol2.aej());
        this.MessageDelegator.aab(gol2, gom2);
        gom2.nra = null;
        if (gol2.dcl <= 0) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.SourceObjectGUID == null) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.ajmt == null) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.ajmu <= 0) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (!this.twc.adz(gol2.ajmu, SFResourceConstants.ujv)) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (!this.twc.adz(gol2.ajmu, SFResourceConstants.ujz) && !this.twb.containsKey(gol2.ajmu)) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        boolean bl = SFResourceConstants.brm(gol2.ajmu);
        if (this.tvy.containsKey(ddl.bsl(gol2.ajmt)) && (d2 = ((Double)this.tvy.get(ddl.bsl(gol2.ajmt))).doubleValue()) > (d = this.MessageDelegator.fcs().TotalTime)) {
            this.MessageDelegator.abd(gom2);
            nlg nlg2 = this.bpu(gol2.ajmu);
            this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, nlg2);
            return;
        }
        int n = -1;
        if (bl) {
            n = SFResourceConstants.brz(gol2.ajmu);
            if (n <= 0) {
                this.MessageDelegator.abd(gom2);
                return;
            }
        } else {
            if (this.twc.adz(gol2.ajmu, SFResourceConstants.ujw)) {
                gom2.nra = this.twd != null && this.twd.azz(gol2.ajmt) ? this.bps(gol2.ajmu) : null;
            } else if (this.twf != null && this.twf.bdo(gol2.ajmt)) {
                gom2.nra = this.twf.bdp(gol2.ajmt);
            } else if (this.twf != null && this.twf.boy(gol2.ajmt)) {
                gom2.nra = this.twf.boz(gol2.ajmt);
            } else if (this.twf != null && SFResourceConstants.bqv(gol2.ajmu)) {
                nhv.aav(0, "SFChestManager", "handleOpenChestRequest() WE resourceType fallback: ChestGUID=" + String.valueOf(gol2.ajmt) + " ChestResourceType=" + gol2.ajmu + " (" + this.twc.dww(gol2.ajmu) + ")");
                gom2.nra = this.twf.aay(gol2.ajmu, gol2.ajmt);
            } else if (this.twc.adz(gol2.ajmu, SFResourceConstants.ujx)) {
                gom2.nra = this.twe != null && this.twe.baa(gol2.ajmt) ? this.bpt(gol2.ajmu) : null;
            } else {
                if (this.twc.adz(gol2.ajmu, SFResourceConstants.ujz)) {
                    gol2.bfa(net.bpau);
                    this.MessageDelegator.abd(gol2);
                    return;
                }
                gom2.nra = this.acc(gol2.ajmt, gol2.ajmu);
            }
            this.MessageDelegator.abd(gom2);
            if (gom2.nra == null) {
                nlg nlg3 = this.bpu(gol2.ajmu);
                this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, nlg3);
            } else {
                nlg nlg4 = this.bpu(gol2.ajmu);
                if (gol2.ajmu == SFResourceConstants.umf) {
                    this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_FOUND_ITEM, nlg4);
                } else if (gol2.ajmu == SFResourceConstants.ucz || gol2.ajmu == SFResourceConstants.udb || gol2.ajmu == SFResourceConstants.uda) {
                    if (gom2.nra.length > 0) {
                        nlg nlg5 = SFResourceConstants.bru(gom2.nra[0].ResourceType);
                        int n2 = gom2.nra[0].gjm;
                        this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_CHEST_WAS_HARVESTED, new nmc("" + n2), nlg5);
                    }
                } else {
                    this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_CHEST_WAS_OPENED, nlg4);
                }
            }
            this.aab(gol2.dcl, gom2.nra);
            return;
        }
        assert (n > 0);
        int n3 = this.dah++;
        this.tvz.put(n3, new goj[]{gol2, gom2});
        d = this.MessageDelegator.fcs().TotalTime + 10.0;
        this.twa.put(n3, d);
        fou fou2 = (fou)this.MessageDelegator.aap(9250, this.GUID, gol2.SourceObjectGUID);
        fou2.blt(n3);
        fou2.agv(10.0);
        fou2.awv(false);
        this.MessageDelegator.abd(fou2);
    }

    private void aab(fov fov2) {
        Double d = (Double)this.twa.get(fov2.hqo());
        goj[] gojArray = (goj[])this.tvz.get(fov2.hqo());
        if (d == null || gojArray == null) {
            return;
        }
        gol gol2 = (gol)gojArray[0];
        gom gom2 = (gom)gojArray[1];
        if (!fov2.aej().equals(gol2.SourceObjectGUID)) {
            return;
        }
        this.MessageDelegator.abd(gom2);
        this.twa.remove(fov2.hqo());
        this.tvz.remove(fov2.hqo());
    }

    private void aau(Integer n) {
        goj[] gojArray = (goj[])this.tvz.get(n);
        gol gol2 = (gol)gojArray[0];
        gom gom2 = (gom)gojArray[1];
        gom2.nra = null;
        if (!this.tvy.containsKey(ddl.bsl(gol2.ajmt)) || (Double)this.tvy.get(ddl.bsl(gol2.ajmt)) <= this.MessageDelegator.fcs().TotalTime) {
            gom2.nra = this.acc(gol2.ajmt, gol2.ajmu);
        }
        if (gom2.nra == null) {
            this.MessageDelegator.abd(gom2);
            nlg nlg2 = this.bpu(gol2.ajmu);
            this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_IS_EMPTY, nlg2);
            this.tvz.remove(n);
            return;
        }
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.GUID, gol2.SourceObjectGUID);
        fwz2.nhn = n;
        fwz2.ResourceType = SFResourceConstants.brz(gol2.ajmu);
        fwz2.gjm = 1;
        this.MessageDelegator.abd(fwz2);
    }

    private void aae(fxa fxa2) {
        goj[] gojArray = (goj[])this.tvz.remove(fxa2.nhn);
        if (gojArray == null) {
            return;
        }
        gol gol2 = (gol)gojArray[0];
        gom gom2 = (gom)gojArray[1];
        if (fxa2.aikt) {
            nlg nlg2 = this.bpu(gol2.ajmu);
            this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_CHEST_WAS_OPENED, nlg2);
            this.aab(gol2.dcl, gom2.nra);
        } else {
            nhv.aav(5, "SFChestManager", "handleResourceRemoveResponse() Key was not removed from " + String.valueOf(fxa2.aej()));
            nlg nlg3 = SFResourceConstants.bru(fxa2.ResourceType);
            if (nlg3 == null) {
                nlg3 = new nmc("Unknown");
            }
            nlg nlg4 = this.bpu(gol2.ajmu);
            this.aaa(gol2.dcl, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_KEY_NOT_FOUND, nlg3, nlg4);
            this.tvy.remove(ddl.bsl(gol2.ajmt));
            gom2.nra = null;
        }
        this.MessageDelegator.abd(gom2);
    }

    private void aaa(qhh qhh2) {
        qhi qhi2 = (qhi)this.MessageDelegator.aap(6175, this.GUID, qhh2.aej());
        if (qhh2.ajmt != null) {
            Double d = (Double)this.tvy.get(ddl.bsl(qhh2.ajmt));
            double d2 = this.MessageDelegator.fcs().TotalTime;
            if (d != null && d > d2) {
                qhi2.cewp = (float)(d - d2);
            }
        }
        this.MessageDelegator.abd(qhi2);
    }

    private ddr[] bps(int n) {
        assert (n > 0);
        ddk ddk2 = (ddk)this.twb.get(n);
        if (ddk2 == null) {
            return null;
        }
        ddr[] ddrArray = dds.aaa(ddk2);
        if (ddrArray != null && ddrArray.length == 0) {
            return null;
        }
        return ddrArray;
    }

    private ddr[] bpt(int n) {
        assert (n > 0);
        ddk ddk2 = (ddk)this.twb.get(n);
        if (ddk2 == null) {
            return null;
        }
        ddr[] ddrArray = dds.aaa(ddk2);
        if (ddrArray != null && ddrArray.length == 0) {
            return null;
        }
        return ddrArray;
    }

    private ddr[] acc(SFGUID sFGUID, int n) {
        double d;
        assert (sFGUID != null);
        assert (n > 0);
        ddk ddk2 = (ddk)this.twb.get(n);
        if (ddk2 == null) {
            return null;
        }
        double d2 = niu.six().siy();
        double d3 = d = d2 * (ddk2.tvt - ddk2.tvu) + ddk2.tvu;
        this.tvy.put(ddl.bsl(sFGUID), d += this.MessageDelegator.fcs().TotalTime);
        ddr[] ddrArray = dds.aaa(ddk2);
        if (ddrArray != null && ddrArray.length == 0) {
            return null;
        }
        return ddrArray;
    }

    private nlg bpu(int n) {
        nlg nlg2 = SFResourceConstants.bru(n);
        if (nlg2 == null) {
            nlg2 = new nmc("Unknown");
        }
        return nlg2;
    }

    private void aaa(int n, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (n > 0);
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = net.acu(net.bpdb, n);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(int n, ddr[] ddrArray) {
        if (ddrArray == null) {
            return;
        }
        if (ddrArray.length == 0) {
            return;
        }
        for (int i = 0; i < ddrArray.length; ++i) {
            if (ddrArray[i] == null || !this.bpv(ddrArray[i].ResourceType)) continue;
            this.aaa(n, SFChatConstants$ChatNotificationType.NOTIFICATION_CHEST_EPIC_ITEM, SFResourceConstants.bru(ddrArray[i].ResourceType));
        }
    }

    public boolean bpv(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdl)) {
            return true;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdm)) {
            return true;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vcv)) {
            return true;
        }
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfa);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Iterator iterator = this.twa.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (sFGameTime.TotalTime < (Double)entry.getValue()) continue;
            this.aau((Integer)entry.getKey());
            iterator.remove();
        }
    }

    private void aab(int n, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (n > 0);
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = net.acu(net.bpdb, n);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    public final List ifd() {
        return this.mua;
    }

    public final void acw(List list) {
        this.mua = list;
    }

    public int bsb() {
        if (this.mua.isEmpty()) {
            return -1;
        }
        int n = this.qcl++;
        if (this.qcl >= this.mua.size()) {
            this.qcl = 0;
        }
        return ((SFNodeInfo)this.mua.get((int)n)).NodeID;
    }
}

