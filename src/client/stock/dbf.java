// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dbf
extends cgf {
    private static final String tds = dbf.class.getSimpleName();
    private final SFRaceAlliance tdt;
    private final dbh tdu;
    private final dbg tdv;
    private Map lnc = ner.rzk();

    public dbf(SFRaceAlliance sFRaceAlliance) {
        this.tdt = sFRaceAlliance;
        this.tdu = new dbh(sFRaceAlliance);
        this.tdv = new dbg(this);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.tdu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.tdu);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 30981: {
                this.aaa((gmv)sFMessageBase);
                break;
            }
            case 30982: {
                this.aab((gmw)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 30983: {
                this.aaa((gne)sFMessageBase);
                break;
            }
            case 30986: {
                this.aaa((gmu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gmu gmu2) {
        this.tdv.aaa(gmu2.lms, gmu2.nok, gmu2.ajlj);
    }

    private void aaa(gne gne2) {
        afg[] afgArray = new afg[this.lnc.size()];
        Iterator iterator = this.lnc.values().iterator();
        for (int i = 0; i < afgArray.length; ++i) {
            dba dba2 = (dba)iterator.next();
            afgArray[i] = new afg(dba2.dxa(), dba2.dxc(), dba2.bod());
        }
        gnf gnf2 = (gnf)this.MessageDelegator.aap(30984, this.getGUID(), gne2.aej());
        gnf2.blt(gne2.hqo());
        gnf2.afmr = afgArray;
        this.MessageDelegator.abd(gnf2);
    }

    private void aaa(gmv gmv2) {
        dba dba2 = (dba)this.lnc.remove(gmv2.lms);
        if (dba2 == null) {
            nhv.acy(tds, "handleRaceAllianceCityLostMessage: City info not found for GUID " + String.valueOf(gmv2.lms));
            return;
        }
        this.tdu.aba(gmv2);
        this.tdv.akf(gmv2.lms);
    }

    private void aab(gmw gmw2) {
        if (this.lnc.containsKey(gmw2.lms)) {
            nhv.acv(tds, String.format("handleRaceAllianceCityRegisterMessage: Registering a city we already had: %s (%s)", gmw2.gql, gmw2.lms));
            this.lnc.remove(gmw2.lms);
        }
        dba dba2 = dba.aaa(gmw2);
        this.lnc.put(gmw2.lms, dba2);
        this.tdu.aba(gmw2);
        this.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_RACE_ALLIANCE_CITY_NEW_OWNER_GLOBAL, this.tdt.getDisplayUtterance(), new nmc(gmw2.gql));
    }

    private void aaa(euj euj2) {
        this.tdu.aba(euj2);
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    public void act(List list) {
        this.tdu.aba(this.aab(list, null, null));
    }

    public void aaa(List list, List list2, List list3) {
        this.tdu.aba(this.aab(list, list2, list3));
    }

    private gmz aab(List list, List list2, List list3) {
        gmz gmz2 = (gmz)this.MessageDelegator.aap(30985, this.getGUID(), null);
        if (list != null && !list.isEmpty()) {
            gmz2.ajlm = new SFGUID[list.size()];
            list.toArray(gmz2.ajlm);
        }
        if (list2 != null && !list2.isEmpty()) {
            gmz2.ajlk = new dbe[list2.size()];
            list2.toArray(gmz2.ajlk);
        }
        if (list3 != null && !list3.isEmpty()) {
            gmz2.ajll = new dbe[list3.size()];
            list3.toArray(gmz2.ajll);
        }
        return gmz2;
    }
}

