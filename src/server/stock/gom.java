// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class gom
extends lec {
    private static final boolean hwJ = false;
    private static final int hwK = 0;
    private static final int hwL = 1;
    private static final int gU = 2;
    private static final int gV = 3;
    private static final int gW = 4;
    private static final int hwM = 5;
    private static final int hwN = 6;
    private static final int hwO = 0;
    private static final int hwP = 1;
    private lno hwQ = null;
    private jbz RL;
    private String ehR;
    private String ehS;
    private int gP = -1;
    private String hwR = null;
    private hee eNN = null;

    public gom(jci jci2, jbz jbz2) {
        super(jci2);
        this.RL = jbz2;
        this.bbc = false;
    }

    @Override
    public void b() {
        this.ehS = this.cbT().amj();
        this.ehR = this.cbT().getUserName();
        if (this.ehS == null || this.ehS.trim().equals("") || this.ehR == null || this.ehR.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        String string = hdg.lx(this.ehR);
        if (string == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        String string2 = "SELECT User.AccountID,User.Password FROM User WHERE User.login='" + this.ehR + "'" + " AND  (" + "User" + ".Status & 1) = 1 ";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Accounts");
        bck2.dx(string2);
        bck2.setContext(0);
        this.MessageDelegator.b(bck2);
    }

    private void o(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length == 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.Dt();
            return;
        }
        if (hiuArray.length != 1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        assert (lpsArray.length == cznArray.length);
        try {
            this.gP = Integer.parseInt(cznArray[0].toString());
            this.hwR = cznArray[1].toString();
        }
        catch (NumberFormatException numberFormatException) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        String string = hdg.lx(this.ehR);
        if (string == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!this.ehS.equalsIgnoreCase(this.kD(this.hwR + string))) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.Dt();
            return;
        }
        String string2 = "SELECT  GameID,WorldID,CharacterID,FirstName,LastName,Race,Gender FROM login_characters WHERE login_characters.AccountID=" + this.gP + " AND   " + "login_characters" + ".Enabled=" + 1;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string2);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void p(ekn ekn2) {
        Object object;
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length == 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        if (hiuArray.length > 1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            object = hiuArray[i2].bqM();
            assert (lpsArray.length == ((czn[])object).length);
            this.hwQ = new lno(this, null);
            block12: for (int i3 = 0; i3 < ((czn[])object).length; ++i3) {
                switch (i3) {
                    case 0: {
                        this.hwQ.lox = object[i3].toString();
                        continue block12;
                    }
                    case 1: {
                        this.hwQ.loy = object[i3].toString();
                        continue block12;
                    }
                    case 2: {
                        this.hwQ.M = Integer.parseInt(object[i3].toString());
                        continue block12;
                    }
                    case 3: {
                        this.hwQ.FirstName = object[i3].toString();
                        continue block12;
                    }
                    case 4: {
                        this.hwQ.LastName = object[i3].toString();
                        continue block12;
                    }
                    case 5: {
                        this.hwQ.bhi = igs.Cq(Integer.parseInt(object[i3].toString()));
                        continue block12;
                    }
                    case 6: {
                        this.hwQ.bhj = igs.Cy(Integer.parseInt(object[i3].toString()));
                        continue block12;
                    }
                }
            }
        }
        try {
            SFGUID sFGUID = bvd.jH(this.hwQ.M);
            object = this.cbT().bpk();
            if (sFGUID == null || object == null) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                return;
            }
            this.eNN = this.RL.k(sFGUID, (String)object);
            if (this.eNN == null) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_MORE_EXTERNAL_ALLOWED, new String[]{object, sFGUID.toString()}));
                this.Dt();
                return;
            }
            Collection collection = this.RL.kz(this.eNN.EC());
            if (collection != null && collection.size() == 1) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(sFGUID.getObjectSpaceGUID());
            }
            if (collection != null) {
                this.RL.W(this.cbT().bpk(), this.ehR);
                this.d();
                this.Dt();
            } else {
                assert (false) : "PersSOGUID [" + sFGUID + "] RemoteHost [" + (String)object + "]";
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
            }
        }
        catch (Exception exception) {
            dkh.c(5, "SFWebGateModule", "handlePlayerCharacterSelection() Section Creation Failed. CharacterID : " + this.hwQ);
            exception.printStackTrace();
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
        }
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateExternalRequest.Sections.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.Dw(), this.Dx(), this.eNN.amk());
    }

    private void b(ekn ekn2) {
        switch (ekn2.getContext()) {
            case 0: {
                this.o(ekn2);
                break;
            }
            case 1: {
                this.p(ekn2);
                break;
            }
            default: {
                assert (false) : "Wrong Context [" + ekn2.getContext() + "";
                break;
            }
        }
    }

    private String kD(String string) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(string.getBytes());
            String string2 = this.b(messageDigest.digest());
            return string2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "";
        }
    }

    private String b(byte[] byArray) {
        String string = "";
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            String string2;
            short s2 = byArray[i2];
            if (s2 < 0) {
                s2 = (short)(s2 + 256);
            }
            if ((string2 = Integer.toHexString(s2)).length() < 2) {
                string2 = "0" + string2;
            }
            string = string + string2;
        }
        return string;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        hdg.lz(this.ehR);
        fin.iV(this.cbT().bpk());
        this.hwQ = null;
        this.RL = null;
        this.ehR = null;
        this.ehS = null;
        this.hwR = null;
        this.eNN = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

