// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebo
extends cgf {
    private static final String abbd = "^[a-zA-Z\\p{Space}]+$";
    private final luw abbe = new luw();
    private static final int abbf = 100;
    private static final int abbg = 1;
    private static final int abbh = 2;
    private static final int abbi = 3;
    private static final int abbj = 4;
    private static final int cqpi = 5;
    private ezo abbk;
    private erz abbl;
    private SFGUID abbm;
    private String abbn = "";
    private int[] abbo;
    private boolean llb;
    private boolean llc;
    private SFGUID abbp;
    private SFGUID abbq;
    int[] ldm;
    ezp abbr;

    public ebo(ezo ezo2) {
        this.abbk = ezo2;
    }

    public void eck() {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.abbk.kuh());
        ery2.acom = true;
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        this.abbl = erz2;
        this.abbm = erz2.aek();
        if (this.abbm == null) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. CharacterGUID is null");
            this.kiy();
            return;
        }
        if (erz2.krr()) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Cannot create a clan while NewbieProtection is active.");
            this.esk(8);
            this.kiy();
            return;
        }
        this.abbn = this.abbk.awc();
        if (this.abbn == null) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. Clan name is empty.");
            this.esk(3);
            this.kiy();
            return;
        }
        if (this.abbl.bas()) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Trail accounts cannot create a clan.");
            this.esk(5);
            this.kiy();
            return;
        }
        this.abbn = this.abbn.trim();
        if (!this.atl(this.abbn)) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed! Invalid clan name.");
            this.esk(3);
            this.kiy();
            return;
        }
        fbj fbj2 = (fbj)this.MessageDelegator.aap(13931, this.getGUID(), net.aagg);
        fbj2.fjk = this.abbn;
        fbj2.acom = true;
        this.MessageDelegator.abd(fbj2);
    }

    private void aaa(fbk fbk2) {
        if (fbk2.agmt) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed! Name check failed.");
            this.esk(3);
            this.kiy();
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
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. Chosen clan name already exists.");
            this.esk(7);
            this.kiy();
            return;
        }
        this.kiw();
    }

    private void aaa(fxa fxa2) {
        if (!fxa2.aikt) {
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. You need 2000 gold to create the clan.");
            this.esk(6);
            this.kiy();
            return;
        }
        boolean bl = SFDarkfallAlignmentRules.enq(this.abbl.ayu());
        int n = bl ? 1 : -1;
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(this.abbl.axu());
        Set set2 = sFRaceAlliance.getEligibleRaceTypesForClan(bl);
        int[] nArray = new int[set2.size()];
        Iterator iterator = set2.iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            nArray[n2++] = (Integer)iterator.next();
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n2 = 0; n2 < nArray.length; ++n2) {
            stringBuffer.append(nArray[n2]);
            if (nArray.length <= n2 + 1) continue;
            stringBuffer.append(":");
        }
        this.abbo = nArray;
        this.llb = SFDarkfallConstants.aan(n);
        this.llc = !this.llb;
        String string = "\"clan_banner_default.jpg\"";
        String string2 = "\"Motto not set\"";
        String string3 = "\"Here you can add info for your mighty clan\"";
        String string4 = "'" + stringBuffer.toString() + "'";
        boolean bl2 = true;
        boolean bl3 = false;
        this.abbp = this.MessageDelegator.kbu();
        if (this.abbp == null) {
            nhv.aav(5, "SFPlayerClanCreateClanActionNew", "handleInventoryResourceRemoveResponseMessage() Temporary GUID Creation Failed.");
            assert (false);
            this.kiy();
            return;
        }
        String string5 = "call createClan(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.abbp.getGUID() + ",\"clan_banner_default.jpg\",\"Motto not set\",\"" + this.abbn + "\",\"Here you can add info for your mighty clan\",1," + n + "," + string4 + ",0,1)";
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
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() Clan Insert Failed cause of db failure.");
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() GAME ID   " + SFDarkfallConfig.abkw);
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() WORLD ID  " + SFDarkfallConfig.abkx);
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() PSOGUID   " + String.valueOf(this.abbk.kuh()));
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() CharacterID " + this.abbk.kuh().getObjectSpaceGUID());
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() CLAN NAME " + this.abbn);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() Timestamp " + string);
            this.kix();
            assert (false) : "Database call failed.";
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. err: " + n);
            this.kiy();
            return;
        }
        if (nopArray != null && nopArray.length != 0) {
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() Clan Insert Failed cause another clan with this name exists.");
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() GAME ID   " + SFDarkfallConfig.abkw);
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() WORLD ID  " + SFDarkfallConfig.abkx);
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() PSOGUID   " + String.valueOf(this.abbk.kuh()));
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() CharacterID " + this.abbk.kuh().getObjectSpaceGUID());
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() CLAN NAME " + this.abbn);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
            nhv.aav(5, "SFPlayerClanCreateAction", "handleClanInsertResponseMessage() Timestamp " + string);
            this.kix();
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. There is already a clan with this name.");
            this.esk(7);
            this.kiy();
            return;
        }
        SFGUID sFGUID = net.bpfz;
        SFGUID sFGUID2 = net.acu(sFGUID, net.dwk(this.abbk.kuh().getObjectSpaceGUID()));
        if (sFGUID2.getObjectSpaceGUID() < 15000) {
            // empty if block
        }
        ezo ezo2 = (ezo)this.MessageDelegator.aap(13831, this.getGUID(), sFGUID2);
        ezo2.bgr(this.abbk.kuh());
        ezo2.acy(this.abbn);
        ezo2.acom = true;
        this.MessageDelegator.abd(ezo2);
    }

    private void aaa(ezp ezp2) {
        this.abbr = ezp2;
        int n = ezp2.kui();
        if (n != 0) {
            this.xrn();
            this.esk(n);
        }
        switch (n) {
            case 0: {
                this.abbq = ezp2.auz();
                this.ldm = ezp2.efa();
                if (this.ldm == null || this.ldm.length != 3) {
                    this.ldm = new int[]{1, 2, 3};
                }
                String string = "call updateClanGUID(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.abbq.getGUID() + "," + this.abbp.getGUID() + "," + this.ldm[0] + "," + this.ldm[1] + "," + this.ldm[2] + ")";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Darkfall");
                mam2.dmf(3);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                break;
            }
            case 1: {
                this.kix();
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. You are already in the process of creating a clan.");
                this.kiy();
                break;
            }
            case 3: {
                this.kix();
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. Invalid input values.");
                this.kiy();
                break;
            }
            case 2: {
                this.kix();
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. You are already in a clan.");
                this.kiy();
                break;
            }
            case 5: {
                this.kix();
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed. Trial accounts cannot create a clan.");
                this.kiy();
                break;
            }
            case 9: {
                this.kix();
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation is temporarily unavailable. Please try again in a few minutes.");
                this.kiy();
                break;
            }
            default: {
                this.kix();
                nhv.aav(5, "SFPlayerClanCreateAction", "handleClanCreateResponseMessage Unknown Result [" + n + "]");
                this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed.");
                this.kiy();
            }
        }
    }

    private void aas(noo noo2) {
        if (noo2.lrj() == 0) {
            if (SFDarkfallConfig.bpln) {
                String string = "call updateClanLookup(" + this.abbq.getGUID() + "," + this.abbk.kuh().getGUID() + ")";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Boards");
                mam2.dmf(4);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                return;
            }
            this.xrm();
            return;
        }
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() Clan Update Entry Failed cause of db failure.");
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() SQL Error Code   " + noo2.lrj());
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() GAME ID   " + SFDarkfallConfig.abkw);
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() WORLD ID  " + SFDarkfallConfig.abkx);
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() PSOGUID   " + String.valueOf(this.abbk.kuh()));
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() CharacterID " + this.abbk.kuh().getObjectSpaceGUID());
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() CLAN NAME " + this.abbn);
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() CLAN GUID " + String.valueOf(this.abbq));
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() FORUM IDS " + this.ldm[0] + ":" + this.ldm[1] + ":" + this.ldm[2]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
        String string = simpleDateFormat.format(this.MessageDelegator.kbz().getTime());
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() Timestamp " + string);
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() Fix Problem By Updating ClanGUID Field in clan_info and in clan_names tables.");
        nhv.aav(5, "SFPlayerClanCreateAction", "handleClanUpdateRequestMessage() Update also manually the forum table clans.");
        assert (false) : "Database call failed.";
        this.kiy();
    }

    private void aat(noo noo2) {
        if (noo2.lrj() != 0) {
            nhv.aav(4, "SFPlayerClanCreateAction", "handleUpdateClanForums() forum lookup for clan '" + this.abbn + "' " + String.valueOf(this.abbq) + " failed (SQL error " + noo2.lrj() + "; no \"Boards\" DB connection? UseBoardManager can be off where there are no forums). The clan's own configuration is applied regardless.");
        }
        this.xrm();
    }

    private void xrm() {
        ezm ezm2 = (ezm)this.MessageDelegator.aap(13915, this.getGUID(), this.abbq);
        ezm2.aboj = true;
        ezm2.qxs = this.abbo;
        ezm2.llb = this.llb;
        ezm2.llc = this.llc;
        ezm2.agms = this.abbk.kuh();
        ezm2.blt(100);
        ezm2.acom = true;
        this.MessageDelegator.abd(ezm2);
    }

    private void aaa(ezn ezn2) {
        if (ezn2.agmt) {
            ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.GUID, this.abbk.aej());
            ezp2.ckt(0);
            this.MessageDelegator.abd(ezp2);
            this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation successful!");
            this.kiy();
            return;
        }
        this.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, "Clan creation failed.");
        this.kiy();
    }

    private void aac(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String ... stringArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.abbk.kuh());
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = ebo.aae(stringArray);
        this.MessageDelegator.abd(euj2);
    }

    private void esk(int n) {
        ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.GUID, this.abbk.kuh());
        ezp2.ckt(n);
        this.MessageDelegator.abd(ezp2);
    }

    private void xrn() {
        String[] stringArray;
        if (this.abbp == null) {
            return;
        }
        String string = " WHERE GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND ClanGUID = " + this.abbp.getGUID();
        for (String string2 : stringArray = new String[]{"DELETE FROM clan_info" + string, "DELETE FROM clan_names" + string}) {
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.dmf(5);
            mam2.blh(string2);
            this.MessageDelegator.aab(mam2);
        }
    }

    private static nlg[] aae(String[] stringArray) {
        nlg[] nlgArray = new nly[stringArray.length];
        for (int i = 0; i < nlgArray.length; ++i) {
            nlgArray[i] = new nly(stringArray[i] == null ? "" : stringArray[i]);
        }
        return nlgArray;
    }

    private void kiw() {
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.abbk.kuh());
        fwz2.acom = true;
        fwz2.ResourceType = SFResourceConstants.ukv;
        fwz2.gjm = 2000;
        this.MessageDelegator.abd(fwz2);
    }

    private void kix() {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.abbk.kuh());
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
        if (!Pattern.matches(abbd, string)) {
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
        List list = this.abbe.qoq();
        return list == null || !list.contains(string.toLowerCase());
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
                this.xrn();
                this.kiy();
                break;
            }
            case 13932: {
                this.aaa((fbk)sFMessageBase);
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

    protected void kiy() {
        this.abbq = null;
        this.abbn = null;
        this.abbm = null;
        this.abbl = null;
        this.abbo = null;
        this.MessageDelegator.bel(this.abbp);
        this.abbp = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

