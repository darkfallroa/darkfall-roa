// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebc
extends cgf {
    private final int aaxt = 1;
    private final int aaxu = 2;
    private final int aaxv = 3;
    private static final String aaxw = "^[a-zA-Z\\p{Space}]+$";
    private final luw aaxx = new luw();
    private emw aaxy;
    private fah aaxz;
    private SFGUID aaya;
    private SFGUID aayb;
    private String aayc;

    public ebc(emw emw2) {
        this.aaxy = emw2;
    }

    public void eck() {
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), this.aaxy.kpi());
        this.MessageDelegator.abd(fag2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13826: {
                this.aaa((fah)sFMessageBase);
                break;
            }
            case 30212: {
                this.aab((end)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 30210: {
                this.aaa((emx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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

    private void aax(man man2) {
        int n = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            this.kiy();
            assert (false);
            return;
        }
        switch (n) {
            case 1: {
                this.aan(noo2);
                break;
            }
            case 2: {
                this.aao(noo2);
                break;
            }
            case 3: {
                this.aap(noo2);
                break;
            }
        }
    }

    private void aaa(fah fah2) {
        nhv.brk("~ [Alliance] clan info response.");
        this.aaxz = fah2;
        SFGUID sFGUID = this.aaxy.aej();
        if (!sFGUID.equalsObjectSpace(this.aaxz.ees())) {
            this.kiy();
            return;
        }
        this.aayc = this.aaxy.ckl();
        if (this.aayc == null || this.aayc.trim().equalsIgnoreCase("")) {
            this.aau("Alliance creation failed, requested name is invalid.");
            this.kiy();
            return;
        }
        this.aayc = this.aayc.trim();
        if (!this.ati(this.aayc)) {
            this.aau("Alliance creation failed, requested name is invalid.");
            this.kiy();
            return;
        }
        nhv.brk("~ [Alliance] Sending  name check request message");
        enc enc2 = (enc)this.MessageDelegator.aap(30211, this.getGUID(), net.aagg);
        enc2.ajo(this.aayc);
        enc2.acom = true;
        this.MessageDelegator.abd(enc2);
    }

    private void aab(end end2) {
        nhv.brk("~ [Alliance] name check response received.");
        if (end2.kpl()) {
            this.aau("Alliance creation failed, name is unavailable.");
            this.kiy();
            return;
        }
        nhv.brk("~ [Alliance] sending sql check for [Alliance] name.");
        String string = "SELECT AllianceName FROM alliance_names WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND AllianceName=\"" + this.aayc + "\"";
        nhv.brk("~ [Alliance] SQL check for [Alliance] name: " + this.aayc);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aan(noo noo2) {
        nop[] nopArray = noo2.sql();
        nhv.brk("~ [Alliance] sql name check received [Alliance]");
        if (nopArray != null && nopArray.length != 0) {
            this.aau("Alliance creation failed, chosen alliance name is already taken");
            this.kiy();
            return;
        }
        this.kiw();
    }

    private void aau(String ... stringArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.aaxy.aej());
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = ebc.aae(stringArray);
        this.MessageDelegator.abd(euj2);
    }

    private static nlg[] aae(String[] stringArray) {
        nlg[] nlgArray = new nly[stringArray.length];
        for (int i = 0; i < nlgArray.length; ++i) {
            nlgArray[i] = new nly(stringArray[i] == null ? "" : stringArray[i]);
        }
        return nlgArray;
    }

    private void kiw() {
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.aaxy.aej());
        fwz2.acom = true;
        fwz2.ResourceType = SFResourceConstants.ukv;
        fwz2.gjm = 1000000;
        this.MessageDelegator.abd(fwz2);
    }

    private void kix() {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.aaxy.aej());
        fww2.ResourceTypes = new int[]{SFResourceConstants.ukv};
        fww2.ahtg = new int[]{1000000};
        fww2.aikp = true;
        this.MessageDelegator.abd(fww2);
    }

    private void aaa(fxa fxa2) {
        if (!fxa2.aikt) {
            this.aau("Alliance creation failed. You need 1000000 gold to create the alliance.");
            this.kiy();
            return;
        }
        String string = "\"Motto not set\"";
        String string2 = "\"Message of the day not set\"";
        boolean bl = false;
        this.aaya = this.MessageDelegator.kbu();
        if (this.aaya == null) {
            nhv.aav(5, "SFAllianceCreateAction", "handleInventoryResourceRemoveResponseMessage() Temporary GUID Creation Failed.");
            assert (false);
            this.kiy();
            return;
        }
        String string3 = "call createAlliance(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.aaya.getGUID() + ",\"Motto not set\",\"" + this.aayc + "\",\"Message of the day not set\",0)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(2);
        mam2.blh(string3);
        this.MessageDelegator.aab(mam2);
    }

    private void aao(noo noo2) {
        nop[] nopArray = noo2.sql();
        int n = noo2.lrj();
        if (n != 0) {
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() Allaince Insert Failed cause of db failure.");
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() GAME ID   " + SFDarkfallConfig.abkw);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() WORLD ID  " + SFDarkfallConfig.abkx);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() PSOGUID   " + String.valueOf(this.aaxy.aej()));
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() CharacterID " + this.aaxy.aej().getObjectSpaceGUID());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() ALLIANCE NAME " + this.aayc);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() Timestamp " + string);
            this.kix();
            assert (false) : "Database call failed.";
            this.aau("Alliance creation failed. ErrorCode: " + n);
            this.kiy();
            return;
        }
        if (nopArray != null && nopArray.length != 0) {
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() Clan Insert Failed cause another clan with this name exists.");
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() GAME ID   " + SFDarkfallConfig.abkw);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() WORLD ID  " + SFDarkfallConfig.abkx);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() PSOGUID   " + String.valueOf(this.aaxy.aej()));
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() CharacterID " + this.aaxy.aej().getObjectSpaceGUID());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() CLAN NAME " + this.aayc);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceInsertResponse() Timestamp " + string);
            this.kix();
            this.aau("Alliance creation failed. There is already an alliance with this name.");
            this.kiy();
            return;
        }
        SFGUID sFGUID = net.bpga;
        SFGUID sFGUID2 = net.acu(sFGUID, net.dwk(this.aaxy.aej().getObjectSpaceGUID()));
        if (sFGUID2.getObjectSpaceGUID() < 15000) {
            // empty if block
        }
        emw emw2 = (emw)this.MessageDelegator.aap(30209, this.getGUID(), sFGUID2);
        emw2.bgb(this.aaxy.kpi());
        emw2.ajo(this.aayc);
        emw2.bgc(this.aaxy.aej());
        emw2.acom = true;
        this.MessageDelegator.abd(emw2);
    }

    private void aaa(emx emx2) {
        nhv.brk("~ [Alliance] created, we're good to go.");
        int n = emx2.kpk();
        switch (n) {
            case 0: {
                this.aayb = emx2.eeu();
                nhv.brk("~ [Alliance] calling updateAllianceGUID() procedure. [Alliance]");
                String string = "call updateAllianceGUID(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + this.aayb.getGUID() + ", " + this.aaya.getGUID() + ")";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Darkfall");
                mam2.dmf(3);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                break;
            }
            case 1: {
                this.kix();
                this.aau("Alliance creation already in progresss.");
                this.kiy();
                break;
            }
            case 3: {
                this.kix();
                this.aau("Alliance creation failed, invalid inputs.");
                this.kiy();
                break;
            }
            case 2: {
                this.kix();
                this.aau("Alliance creation failed. Clan is already in an alliance.");
                this.kiy();
                break;
            }
            case 5: {
                this.kix();
                this.aau("Alliance creation failed, player is a trial account");
                this.kiy();
                break;
            }
            default: {
                this.kix();
                this.aau("Alliance creation failed.");
                this.kiy();
            }
        }
    }

    private void aap(noo noo2) {
        if (noo2.lrj() == 0) {
            this.aau("Alliance " + this.aayc + " is now created!");
        } else {
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() Alliance Update Entry Failed cause of db failure.");
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() SQL Error Code   " + noo2.lrj());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() GAME ID   " + SFDarkfallConfig.abkw);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() WORLD ID  " + SFDarkfallConfig.abkx);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() PSOGUID   " + String.valueOf(this.aaxy.aej()));
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() CharacterID " + this.aaxy.aej().getObjectSpaceGUID());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() ALLIANCE NAME " + this.aayc);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() ALLIANCE GUID " + String.valueOf(this.aayb));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() Timestamp " + string);
            nhv.aav(5, "SFAllianceCreateAction", "handleAllianceUpdateMessage() Fix Problem By Updating AllianceGUID Field in alliance_info and in alliance_names tables.");
        }
        this.kiy();
    }

    private boolean ati(String string) {
        if (string.length() < 3 || string.length() > 30) {
            return false;
        }
        int n = 0;
        boolean bl = false;
        if (!Pattern.matches(aaxw, string)) {
            return false;
        }
        char[] cArray = string.toCharArray();
        for (int i = 0; i < cArray.length; ++i) {
            if (!Character.isLetter(cArray[i])) {
                if (!Character.isSpaceChar(cArray[i])) {
                    return false;
                }
                if (bl) {
                    return false;
                }
                bl = true;
                ++n;
                continue;
            }
            bl = false;
        }
        if (n > 3) {
            return false;
        }
        List list = this.aaxx.qoq();
        return list == null || !list.contains(string.toLowerCase());
    }

    private void kiy() {
        this.aaxy = null;
        this.aaxz = null;
        this.MessageDelegator.bel(this.aaya);
        this.MessageDelegator.aoi(this.getGUID());
    }
}

