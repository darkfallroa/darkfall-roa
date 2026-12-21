// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class czl
extends cgf {
    private czr swo;
    private csj swp;
    private Set qad = ner.rzl();
    private static final float swq = 300.0f;
    private SFGUID lbw = null;
    private static final float swr = 2.0f;

    public czl(czr czr2, csj csj2) {
        this.swo = czr2;
        this.swp = csj2;
    }

    public boolean azc(SFGUID sFGUID) {
        return this.qad.contains(sFGUID);
    }

    public void apt(boolean bl) {
        for (SFGUID sFGUID : this.qad) {
            this.abd(sFGUID, !bl);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edj();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.edk();
    }

    private void edj() {
        String string = SFDarkfallConfig.ajj(this.swo.hxc());
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgz = this.swo.hxc();
        mml2.bmli = string.toLowerCase().equals("t18") ? 150.0f : 300.0f;
        mml2.bmlh = 0;
        mml2.nkt = 2.0f;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.njs = true;
        mml2.ajnu = true;
        mml2.bmle = false;
        mml2.dhk = this.GUID;
        mml2.afs = this.GUID;
        this.MessageDelegator.aaa(mml2);
    }

    private void edk() {
        if (this.lbw == null) {
            return;
        }
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.acom = false;
        mmm2.ajnu = false;
        mmm2.dhk = this.lbw;
        mmm2.afs = this.GUID;
        this.MessageDelegator.aaa(mmm2);
        this.lbw = null;
    }

    private void aaa(mtm mtm2) {
        if (mtm2.kph() != 0) {
            // empty if block
        }
        this.lbw = mtm2.gau();
    }

    private void aaa(mtn mtn2) {
        SFGUID[] sFGUIDArray = mtn2.bngn;
        SFGUID[] sFGUIDArray2 = mtn2.bngl;
        int[] nArray = mtn2.bnel;
        SFVector3[] sFVector3Array = mtn2.bngm;
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            this.aak(sFGUIDArray);
        }
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            this.aaa(sFGUIDArray2, nArray, sFVector3Array);
        }
    }

    private void aak(SFGUID[] sFGUIDArray) {
        for (SFGUID sFGUID : sFGUIDArray) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            if (!this.qad.remove(sFGUID2)) continue;
            this.aze(sFGUID2);
            this.swp.gzk().hvp().azk(sFGUID2);
        }
    }

    private void aaa(SFGUID[] sFGUIDArray, int[] nArray, SFVector3[] sFVector3Array) {
        if (sFGUIDArray.length != nArray.length || nArray.length != sFVector3Array.length) {
            nhv.aav(5, "SFPlayerVillageAreaSensorManager", "handleNewGUIDs() array lengths do not match");
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID;
            SFGUID sFGUID2 = sFGUIDArray[i];
            int n = nArray[i];
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) && !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucj) || !this.qad.add(sFGUID = net.bmt(sFGUID2))) continue;
            this.azd(sFGUID);
        }
    }

    private void azd(SFGUID sFGUID) {
        this.swp.gzk().hvp().azi(sFGUID);
        this.abd(sFGUID, !this.swp.isLawless());
    }

    private void aaa(erz erz2) {
        this.swp.gzk().hvp().aad(erz2);
    }

    private void abd(SFGUID sFGUID, boolean bl) {
        gpk gpk2 = (gpk)this.MessageDelegator.aap(524, this.GUID, sFGUID);
        gpk2.csu(1);
        gpk2.ayi(bl);
        this.MessageDelegator.abd(gpk2);
    }

    private void aze(SFGUID sFGUID) {
        gpk gpk2 = (gpk)this.MessageDelegator.aap(524, this.GUID, sFGUID);
        gpk2.csu(0);
        this.MessageDelegator.abd(gpk2);
    }
}

