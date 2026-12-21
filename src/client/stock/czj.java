// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class czj
extends cgf {
    public static int swg = 1;
    public static int swh = 2;
    public static int swi = 4;
    private int swj = swg;
    private csb swk;
    private czm qzn;
    private czr swl;
    private SFGUID lbw = null;
    private Map swm = ner.rzk();

    public czj(czr czr2, czm czm2, int n) {
        this.qzn = czm2;
        this.swl = czr2;
        this.swj = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.qzn.sws.ehz()) {
            this.edj();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5641: {
                this.aaa((geb)sFMessageBase);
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

    public void edj() {
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgz = this.swl.hxc();
        mml2.bmli = 1.3f;
        mml2.bmlh = 0;
        mml2.nkt = 0.01f;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.njs = true;
        mml2.ajnu = true;
        mml2.bmle = false;
        mml2.dhk = this.GUID;
        mml2.afs = this.GUID;
        this.MessageDelegator.aaa(mml2);
    }

    public void edk() {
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
        SFGUID[] sFGUIDArray = mtn2.bngl;
        int[] nArray = mtn2.bnel;
        SFVector3[] sFVector3Array = mtn2.bngm;
        SFGUID[] sFGUIDArray2 = mtn2.bngn;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            this.aak(sFGUIDArray2);
        }
        if (sFGUIDArray != null && sFGUIDArray.length > 0) {
            this.aaa(sFGUIDArray, nArray, sFVector3Array);
        }
    }

    public int hvm() {
        return this.swj;
    }

    public void aak(SFGUID[] sFGUIDArray) {
        for (SFGUID sFGUID : sFGUIDArray) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            dad dad2 = (dad)this.swm.remove(sFGUID2);
            if (dad2 == null) {
                // empty if block
            }
            if (this.swk == null) continue;
            this.swk.aab(dad2);
        }
    }

    public void aaa(SFGUID[] sFGUIDArray, int[] nArray, SFVector3[] sFVector3Array) {
        assert (nArray != null && sFVector3Array != null && nArray.length == sFVector3Array.length && nArray.length == sFGUIDArray.length);
        if (!this.qzn.sws.ehz()) {
            return;
        }
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            dad dad2;
            SFGUID sFGUID;
            dad dad3;
            int n = nArray[i];
            if (n <= 0 || !SFResourceConstants.buq(n) || (dad3 = (dad)this.swm.get(sFGUID = net.bmt(sFGUIDArray[i]))) != null || (dad2 = (dad)this.qzn.sws.taf.get(sFGUID)) == null) continue;
            if (dad2.aqf() >= 0 && !dad2.hyl() && SFGamelogicInfo.ajq(this.swl.hxc()) == SFGamelogicInfo$TileRating.LAWLESS) {
                nhv.aav(5, "SFPlayerVillageControlPlatformManager", "handleNewGUIDs() village occupant is not rogue. Sending area notification to PSO and Illegal action message.");
                this.qzn.sws.azh(dad2.boo());
                emf emf2 = (emf)this.MessageDelegator.aap(23310, this.GUID, dad2.boo());
                emf2.afoo = dad2.boo();
                emf2.afon = dad2.boo();
                this.MessageDelegator.abd(emf2);
            }
            if (dad2.azj() == null || sFVector3Array[i].y < this.swl.hxc().y) continue;
            this.swm.put(sFGUID, dad2);
            if (this.swk == null) continue;
            this.swk.aaa(dad2);
        }
    }

    public Map hvn() {
        return this.swm;
    }

    private void aaa(geb geb2) {
        if (geb2.dqd == null) {
            return;
        }
    }

    public void aaa(csb csb2) {
        this.swk = csb2;
    }
}

