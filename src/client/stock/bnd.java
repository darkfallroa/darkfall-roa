// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bnd
extends cgf {
    public static final String lbs = "SFCityFactionAreaSensorManager";
    private final SFCityServer lbt;
    private final SFGUID lbu;
    private static final float lbv = 1.0f;
    private SFGUID lbw = null;
    private final Map lbx = ner.rzk();

    public bnd(SFCityServer sFCityServer, SFGUID sFGUID) {
        this.lbt = sFCityServer;
        this.lbu = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edj();
    }

    private void edj() {
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgz = this.lbt.dxc();
        mml2.bmli = this.lbt.dxb();
        mml2.bmlh = 0;
        mml2.nkt = 1.0f;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.njs = true;
        mml2.ajnu = true;
        mml2.bmle = false;
        mml2.dhk = this.GUID;
        mml2.afs = this.GUID;
        this.MessageDelegator.aaa(mml2);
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
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33028: {
                this.aaa((hev)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(mtn mtn2) {
        this.aaf(mtn2.bngn);
        this.aaa(mtn2.bnel, mtn2.bngl);
    }

    private void aaf(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        for (SFGUID sFGUID : sFGUIDArray) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            if (!this.lbx.containsKey(sFGUID2)) continue;
            dty dty2 = (dty)this.lbx.remove(sFGUID2);
            this.aag(new SFGUID[]{sFGUID2});
            this.aab(dty2);
        }
    }

    private void aaa(int[] nArray, SFGUID[] sFGUIDArray) {
        if (nArray == null || nArray.length == 0) {
            return;
        }
        for (int i = 0; i < nArray.length; ++i) {
            SFGUID sFGUID;
            int n = nArray[i];
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) && !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucj) || this.lbx.containsKey(sFGUID = net.bmt(sFGUIDArray[i]))) continue;
            this.lbx.put(sFGUID, null);
            this.ake(sFGUID);
        }
    }

    private void aaa(mtm mtm2) {
        this.lbw = mtm2.gau();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.edk();
        SFGUID[] sFGUIDArray = this.lbx.keySet().toArray(new SFGUID[0]);
        this.aag(sFGUIDArray);
        this.lbx.clear();
    }

    private void ake(SFGUID sFGUID) {
        heu heu2 = (heu)this.MessageDelegator.aap(33026, this.getGUID(), this.lbu);
        heu2.dbz = sFGUID;
        this.MessageDelegator.abd(heu2);
    }

    private void aag(SFGUID[] sFGUIDArray) {
        hew hew2 = (hew)this.MessageDelegator.aap(33027, this.getGUID(), this.lbu);
        hew2.akmi = sFGUIDArray;
        this.MessageDelegator.abd(hew2);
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

    private void aaa(hev hev2) {
        dty dty2 = hev2.zgb;
        SFGUID sFGUID = dty2.boo();
        if (!this.lbx.containsKey(sFGUID)) {
            return;
        }
        dty dty3 = (dty)this.lbx.get(sFGUID);
        if (dty3 == null) {
            this.lbx.put(sFGUID, dty2);
            this.aaa(dty2);
            return;
        }
        SFRaceAlliance sFRaceAlliance = this.lbt.eae();
        boolean bl = sFRaceAlliance.isPlayerAnAlly(dty3);
        boolean bl2 = sFRaceAlliance.isPlayerAnAlly(dty2);
        this.lbx.put(sFGUID, dty2);
        if (bl == bl2) {
            return;
        }
        if (bl) {
            this.aad(dty2);
            this.aae(dty2);
        } else {
            this.aaf(dty2);
            this.aac(dty2);
        }
    }

    public Set aae(SFRaceAlliance sFRaceAlliance) {
        Set set2 = ner.rzl();
        for (dty dty2 : this.lbx.values()) {
            if (dty2 == null || !sFRaceAlliance.isPlayerAnAlly(dty2)) continue;
            set2.add(dty2);
        }
        return set2;
    }

    public void aaa(SFRaceAlliance sFRaceAlliance, SFRaceAlliance sFRaceAlliance2) {
        for (dty dty2 : this.lbx.values()) {
            boolean bl;
            boolean bl2;
            if (dty2 == null || (bl2 = sFRaceAlliance.isPlayerAnAlly(dty2)) == (bl = sFRaceAlliance2.isPlayerAnAlly(dty2))) continue;
            if (bl2) {
                this.aad(dty2);
                this.aae(dty2);
                continue;
            }
            this.aaf(dty2);
            this.aac(dty2);
        }
    }

    private void aaa(dty dty2) {
        if (this.lbt.eae().isPlayerAnAlly(dty2)) {
            this.aac(dty2);
        } else {
            this.aae(dty2);
        }
    }

    private void aab(dty dty2) {
        if (this.lbt.eae().isPlayerAnAlly(dty2)) {
            this.aad(dty2);
        } else {
            this.aaf(dty2);
        }
    }

    private void aac(dty dty2) {
        nhv.acv(lbs, this.lbt.dxa() + " - Ally entered: " + dty2.euy());
    }

    private void aad(dty dty2) {
        nhv.acv(lbs, this.lbt.dxa() + " - Ally left: " + dty2.euy());
    }

    private void aae(dty dty2) {
        nhv.acv(lbs, this.lbt.dxa() + " - Enemy entered: " + dty2.euy());
    }

    private void aaf(dty dty2) {
        nhv.acv(lbs, this.lbt.dxa() + " - Enemy left: " + dty2.euy());
    }

    public Set edl() {
        return new HashSet(this.lbx.values());
    }
}

