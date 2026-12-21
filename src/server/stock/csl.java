// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorDatabaseCommunicator$TriggerTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class csl
extends esw {
    public static final int dYG = 2;
    private cun dYH;
    private Map dYI = kvs.cgz();
    private Set dYJ = kvs.cgA();
    private int dYK;
    public static final int dYL = 1000;
    private int dYM = 0;
    private boolean dYN = false;

    public csl(cun cun2) {
        this.dYH = cun2;
    }

    public void a(ee ee2) {
        SFGUID sFGUID = new SFGUID(0, ee2.cD().getObjectSpaceGUID(), 0);
        String string = "INSERT INTO login_characters(AccountID,GameID,WorldID,CharacterID,FirstName,LastName,Race,Gender,Enabled) values(" + ee2.cB() + "," + hip.bba + "," + hip.bbb + "," + sFGUID.getObjectSpaceGUID() + ",\"" + ee2.cE().us() + "\",\"" + ee2.cE().ut() + "\"," + ee2.cE().uw() + "," + ee2.cE().uy() + "," + 1 + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(this.dYK);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
        this.dYI.put(new Integer(this.dYK), new iir(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.NEW_CHAR, ee2));
        bck bck3 = (bck)this.MessageDelegator.b(259, SFGUID.RESERVED_GUID, bvd.cUx);
        bck3.dw("Accounts");
        bck3.setContext(0);
        bck3.dx("UPDATE User set FirstCharacterTS=UNIX_TIMESTAMP() WHERE AccountID=" + ee2.cB() + " AND FirstCharacterTS=0");
        this.MessageDelegator.b(bck3);
        ++this.dYK;
    }

    public void ajq() {
        int n2 = this.dYM * 1000;
        ++this.dYM;
        String string = "SELECT Enabled,CharacterId  FROM login_characters WHERE WorldId='" + hip.bbb + "' AND GameId='" + hip.bba + "' LIMIT " + n2 + ", " + 1000;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(this.dYK);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
        this.dYI.put(new Integer(this.dYK), new iir(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_PSO_ENABLED, null));
        ++this.dYK;
    }

    public void a(evo evo2) {
        if (evo2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "getCharactersEnabledForAccount() : AccountInfo is null!");
            assert (false);
            return;
        }
        int n2 = this.dYM * 1000;
        ++this.dYM;
        String string = "SELECT COUNT(*) FROM login_characters WHERE WorldId='" + hip.bbb + "' AND GameId='" + hip.bba + "' AND Enabled='1' AND AccountID='" + evo2.cB() + "'";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(this.dYK);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
        this.dYI.put(new Integer(this.dYK), new iir(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT, evo2));
        ++this.dYK;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.g((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void g(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        iir iir2 = (iir)this.dYI.remove(new Integer(ekn2.getContext()));
        assert (iir2 != null);
        switch (iir2.iTd) {
            case NEW_CHAR: {
                this.a((ee)iir2.iTe, hsy2);
                break;
            }
            case GET_PSO_ENABLED: {
                this.b(hsy2);
                break;
            }
            case GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT: {
                this.a(hsy2, (evo)iir2.iTe);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : Unknown Case type = " + (Object)((Object)iir2.iTd));
            }
        }
    }

    private void a(hsy hsy2, evo evo2) {
        if (hsy2.getErrorCode() != 0) {
            String string = "Result = " + hsy2.getErrorCode();
            assert (false) : string;
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleGetCharEnabledCountForAccountResult() : Error. No Rows returned!");
            return;
        }
        if (hiuArray.length != 1) {
            dkh.c(5, this.getClass().getSimpleName(), "handleGetCharEnabledCountForAccountResult() : Rows should be 1 for Count Result.. wtf");
            return;
        }
        long l2 = ((kmb)hiuArray[0].bqM()[0]).getValue();
        fyx fyx2 = (fyx)this.MessageDelegator.a(7682, this.GUID, bvd.cWf);
        fyx2.gZE = evo2;
        fyx2.gZF = (int)l2;
        this.MessageDelegator.w(fyx2);
    }

    private void a(ee ee2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            String string = "Result = " + hsy2.getErrorCode();
            assert (false) : string;
            ee2.m(null);
            this.dYH.b(null);
            return;
        }
        this.dYH.b(ee2);
    }

    private void b(hsy hsy2) {
        if (this.dYN) {
            dkh.c(5, this.getClass().getSimpleName(), "handleGetPSOEnabledResult() : Shouldnt have been called. Wtf.");
            dkh.od(5);
            return;
        }
        if (hsy2.getErrorCode() != 0) {
            String string = "Result = " + hsy2.getErrorCode();
            assert (false) : string;
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleGetPSOEnabledResult() : Error. No Rows returned!");
            this.dYN = true;
            return;
        }
        if (hiuArray.length == 0) {
            this.dYN = true;
            return;
        }
        for (hiu hiu2 : hiuArray) {
            int n2 = ((cwa)hiu2.bqM()[0]).getValue();
            int n3 = ((cwa)hiu2.bqM()[1]).getValue();
            if (n2 == 2) continue;
            this.dYJ.add(n3);
        }
        this.ajq();
    }

    public boolean ajr() {
        return this.dYN;
    }

    public boolean mk(int n2) {
        return this.dYJ.contains(n2);
    }
}

