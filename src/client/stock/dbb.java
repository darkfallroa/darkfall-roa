// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dbb
extends cgf {
    private static final String tdl = dbb.class.getSimpleName();
    private final SFRaceAlliance tdm;
    private final Map tdn = ner.rzk();
    private final Map tdo = ner.rzk();
    private final Map tdp = ner.rzk();
    private ewg tdq = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 30977: {
                this.aaa((gna)sFMessageBase);
                break;
            }
            case 30978: {
                this.aaa((gnb)sFMessageBase);
                break;
            }
            case 30979: {
                this.aaa((gnc)sFMessageBase);
                break;
            }
            case 30980: {
                this.aaa((gnd)sFMessageBase);
                break;
            }
            case 30982: {
                this.aab((gmw)sFMessageBase);
                break;
            }
            case 30981: {
                this.aaa((gmv)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 30985: {
                this.aaa((gmz)sFMessageBase);
                break;
            }
            default: {
                nhv.acz(tdl, "receiveMessage: Unexpected message type " + sFMessageBase.kor());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(euj euj2) {
        this.aay(euj2);
    }

    private void aab(gmw gmw2) {
        if (this.tdo.containsKey(gmw2.lms)) {
            nhv.acz(tdl, String.format("handleRaceAllianceCityRegisterMessage: Registering a city we already had: %s (%s)", gmw2.gql, gmw2.lms));
            this.tdo.remove(gmw2.lms);
        }
        dba dba2 = dba.aaa(gmw2);
        this.tdo.put(gmw2.lms, dba2);
        this.iac();
        this.aaa(dba2);
        this.aat(SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_CITY_CONQUERED, new nmc(gmw2.gql));
    }

    private void aaa(dba dba2) {
        ewg ewg2 = this.aac(dba2);
        if (ewg2 == null) {
            nhv.acz(tdl, "notifyClientsCityAdded(): Failed to build message for city " + String.valueOf(dba2.eia()));
            return;
        }
        ewg2.aggt = 1;
        this.aaz(ewg2);
    }

    private void aaa(gmv gmv2) {
        dba dba2 = (dba)this.tdo.remove(gmv2.lms);
        if (dba2 == null) {
            nhv.acz(tdl, String.format("handleRaceAllianceCityLostMessage: Attempting to remove a city we don't have: %s", gmv2.lms));
            return;
        }
        this.iac();
        this.aab(dba2);
        this.aat(SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_CITY_LOST, dba2.eia());
    }

    private void aab(dba dba2) {
        ewg ewg2 = this.aac(dba2);
        if (ewg2 == null) {
            nhv.acz(tdl, "notifyClientsCityLost(): Failed to build message for city " + String.valueOf(dba2.eia()));
            return;
        }
        ewg2.aggt = 2;
        this.aaz(ewg2);
    }

    private ewg aac(dba dba2) {
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.getGUID(), net.bpes);
        if (dba2.dxi() == SFCityType.FactionCity) {
            ewg2.lur = new String[1];
            ewg2.lur[0] = dba2.dxa();
            ewg2.lus = new SFVector3[1];
            ewg2.lus[0] = dba2.dxc();
        } else if (dba2.dxi() == SFCityType.FactionHamlet) {
            ewg2.aggv = new String[1];
            ewg2.aggv[0] = dba2.dxa();
            ewg2.aggu = new SFVector3[1];
            ewg2.aggu[0] = dba2.dxc();
        } else {
            nhv.acz(tdl, "buildSFCityClientUpdateMessage() Invalid city type: " + String.valueOf((Object)dba2.dxi()));
            return null;
        }
        return ewg2;
    }

    private void iac() {
        if (this.tdq == null) {
            this.tdq = (ewg)this.MessageDelegator.aap(18723, this.getGUID(), null);
        }
        this.tdq.aggt = 1;
        this.tdq.lus = null;
        this.tdq.lur = null;
        this.tdq.aggu = null;
        this.tdq.aggv = null;
        ArrayList arrayList = ner.dwb(this.tdo.size());
        ArrayList arrayList2 = ner.dwb(this.tdo.size());
        block4: for (Iterator iterator : this.tdo.values()) {
            switch (((dba)((Object)iterator)).dxi()) {
                case FactionCity: {
                    arrayList.add(iterator);
                    continue block4;
                }
                case FactionHamlet: {
                    arrayList2.add(iterator);
                    continue block4;
                }
            }
            nhv.acz(tdl, "updateCityClientRegisterAllCitiesMessage() Invalid city type: " + String.valueOf((Object)((dba)((Object)iterator)).dxi()));
        }
        if (!arrayList.isEmpty()) {
            this.tdq.lus = new SFVector3[arrayList.size()];
            this.tdq.lur = new String[arrayList.size()];
            int n = 0;
            for (dba dba2 : arrayList) {
                this.tdq.lus[n] = dba2.dxc();
                this.tdq.lur[n] = dba2.dxa();
                ++n;
            }
        }
        if (!arrayList2.isEmpty()) {
            this.tdq.aggu = new SFVector3[arrayList2.size()];
            this.tdq.aggv = new String[arrayList2.size()];
            int n = 0;
            for (dba dba2 : arrayList2) {
                this.tdq.aggu[n] = dba2.dxc();
                this.tdq.aggv[n] = dba2.dxa();
                ++n;
            }
        }
    }

    public dbb(SFRaceAlliance sFRaceAlliance) {
        this.tdm = sFRaceAlliance;
    }

    private void aaa(gna gna2) {
        dbd dbd2 = this.aaa(gna2.dcl, gna2.dbz, gna2.ljs);
        if (dbd2 == null) {
            return;
        }
        this.aaa(dbd2);
        this.azt(dbd2.boo());
    }

    private void aaa(gnc gnc2) {
        if (!gnc2.afxl) {
            return;
        }
        dbd dbd2 = this.aaa(gnc2.dcl, gnc2.dbz, gnc2.ljs);
        if (dbd2 == null) {
            return;
        }
        this.aaa(dbd2);
        this.azt(dbd2.boo());
        this.aau(SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_PLAYER_JOINED, new nly(dbd2.iad()));
    }

    private void aaa(gnb gnb2) {
        dbd dbd2 = this.azs(gnb2.dbz);
        if (dbd2 == null) {
            return;
        }
        this.azu(dbd2.boo());
    }

    private void aaa(gnd gnd2) {
        if (!gnd2.afxl) {
            return;
        }
        dbd dbd2 = this.azs(gnd2.dbz);
        if (dbd2 == null) {
            return;
        }
        this.azu(dbd2.boo());
        this.aab(dbd2);
        this.aau(SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_PLAYER_LEFT, new nly(dbd2.iad()));
    }

    private dbd aaa(int n, SFGUID sFGUID, String string) {
        if (this.tdn.containsKey(sFGUID)) {
            nhv.acz(tdl, String.format("registerPlayer(): Player %s (PSO %s) already registered!", sFGUID, string));
            return null;
        }
        dbd dbd2 = new dbd(n, string, sFGUID);
        this.tdn.put(sFGUID, dbd2);
        return dbd2;
    }

    private dbd azs(SFGUID sFGUID) {
        dbd dbd2 = (dbd)this.tdn.remove(sFGUID);
        if (dbd2 == null) {
            nhv.acz(tdl, String.format("unregisterPlayer(): PSO %s not found!", sFGUID));
        }
        return dbd2;
    }

    private void aaa(dbd dbd2) {
        if (this.tdo.isEmpty()) {
            return;
        }
        if (this.tdq == null) {
            return;
        }
        ewg ewg2 = (ewg)this.tdq.clone();
        ewg2.bfa(new SFGUID(dbd2.euu(), net.bpes.getObjectSpaceGUID(), net.bpes.getObjectGUID()));
        this.MessageDelegator.abd(ewg2);
    }

    private void aab(dbd dbd2) {
        ewg ewg2 = (ewg)this.MessageDelegator.aap(18723, this.getGUID(), net.bpes);
        ewg2.bfa(new SFGUID(dbd2.euu(), ewg2.ess().getObjectSpaceGUID(), ewg2.ess().getObjectGUID()));
        ewg2.aggt = 3;
        this.MessageDelegator.abd(ewg2);
    }

    private void aay(SFMessageBase sFMessageBase) {
        for (SFGUID sFGUID : this.tdn.keySet()) {
            SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
            sFMessageBase2.bfa(sFGUID);
            this.MessageDelegator.abd(sFMessageBase2);
            nhv.acv(tdl, "Sent message to " + String.valueOf(sFMessageBase2.ess()));
        }
    }

    private void aaz(SFMessageBase sFMessageBase) {
        for (Map.Entry entry : this.tdn.entrySet()) {
            SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
            sFMessageBase2.bfa(net.aal(sFMessageBase.ess(), ((dbd)entry.getValue()).euu(), ((SFGUID)entry.getKey()).getObjectSpaceGUID()));
            this.MessageDelegator.abd(sFMessageBase2);
            nhv.acv(tdl, "Sent message to " + String.valueOf(sFMessageBase2.ess()));
        }
    }

    private void aat(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        this.aay(this.aah(sFChatConstants$ChatNotificationType, nlgArray));
    }

    private void aau(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = this.aah(sFChatConstants$ChatNotificationType, nlgArray);
        euj2.bfa((SFGUID)net.bpav.get((Object)this.tdm));
        this.MessageDelegator.abd(euj2);
    }

    private euj aah(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, null);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        return euj2;
    }

    private void aaa(gmz gmz2) {
        if (gmz2.ajlm != null && gmz2.ajlm.length > 0) {
            for (SFGUID object : gmz2.ajlm) {
                this.tdp.remove(object);
            }
            this.aay(this.aal(gmz2.ajlm));
        }
        if (gmz2.ajlk != null && gmz2.ajlk.length > 0) {
            Object[] objectArray = new azz[gmz2.ajlk.length];
            for (int i = 0; i < gmz2.ajlk.length; ++i) {
                dbe dbe2 = gmz2.ajlk[i];
                this.tdp.put(dbe2.aoi(), dbe2);
                objectArray[i] = this.aaa(dbe2);
            }
            this.aay(this.aaa((azz[])objectArray));
        }
        if (gmz2.ajll != null && gmz2.ajll.length > 0) {
            for (dbe dbe2 : gmz2.ajll) {
                dbe dbe3 = (dbe)this.tdp.get(dbe2.aoi());
                if (dbe3 == null) {
                    nhv.acz(tdl, "handleRaceAllianceModifiersChangedMessage: Attempting to update non-existent modifier with GUID " + String.valueOf(dbe2.aoi()));
                    continue;
                }
                dbe3.ajt(dbe2.iae());
                this.aay(this.aak(dbe2.aoi(), dbe2.iae()));
            }
        }
    }

    private void azt(SFGUID sFGUID) {
        Collection collection = this.tdp.values();
        azz[] azzArray = new azz[collection.size()];
        int n = 0;
        for (dbe dbe2 : collection) {
            azzArray[n++] = this.aaa(dbe2);
        }
        gbd gbd2 = this.aaa(azzArray);
        gbd2.bfa(sFGUID);
        this.MessageDelegator.abd(gbd2);
    }

    private void azu(SFGUID sFGUID) {
        SFGUID[] sFGUIDArray = new SFGUID[this.tdp.keySet().size()];
        this.tdp.keySet().toArray(sFGUIDArray);
        gbh gbh2 = this.aal(sFGUIDArray);
        gbh2.bfa(sFGUID);
        this.MessageDelegator.abd(gbh2);
    }

    private gbh aal(SFGUID[] sFGUIDArray) {
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.getGUID(), null);
        gbh2.nlw = sFGUIDArray;
        gbh2.airo = true;
        gbh2.xqc = null;
        return gbh2;
    }

    private azz aaa(dbe dbe2) {
        azz azz2 = new azz();
        azz2.aiu(dbe2.aoi());
        azz2.abc(-2.0);
        azz2.aou(6);
        azz2.aiv(this.getGUID());
        azz2.aox(SFResourceConstants.uyy);
        azz2.apa(dbe2.cdo());
        azz2.aov(2);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(dbe2.cdo());
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(dbe2.iae());
        azz2.acm(dbe2.iae());
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.whc);
        return azz2;
    }

    private gbd aaa(azz[] azzArray) {
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.getGUID(), null);
        gbd2.airo = true;
        gbd2.airp = azzArray;
        return gbd2;
    }

    private gbi aak(SFGUID sFGUID, float f) {
        gbi gbi2 = (gbi)this.MessageDelegator.aap(5380, this.getGUID(), null);
        gbi2.cxi = sFGUID;
        gbi2.hix = f;
        return gbi2;
    }
}

