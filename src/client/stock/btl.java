// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class btl
extends bte {
    private String fjk = null;
    private SFGUID esz = null;
    private String gql = null;

    @Override
    public void initialize() {
        this.fjk = (String)this.naq.get("clan_name");
        if (this.fjk == null) {
            this.akq("Parameter <clan_name> is missing!!!");
            return;
        }
        this.gql = (String)this.naq.get("city_name");
        this.ezo();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13936: {
                this.aaa((faq)sFMessageBase);
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 20010: {
                this.aaa((ffo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ezo() {
        fap fap2 = (fap)this.MessageDelegator.aap(13935, this.GUID, net.aagg);
        this.MessageDelegator.abd(fap2);
    }

    private void ezn() {
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    private void anc(SFGUID sFGUID) {
        ffm ffm2 = (ffm)this.MessageDelegator.aap(20009, this.GUID, this.esz);
        ffm2.als(sFGUID);
        this.MessageDelegator.abd(ffm2);
    }

    private void aaa(faq faq2) {
        String[] stringArray = faq2.kuu();
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i].compareToIgnoreCase(this.fjk) != 0) continue;
                this.fjk = stringArray[i];
                this.esz = faq2.btb()[i];
                if (this.gql != null) {
                    this.ezn();
                    return;
                }
                this.anc(null);
                return;
            }
        }
        this.akq("No clan can be found matching the name '" + this.fjk + "'!!!");
    }

    private void aaa(ewq ewq2) {
        for (int i = 0; i < ewq2.aghr.length; ++i) {
            if (ewq2.aghr[i].compareToIgnoreCase(this.gql) != 0) continue;
            this.gql = ewq2.aghr[i];
            this.anc(ewq2.aght[i]);
            return;
        }
        this.akq("No city can be located matching the name '" + this.gql + "'!!!");
    }

    private void aaa(ffo ffo2) {
        if (ffo2.kpl()) {
            Map map2 = ner.rzk();
            map2.put("City Name", this.gql);
            map2.put("Result", "Challenge Successfully Aborted!");
            this.aal(map2);
            this.ezk();
        } else {
            Object object = "";
            switch (ffo2.kph()) {
                case 2: {
                    object = "Clan '" + this.fjk + "' is not currently involved in an active challenge for '" + this.gql + "!!!";
                    break;
                }
                case 1: {
                    object = "Clan '" + this.fjk + "' is not currently involved in any active challenges!!!";
                    break;
                }
                default: {
                    object = "Abort request for '" + this.fjk + "'" + (String)(this.gql == null ? " " : "'s challenge for '" + this.gql + "' ") + "failed for an unspecified reason!?!?!";
                }
            }
            this.akq((String)object);
        }
    }
}

