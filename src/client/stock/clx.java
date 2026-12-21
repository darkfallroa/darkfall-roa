// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class clx
extends cgf
implements cgj,
clr {
    private static final String qcb = "SFObeliskSystemManager";
    public static final boolean qcc = true;
    public static final int qcd = 10;
    public static final double qce = 10.0;
    public static final boolean qcf = false;
    public static final boolean qcg = false;
    public static final boolean qch = false;
    public static final boolean cjom = false;
    private boolean qci = false;
    private boolean muc = false;
    private boolean qcj = false;
    private List qck = ner.rzj();
    private int qcl = 0;
    private List qcm = new ArrayList();
    private List qcn = ner.rzj();
    private Map qco = ner.rzk();
    private Map qcp = ner.rzk();
    private Map qcq = ner.rzk();
    private Map qcr = ner.rzk();
    private Map qcs = ner.rzk();
    private Map qct = ner.rzk();
    private cly qcu;
    private List qcv = ner.rzj();
    private Set qcw = ner.rzl();

    @Override
    public void initialize() {
        super.initialize();
        List list = new dfe().ihz();
        this.qcu = new cly(this);
        this.qcu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qcu);
        this.qcn = new clw().acj(list);
        List list2 = new clw().gkn();
        if (list2 == null || list2.isEmpty()) {
            nhv.acz(qcb, "initialize: Resource spawn info list missing!");
            return;
        }
        for (clv clv2 : list2) {
            this.qco.put(clv2.gkl(), clv2.gkm());
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.muc && this.gkp()) {
            this.gkq();
        }
        if (!this.qcj && this.muc && this.gkp() && !this.qck.isEmpty()) {
            this.gko();
            this.gkr();
            this.qcj = true;
            this.qci = true;
            this.gku();
        }
        if (this.qcj && !this.qcp.isEmpty() && this.qcq.size() < 10) {
            this.gkw();
        }
    }

    private void gko() {
        for (clu clu2 : this.qcm) {
            if (!clu2.gkd()) continue;
            clu2.avt(null);
            if (clu2.gkg()) continue;
            this.aac(clu2);
        }
    }

    private boolean gkp() {
        return this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private void gkq() {
        this.muc = true;
        if (!SFDarkfallConfig.sah()) {
            gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
            this.MessageDelegator.abd(gyb2);
        } else {
            SFNodeInfo sFNodeInfo = new SFNodeInfo();
            sFNodeInfo.setNodeType("GameLogic");
            sFNodeInfo.setNodeID(300);
            SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
            gyc gyc2 = (gyc)this.MessageDelegator.aap(11101, this.getGUID(), this.getGUID());
            gyc2.akco = sFNodeInfoArray;
            this.receiveMessage(gyc2);
        }
    }

    private void gkr() {
        if (this.qco.isEmpty() || this.qcn.isEmpty()) {
            nhv.acy(qcb, "createObeliskChests() Missing info!");
            return;
        }
        Map map2 = this.gkt();
        for (cls cls2 : this.qcn) {
            int n;
            int n2 = cls2.gjc();
            nhv.acv(qcb, String.format("About to start spawning [%d] obelisks in area [%s]", n2, cls2.erb()));
            for (int i = 0; i < n2 && (n = cls2.aap(map2)) != -1; ++i) {
                clt clt2 = new clt(this, cls2, n);
                nhv.acv(qcb, String.format("New obelisk chest generated with resource type [%d] (%s)", n, SFGamelogicInfo.sby().dww(n)));
                clt2.setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa(clt2);
                this.qcp.put(clt2.getGUID(), clt2);
                Integer n3 = (Integer)map2.get(n);
                if (n3 == null) continue;
                map2.put(n, n3 - 1);
            }
            nhv.acv(qcb, String.format("Generated [%d] chests (Pending actual spawning)", this.qcp.keySet().size()));
        }
    }

    private Map gks() {
        Object object2;
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (Object object2 : this.qcm) {
            if (((clu)object2).gkg()) continue;
            int n = ((clu)object2).getResourceType();
            if (!hashMap.containsKey(n)) {
                hashMap.put(n, 1);
                continue;
            }
            hashMap.put(n, (Integer)hashMap.get(n) + 1);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.qcp.values());
        arrayList.addAll(this.qcr.values());
        object2 = arrayList.iterator();
        while (object2.hasNext()) {
            clt clt2 = (clt)object2.next();
            int n = clt2.getResourceType();
            if (!hashMap.containsKey(n)) {
                hashMap.put(n, 1);
                continue;
            }
            hashMap.put(n, (Integer)hashMap.get(n) + 1);
        }
        return hashMap;
    }

    private Map gkt() {
        Map map2 = this.gks();
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>(this.qco);
        for (Integer n : this.qco.keySet()) {
            Integer n2 = (Integer)map2.get(n);
            if (n2 == null) {
                n2 = 0;
            }
            hashMap.put(n, (Integer)this.qco.get(n) - n2);
        }
        return hashMap;
    }

    private void gku() {
        for (gco gco2 : this.qcv) {
            this.aab(gco2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 30722: {
                this.aaa((gcs)sFMessageBase);
                break;
            }
            case 6152: {
                this.aaa((gol)sFMessageBase);
                break;
            }
            case 30723: {
                this.aaa((gco)sFMessageBase);
                break;
            }
            case 11101: {
                this.aaa((gyc)sFMessageBase);
                break;
            }
            case 16645: {
                this.aai((feg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gja gja2) {
        this.qcu.aaa(gja2, this.qcm);
    }

    private void aaa(ghb ghb2) {
        this.qcu.aac(ghb2);
    }

    @Override
    public void aaa(clu clu2) {
        this.qcm.add(clu2);
    }

    private void aaa(gcs gcs2) {
        if (!gcs2.dwj()) {
            nhv.acz(qcb, "handleObeliskStatusUpdateMessage: Message validation failed!");
            return;
        }
        nhv.acv(qcb, String.format("handleObeliskStatusUpdateMessage: %s", gcs2.toString()));
        switch (gcs2.kkn()) {
            case 1: {
                this.aad(gcs2);
                break;
            }
            case 3: {
                this.aab(gcs2);
                break;
            }
            case 2: {
                this.aae(gcs2);
                break;
            }
            case 4: {
                this.aaf(gcs2);
                break;
            }
            case 5: {
                this.aag(gcs2);
                break;
            }
            case 6: {
                this.aah(gcs2);
                break;
            }
            case 7: {
                this.aac(gcs2);
                break;
            }
            default: {
                nhv.acz(qcb, String.format("handleObeliskStatusUpdateMessage: Invalid operation type [%d]", gcs2.kkn()));
            }
        }
    }

    private void aab(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            clu clu3 = new clu();
            SFGUID sFGUID = (SFGUID)this.qcs.remove(gcs2.bok());
            if (sFGUID == null) {
                nhv.acz(qcb, "Missing persistence GUID while creating new obelisk!");
                return;
            }
            clu3.ahh(sFGUID);
            clu3.avr(gcs2.bok());
            clu3.avt(gcs2.boo());
            clu3.aai(gcs2.getResourceType());
            clu3.aeg(gcs2.gjw());
            clu3.aaz(this.MessageDelegator.kbz().getTimeInMillis());
            this.qcm.add(clu3);
            nhv.acv(qcb, String.format("handlePlayerGotObeliskFromChestMessage: New obelisk created: [%s]", clu3.toString()));
        } else {
            clu2.avt(gcs2.boo());
            clu2.aai(gcs2.getResourceType());
            clu2.aeg(gcs2.gjw());
            nhv.acz(qcb, String.format("handlePlayerGotObeliskFromChestMessage: Existing obelisk updated: [%s]", clu2.toString()));
        }
    }

    private void aac(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handlePlayerCarryingObeliskLocationUpdate: Obelisk not found!");
            return;
        }
        if (clu2.boo() == null) {
            nhv.acz(qcb, "handlePlayerCarryingObeliskLocationUpdate: PSO GUID cannot be null!");
            return;
        }
        if (!clu2.boo().equals(gcs2.boo())) {
            nhv.acz(qcb, "handlePlayerCarryingObeliskLocationUpdate: PSO GUID mismatch!");
            return;
        }
        clu2.aeg(gcs2.gjw());
        nhv.acv(qcb, String.format("handlePlayerCarryingObeliskLocationUpdate: Obelisk updated: [%s]", clu2.toString()));
    }

    private void aad(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handlePlayerDroppedObeliskMessage: Obelisk not found!");
            return;
        }
        if (clu2.boo() == null) {
            nhv.acz(qcb, "handlePlayerDroppedObeliskMessage: PSO GUID cannot be null!");
            return;
        }
        if (!clu2.boo().equals(gcs2.boo())) {
            nhv.acz(qcb, "handlePlayerDroppedObeliskMessage: PSO GUID mismatch!");
            return;
        }
        if (clu2.getResourceType() != gcs2.getResourceType()) {
            nhv.acz(qcb, "handlePlayerDroppedObeliskMessage: Resource type mismatch!");
            return;
        }
        clu2.avt(null);
        clu2.aeg(gcs2.gjw());
        nhv.acz(qcb, String.format("handlePlayerDroppedObeliskMessage: Obelisk updated: [%s]", clu2.toString()));
    }

    private void aae(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromAltarMessage: Obelisk not found!");
            return;
        }
        if (clu2.gke() == null) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromAltarMessage: Altar GUID should not be null!");
            return;
        }
        if (!clu2.gke().equals(gcs2.gke())) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromAltarMessage: Altar GUID mismatch!");
            return;
        }
        clu2.avs(null);
        clu2.avt(gcs2.boo());
        clu2.aeg(gcs2.gjw());
        nhv.acz(qcb, String.format("handlePlayerPickedUpObeliskFromAltarMessage: Obelisk updated: [%s]", clu2.toString()));
    }

    private void aaf(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromGroundMessage: Obelisk not found!");
            return;
        }
        if (clu2.gke() != null) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromGroundMessage: Altar GUID should not be null!");
            return;
        }
        if (clu2.boo() != null) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromGroundMessage: PSO GUID should not be null!");
            return;
        }
        if (clu2.getResourceType() != gcs2.getResourceType()) {
            nhv.acz(qcb, "handlePlayerPickedUpObeliskFromGroundMessage: Resource type mismatch!");
            return;
        }
        clu2.avs(null);
        clu2.avt(gcs2.boo());
        clu2.aeg(gcs2.gjw());
        nhv.acz(qcb, String.format("handlePlayerPickedUpObeliskFromGroundMessage: Obelisk updated: [%s]", clu2.toString()));
    }

    private void aag(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handlePlayerAttachedObeliskToAltarMessage: Obelisk not found!");
            return;
        }
        if (clu2.boo() == null) {
            nhv.acz(qcb, "handlePlayerAttachedObeliskToAltarMessage: PSO GUID should not be null!");
            return;
        }
        if (!clu2.boo().equals(gcs2.boo())) {
            nhv.acz(qcb, "handlePlayerAttachedObeliskToAltarMessage: PSO GUID mismatch!");
            return;
        }
        if (clu2.getResourceType() != gcs2.getResourceType()) {
            nhv.acz(qcb, "handlePlayerAttachedObeliskToAltarMessage: Resource type mismatch!");
            return;
        }
        this.abq(gcs2.gke(), -1);
        clu2.avt(null);
        clu2.avs(gcs2.gke());
        clu2.aeg(gcs2.gjw());
        nhv.acz(qcb, String.format("handlePlayerAttachedObeliskToAltarMessage: Obelisk updated: [%s]", clu2.toString()));
    }

    private void aah(gcs gcs2) {
        clu clu2 = this.avu(gcs2.bok());
        if (clu2 == null) {
            nhv.acz(qcb, "handleAltarRazedWithObeliskMessage: Obelisk not found!");
            return;
        }
        if (clu2.gke() == null) {
            nhv.acz(qcb, "handleAltarRazedWithObeliskMessage: Altar GUID should not be null!");
            return;
        }
        if (!clu2.gke().equals(gcs2.gke())) {
            nhv.acz(qcb, "handleAltarRazedWithObeliskMessage: Altar GUID mismatch!");
            return;
        }
        if (clu2.getResourceType() != gcs2.getResourceType()) {
            nhv.acz(qcb, "handleAltarRazedWithObeliskMessage: Resource type mismatch!");
            return;
        }
        clu2.avs(null);
        clu2.aeg(gcs2.gjw());
        nhv.acz(qcb, String.format("handleAltarRazedWithObeliskMessage: Obelisk updated: [%s]", clu2.toString()));
        this.aac(clu2);
    }

    private void aaa(gol gol2) {
        clt clt2 = (clt)this.qcr.remove(gol2.ajmt);
        if (clt2 == null) {
            nhv.acz(qcb, String.format("handleOpenChestRequest: Chest with GUID [%s] does not exist!", gol2.ajmt));
            return;
        }
        int n = clt2.getResourceType();
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfy)) {
            nhv.acz(qcb, String.format("handleOpenChestRequest: %d is not an obelisk resource type!", n));
            return;
        }
        gom gom2 = (gom)this.MessageDelegator.aap(6153, this.GUID, gol2.aej());
        SFGUID sFGUID = clt2.gjz() ? clt2.bok() : this.MessageDelegator.kbu();
        gom2.nra = dds.aas(n, sFGUID);
        nhv.acv(qcb, String.format("Successfully opened obelisk chest of type %d", n));
        clt2.gjt();
        if (clt2.gjz()) {
            this.MessageDelegator.abd(gom2);
        } else {
            this.qct.put(sFGUID, gom2);
            this.qcu.avv(sFGUID);
        }
    }

    @Override
    public void abv(SFGUID sFGUID, SFGUID sFGUID2) {
        this.qcs.put(sFGUID2, sFGUID);
        gom gom2 = (gom)this.qct.remove(sFGUID2);
        this.MessageDelegator.abd(gom2);
    }

    @Override
    public void aab(clu clu2) {
        Iterator iterator = this.qcm.iterator();
        while (iterator.hasNext()) {
            clu clu3 = (clu)iterator.next();
            if (!clu2.bol().equals(clu3.bol())) continue;
            iterator.remove();
            nhv.acv(qcb, String.format("Obelisk with persistent GUID [%s] deleted", clu3.bol()));
            return;
        }
    }

    private void aaa(gco gco2) {
        if (this.qci) {
            this.aab(gco2);
        } else {
            this.qcv.add(gco2);
        }
    }

    private void aab(gco gco2) {
        int n;
        nhv.acv(qcb, "processObeliskGetDataForAltarObeliskRequest: Processing request");
        if (!gco2.dwj()) {
            nhv.acz(qcb, "processObeliskGetDataForAltarObeliskRequest: Invalid request data");
            return;
        }
        SFGUID sFGUID = gco2.gke();
        clu clu2 = this.abq(sFGUID, n = gco2.getResourceType());
        if (clu2 == null) {
            nhv.acz(qcb, String.format("processObeliskGetDataForAltarObeliskRequest: Failed to find an obelisk with altar GUID [%s] and resource type [%d]", sFGUID, n));
        } else if (gco2.getResourceType() != clu2.getResourceType()) {
            nhv.acz(qcb, String.format("processObeliskGetDataForAltarObeliskRequest: Resource type mismatch for altar GUID [%s].Request resource type was [%d], but found [%d].", sFGUID, n, clu2.getResourceType()));
            clu2 = null;
        }
        SFGUID sFGUID2 = clu2 == null ? null : clu2.bok();
        gcp gcp2 = (gcp)this.MessageDelegator.aap(30724, this.getGUID(), gco2.aej());
        gcp2.avr(sFGUID2);
        this.MessageDelegator.abd(gcp2);
        nhv.acv(qcb, String.format("processObeliskGetDataForAltarObeliskRequest: GUID: %s", sFGUID2));
        this.qcw.add(sFGUID);
    }

    private clu avu(SFGUID sFGUID) {
        for (clu clu2 : this.qcm) {
            if (!clu2.bok().equals(sFGUID)) continue;
            return clu2;
        }
        return null;
    }

    private clu abq(SFGUID sFGUID, int n) {
        clu clu2 = null;
        for (clu clu3 : this.qcm) {
            if (clu3.gke() == null || !clu3.gke().equals(sFGUID)) continue;
            if (clu3.getResourceType() != n) {
                nhv.acz(qcb, String.format("findObeliskByAltarGUID:: Resource type mismatch! Obelisk system has resource type [%d] for altar GUID [%s], but altar structure has [%d]! Obelisk with id [%s] will be removed.", clu3.getResourceType(), sFGUID, n, clu3.bok()));
                clu3.ano(true);
                continue;
            }
            if (clu2 != null) {
                nhv.acz(qcb, String.format("findObeliskByAltarGUID:: More than one obelisk matched for altar [%s] with resource type %d! Obelisk with id [%s] will be removed.", sFGUID, clu3.getResourceType(), clu3.bok()));
                clu3.ano(true);
                continue;
            }
            clu2 = clu3;
        }
        if (clu2 == null) {
            nhv.acz(qcb, String.format("findObeliskByAltarGUID:: Failed to find a matching obelisk for altar with GUID %s", sFGUID));
        }
        return clu2;
    }

    private void gkv() {
        for (clu clu2 : this.qcm) {
            if (!clu2.gkb()) continue;
            this.aac(clu2);
        }
    }

    private void aac(clu clu2) {
        nhv.acv(qcb, String.format("Respawning obelisk on the ground: [%s]", clu2.toString()));
        clt clt2 = new clt(this, clu2.getResourceType(), clu2.gjw(), clu2.bok());
        clt2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(clt2);
    }

    private void aaa(gyc gyc2) {
        ArrayList arrayList = ner.rzj();
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            if (sFNodeInfo.getNodeType().equals("GameLogic")) {
                arrayList.add(sFNodeInfo);
            }
            nhv.acv(qcb, "handleSystemNodeInfoListResponseMessage() Got this many nodes: " + arrayList.size());
            this.qck = arrayList;
        }
    }

    public int bsb() {
        if (this.qck.isEmpty()) {
            return -1;
        }
        int n = this.qcl++;
        if (this.qcl >= this.qck.size()) {
            this.qcl = 0;
        }
        return ((SFNodeInfo)this.qck.get((int)n)).NodeID;
    }

    private void gkw() {
        int n = 10 - this.qcq.size();
        if (n > this.qcp.size()) {
            n = this.qcp.size();
        }
        Iterator iterator = this.qcp.values().iterator();
        for (int i = 0; i < n; ++i) {
            clt clt2 = (clt)iterator.next();
            iterator.remove();
            this.qcq.put(clt2.getGUID(), clt2);
            clt2.gka();
        }
    }

    public void aaa(SFGUID sFGUID, clt clt2) {
        clt clt3;
        if (!clt2.gjz() && (clt3 = (clt)this.qcq.remove(clt2.getGUID())) == null) {
            nhv.acz(qcb, "Spawning a chest that doesn't exist in the attempting to spawn map.");
        }
        this.qcr.put(sFGUID, clt2);
    }

    public void aab(SFGUID sFGUID, clt clt2) {
        clt clt3 = (clt)this.qcr.remove(sFGUID);
        if (clt3 == null) {
            nhv.acv(qcb, String.format("notifyObeliskChestRemoved: Chest with GUID [%s] not found!", sFGUID));
            return;
        }
        if (clt3 != clt2) {
            nhv.acv(qcb, "notifyObeliskChestRemoved: Chests do not match! WTF?");
        }
    }

    private void aai(feg feg2) {
        switch (feg2.rjq) {
            case 55: {
                this.aam(feg2);
                break;
            }
            case 56: {
                this.aan(feg2);
                break;
            }
            case 57: {
                this.aao(feg2);
                break;
            }
            case 58: {
                this.aap(feg2);
                break;
            }
            case 59: {
                this.aaq(feg2);
                break;
            }
            case 60: {
                this.aar(feg2);
                break;
            }
            default: {
                nhv.acz(qcb, "Received an unsupported GM command with operation type" + feg2.rjq);
                return;
            }
        }
    }

    private void aam(feg feg2) {
        this.aan(feg2);
        this.aao(feg2);
        this.aap(feg2);
    }

    private void aan(feg feg2) {
        Object object2;
        SFGUID sFGUID = feg2.aej();
        Collection collection = this.qcp.values();
        this.aae(String.format("Found %d obelisks in chests pending spawn: ", collection.size()), sFGUID);
        for (Object object2 : collection) {
            this.aae(((clt)object2).toString(), sFGUID);
        }
        Collection collection2 = this.qcq.values();
        this.aae(String.format("Found %d obelisks in chests attempting to spawn: ", collection2.size()), sFGUID);
        object2 = collection2.iterator();
        while (object2.hasNext()) {
            clt clt2 = (clt)object2.next();
            this.aae(clt2.toString(), sFGUID);
        }
    }

    private void aao(feg feg2) {
        SFGUID sFGUID = feg2.aej();
        List list = this.gkx();
        this.aae(String.format("Found %d obelisks in chests: ", list.size()), sFGUID);
        for (clt clt2 : list) {
            this.aae(clt2.toString(), sFGUID);
        }
    }

    private List gkx() {
        ArrayList arrayList = ner.rzj();
        Collection collection = this.qcr.values();
        for (clt clt2 : collection) {
            if (clt2.gjz()) continue;
            arrayList.add(clt2);
        }
        return arrayList;
    }

    private void aap(feg feg2) {
        SFGUID sFGUID = feg2.aej();
        this.aae(String.format("Found %d obelisks not in chests: ", this.qcm.size()), sFGUID);
        for (clu clu2 : this.qcm) {
            this.aae(clu2.gkh(), sFGUID);
        }
    }

    private void aae(String string, SFGUID sFGUID) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void aaq(feg feg2) {
        List list = this.gky();
        SFGUID sFGUID = feg2.aej();
        if (list.size() == 0) {
            this.aae(String.format("Found 0 unclaimed altar obelisks!", new Object[0]), sFGUID);
            return;
        }
        this.aae(String.format("Found %d unclaimed altar obelisks, use purge command to delete them: ", list.size()), sFGUID);
        for (clu clu2 : list) {
            this.aae(clu2.gkh(), sFGUID);
        }
    }

    private void aar(feg feg2) {
        List list = this.gky();
        SFGUID sFGUID = feg2.aej();
        if (list.size() == 0) {
            this.aae(String.format("Found 0 unclaimed altar obelisks!", new Object[0]), sFGUID);
            return;
        }
        this.aae(String.format("Purging %d unclaimed altar obelisks: ", list.size()), sFGUID);
        for (clu clu2 : list) {
            clu2.ano(true);
            this.aae(clu2.gkh(), sFGUID);
        }
    }

    private List gky() {
        ArrayList arrayList = ner.rzj();
        for (clu clu2 : this.qcm) {
            if (clu2.gke() == null || this.qcw.contains(clu2.gke())) continue;
            arrayList.add(clu2);
        }
        return arrayList;
    }
}

