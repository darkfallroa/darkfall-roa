// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.regex.Pattern;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class job
extends kob {
    private static final String jMz = "^[a-zA-Z\\p{Space}]+$";
    private static final int jMA = 100;
    private static final int jMB = 1;
    private static final int jMC = 2;
    private static final int jMD = 3;
    private static final int jME = 4;
    private final lb jMF = new lb();
    private SFGUID jMG = null;
    private String jMH = null;
    private SFGUID gQ = null;
    private aem fuA = null;
    private int[] jMI = null;
    private boolean mq = false;
    private boolean mr = false;
    private int[] ad = null;
    private SFGUID jMJ = null;

    public job(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.bMN().eKK != null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            Node node = this.Dv().oU();
            node.appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if ((double)(this.MessageDelegator.aKo().getTimeInMillis() - this.bMN().eoG) < 8.64E7) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY, new String[0]));
            this.Dt();
            return;
        }
        boolean bl2 = this.bMN().eNN.bpg();
        if (!bl2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL, new String[0]));
            this.Dt();
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bMN().eNN.EC());
        gmi2.jse = true;
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        this.fuA = aem2;
        this.gQ = aem2.cD();
        if (this.gQ == null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME, new String[0]));
            this.Dt();
            return;
        }
        if (aem2.ur()) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOOB_CAN_NOT_CREATE_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.jMH = this.bMO().oP();
        if (this.jMH == null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_INVALID, new String[0]));
            this.Dt();
            return;
        }
        if (aem2.IM()) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.jMH = this.jMH.trim();
        if (!this.pF(this.jMH)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_INVALID, new String[0]));
            this.Dt();
            return;
        }
        grt grt2 = (grt)this.MessageDelegator.a(13931, this.getGUID(), bvd.cWf);
        grt2.K = this.jMH;
        grt2.jse = true;
        this.MessageDelegator.w(grt2);
    }

    private void b(dlx dlx2) {
        if (dlx2.kO) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, new String[0]));
            this.Dt();
            return;
        }
        String string = "SELECT ClanName FROM clan_names WHERE GameID=" + hip.bba + " AND   WorldID=" + hip.bbb + " AND   ClanName=" + "\"" + this.jMH + "\"";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void d(hsy hsy2) {
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray != null && hiuArray.length != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, new String[0]));
            this.Dt();
            return;
        }
        this.bSY();
    }

    private void b(dmz dmz2) {
        if (!dmz2.ewz) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD, new String[0]));
            this.Dt();
            return;
        }
        int n2 = this.fuA.getAlignment() >= 0 ? 1 : -1;
        int n3 = this.fuA.uw();
        int[] nArray = igs.Cs(n3);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            stringBuffer.append(nArray[i2]);
            if (nArray.length <= i2 + 1) continue;
            stringBuffer.append(":");
        }
        this.jMI = nArray;
        this.mq = igs.pU(n2);
        this.mr = !this.mq;
        String string = "\"clan_banner_default.jpg\"";
        String string2 = "\"Motto not set\"";
        String string3 = "\"Here you can add info for your mighty clan\"";
        String string4 = "'" + stringBuffer.toString() + "'";
        boolean bl2 = true;
        boolean bl3 = false;
        this.jMJ = this.MessageDelegator.DT();
        if (this.jMJ == null) {
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleInventoryResourceRemoveResponseMessage() Temporary GUID Creation Failed.");
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATION_FAILED, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        String string5 = "call createClan(" + bba + "," + bbb + "," + this.jMJ.getGUID() + "," + "\"clan_banner_default.jpg\"" + "," + "\"Motto not set\"" + "," + "\"" + this.jMH + "\"" + "," + "\"Here you can add info for your mighty clan\"" + "," + 1 + "," + n2 + "," + string4 + "," + 0 + "," + 1 + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.setContext(2);
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void e(hsy hsy2) {
        hiu[] hiuArray = hsy2.bxb();
        int n2 = hsy2.getErrorCode();
        if (n2 != 0) {
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Clan Insert Failed cause of db failure.");
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() GAME ID   " + bba);
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() WORLD ID  " + bbb);
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() PSOGUID   " + this.bMN().eNN.EC());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.bMN().eNN.EC().getObjectSpaceGUID());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() CLAN NAME " + this.jMH);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.aKo().getTime());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Timestamp " + string);
            this.bSZ();
            assert (false) : "Database call failed.";
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATION_FAILED, this.jMH));
            this.Dt();
            return;
        }
        if (hiuArray != null && hiuArray.length != 0) {
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Clan Insert Failed cause another clan with this name exists.");
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() GAME ID   " + bba);
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() WORLD ID  " + bbb);
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() PSOGUID   " + this.bMN().eNN.EC());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.bMN().eNN.EC().getObjectSpaceGUID());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() CLAN NAME " + this.jMH);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            String string = simpleDateFormat.format(this.MessageDelegator.aKo().getTime());
            dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleMiddlewareClanInsertResponseMessage() Timestamp " + string);
            this.bSZ();
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED, this.jMH));
            this.Dt();
            return;
        }
        SFGUID sFGUID = bvd.cZd;
        SFGUID sFGUID2 = bvd.i(sFGUID, this.bMN().eNN.getNodeID());
        if (sFGUID2.getObjectSpaceGUID() < 15000) {
            // empty if block
        }
        bgv bgv2 = (bgv)this.MessageDelegator.a(13831, this.getGUID(), sFGUID2);
        bgv2.cO(this.bMN().eNN.EC());
        bgv2.bM(this.jMH);
        bgv2.jse = true;
        this.MessageDelegator.w(bgv2);
    }

    private void a(xv xv2) {
        int n2 = xv2.qb();
        switch (n2) {
            case 0: {
                this.jMG = xv2.nu();
                this.ad = xv2.qc();
                if (this.ad == null || this.ad.length != 3) {
                    this.ad = new int[]{1, 2, 3};
                }
                String string = "call updateClanGUID(" + bba + "," + bbb + "," + this.jMG.getGUID() + "," + this.jMJ.getGUID() + "," + this.ad[0] + "," + this.ad[1] + "," + this.ad[2] + ")";
                bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
                bck2.dw("Darkfall");
                bck2.setContext(3);
                bck2.dx(string);
                this.MessageDelegator.b(bck2);
                break;
            }
            case 1: {
                this.bSZ();
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_CREATING, new String[0]));
                this.Dt();
                break;
            }
            case 3: {
                this.bSZ();
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_INPUT_VALUES, new String[0]));
                this.Dt();
                break;
            }
            case 2: {
                this.bSZ();
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
                this.Dt();
                break;
            }
            case 5: {
                this.bSZ();
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.bSZ();
                dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanCreateResponseMessage Unknown Result [" + n2 + "]");
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
            }
        }
    }

    private void f(hsy hsy2) {
        if (hsy2.getErrorCode() == 0) {
            if (hip.ieu) {
                String string = "call updateClanLookup(" + this.jMG.getGUID() + "," + this.bMN().eNN.EC().getGUID() + ")";
                bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
                bck2.dw("Boards");
                bck2.setContext(4);
                bck2.dx(string);
                this.MessageDelegator.b(bck2);
                return;
            }
            hn hn2 = (hn)this.MessageDelegator.a(13915, this.getGUID(), this.jMG);
            hn2.ms = true;
            hn2.mp = this.jMI;
            hn2.mq = this.mq;
            hn2.mr = this.mr;
            hn2.mo = this.bMN().eNN.EC();
            hn2.j(100);
            hn2.jse = true;
            this.MessageDelegator.w(hn2);
            return;
        }
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Clan Update Entry Failed cause of db failure.");
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() SQL Error Code   " + hsy2.getErrorCode());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() GAME ID   " + bba);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() WORLD ID  " + bbb);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() PSOGUID   " + this.bMN().eNN.EC());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CharacterID " + this.bMN().eNN.EC().getObjectSpaceGUID());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CLAN NAME " + this.jMH);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() CLAN GUID " + this.jMG);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() FORUM IDS " + this.ad[0] + ":" + this.ad[1] + ":" + this.ad[2]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
        String string = simpleDateFormat.format(this.MessageDelegator.aKo().getTime());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Timestamp " + string);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Fix Problem By Updating ClanGUID Field in clan_info and in clan_names tables.");
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleClanUpdateRequestMessage() Update also manually the forum table clans.");
        assert (false) : "Database call failed.";
        this.fz();
        this.Dt();
    }

    private void g(hsy hsy2) {
        if (hsy2.getErrorCode() == 0) {
            hn hn2 = (hn)this.MessageDelegator.a(13915, this.getGUID(), this.jMG);
            hn2.ms = true;
            hn2.mp = this.jMI;
            hn2.mq = this.mq;
            hn2.mr = this.mr;
            hn2.mo = this.bMN().eNN.EC();
            hn2.j(100);
            hn2.jse = true;
            this.MessageDelegator.w(hn2);
            return;
        }
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Clan update forums failed.");
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() SQL Error Code   " + hsy2.getErrorCode());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() GAME ID   " + bba);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() WORLD ID  " + bbb);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() PSOGUID   " + this.bMN().eNN.EC());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CharacterID " + this.bMN().eNN.EC().getObjectSpaceGUID());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CLAN NAME " + this.jMH);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() CLAN GUID " + this.jMG);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss");
        String string = simpleDateFormat.format(this.MessageDelegator.aKo().getTime());
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Timestamp " + string);
        dkh.c(5, "SFPlayerClanCreateClanActionNew", "handleUpdateClanForums() Fix Problem By Updating forum table clans");
        assert (false) : "Database call failed.";
        this.fz();
        this.Dt();
    }

    private void a(gi gi2) {
        if (gi2.kO) {
            this.fz();
            this.Dt();
            return;
        }
        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CONFIG_UPDATE_FAILED, new String[0]));
        this.Dt();
    }

    protected void fz() {
        this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATED, this.jMH));
        Node node = this.Dv().oU();
        node.appendChild(this.Dv().b(this.jMG, false));
        node.appendChild(this.Dv().b(this.jMH, "ClanName", false));
        node.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.BannerHarvester.ordinal()), "GetBanner", false));
        node.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.MenuHarvester.ordinal()), "GetMenu", false));
        node.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.OverviewHarvester.ordinal()), "GetOverview", false));
    }

    private void bSY() {
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), this.bMN().eNN.EC());
        kja2.jse = true;
        kja2.ResourceType = lft.las;
        kja2.jW = 2000;
        this.MessageDelegator.w(kja2);
    }

    private void bSZ() {
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.bMN().eNN.EC());
        ceu2.ResourceTypes = new int[]{lft.las};
        ceu2.aMt = new int[]{2000};
        this.MessageDelegator.w(ceu2);
    }

    private boolean pF(String string) {
        if (string.length() < 3 || string.length() > 30) {
            return false;
        }
        int n2 = 0;
        boolean bl2 = false;
        if (!Pattern.matches(jMz, string)) {
            return false;
        }
        char[] cArray = string.toCharArray();
        for (int i2 = 0; i2 < cArray.length; ++i2) {
            if (!Character.isLetter(cArray[i2])) {
                if (!Character.isSpaceChar(cArray[i2])) {
                    return false;
                }
                if (bl2) {
                    return false;
                }
                bl2 = true;
                ++n2;
                continue;
            }
            bl2 = false;
        }
        if (n2 > 3) {
            return false;
        }
        List list = this.jMF.hm();
        return list == null || !list.contains(string.toLowerCase());
    }

    private void b(ekn ekn2) {
        int n2 = ekn2.getContext();
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        switch (n2) {
            case 1: {
                this.d(hsy2);
                break;
            }
            case 2: {
                this.e(hsy2);
                break;
            }
            case 3: {
                this.f(hsy2);
                break;
            }
            case 4: {
                this.g(hsy2);
                break;
            }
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
            case 13932: {
                this.b((dlx)sFMessageBase);
                break;
            }
            case 13832: {
                this.a((xv)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13916: {
                this.a((gi)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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
        this.jMG = null;
        this.jMH = null;
        this.gQ = null;
        this.fuA = null;
        this.jMI = null;
        this.MessageDelegator.gA(this.jMJ);
        this.jMJ = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

