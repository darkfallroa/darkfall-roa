// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bue
extends bte {
    private static final int ncf = 0;
    private static final int ncg = 1;
    private static final int nch = 2;
    private boolean nci = false;
    private boolean ncj = false;
    private String dqb = null;
    private SFGUID dqd = null;
    private String fjk = null;
    private SFGUID esz = null;
    private int nck = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13936: {
                this.aaa((faq)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            case 13837: {
                this.aaa((fay)sFMessageBase);
                break;
            }
            case 11034: {
                this.aah((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(faq faq2) {
        this.ncj = true;
        String[] stringArray = faq2.kuu();
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (stringArray[i].compareToIgnoreCase(this.fjk) != 0) continue;
                this.fjk = stringArray[i];
                this.esz = faq2.btb()[i];
                break;
            }
        }
        if (this.esz == null) {
            this.nck |= 2;
        }
        if (this.ezt()) {
            this.ezu();
        }
    }

    private void aaa(gee gee2) {
        this.nci = true;
        if (gee2.aiww != null && gee2.aiww.length > 0) {
            this.dqb = gee2.aiww[0].aai;
            this.dqd = gee2.aiww[0].dbz;
        } else {
            this.nck |= 1;
        }
        if (this.ezt()) {
            this.ezu();
        }
    }

    private void aaa(fay fay2) {
        if (fay2.kva() == SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            Map map2 = ner.rzk();
            map2.put("Player Name", this.dqb);
            map2.put("Clan Name", this.fjk);
            map2.put("Result", "Player Successfully Removed From Clan!");
            this.aal(map2);
            this.ezk();
        } else if (fay2.kva() == SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal() || fay2.kva() == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
            this.akq("The indicated player is not a member of the supplied clan!");
        } else {
            this.akq("An unhandled response was received from the clan! ClanOperationsResult: " + fay2.kva() + "!");
        }
    }

    private void aah(gxy gxy2) {
        switch (gxy2.lpb()) {
            case 13935: {
                this.akq("An error occurred while trying to contact the gamelogic distributor!");
                break;
            }
            case 26884: {
                this.akq("An error occurred while trying to contact the object-info-manager!");
                break;
            }
            case 13836: {
                this.akq("An error occurred while trying to contact the clan! - The clan may no longer exist!");
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
                this.akq("An unknown error occurred!");
            }
        }
    }

    @Override
    public void initialize() {
        this.dqb = (String)this.naq.get("player_name");
        this.fjk = (String)this.naq.get("clan_name");
        if (this.dqb == null || this.fjk == null) {
            this.akq("Need 'player_name' and 'clan_name'");
            return;
        }
        fap fap2 = (fap)this.MessageDelegator.aap(13935, this.GUID, net.aagg);
        this.MessageDelegator.abd(fap2);
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = this.dqb;
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.GUID, net.bozf);
        ged2.dpi = amm2;
        this.MessageDelegator.abd(ged2);
    }

    private boolean ezt() {
        return this.nci && this.ncj;
    }

    private void ezu() {
        if (this.nck != 0) {
            this.akq(this.ezv());
            return;
        }
        fax fax2 = (fax)this.MessageDelegator.aap(13836, this.GUID, this.esz);
        fax2.cld(SFClanAccessLevelType.SupremeGeneral.ordinal());
        fax2.cle(SFClanMemberOperations.MemberLeave.ordinal());
        fax2.aru(this.dqd);
        fax2.bgq(this.dqd);
        this.MessageDelegator.abd(fax2);
    }

    private String ezv() {
        Object object = "";
        if ((this.nck & 1) != 0) {
            object = "No player could be found matching the supplied name, '" + this.dqb + "'!";
        }
        if ((this.nck & 2) != 0) {
            object = (String)object + (((String)object).isEmpty() ? "" : " & ") + "No clan could be found matching the supplied name, '" + this.fjk + "'!";
        }
        return object;
    }
}

