// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebi
extends ebj {
    private final SFGUID abab;

    public ebi(fcr fcr2) {
        super(fcr2);
        this.abac = SFWarpGateClanManager$ClanRequestType.OwnClanMotto.ordinal();
        this.abab = fcr2 != null ? fcr2.kpy() : null;
    }

    @Override
    public void eck() {
        if (this.abab == null) {
            this.kjc();
            this.ecm();
            return;
        }
        String string = "SELECT ClanMotto FROM clan_info WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.abab.getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        if (mam2 == null) {
            this.atk("Motto not set");
            return;
        }
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.atk("Motto not set");
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void atk(String string) {
        this.abae = new SFGUID[]{this.abab};
        this.abaj = new String[]{string};
        this.kjc();
        this.ecm();
    }

    private void aak(man man2) {
        String string;
        noj[] nojArray;
        nop[] nopArray;
        String string2 = "Motto not set";
        noo noo2 = man2.qrc();
        if (noo2 != null && (nopArray = noo2.sql()) != null && nopArray.length > 0 && nopArray[0] != null && (nojArray = nopArray[0].sqn()) != null && nojArray.length > 0 && nojArray[0] != null && (string = nojArray[0].toString()) != null && string.trim().length() > 0) {
            string2 = string;
        }
        this.atk(string2);
    }

    @Override
    protected void ecm() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

