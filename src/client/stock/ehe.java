// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class ehe
extends egx {
    private static final boolean accu = false;
    private static final int accv = 0;
    private static final int accw = 1;
    private static final int accx = 2;
    private static final int accy = 3;
    private static final int accz = 4;
    private static final int acda = 5;
    private static final int acdb = 6;
    private static final int acdc = 0;
    private static final int acdd = 1;
    private ehf acde = null;
    private eby abkk;
    private String duf;
    private String accq;
    private int aol = -1;
    private String acdf = null;
    private ebx abob = null;

    public ehe(ehb ehb2, eby eby2) {
        super(ehb2);
        this.abkk = eby2;
        this.abky = false;
    }

    @Override
    public void eck() {
        this.accq = this.knq().knr();
        this.duf = this.knq().azv();
        if (this.accq == null || this.accq.trim().equals("") || this.duf == null || this.duf.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        String string = ebr.atn(this.duf);
        if (string == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        String string2 = "SELECT User.AccountID,User.Password FROM User WHERE User.login='" + this.duf + "' AND  (User.Status & 1) = 1 ";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Accounts");
        mam2.blh(string2);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void abu(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.kjz();
            return;
        }
        if (nopArray.length != 1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        assert (nohArray.length == nojArray.length);
        try {
            this.aol = Integer.parseInt(nojArray[0].toString());
            this.acdf = nojArray[1].toString();
        }
        catch (NumberFormatException numberFormatException) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        String string = ebr.atn(this.duf);
        if (string == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (!this.accq.equalsIgnoreCase(this.aue(this.acdf + string))) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.kjz();
            return;
        }
        String string2 = "SELECT  GameID,WorldID,CharacterID,FirstName,LastName,Race,Gender FROM login_characters WHERE login_characters.AccountID=" + this.aol + " AND   login_characters.Enabled=1";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void abv(man man2) {
        Object object;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        if (nopArray.length > 1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        for (int i = 0; i < nopArray.length; ++i) {
            object = nopArray[i].sqn();
            assert (nohArray.length == ((noj[])object).length);
            this.acde = new ehf(this);
            block12: for (int j = 0; j < ((noj[])object).length; ++j) {
                switch (j) {
                    case 0: {
                        this.acde.acdh = object[j].toString();
                        continue block12;
                    }
                    case 1: {
                        this.acde.acdi = object[j].toString();
                        continue block12;
                    }
                    case 2: {
                        this.acde.dfe = Integer.parseInt(object[j].toString());
                        continue block12;
                    }
                    case 3: {
                        this.acde.FirstName = object[j].toString();
                        continue block12;
                    }
                    case 4: {
                        this.acde.LastName = object[j].toString();
                        continue block12;
                    }
                    case 5: {
                        this.acde.jhw = SFDarkfallConstants.aal(Integer.parseInt(object[j].toString()));
                        continue block12;
                    }
                    case 6: {
                        this.acde.jgz = SFDarkfallConstants.aau(Integer.parseInt(object[j].toString()));
                        continue block12;
                    }
                }
            }
        }
        try {
            SFGUID sFGUID = net.dwn(this.acde.dfe);
            object = this.knq().kkz();
            if (sFGUID == null || object == null) {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                return;
            }
            this.abob = this.abkk.aax(sFGUID, (String)object);
            if (this.abob == null) {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_MORE_EXTERNAL_ALLOWED, new String[]{object, sFGUID.toString()}));
                this.kjz();
                return;
            }
            Collection collection = this.abkk.bfw(this.abob.kle());
            if (collection != null && collection.size() == 1) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(sFGUID.getObjectSpaceGUID());
            }
            if (collection != null) {
                this.abkk.abc(this.knq().kkz(), this.duf);
                this.kls();
                this.kjz();
            } else {
                assert (false) : "PersSOGUID [" + String.valueOf(sFGUID) + "] RemoteHost [" + (String)object + "]";
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFWebGateModule", "handlePlayerCharacterSelection() Section Creation Failed. CharacterID : " + String.valueOf(this.acde));
            exception.printStackTrace();
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateExternalRequest.Sections.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.kkb(), this.kkc(), this.abob.klf());
    }

    private void aax(man man2) {
        switch (man2.qqw()) {
            case 0: {
                this.abu(man2);
                break;
            }
            case 1: {
                this.abv(man2);
                break;
            }
            default: {
                assert (false) : "Wrong Context [" + man2.qqw();
                break;
            }
        }
    }

    private String aue(String string) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(string.getBytes());
            String string2 = this.aaa(messageDigest.digest());
            return string2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "";
        }
    }

    private String aaa(byte[] byArray) {
        Object object = "";
        for (int i = 0; i < byArray.length; ++i) {
            Object object2;
            short s = byArray[i];
            if (s < 0) {
                s = (short)(s + 256);
            }
            if (((String)(object2 = Integer.toHexString(s))).length() < 2) {
                object2 = "0" + (String)object2;
            }
            object = (String)object + (String)object2;
        }
        return object;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        ebr.atp(this.duf);
        ebs.atq(this.knq().kkz());
        this.acde = null;
        this.abkk = null;
        this.duf = null;
        this.accq = null;
        this.acdf = null;
        this.abob = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

