// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dfl
extends cgf {
    public static final String voz = "SFAreaSensorForPlayers";
    private final float vpa;
    private final float vpb;
    private final SFVector3 vpc;
    private dfk vpd;
    private SFGUID qyj = null;
    private SFGUID vpe = null;
    private Map vpf = ner.rzk();

    public dfl(float f, float f2, SFVector3 sFVector3, dfk dfk2) {
        this.vpa = f;
        this.vpb = f2;
        this.vpc = sFVector3;
        this.vpd = dfk2;
    }

    public boolean jfz() {
        return this.qyj != null;
    }

    @Override
    public void initialize() {
        super.initialize();
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgb = true;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.afs = this.GUID;
        mml2.ajnu = true;
        mml2.njs = true;
        mml2.dhk = this.MessageDelegator.kbu();
        mml2.bmlh = 0;
        mml2.nkt = this.vpa;
        mml2.bmli = this.vpb;
        mml2.bmgz = this.vpc;
        this.vpe = mml2.GUID;
        this.MessageDelegator.aaa(mml2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.vpd != null) {
            this.vpd.aas(this.vpf.values());
        }
        this.vpd = null;
        this.vpf = null;
        if (this.qyj == null) {
            return;
        }
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.bjk(false);
        mmm2.blu(this.GUID);
        mmm2.bll(this.qyj);
        this.MessageDelegator.aaa(mmm2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            nhv.acz(voz, "receiveResponse() Error code " + sFResponseBase.kph());
            return;
        }
        switch (sFResponseBase.roa()) {
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            default: {
                nhv.acz(voz, "receiveResponse() Unhandled response type " + sFResponseBase.roa());
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(mtm mtm2) {
        if (this.vpe == null) {
            return;
        }
        if (!this.vpe.equals(mtm2.agm)) {
            return;
        }
        nhv.acv(voz, "handleSensorResponse() Sensor created OK");
        this.qyj = mtm2.ple;
        this.vpe = null;
    }

    private void aaa(mtn mtn2) {
        if (mtn2.bngn != null && mtn2.bngn.length > 0) {
            this.aac(mtn2);
        }
        this.aab(mtn2);
    }

    private void aab(mtn mtn2) {
        if (mtn2.bngl == null) {
            return;
        }
        if (mtn2.bnel == null) {
            return;
        }
        if (mtn2.bnel.length != mtn2.bngl.length) {
            return;
        }
        for (int i = 0; i < mtn2.bngl.length; ++i) {
            int n = mtn2.bnel[i];
            SFGUID sFGUID = mtn2.bngl[i];
            if (sFGUID == null || !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) && !SFGamelogicInfo.sby().adz(n, SFResourceConstants.uci)) continue;
            SFGUID sFGUID2 = net.bmt(sFGUID);
            this.vpf.put(sFGUID, sFGUID2);
            nhv.acv(voz, "Player entered: " + String.valueOf(sFGUID2));
            if (this.vpd == null) continue;
            this.vpd.avo(sFGUID2);
        }
    }

    private void aac(mtn mtn2) {
        if (mtn2.bngn == null) {
            return;
        }
        for (int i = 0; i < mtn2.bngn.length; ++i) {
            SFGUID sFGUID;
            SFGUID sFGUID2 = mtn2.bngn[i];
            if (sFGUID2 == null || !this.vpf.containsKey(sFGUID2) || (sFGUID = (SFGUID)this.vpf.remove(sFGUID2)) == null) continue;
            nhv.acv(voz, "Player left: " + String.valueOf(sFGUID));
            if (this.vpd == null) continue;
            this.vpd.avp(sFGUID);
        }
    }
}

