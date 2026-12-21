// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dqr
extends cgf
implements cgj {
    private static final String yvs = "SFDynamicPortalManager";
    private boolean muc = false;
    private List qck = ner.rzj();
    private int qcl = 0;
    private Map dha = ner.rzk();
    private int yvt = 1;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.muc && this.gkp()) {
            this.gkq();
        }
        this.ace(sFGameTime);
    }

    private boolean gkp() {
        return this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private void gkq() {
        this.muc = true;
        gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(gyb2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11101: {
                this.aaa((gyc)sFMessageBase);
                break;
            }
            case 24578: {
                this.aab((hbi)sFMessageBase);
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

    private void aaa(gyc gyc2) {
        ArrayList arrayList = ner.rzj();
        if (gyc2.akco != null) {
            for (int i = 0; i < gyc2.akco.length; ++i) {
                SFNodeInfo sFNodeInfo = gyc2.akco[i];
                if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
                arrayList.add(sFNodeInfo);
            }
        }
        this.qck = arrayList;
    }

    public int bsb() {
        if (this.qck.isEmpty()) {
            return -1;
        }
        int n = this.qcl++;
        if (this.qcl >= this.qck.size()) {
            this.qcl = 0;
        }
        return ((SFNodeInfo)this.qck.get(n)).getNodeID();
    }

    public int aaa(SFVector3 sFVector3, SFVector3 sFVector32, int n, int n2, double d, double d2, String string) {
        int n3;
        if (sFVector3 == null || sFVector32 == null) {
            nhv.acz(yvs, "createPortal() null position or destination");
            return -1;
        }
        if (n2 <= 0) {
            n2 = SFResourceConstants.vfm;
        }
        if ((n3 = this.bsb()) < 0) {
            nhv.acz(yvs, "createPortal() no gamelogic nodes available yet");
            return -1;
        }
        int n4 = this.yvt++;
        double d3 = d2 > 0.0 ? this.MessageDelegator.fcs().TotalTime + d2 : 0.0;
        dqs dqs2 = new dqs(n4, string, n3, new SFVector3(sFVector3), new SFVector3(sFVector32), n, n2, d, d3);
        this.dha.put(n4, dqs2);
        SFGUID sFGUID = net.acu(net.bpas, n3);
        haz haz2 = (haz)this.MessageDelegator.aap(24586, this.getGUID(), sFGUID);
        haz2.blt(n4);
        haz2.ResourceType = n2;
        haz2.Position = new SFVector3(sFVector3);
        float f = (float)(Math.PI * Math.random());
        haz2.Rotation = new nir(new SFVector3(0.0f, f, 0.0f));
        haz2.sjq = new SFVector3(sFVector32);
        haz2.sjp = n;
        haz2.sjr = d;
        this.MessageDelegator.abd(haz2);
        return n4;
    }

    public boolean cdh(int n) {
        dqs dqs2 = (dqs)this.dha.remove(n);
        if (dqs2 == null) {
            return false;
        }
        this.aaw(dqs2.yvv, dqs2.yvw);
        return true;
    }

    public Collection jky() {
        return this.dha.values();
    }

    private void aai(feg feg2) {
        switch (feg2.rjq) {
            case 67: {
                this.abg(feg2);
                break;
            }
            case 68: {
                this.abh(feg2);
                break;
            }
            case 69: {
                this.abi(feg2);
                break;
            }
            default: {
                nhv.acz(yvs, "handleCommandGameMasterMessage() Unknown operation " + feg2.rjq);
            }
        }
    }

    private void abg(feg feg2) {
        SFVector3 sFVector3;
        String[] stringArray;
        SFGUID sFGUID = feg2.aej();
        if (feg2.Position == null) {
            this.aae("Dynamic portal create failed: no entrance position.", sFGUID);
            return;
        }
        String[] stringArray2 = stringArray = feg2.agzy != null ? feg2.agzy.split(";") : new String[]{};
        if (stringArray.length < 3) {
            this.aae("Dynamic portal create failed: expected destination <dx> <dy> <dz>.", sFGUID);
            return;
        }
        try {
            sFVector3 = new SFVector3(Float.parseFloat(stringArray[0].trim()), Float.parseFloat(stringArray[1].trim()), Float.parseFloat(stringArray[2].trim()));
        }
        catch (NumberFormatException numberFormatException) {
            this.aae("Dynamic portal create failed: destination is not numeric.", sFGUID);
            return;
        }
        String string = stringArray.length > 3 ? stringArray[3] : "";
        int n = this.aaa(feg2.Position, sFVector3, feg2.agzz, 0, feg2.ahaa, 0.0, string);
        if (n < 0) {
            this.aae("Dynamic portal create failed (no gamelogic node available).", sFGUID);
        } else {
            this.aae("Creating dynamic portal #" + n + " -> " + String.valueOf(sFVector3) + ".", sFGUID);
        }
    }

    private void abh(feg feg2) {
        SFGUID sFGUID = feg2.aej();
        int n = feg2.agzz;
        if (this.cdh(n)) {
            this.aae("Destroyed dynamic portal #" + n + ".", sFGUID);
        } else {
            this.aae("No dynamic portal with id " + n + ".", sFGUID);
        }
    }

    private void abi(feg feg2) {
        int n = this.dha.size();
        int[] nArray = new int[n];
        SFVector3[] sFVector3Array = new SFVector3[n];
        SFVector3[] sFVector3Array2 = new SFVector3[n];
        String[] stringArray = new String[n];
        int n2 = 0;
        for (dqs dqs2 : this.dha.values()) {
            nArray[n2] = dqs2.yvu;
            sFVector3Array[n2] = new SFVector3(dqs2.yvx);
            sFVector3Array2[n2] = new SFVector3(dqs2.yvy);
            stringArray[n2] = dqs2.Name != null ? dqs2.Name : "";
            ++n2;
        }
        hba hba2 = (hba)this.MessageDelegator.aap(24587, this.getGUID(), feg2.aej());
        hba2.akfl = nArray;
        hba2.akfm = sFVector3Array;
        hba2.dns = sFVector3Array2;
        hba2.aghr = stringArray;
        this.MessageDelegator.abd(hba2);
    }

    private void aae(String string, SFGUID sFGUID) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void aaw(int n, SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu(net.bpas, n);
        hbl hbl2 = (hbl)this.MessageDelegator.aap(24579, this.getGUID(), sFGUID2);
        hbl2.akfz = false;
        hbl2.akfw = sFGUID;
        this.MessageDelegator.abd(hbl2);
    }

    private void aab(hbi hbi2) {
        int n = hbi2.hqo();
        dqs dqs2 = (dqs)this.dha.get(n);
        if (dqs2 == null) {
            if (hbi2.lqr() != null) {
                hbl hbl2 = (hbl)this.MessageDelegator.aap(24579, this.getGUID(), hbi2.aej());
                hbl2.akfz = false;
                hbl2.akfw = hbi2.lqr();
                this.MessageDelegator.abd(hbl2);
            }
            return;
        }
        if (hbi2.lqr() == null) {
            nhv.acz(yvs, "handleCreateResponse() spawn failed for portal " + n);
            this.dha.remove(n);
            return;
        }
        dqs2.yvw = hbi2.lqr();
    }

    private void ace(SFGameTime sFGameTime) {
        if (this.dha.isEmpty()) {
            return;
        }
        List list = null;
        for (Map.Entry entry : this.dha.entrySet()) {
            dqs dqs2 = (dqs)entry.getValue();
            if (!(dqs2.ywc > 0.0) || !(sFGameTime.TotalTime >= dqs2.ywc)) continue;
            if (list == null) {
                list = ner.rzj();
            }
            list.add((Integer)entry.getKey());
        }
        if (list != null) {
            for (int i = 0; i < list.size(); ++i) {
                this.cdh((Integer)list.get(i));
            }
        }
    }
}

