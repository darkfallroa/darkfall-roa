// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorDatabaseCommunicator$TriggerTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class SFCharacterCreatorDatabaseCommunicator
extends cgf {
    public static final int aov = 2;
    private adp aow;
    private Map aox = ner.rzk();
    private Set aoy = ner.rzl();
    private int aoz;
    public static final int apa = 1000;
    private int apb = 0;
    private boolean apc = false;

    public SFCharacterCreatorDatabaseCommunicator(adp adp2) {
        this.aow = adp2;
    }

    public void aaa(adk adk2) {
        SFGUID sFGUID = new SFGUID(0, adk2.aek().getObjectSpaceGUID(), 0);
        String string = "INSERT INTO login_characters(AccountID,GameID,WorldID,CharacterID,FirstName,LastName,Race,Gender,Enabled) values(" + adk2.aei() + "," + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + sFGUID.getObjectSpaceGUID() + ",\"" + adk2.ael().avw() + "\",\"" + adk2.ael().avy() + "\"," + adk2.ael().axu() + "," + adk2.ael().axw() + ",1)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(this.aoz);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        this.aox.put(new Integer(this.aoz), new adm(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.NEW_CHAR, adk2));
        mam mam3 = (mam)this.MessageDelegator.aaq(259, SFGUID.RESERVED_GUID, net.bovo);
        mam3.blg("Accounts");
        mam3.dmf(0);
        mam3.blh("UPDATE User set FirstCharacterTS=UNIX_TIMESTAMP() WHERE AccountID=" + adk2.aei() + " AND FirstCharacterTS=0");
        this.MessageDelegator.aab(mam3);
        ++this.aoz;
    }

    public void aep() {
        int n = this.apb * 1000;
        ++this.apb;
        String string = "SELECT Enabled,CharacterId  FROM login_characters WHERE WorldId='" + SFDarkfallConfig.abkx + "' AND GameId='" + SFDarkfallConfig.abkw + "' LIMIT " + n + ", 1000";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(this.aoz);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        this.aox.put(new Integer(this.aoz), new adm(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_PSO_ENABLED, null));
        ++this.aoz;
    }

    public void aaa(lzp lzp2) {
        if (lzp2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "getCharactersEnabledForAccount() : AccountInfo is null!");
            assert (false);
            return;
        }
        int n = this.apb * 1000;
        ++this.apb;
        String string = "SELECT COUNT(*) FROM login_characters WHERE WorldId='" + SFDarkfallConfig.abkx + "' AND GameId='" + SFDarkfallConfig.abkw + "' AND Enabled='1' AND AccountID='" + lzp2.aei() + "'";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(this.aoz);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        this.aox.put(new Integer(this.aoz), new adm(this, SFCharacterCreatorDatabaseCommunicator$TriggerTypes.GET_CHAR_ENABLED_COUNT_FOR_ACCOUNT, lzp2));
        ++this.aoz;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aaa((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(man man2) {
        noo noo2 = man2.qrc();
        adm adm2 = (adm)this.aox.remove(new Integer(man2.qqw()));
        assert (adm2 != null);
        switch (adm2.ape.ordinal()) {
            case 0: {
                this.aaa((adk)adm2.apf, noo2);
                break;
            }
            case 1: {
                this.aaa(noo2);
                break;
            }
            case 2: {
                this.aaa(noo2, (lzp)adm2.apf);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "handleSQLResultMessage() : Unknown Case type = " + String.valueOf((Object)adm2.ape));
            }
        }
    }

    private void aaa(noo noo2, lzp lzp2) {
        if (noo2.lrj() != 0) {
            String string = "Result = " + noo2.lrj();
            assert (false) : string;
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleGetCharEnabledCountForAccountResult() : Error. No Rows returned!");
            return;
        }
        if (nopArray.length != 1) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleGetCharEnabledCountForAccountResult() : Rows should be 1 for Count Result.. wtf");
            return;
        }
        long l = ((non)nopArray[0].sqn()[0]).sqj();
        gpr gpr2 = (gpr)this.MessageDelegator.aap(7682, this.GUID, net.aagg);
        gpr2.ajnx = lzp2;
        gpr2.ajny = (int)l;
        this.MessageDelegator.abd(gpr2);
    }

    private void aaa(adk adk2, noo noo2) {
        if (noo2.lrj() != 0) {
            String string = "Result = " + noo2.lrj();
            assert (false) : string;
            adk2.aam(null);
            this.aow.aab(null);
            return;
        }
        this.aow.aab(adk2);
    }

    private void aaa(noo noo2) {
        if (this.apc) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleGetPSOEnabledResult() : Shouldnt have been called. Wtf.");
            nhv.dxp(5);
            return;
        }
        if (noo2.lrj() != 0) {
            String string = "Result = " + noo2.lrj();
            assert (false) : string;
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleGetPSOEnabledResult() : Error. No Rows returned!");
            this.apc = true;
            return;
        }
        if (nopArray.length == 0) {
            this.apc = true;
            return;
        }
        for (nop nop2 : nopArray) {
            int n = ((nom)nop2.sqn()[0]).getValue();
            int n2 = ((nom)nop2.sqn()[1]).getValue();
            if (n == 2) continue;
            this.aoy.add(n2);
        }
        this.aep();
    }

    public boolean aeq() {
        return this.apc;
    }

    public boolean abl(int n) {
        return this.aoy.contains(n);
    }
}

