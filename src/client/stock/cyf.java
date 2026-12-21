// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyf
extends cgf
implements cgj {
    private final cyg smc;
    private static final String smd = "COMMON";
    private static final String sme = "OUTER";
    private static final String smf = "DANGER";
    private static final List smg = ner.rzj();
    private static final List smh = ner.rzj();
    private static final List smi = ner.rzj();
    private static final SFVector3 smj = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float smk = 0.75f;
    private static final float sml = 0.5f;
    private Random cba = new Random();
    private double smm = 0.0;
    private boolean smn = false;
    private SFVector3 smo = null;
    private String eyr = null;
    private ded smp = null;
    private double smq = 0.0;
    private String smr = null;

    public cyf(cyg cyg2, SFGameTime sFGameTime) {
        this.smc = cyg2;
        for (String string : cyi.snr) {
            smg.add(string);
        }
        for (String string : cyi.sns) {
            smh.add(string);
        }
        for (String string : cyi.snt) {
            smi.add(string);
        }
        this.aey(sFGameTime.TotalTime);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.smn) {
            return;
        }
        if (sFGameTime.TotalTime >= this.smm) {
            this.smq = sFGameTime.TotalTime;
            if (!this.hqb()) {
                this.aey(this.smq);
                return;
            }
            cys cys2 = this.smc.hqp();
            if (cys2 == null) {
                this.aey(this.smq);
                return;
            }
            cys cys3 = cys2.htz();
            if (cys3 == null) {
                this.aey(this.smq);
                return;
            }
            SFGUID sFGUID = cys3.htl();
            if (sFGUID == null) {
                this.aey(this.smq);
                return;
            }
            this.smo = this.smc.gdz().gav();
            if (!SFDarkfallConfig.aji(this.smo)) {
                this.aey(this.smq);
                return;
            }
            this.eyr = SFDarkfallConfig.ajj(this.smo);
            if (this.eyr == null) {
                this.aey(this.smq);
                return;
            }
            if (smg.contains(this.eyr)) {
                this.smr = smd;
            } else if (smh.contains(this.eyr)) {
                this.smr = sme;
            } else if (smi.contains(this.eyr)) {
                this.smr = smf;
            }
            if (this.smr == null) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_INVALID_FISHING_TILE, new nlg[0]);
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_INVALID_FISHING_TILE, new nlg[0]);
                this.aey(this.smq);
                return;
            }
            this.smp = dho.byi(this.smc.getResourceType());
            if (this.smp == null) {
                nhv.aav(5, "SFBoatFishingManager", "createHarvestedResource() No resourceharvestinginfo found for boat '" + SFGamelogicInfo.sby().dww(this.smc.getResourceType()) + "'");
                this.aey(Double.MAX_VALUE);
                assert (false);
                return;
            }
            cxj cxj2 = this.smc.hpz().hkj();
            cdl cdl2 = cxj2.hag();
            if (cdl2 == null || !(cdl2 instanceof cdp)) {
                this.aey(this.smq);
                return;
            }
            cdp cdp2 = (cdp)cdl2;
            cdb cdb2 = cdp2.fgb();
            if (cdb2 == null || !(cdb2 instanceof cec)) {
                this.aey(this.smq);
                return;
            }
            cec cec2 = (cec)cdb2;
            cea cea2 = cec2.fmk();
            if (cea2 == null) {
                this.aey(this.smq);
                return;
            }
            int n = cea2.fqb();
            if (n >= cye.blr(this.smc.hpz().getResourceType())) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISH_BARREL_FULL, new nlg[0]);
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_FISH_BARREL_FULL, new nlg[0]);
                this.aey(sFGameTime.TotalTime);
                return;
            }
            this.smo.y += 0.5f;
            this.aab(this.smo, smj, 0.75f);
            this.smn = true;
            return;
        }
    }

    private void aab(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector32);
        mhp2.setLength(f);
        mhp2.acom = true;
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (!this.smn) {
            assert (false);
            this.aey(this.smq);
            return;
        }
        if (!this.hqb()) {
            this.aey(this.smq);
            return;
        }
        if (mrn2.ResourceTypes == null) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        SFGUID sFGUID = null;
        SFVector3 sFVector3 = null;
        float f = Float.MAX_VALUE;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ResourceTypes[i] != SFResourceConstants.vbm || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            sFVector3 = mrn2.aghs[i];
            sFGUID = mrn2.ajev[i];
        }
        if (sFGUID == null || sFVector3 == null) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        this.aby(sFGUID, SFResourceConstants.vbm);
    }

    private void aby(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        if (n < 0) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        gob gob2 = (gob)this.MessageDelegator.aap(6166, this.GUID, net.bpgr);
        gob2.ajg = sFGUID;
        gob2.ResourceType = n;
        gob2.acom = true;
        gob2.ajmo = this.smc.getResourceType();
        this.MessageDelegator.abd(gob2);
    }

    private void aaa(goc goc2) {
        if (!this.smn) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        if (!this.hqb()) {
            this.aey(this.smq);
            return;
        }
        if (goc2.ajmp) {
            gnt gnt2 = (gnt)this.MessageDelegator.aap(6160, this.GUID, net.bozr);
            gnt2.ajmc = this.smc.gwa() + "_" + this.smr;
            gnt2.ResourceType = this.smc.getResourceType();
            gnt2.ajmd = this.MessageDelegator.kbz().getTimeInMillis();
            gnt2.acom = true;
            this.MessageDelegator.abd(gnt2);
            return;
        }
        this.aey(this.smq);
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_RESOURCE_WATER_EMPTY, new nlg[0]);
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_RESOURCE_WATER_EMPTY, new nlg[0]);
    }

    /*
     * WARNING - void declaration
     */
    private void aaa(gnu gnu2) {
        Comparable comparable;
        Object object;
        if (!this.smn) {
            this.aey(this.smq);
            assert (false);
            return;
        }
        if (!this.hqb()) {
            this.aey(this.smq);
            return;
        }
        Map map2 = ner.rzk();
        dea[] deaArray = gnu2.ajme;
        if (deaArray != null && deaArray.length > 0) {
            for (dea dea2 : deaArray) {
                object = (ddr[])map2.get(dea2.ResourceType);
                if (object == null) {
                    ddr ddr2 = new ddr();
                    ddr2.twr = false;
                    ddr2.caq = dea2.caq;
                    ddr2.gjm = dea2.gjm;
                    ddr2.ResourceType = dea2.ResourceType;
                    map2.put(dea2.ResourceType, ddr2);
                    continue;
                }
                ((ddr)object).gjm += dea2.gjm;
            }
        }
        ArrayList arrayList = ner.rzj();
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR;
        if (smg.contains(this.eyr)) {
            List list = this.smp.ubc;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_COMMON;
        } else if (smh.contains(this.eyr)) {
            List list = this.smp.ubd;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_OUTER;
        } else if (smi.contains(this.eyr)) {
            List list = this.smp.ube;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_BOAT_FISHING_SUCCESSFULL_DANGER;
        }
        int n = niu.six().ajx(1, 1);
        for (int i = 0; i < n; ++i) {
            void var4_9;
            object = dds.acx((List)var4_9);
            if (object == null) {
                nhv.aav(5, "SFBoatFishingManager", "createHarvestedResource() There are no items for HarvestingList '" + String.valueOf(var4_9));
                assert (false);
                continue;
            }
            for (Comparable comparable2 : object) {
                comparable = (ddr)map2.get(comparable2.ResourceType);
                if (comparable == null) {
                    map2.put(comparable2.ResourceType, comparable2);
                    continue;
                }
                comparable.gjm += comparable2.gjm;
            }
        }
        if (!map2.isEmpty()) {
            fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
            fnr2.ahvp = 0;
            fnr2.hig = SFFunctionConstants.nin;
            fnr2.SourceObjectGUID = this.smc.hpz().hkj().getGUID();
            fnr2.TargetObjectGUID = this.smc.hpz().hkj().getGUID();
            fnr2.nra = map2.values().toArray(new ddr[map2.size()]);
            fnr2.agxe = false;
            fnr2.ahuw = true;
            this.MessageDelegator.abd(fnr2);
            this.aaa(sFChatConstants$ChatNotificationType, new nlg[0]);
            for (Map.Entry entry : map2.entrySet()) {
                Comparable comparable2;
                int n2 = (Integer)entry.getKey();
                int n3 = ((ddr)entry.getValue()).gjm;
                comparable2 = new nly(SFResourceConstants.bsl(n2));
                comparable = new nly(String.valueOf(n3));
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_BOAT_FISHING_SUCCESSFULL, new nlg[]{comparable, comparable2});
            }
        }
        this.aey(this.smq);
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (sFChatConstants$ChatNotificationType == null) {
            return;
        }
        cys cys2 = this.smc.hqp();
        if (cys2 == null) {
            return;
        }
        cys cys3 = cys2.htz();
        if (cys3 == null) {
            return;
        }
        SFGUID sFGUID = cys3.htl();
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.bmt(sFGUID);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID2);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private boolean hqb() {
        if (!this.smc.hto()) {
            return false;
        }
        if (this.smc.gdz() == null) {
            return false;
        }
        cwh cwh2 = this.smc.hpz();
        if (cwh2 == null) {
            return false;
        }
        cxj cxj2 = cwh2.hkj();
        return cxj2 != null;
    }

    private void aey(double d) {
        this.smm = d + (double)this.cba.nextInt(121) + 60.0;
        this.smo = null;
        this.smn = false;
        this.eyr = null;
        this.smp = null;
        this.smq = 0.0;
        this.smr = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                nhv.aav(5, "SFBoatFishingManager", "receiveMessage()  System couldn't deliver message type :" + gxy2.akci + " to " + String.valueOf(gxy2.akcl));
                assert (false);
                this.aey(this.smq);
                break;
            }
            case 6161: {
                this.aaa((gnu)sFMessageBase);
                break;
            }
            case 6167: {
                this.aaa((goc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

