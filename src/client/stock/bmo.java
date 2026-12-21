// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bmo
extends bmm
implements cgj {
    private Map kxs = ner.rzk();
    private Map kxt = ner.rzk();
    private Map kxu = ner.rzk();
    private static final double chkv = 2.0;
    private boolean chkw = false;
    private double chkx = 0.0;
    private Set kxv = ner.rzl();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18689: {
                this.aaa((ewh)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 18725: {
                this.aaa((evi)sFMessageBase);
                break;
            }
            case 16659: {
                this.aaa((feh)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 18733: {
                this.aaa((ewr)sFMessageBase);
                break;
            }
            case 18737: {
                this.aaa((ewp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void aaa(ewh ewh2) {
        if (ewh2.ktj() == null) {
            assert (ewh2.ktj() != null);
            return;
        }
        if (!ewh2.ktj().dzx()) {
            assert (false);
            return;
        }
        if (this.kxv.contains(ewh2.ktj().dxa())) {
            nhv.aav(5, "SFCityManagerServer", "handleCityCreateMessage() City already exists: " + ewh2.ktj().dxa());
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.kbv();
        this.kxt.put(sFGUID, ewh2.ktj());
        if (SFDarkfallConfig.sah()) {
            ghm ghm2 = (ghm)this.MessageDelegator.aap(7190, this.GUID, this.GUID);
            ghm2.ajcs = sFGUID;
            ghm2.fux = new SFGUID[]{this.MessageDelegator.kbu()};
            this.MessageDelegator.abd(ghm2);
            return;
        }
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.getGUID(), net.tzr);
        ghl2.ajcs = sFGUID;
        ghl2.aae(SFPersistenceStorableCategory.CITY);
        ghl2.kym = 1;
        this.MessageDelegator.abc(ghl2);
    }

    private void aaa(ghm ghm2) {
        SFGUID sFGUID = ghm2.ajcs;
        SFGUID sFGUID2 = ghm2.fux[0];
        bml bml2 = (bml)this.kxt.remove(sFGUID);
        if (bml2 == null) {
            nhv.aav(5, "SFCityManagerServer", "handlePersistenceManagerGUIDAllocationResponseMessage: CityInfo is null for City GUID = " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        SFCityServer sFCityServer = bnc.abo(bml2.dzu());
        sFCityServer.aaa(this);
        sFCityServer.setGUID(this.MessageDelegator.kbv());
        this.kxs.put(sFCityServer.getGUID(), sFCityServer);
        this.MessageDelegator.aaa(sFCityServer);
        sFCityServer.aad(bml2);
        this.kxv.add(bml2.dxa());
        sFCityServer.ahh(sFGUID2);
        sFCityServer.eak();
    }

    private void aaa(evi evi2) {
        int n;
        evj evj2 = (evj)this.MessageDelegator.aap(18726, this.getGUID(), evi2.aej());
        this.MessageDelegator.aab(evi2, evj2);
        evj2.agf = false;
        int n2 = -1;
        if (evi2.gql != null && (n = evi2.gql.lastIndexOf(58)) > 0 && n < evi2.gql.length() - 1) {
            try {
                n2 = Integer.parseInt(evi2.gql.substring(n + 1).trim());
                evi2.gql = evi2.gql.substring(0, n).trim();
            }
            catch (NumberFormatException numberFormatException) {
                n2 = -1;
            }
        }
        bmd bmd2 = null;
        if (evi2.gql != null) {
            for (bmd bmd3 : this.kxs.values()) {
                if (bmd3 == null || bmd3.dxa() == null || !bmd3.dxa().equalsIgnoreCase(evi2.gql)) continue;
                bmd2 = bmd3;
                break;
            }
        }
        if (bmd2 == null) {
            this.MessageDelegator.abd(evj2);
            return;
        }
        if (evi2.rjq == 1) {
            var5_7 = (SFCityServer)bmd2;
            ((SFCityServer)var5_7).ebg();
            evj2.agf = true;
        } else if (evi2.rjq == 7) {
            evj2.agf = ((SFCityServer)bmd2).wqq() > 0;
        } else if (evi2.rjq == 4 || evi2.rjq == 5 || evi2.rjq == 6 || evi2.rjq == 8 || evi2.rjq == 9) {
            if (!(bmd2 instanceof bnh)) {
                nhv.aav(5, "SFCityManagerServer", "handleCityAdminModifyMessage() '" + evi2.gql + "' is not a faction city");
                this.MessageDelegator.abd(evj2);
                return;
            }
            var5_7 = (bnh)bmd2;
            evj2.agf = evi2.rjq == 4 ? ((bnh)var5_7).bvt(true) : (evi2.rjq == 5 ? ((bnh)var5_7).bvt(false) : (evi2.rjq == 8 ? ((bnh)var5_7).ewl(n2) : (evi2.rjq == 9 ? ((bnh)var5_7).wrd() : ((bnh)var5_7).eth(n2))));
        }
        this.MessageDelegator.abd(evj2);
    }

    private void aaa(feh feh2) {
        for (bmd bmd2 : this.kxs.values()) {
            if (bmd2 == null || !bmd2.dxa().equalsIgnoreCase(feh2.gql)) continue;
            if (!(bmd2 instanceof bna)) {
                nhv.acz("SFCityManagerServer", "SFCommandHoldingMaintenanceMessage cannot be processed because the city is not a CLAN city: " + feh2.gql);
                return;
            }
            bna bna2 = (bna)bmd2;
            double d = feh2.ahad ? bna2.dzw() : bna2.aav((long)feh2.ahac * 1000L);
            feh feh3 = (feh)this.MessageDelegator.aap(16659, this.getGUID(), feh2.aej());
            feh3.ahae = true;
            feh3.gql = bna2.dxa();
            feh3.ahaf = d;
            this.MessageDelegator.abd(feh3);
            return;
        }
    }

    private void aaa(ewr ewr2) {
        ews ews2 = (ews)this.MessageDelegator.aap(18734, this.getGUID(), ewr2.aej());
        ews2.nhn = ewr2.nhn;
        if (ewr2.gql == null) {
            nhv.aav(5, "SFCityManagerServer", "handleCityLocateMessage(): Message.CityName == null");
            this.MessageDelegator.abc(ews2);
            return;
        }
        bmd bmd2 = null;
        for (bmd bmd3 : this.kxs.values()) {
            if (bmd3 == null || !bmd3.dxa().equalsIgnoreCase(ewr2.gql)) continue;
            bmd2 = bmd3;
            break;
        }
        if (bmd2 == null) {
            this.MessageDelegator.abc(ews2);
            return;
        }
        if (!(bmd2 instanceof SFCityServer)) {
            this.MessageDelegator.abc(ews2);
            return;
        }
        SFCityServer sFCityServer = (SFCityServer)bmd2;
        if (sFCityServer.kzk == null) {
            this.MessageDelegator.abc(ews2);
            return;
        }
        if (sFCityServer.kzk.kwc == null) {
            this.MessageDelegator.abc(ews2);
            return;
        }
        ews2.Position = sFCityServer.kzk.kwc.getPosition();
        ews2.gql = bmd2.dxa();
        this.MessageDelegator.abc(ews2);
    }

    public bmd byz(String string) {
        if (string == null) {
            return null;
        }
        for (bmd bmd2 : this.kxs.values()) {
            if (bmd2 == null || !string.equalsIgnoreCase(bmd2.dxa())) continue;
            return bmd2;
        }
        return null;
    }

    public bmd bzh(String string) {
        if (string == null) {
            return null;
        }
        for (bmd bmd2 : this.kxs.values()) {
            if (bmd2 == null || bmd2.getGUID() == null || !string.equals(bmd2.getGUID().toString())) continue;
            return bmd2;
        }
        return null;
    }

    private void aaa(ewp ewp2) {
        ewq ewq2 = (ewq)this.MessageDelegator.aap(18738, this.getGUID(), ewp2.aej());
        this.MessageDelegator.aab(ewp2, ewq2);
        if (!this.kxs.isEmpty()) {
            int[] nArray = new int[this.kxs.size()];
            String[] stringArray = new String[this.kxs.size()];
            SFGUID[] sFGUIDArray = new SFGUID[this.kxs.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.kxs.size()];
            float[] fArray = new float[this.kxs.size()];
            String[] stringArray2 = new String[this.kxs.size()];
            SFGUID[] sFGUIDArray2 = new SFGUID[this.kxs.size()];
            int[] nArray2 = new int[this.kxs.size()];
            int n = 0;
            for (Map.Entry entry : this.kxs.entrySet()) {
                bmd bmd2 = (bmd)entry.getValue();
                int n2 = bmd2.kvk.ordinal();
                String string = bmd2.gql;
                SFGUID sFGUID = (SFGUID)entry.getKey();
                SFVector3 sFVector3 = bmd2.gqn;
                float f = bmd2.gqo;
                SFGUID sFGUID2 = bmd2.kvg;
                String string2 = bmd2.kvf;
                nArray[n] = n2;
                stringArray[n] = string;
                sFGUIDArray[n] = sFGUID;
                sFVector3Array[n] = sFVector3;
                fArray[n] = f;
                sFGUIDArray2[n] = sFGUID2 != null ? sFGUID2 : net.boys;
                stringArray2[n] = string2 != null ? string2 : "";
                SFRaceAlliance sFRaceAlliance = bmd2 instanceof SFCityServer ? ((SFCityServer)bmd2).eae() : null;
                nArray2[n] = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN.ordinal() : sFRaceAlliance.ordinal();
                ++n;
            }
            ewq2.aghw = sFGUIDArray2;
            ewq2.aghv = stringArray2;
            ewq2.cdqs = nArray2;
            ewq2.aght = sFGUIDArray;
            ewq2.aghr = stringArray;
            ewq2.aghs = sFVector3Array;
            ewq2.aghu = fArray;
            ewq2.aghq = nArray;
        }
        this.MessageDelegator.abd(ewq2);
    }

    private void aab(ghb ghb2, SFGUID sFGUID) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.nhn = ghb2.nhn;
        ghc2.eer = sFGUID;
        ghc2.fid = ghb2.fid;
        ghc2.agf = sFGUID != null;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(ghb ghb2) {
        if (ghb2.fus == null) {
            nhv.aav(5, "SFCityManagerServer", "handlePersistenceManagerApplyDataRequestMessage: Storable is null");
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        if (!(ghb2.fus instanceof mbl)) {
            nhv.aav(5, "SFCityManagerServer", "handlePersistenceManagerApplyDataRequestMessage: Storable of invalid type: " + String.valueOf(ghb2.fus));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        mbl mbl2 = (mbl)ghb2.fus;
        if (mbl2.lms == null) {
            nhv.aav(5, "SFCityManagerServer", "createFromPersistence: CityGUID is null in " + String.valueOf(mbl2));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        if (mbl2.bjbp == null) {
            nhv.aav(5, "SFCityManagerServer", "createFromPersistence: CityInfo is null in " + String.valueOf(mbl2));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        mbk mbk2 = mbl2.qsh();
        for (bmk bmk2 : mbk2.aggw.dzu()) {
            bmk2.clj();
        }
        if (!mbk2.aggw.dzx()) {
            nhv.aav(5, "SFCityManagerServer", "createCityFromPersistence: City doesn't have a bindstone: " + String.valueOf(mbl2));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        if (this.kxv.contains(mbk2.aggw.dxa())) {
            nhv.aav(5, "SFCityManagerServer", "createCityFromPersistence: City name already exists: " + String.valueOf(mbl2));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        if (this.kxs.containsKey(mbk2.lms)) {
            nhv.aav(5, "SFCityManagerServer", "createCityFromPersistence: City GUID already exists: " + String.valueOf(mbl2));
            this.aab(ghb2, null);
            assert (false);
            return;
        }
        SFCityServer sFCityServer = bnc.abo(mbk2.aggw.dzu());
        sFCityServer.aaa(this);
        sFCityServer.setGUID(mbk2.lms);
        this.kxs.put(sFCityServer.getGUID(), sFCityServer);
        this.kxv.add(mbk2.aggw.dxa());
        this.MessageDelegator.aaa(sFCityServer);
        sFCityServer.aaa(mbk2);
        sFCityServer.ahh(ghb2.fid);
        this.kxu.put(sFCityServer, ghb2);
        sFCityServer.eak();
    }

    public void via() {
        if (this.chkw) {
            return;
        }
        this.chkw = true;
        this.chkx = this.MessageDelegator.fcs().TotalTime + 2.0;
    }

    private void adc(SFGameTime sFGameTime) {
        if (!this.chkw) {
            return;
        }
        if (sFGameTime.TotalTime < this.chkx) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        this.chkw = false;
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, net.bpce, net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.adc(sFGameTime);
        if (!this.kxu.isEmpty()) {
            Iterator iterator = this.kxu.keySet().iterator();
            while (iterator.hasNext()) {
                SFCityServer sFCityServer = (SFCityServer)iterator.next();
                if (!sFCityServer.eaq()) continue;
                ghb ghb2 = (ghb)this.kxu.get(sFCityServer);
                iterator.remove();
                this.aab(ghb2, sFCityServer.getGUID());
            }
        }
    }
}

