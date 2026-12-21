// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.regex.Pattern;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edn
extends eca {
    private static final String abtm = "^[a-zA-Z\\p{Space}]+$";
    private static final int abtn = 100;
    private static final int abto = 1;
    private static final int abtp = 2;
    private static final int abtq = 3;
    private static final int abtr = 4;
    private final luw abts = new luw();
    private SFGUID abbq = null;
    private String abbn = null;
    private SFGUID aom = null;
    private erz abtt = null;
    private int[] abbo = null;
    private boolean llb = false;
    private boolean llc = false;
    private int[] ldm = null;
    private SFGUID abtu = null;

    public edn(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        nhv.acz("SFPlayerClanCreateClanActionNew", "handleRequest: This class is deprecated. Request failed.");
        this.kiy();
    }

    private void aaa(erz erz2) {
        this.abtt = erz2;
        this.aom = erz2.aek();
        if (this.aom == null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME, new String[0]));
            this.kjz();
            return;
        }
        if (erz2.krr()) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOOB_CAN_NOT_CREATE_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.abbn = this.kly().awc();
        if (this.abbn == null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_INVALID, new String[0]));
            this.kjz();
            return;
        }
        if (erz2.bas()) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.abbn = this.abbn.trim();
        if (!this.atl(this.abbn)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_INVALID, new String[0]));
            this.kjz();
            return;
        }
        fbj fbj2 = (fbj)this.MessageDelegator.aap(13931, this.getGUID(), net.aagg);
        fbj2.fjk = this.abbn;
        fbj2.acom = true;
        this.MessageDelegator.abd(fbj2);
    }

    private void aab(fbk fbk2) {
        if (fbk2.agmt) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, new String[0]));
            this.kjz();
            return;
        }
        String string = "SELECT ClanName FROM clan_names WHERE GameID=" + SFDarkfallConfig.abkw + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   ClanName=\"" + this.abbn + "\"";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aaq(noo noo2) {
        nop[] nopArray = noo2.sql();
        if (nopArray != null && nopArray.length != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, new String[0]));
            this.kjz();
            return;
        }
        this.kiw();
    }

    private void aaa(fxa fxa2) {
        if (!fxa2.aikt) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD, new String[0]));
            this.kjz();
            return;
        }
        int n = this.abtt.aqf() >= 0 ? 1 : -1;
        int n2 = this.abtt.axu();
        int[] nArray = SFDarkfallConstants.aao(n2);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < nArray.length; ++i) {
            stringBuffer.append(nArray[i]);
            if (nArray.length <= i + 1) continue;
            stringBuffer.append(":");
        }
        this.abbo = nArray;
        this.llb = SFDarkfallConstants.aan(n);
        this.llc = !this.llb;
        String string = "\"clan_banner_default.jpg\"";
        String string2 = "\"Motto not set\"";
        String string3 = "\"Here you can add info for your mighty clan\"";
        String string4 = "'" + stringBuffer.toString() + "'";
        boolean bl = true;
        boolean bl2 = false;
        this.abtu = this.MessageDelegator.kbu();
        if (this.abtu == null) {
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleInventoryResourceRemoveResponseMessage() Temporary GUID Creation Failed.");
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATION_FAILED, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        String string5 = "call createClan(" + abkw + "," + abkx + "," + this.abtu.getGUID() + ",\"clan_banner_default.jpg\",\"Motto not set\",\"" + this.abbn + "\",\"Here you can add info for your mighty clan\",1," + n + "," + string4 + ",0,1)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(2);
        mam2.blh(string5);
        this.MessageDelegator.aab(mam2);
    }

    private void aar(noo noo2) {
        nop[] nopArray = noo2.sql();
        int n = noo2.lrj();
        if (n != 0) {
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Clan Insert Failed cause of db failure.");
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() GAME ID   " + abkw);
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() WORLD ID  " + abkx);
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() PSOGUID   " + String.valueOf(this.klx().abob.kle()));
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.klx().abob.kle().getObjectSpaceGUID());
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() CLAN NAME " + this.abbn);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Timestamp " + string);
            this.kix();
            assert (false) : "Database call failed.";
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATION_FAILED, this.abbn));
            this.kjz();
            return;
        }
        if (nopArray != null && nopArray.length != 0) {
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Clan Insert Failed cause another clan with this name exists.");
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() GAME ID   " + abkw);
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() WORLD ID  " + abkx);
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() PSOGUID   " + String.valueOf(this.klx().abob.kle()));
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.klx().abob.kle().getObjectSpaceGUID());
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() CLAN NAME " + this.abbn);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Timestamp " + string);
            this.kix();
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, this.abbn));
            this.kjz();
            return;
        }
        SFGUID sFGUID = net.bpfz;
        SFGUID sFGUID2 = net.acu(sFGUID, this.klx().abob.getNodeID());
        if (sFGUID2.getObjectSpaceGUID() < 15000) {
            // empty if block
        }
        ezo ezo2 = (ezo)this.MessageDelegator.aap(13831, this.getGUID(), sFGUID2);
        ezo2.bgr(this.klx().abob.kle());
        ezo2.acy(this.abbn);
        ezo2.acom = true;
        this.MessageDelegator.abd(ezo2);
    }

    private void aaa(ezp ezp2) {
        int n = ezp2.kui();
        switch (n) {
            case 0: {
                this.abbq = ezp2.auz();
                this.ldm = ezp2.efa();
                if (this.ldm == null || this.ldm.length != 3) {
                    this.ldm = new int[]{1, 2, 3};
                }
                String string = "call updateClanGUID(" + abkw + "," + abkx + "," + this.abbq.getGUID() + "," + this.abtu.getGUID() + "," + this.ldm[0] + "," + this.ldm[1] + "," + this.ldm[2] + ")";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Darkfall");
                mam2.dmf(3);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                break;
            }
            case 1: {
                this.kix();
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_CREATING, new String[0]));
                this.kjz();
                break;
            }
            case 3: {
                this.kix();
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_INPUT_VALUES, new String[0]));
                this.kjz();
                break;
            }
            case 2: {
                this.kix();
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
                this.kjz();
                break;
            }
            case 5: {
                this.kix();
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kix();
                nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanCreateResponseMessage Unknown Result [" + n + "]");
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
            }
        }
    }

    private void aas(noo noo2) {
        if (noo2.lrj() == 0) {
            if (SFDarkfallConfig.bpln) {
                String string = "call updateClanLookup(" + this.abbq.getGUID() + "," + this.klx().abob.kle().getGUID() + ")";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Boards");
                mam2.dmf(4);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                return;
            }
            ezm ezm2 = (ezm)this.MessageDelegator.aap(13915, this.getGUID(), this.abbq);
            ezm2.aboj = true;
            ezm2.qxs = this.abbo;
            ezm2.llb = this.llb;
            ezm2.llc = this.llc;
            ezm2.agms = this.klx().abob.kle();
            ezm2.blt(100);
            ezm2.acom = true;
            this.MessageDelegator.abd(ezm2);
            return;
        }
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Clan Update Entry Failed cause of db failure.");
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() SQL Error Code   " + noo2.lrj());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() GAME ID   " + abkw);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() WORLD ID  " + abkx);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() PSOGUID   " + String.valueOf(this.klx().abob.kle()));
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.klx().abob.kle().getObjectSpaceGUID());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CLAN NAME " + this.abbn);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CLAN GUID " + String.valueOf(this.abbq));
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() FORUM IDS " + this.ldm[0] + ":" + this.ldm[1] + ":" + this.ldm[2]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
        String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Timestamp " + string);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Fix Problem By Updating ClanGUID Field in clan_info and in clan_names tables.");
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Update also manually the forum table clans.");
        assert (false) : "Database call failed.";
        this.kmz();
        this.kjz();
    }

    private void aat(noo noo2) {
        if (noo2.lrj() == 0) {
            ezm ezm2 = (ezm)this.MessageDelegator.aap(13915, this.getGUID(), this.abbq);
            ezm2.aboj = true;
            ezm2.qxs = this.abbo;
            ezm2.llb = this.llb;
            ezm2.llc = this.llc;
            ezm2.agms = this.klx().abob.kle();
            ezm2.blt(100);
            ezm2.acom = true;
            this.MessageDelegator.abd(ezm2);
            return;
        }
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Clan update forums failed.");
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() SQL Error Code   " + noo2.lrj());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() GAME ID   " + abkw);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() WORLD ID  " + abkx);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() PSOGUID   " + String.valueOf(this.klx().abob.kle()));
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CharacterID " + this.klx().abob.kle().getObjectSpaceGUID());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CLAN NAME " + this.abbn);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CLAN GUID " + String.valueOf(this.abbq));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
        String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Timestamp " + string);
        nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Fix Problem By Updating forum table clans");
        assert (false) : "Database call failed.";
        this.kmz();
        this.kjz();
    }

    private void aaa(ezn ezn2) {
        if (ezn2.agmt) {
            this.kmz();
            this.kjz();
            return;
        }
        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CONFIG_UPDATE_FAILED, new String[0]));
        this.kjz();
    }

    protected void kmz() {
        this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATED, this.abbn));
        Node node = this.kka().klp();
        node.appendChild(this.kka().abj(this.abbq, false));
        node.appendChild(this.kka().aac(this.abbn, "ClanName", false));
        node.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.BannerHarvester.ordinal()), "GetBanner", false));
        node.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.MenuHarvester.ordinal()), "GetMenu", false));
        node.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.OverviewHarvester.ordinal()), "GetOverview", false));
    }

    private void kiw() {
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.klx().abob.kle());
        fwz2.acom = true;
        fwz2.ResourceType = SFResourceConstants.ukv;
        fwz2.gjm = 2000;
        this.MessageDelegator.abd(fwz2);
    }

    private void kix() {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.klx().abob.kle());
        fww2.ResourceTypes = new int[]{SFResourceConstants.ukv};
        fww2.ahtg = new int[]{2000};
        fww2.aikp = true;
        this.MessageDelegator.abd(fww2);
    }

    private boolean atl(String string) {
        if (string.length() < 3 || string.length() > 30) {
            return false;
        }
        int n = 0;
        boolean bl = false;
        if (!Pattern.matches(abtm, string)) {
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
        List list = this.abts.qoq();
        return list == null || !list.contains(string.toLowerCase());
    }

    private void aax(man man2) {
        int n = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        switch (n) {
            case 1: {
                this.aaq(noo2);
                break;
            }
            case 2: {
                this.aar(noo2);
                break;
            }
            case 3: {
                this.aas(noo2);
                break;
            }
            case 4: {
                this.aat(noo2);
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13932: {
                this.aab((fbk)sFMessageBase);
                break;
            }
            case 13832: {
                this.aaa((ezp)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13916: {
                this.aaa((ezn)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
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

    @Override
    protected void kiy() {
        this.abbq = null;
        this.abbn = null;
        this.aom = null;
        this.abtt = null;
        this.abbo = null;
        this.MessageDelegator.bel(this.abtu);
        this.abtu = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

