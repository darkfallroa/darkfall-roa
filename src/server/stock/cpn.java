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

public class cpn
extends awl {
    private static final int dSy = 0;
    private static final int dSz = 1;
    private static final int dSA = 2;
    private boolean dSB = false;
    private boolean dSC = false;
    private String cV = null;
    private SFGUID Uk = null;
    private String K = null;
    private SFGUID L = null;
    private int dSD = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13936: {
                this.a((bhr)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            case 13837: {
                this.c((iml)sFMessageBase);
                break;
            }
            case 11034: {
                this.b((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bhr bhr2) {
        this.dSC = true;
        String[] stringArray = bhr2.getNames();
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (stringArray[i2].compareToIgnoreCase(this.K) != 0) continue;
                this.K = stringArray[i2];
                this.L = bhr2.Mo()[i2];
                break;
            }
        }
        if (this.L == null) {
            this.dSD |= 2;
        }
        if (this.aix()) {
            this.aiy();
        }
    }

    private void a(fgk fgk2) {
        this.dSB = true;
        if (fgk2.gbP != null && fgk2.gbP.length > 0) {
            this.cV = fgk2.gbP[0].rH;
            this.Uk = fgk2.gbP[0].kT;
        } else {
            this.dSD |= 1;
        }
        if (this.aix()) {
            this.aiy();
        }
    }

    private void c(iml iml2) {
        if (iml2.Ol() == SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            Map map2 = kvs.cgz();
            map2.put("Player Name", this.cV);
            map2.put("Clan Name", this.K);
            map2.put("Result", "Player Successfully Removed From Clan!");
            this.c(map2);
            this.FS();
        } else if (iml2.Ol() == SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal() || iml2.Ol() == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
            this.cU("The indicated player is not a member of the supplied clan!");
        } else {
            this.cU("An unhandled response was received from the clan! ClanOperationsResult: " + iml2.Ol() + "!");
        }
    }

    private void b(lpv lpv2) {
        switch (lpv2.cpa()) {
            case 13935: {
                this.cU("An error occurred while trying to contact the gamelogic distributor!");
                break;
            }
            case 26884: {
                this.cU("An error occurred while trying to contact the object-info-manager!");
                break;
            }
            case 13836: {
                this.cU("An error occurred while trying to contact the clan! - The clan may no longer exist!");
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
                this.cU("An unknown error occurred!");
            }
        }
    }

    @Override
    public void initialize() {
        this.cV = (String)this.bmO.get("player_name");
        this.K = (String)this.bmO.get("clan_name");
        if (this.cV == null || this.K == null) {
            this.cU("Need 'player_name' and 'clan_name'");
            return;
        }
        tz tz2 = (tz)this.MessageDelegator.a(13935, this.GUID, bvd.cWf);
        this.MessageDelegator.w(tz2);
        fxo fxo2 = new fxo();
        fxo2.gYN = 3;
        fxo2.gYO = this.cV;
        icx icx2 = (icx)this.MessageDelegator.a(26884, this.GUID, bvd.cWd);
        icx2.dzq = fxo2;
        this.MessageDelegator.w(icx2);
    }

    private boolean aix() {
        return this.dSB && this.dSC;
    }

    private void aiy() {
        if (this.dSD != 0) {
            this.cU(this.getErrorString());
            return;
        }
        afb afb2 = (afb)this.MessageDelegator.a(13836, this.GUID, this.L);
        afb2.dD(SFClanAccessLevelType.SupremeGeneral.ordinal());
        afb2.dE(SFClanMemberOperations.MemberLeave.ordinal());
        afb2.as(this.Uk);
        afb2.q(this.Uk);
        this.MessageDelegator.w(afb2);
    }

    private String getErrorString() {
        String string = "";
        if ((this.dSD & 1) != 0) {
            string = "No player could be found matching the supplied name, '" + this.cV + "'!";
        }
        if ((this.dSD & 2) != 0) {
            string = string + (string.isEmpty() ? "" : " & ") + "No clan could be found matching the supplied name, '" + this.K + "'!";
        }
        return string;
    }
}

