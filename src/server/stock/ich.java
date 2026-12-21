// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ich
extends kob {
    public static final int iJZ = 333;
    private SFGUID L = null;
    private SFGUID kb = null;
    private String fG = null;
    private List iKa = kvs.cgy();
    private String[] iKb = null;

    public ich(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        this.L = this.bMO().nu();
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.kb = this.bMO().el();
        if (this.kb == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.fG = this.bMO().pe();
        if (this.fG == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canManageBindedPlayers()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        int n2 = this.bMO().VA();
        switch (n2) {
            case 333: {
                int[] nArray = this.bMO().bxO();
                this.iKb = this.bMO().bxM();
                if (nArray == null || nArray.length == 0 || this.iKb == null || this.iKb.length == 0 || this.iKb.length != nArray.length) {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
                SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
                int[] nArray2 = new int[nArray.length];
                for (int i2 = 0; i2 < nArray.length; ++i2) {
                    this.iKa.add(nArray[i2]);
                    sFGUIDArray[i2] = bvd.jH(nArray[i2]);
                    nArray2[i2] = 13;
                }
                fu fu2 = (fu)this.MessageDelegator.a(13904, this.getGUID(), this.L);
                fu2.q(this.bMN().eNN.EC());
                fu2.b(sFGUIDArray);
                fu2.r(this.kb);
                fu2.a(nArray2);
                fu2.mP(true);
                fu2.j(this.bMN().eNN.EC().getObjectSpaceGUID());
                this.MessageDelegator.w(fu2);
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(bms bms2) {
        boolean bl2 = bms2.SH();
        if (bl2) {
            int n2 = bms2.SI();
            switch (n2) {
                case 17: {
                    this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
                    this.Dt();
                    return;
                }
                case 18: {
                    this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                    this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                    this.Dt();
                    return;
                }
                case 19: {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_OWN_CITY, this.fG));
                    this.Dt();
                    return;
                }
            }
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID[] sFGUIDArray = bms2.eh();
        int[] nArray = bms2.SJ();
        this.a(sFGUIDArray, nArray);
        this.Dt();
    }

    private void a(SFGUID[] sFGUIDArray, int[] nArray) {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID = sFGUIDArray[i2];
            int n2 = nArray[i2];
            int n3 = sFGUID.getObjectSpaceGUID();
            Integer n4 = this.iKa.indexOf(n3);
            if (n4 == null || n4 < 0 || n4 > this.iKb.length) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
                return;
            }
            String string = "";
            try {
                string = this.iKb[n4];
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                string = "Invalid";
            }
            Element element2 = this.Dv().b("Result", false);
            element2.appendChild(this.Dv().d(sFGUID.getObjectSpaceGUID(), false));
            switch (n2) {
                case 13: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE, string, this.fG), "Message", false));
                    break;
                }
                case 20: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE, string, this.fG), "Message", false));
                    break;
                }
                default: {
                    element2.appendChild(this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]), "Message", false));
                }
            }
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13905: {
                this.a((bms)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.L = null;
        this.kb = null;
        this.fG = null;
        this.iKa = null;
        this.iKb = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

