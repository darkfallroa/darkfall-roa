// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class qwu
extends qws {
    private Set ock = ner.rzl();
    private Map ocl = ner.rzk();

    public qwu() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11805: {
                this.aaa((qwz)sFMessageBase);
                break;
            }
            case 11806: {
                this.aaa((qxa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void aab(cbm cbm2) {
        super.aab(cbm2);
        this.ock.remove(cbm2.dcl);
        this.ocl.remove(cbm2.dcl);
    }

    private void ahb(float f) {
        if (f <= 0.0f) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "changeCurrencyItemQuantity() TotalItemPrice is invalid.");
            return;
        }
        this.nuz.fgc().bcq((int)f);
    }

    private void aaa(qwz qwz2) {
        if (qwz2.dqd == null) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() PlayerGUID is null.");
            return;
        }
        if (qwz2.aihv == null || qwz2.aihv.length <= 0) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() ItemGUIDs array is null or empty.");
            this.aan(qwz2.aej(), qwz2.nhn, 4);
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(qwz2.aej().getNodeID());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() Could not find an InteractingClient with NodeID=" + qwz2.aej().getNodeID());
            return;
        }
        if (!SFGamelogicInfo.vva().vul()) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() The repairservice is disabled.");
            this.aan(qwz2.aej(), cbm2.dcl, 3);
            return;
        }
        if (this.ock.contains(cbm2.dcl)) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() Logic on node " + cbm2.dcl + " already has a pending transaction.");
            this.aan(qwz2.aej(), cbm2.dcl, 1);
            return;
        }
        Double d = (Double)this.ocl.get(cbm2.dcl);
        if (d != null && this.MessageDelegator.fcs().TotalTime < d + (double)SFGamelogicInfo.vva().vus()) {
            this.aan(qwz2.aej(), cbm2.dcl, 2);
            return;
        }
        this.ocl.put(cbm2.dcl, this.MessageDelegator.fcs().TotalTime);
        SFGUID[] sFGUIDArray = this.abg(qwz2.aihv);
        if (sFGUIDArray.length <= 0) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsRequest() ItemGUIDs array only contained null elements.");
            this.aan(qwz2.aej(), cbm2.dcl, 4);
            return;
        }
        this.ock.add(cbm2.dcl);
        int n = net.dwk(qwz2.dqd.getObjectSpaceGUID());
        qwz2.dqd = net.acu(qwz2.dqd, n);
        SFGUID[] sFGUIDArray2 = new SFGUID[sFGUIDArray.length];
        int n2 = 0;
        int n3 = sFGUIDArray.length;
        for (int i = 0; i < n3; ++i) {
            SFGUID sFGUID = this.brz(sFGUIDArray[i]);
            if (sFGUID == null) {
                nhv.acx("SFInteractionLogicRepairServer", "handleRepairItemsRequest() Excluding itemguid " + String.valueOf(sFGUIDArray[i]) + ", its objectspace resolves to no server node.");
                continue;
            }
            sFGUIDArray2[n2] = sFGUID;
            ++n2;
        }
        if (n2 <= 0) {
            nhv.acx("SFInteractionLogicRepairServer", "handleRepairItemsRequest() No itemguid could be resolved to a server node, nothing to relay.");
            this.ock.remove(cbm2.dcl);
            this.aan(qwz2.aej(), cbm2.dcl, 4);
            return;
        }
        SFGUID[] sFGUIDArray3 = sFGUIDArray2;
        if (n2 < sFGUIDArray2.length) {
            sFGUIDArray3 = new SFGUID[n2];
            System.arraycopy(sFGUIDArray2, 0, sFGUIDArray3, 0, n2);
        }
        qwy qwy2 = (qwy)this.MessageDelegator.aap(11807, this.GUID, qwz2.dqd);
        qwy2.nhn = cbm2.dcl;
        qwy2.dqd = qwz2.dqd;
        qwy2.cjru = this.GUID;
        qwy2.aihv = sFGUIDArray3;
        this.MessageDelegator.abd(qwy2);
    }

    private void aaa(qxa qxa2) {
        cbm cbm2;
        if (qxa2.aigr && qxa2.cjsh > 0.0f) {
            this.ahb(qxa2.cjsh);
            try {
                this.aab(qxa2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFInteractionLogicRepairServer", "handleRepairItemsResponse() Repair audit failed: " + String.valueOf(exception));
            }
        }
        if (!this.ock.remove(qxa2.nhn)) {
            nhv.acx("SFInteractionLogicRepairServer", "handleRepairItemsResponse() No pending transaction for messagetag " + qxa2.nhn + ", the interaction was deactivated while the repair was in flight.");
        }
        if ((cbm2 = ((ccb)this.nuz).bba(qxa2.nhn)) == null) {
            nhv.acx("SFInteractionLogicRepairServer", "handleRepairItemsResponse() No interactingclient on node " + qxa2.nhn + ", the repair stands and only the notification is dropped.");
            return;
        }
        qxa qxa3 = (qxa)this.MessageDelegator.aap(11806, this.GUID, net.acu(this.GUID, cbm2.dcl));
        qxa3.nhn = qxa2.nhn;
        qxa3.dqd = qxa2.dqd;
        qxa3.aigr = qxa2.aigr;
        qxa3.cjsg = qxa2.cjsg;
        qxa3.cjsh = qxa2.cjsh;
        qxa3.aihv = this.aab(qxa2.aihv, cbm2.dcl);
        qxa3.cjsi = qxa2.cjsi;
        qxa3.cjsj = qxa2.cjsj;
        qxa3.agmi = qxa2.agmi;
        this.MessageDelegator.abd(qxa3);
    }

    private void aab(qxa qxa2) {
        if (qxa2.dqd == null) {
            nhv.acx("SFInteractionLogicRepairServer", "Repair audit: skipped, PlayerGUID is null.");
            return;
        }
        if (qxa2.aihv == null || qxa2.cjsi == null || qxa2.cjsj == null || qxa2.aihv.length != qxa2.cjsi.length || qxa2.aihv.length != qxa2.cjsj.length) {
            nhv.acx("SFInteractionLogicRepairServer", "Repair audit: skipped, the response arrays are missing or of unequal length.");
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = qxa2.aihv.length;
        for (int i = 0; i < n; ++i) {
            if (qxa2.cjsi[i] != 0 || qxa2.aihv[i] == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(qxa2.aihv[i].getObjectGUID());
            stringBuilder.append(':');
            stringBuilder.append(qxa2.cjsj[i]);
        }
        if (stringBuilder.length() <= 0) {
            nhv.acx("SFInteractionLogicRepairServer", "Repair audit: skipped, the response reported no repaired items.");
            return;
        }
        String string = SFStatsDatabaseObject.aoj(this.nuz.fge());
        if (string == null || string.trim().length() <= 0) {
            nhv.acx("SFInteractionLogicRepairServer", "Repair audit: skipped, the vendor has no name.");
            return;
        }
        String string2 = "INSERT INTO vendor_repair_log (`GameID`,`WorldID`,`CharacterID`,`Vendor`,`Items`,`TotalCost`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + qxa2.dqd.getObjectSpaceGUID() + "," + string + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + "," + qxa2.cjsh + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private SFGUID brz(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        try {
            int n = net.dwh(sFGUID.getObjectSpaceGUID());
            if (n <= 0) {
                return null;
            }
            return net.acv(sFGUID, n);
        }
        catch (Throwable throwable) {
            nhv.acx("SFInteractionLogicRepairServer", "toServerItemGUID() Could not convert " + String.valueOf(sFGUID) + ": " + String.valueOf(throwable));
            return null;
        }
    }

    private SFGUID[] aab(SFGUID[] sFGUIDArray, int n) {
        if (sFGUIDArray == null || n == 0) {
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray2 = new SFGUID[sFGUIDArray.length];
        int n2 = sFGUIDArray.length;
        for (int i = 0; i < n2; ++i) {
            if (sFGUIDArray[i] == null) continue;
            sFGUIDArray2[i] = net.acv(sFGUIDArray[i], n);
        }
        return sFGUIDArray2;
    }

    private SFGUID[] abg(SFGUID[] sFGUIDArray) {
        int n = 0;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            ++n;
        }
        if (n == sFGUIDArray.length) {
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray2 = new SFGUID[n];
        int n2 = 0;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            sFGUIDArray2[n2] = sFGUIDArray[i];
            ++n2;
        }
        return sFGUIDArray2;
    }

    private void aan(SFGUID sFGUID, int n, int n2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInteractionLogicRepairServer", "sendRepairResponseFailure() ObjectGUID is null.");
            return;
        }
        qxa qxa2 = (qxa)this.MessageDelegator.aap(11806, this.GUID, sFGUID);
        qxa2.nhn = n;
        qxa2.aigr = false;
        qxa2.agmi = n2;
        this.MessageDelegator.abd(qxa2);
    }
}

