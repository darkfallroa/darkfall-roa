// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.EnumSet;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bmy
extends cgf
implements cgj {
    private static final String lax = bmy.class.getSimpleName();
    private final bna lay;
    private double kxr = 0.0;
    private boolean laz = false;
    private boolean lba = false;
    private int lbb = 0;
    private int ccjy = 0;
    private double lbc = -1.0;
    private int dah = 1;
    public static final int ccjz = -1;
    public static final int ccka = -2;
    public static final int cmrs = -3;
    private final Map cckb = ner.rzk();
    private double lav = 0.0;
    private static final double lbe = 30.0;
    private static final int lbf = 870101;
    private Map lbg = ner.rzk();

    public bmy(bna bna2) {
        this.lay = bna2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18745: {
                this.aaa((exj)sFMessageBase);
                break;
            }
            case 18748: {
                this.aaa((exn)sFMessageBase);
                break;
            }
            case 18754: {
                this.aaa((ewk)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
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
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.lav + 30.0 <= sFGameTime.TotalTime) {
            this.lav = sFGameTime.TotalTime;
            nhv.acv(lax, "doTick() NextMaintenancePaymentDue: " + this.kxr);
            if (this.kxr != 0.0 && this.lay.edh() && !this.lba && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
                this.ecy();
            }
            if (this.kxr == 0.0 && this.lay.edh()) {
                this.aia(false);
            }
            if (this.kxr != this.lbc) {
                this.lay.edd();
            }
        }
    }

    private void ecy() {
        nhv.acv(lax, "CheckMaintenanceTime() Check Maintenance Time ");
        long l = (long)(this.kxr - (double)System.currentTimeMillis());
        if (l > 0L && l < 86400000L) {
            int n = (int)Math.ceil((double)l / 3600000.0);
            if (n >= 1 && n != this.ccjy) {
                this.ccjy = n;
                nhv.acv(lax, "CheckMaintenanceTime() auto-pay attempt slot (" + n + "h remaining) for " + this.lay.dxa());
                this.bod(null);
            }
        } else {
            this.ccjy = 0;
        }
        if ((double)System.currentTimeMillis() > this.kxr) {
            if (this.lay.eai()) {
                this.lay.ebg();
                this.kxr = 0.0;
                this.lay.ebj();
                this.lay.eaj();
            }
            this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_HOLDING_WENT_NEUTRAL, new nly(this.lay.dxa()));
            this.laz = false;
            this.lbb = 0;
        } else if (this.kxr - (double)System.currentTimeMillis() < 8.64E7) {
            long l2;
            int n;
            if (!this.laz) {
                this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_HOLDING_NEUTRAL_WARNING_24H, new nly(this.lay.dxa()));
                this.laz = true;
            }
            if ((n = (int)Math.ceil((double)(l2 = (long)(this.kxr - (double)System.currentTimeMillis())) / 3600000.0)) >= 1 && n != this.lbb) {
                this.lbb = n;
                this.auo(n);
            }
        } else {
            this.laz = false;
            this.lbb = 0;
        }
    }

    private void bod(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.lay.dxf();
        if (sFGUID2 == null) {
            return;
        }
        qag qag2 = (qag)this.MessageDelegator.aap(34566, this.getGUID(), net.acu(net.cday, sFGUID2.getNodeID()));
        qag2.dbz = sFGUID;
        qag2.lms = this.lay.getGUID();
        this.MessageDelegator.abc(qag2);
    }

    private void aab(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    private void auo(int n) {
        if (n == 1) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_HOLDING_MAINTENANCE_WARNING_1HR, new nlg[]{new nly(this.lay.dxa())});
        } else {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_HOLDING_MAINTENANCE_WARNING_HR, new nlg[]{new nly(this.lay.dxa()), new nly(String.valueOf(n))});
        }
    }

    private void aag(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        SFGUID sFGUID = this.lay.dxf();
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(exj exj2) {
        EnumSet enumSet = SFClanRole.decode(exj2.ktk(), SFClanRole.class);
        if (!this.lay.aaa(enumSet, (SFMessageBase)exj2)) {
            return;
        }
        if (!this.lay.aaa(enumSet, exj2)) {
            return;
        }
        exk exk2 = (exk)this.MessageDelegator.aap(18746, this.getGUID(), exj2.aej());
        this.MessageDelegator.aab(exj2, exk2);
        exk2.aev(this.lay.dxa());
        exk2.aug(this.lay.dxi().ordinal());
        exk2.acu(this.kxr);
        this.MessageDelegator.abd(exk2);
        this.boe(exj2.kle());
    }

    private void boe(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.acz(lax, "sendMaintPanelTrigger() PSOGuid is null, dropping maintenance panel trigger");
            return;
        }
        qaf qaf2 = (qaf)this.MessageDelegator.aap(34564, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(qaf2);
    }

    private void aaa(exn exn2) {
        if (exn2.ktv() == -1) {
            this.aaa(exn2, false);
            return;
        }
        if (exn2.ktv() == -3) {
            this.aaa(exn2, true);
            return;
        }
        if (exn2.ktv() == -2) {
            this.acz(exn2.kle(), 4);
            return;
        }
        exo exo2 = (exo)this.MessageDelegator.aap(18749, this.getGUID(), exn2.aej());
        this.MessageDelegator.aab(exn2, exo2);
        if (SFCityServer.kyp && !this.lay.aaa(exn2.auz(), exn2.kle(), SFClanRole.decode(exn2.ava(), SFClanRole.class), 1)) {
            exo2.cib(2);
            this.MessageDelegator.abd(exo2);
            return;
        }
        if (!this.lay.ecb()) {
            exo2.cib(6);
            this.MessageDelegator.abd(exo2);
            return;
        }
        if (exn2.kle() == null) {
            exo2.cib(5);
            this.MessageDelegator.abd(exo2);
            return;
        }
        if (this.cckb.containsKey(exn2.kle().toString())) {
            exo2.cib(5);
            this.MessageDelegator.abd(exo2);
            return;
        }
        this.cckb.put(exn2.kle().toString(), exn2);
        this.bod(exn2.kle());
    }

    private void aaa(exn exn2, boolean bl) {
        if (!this.lay.ecb()) {
            nhv.aav(3, lax, "applyPointsPaidMaintenance() applied while vulnerable (manager pre-check raced) -- accepting, points already deducted");
        }
        this.aia(false);
        this.aab(exn2, bl);
        this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_MAINTENANCE_PAID_POINTS, new nlg[]{new nly(this.lay.dxa())});
        if (!bl) {
            this.acz(exn2.kle(), 0);
        }
    }

    private void acz(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        exn exn2 = (exn)this.cckb.remove(sFGUID.toString());
        if (exn2 == null) {
            return;
        }
        exo exo2 = (exo)this.MessageDelegator.aap(18749, this.getGUID(), exn2.aej());
        this.MessageDelegator.aab(exn2, exo2);
        exo2.cib(n);
        this.MessageDelegator.abd(exo2);
    }

    private void aaa(ewk ewk2) {
        if (this.lba == ewk2.lba) {
            nhv.acv(lax, "handleCityIgnoreMaintenanceUpdateMessage() City already has this ignore maintenance status: " + this.lba);
            return;
        }
        if (!ewk2.esz.equals(this.lay.dxf())) {
            nhv.acv(lax, "handleCityIgnoreMaintenanceUpdateMessage() Clan no longer owns the city");
        }
        this.lba = ewk2.lba;
        if (!this.lba) {
            this.aia(true);
        }
        nhv.acv(lax, "handleCityIgnoreMaintenanceUpdateMessage() New city ignore maintenance status: " + this.lba);
    }

    public void aia(boolean bl) {
        if (bl) {
            if (this.kxr - (double)System.currentTimeMillis() < 1.728E8) {
                nhv.acv(lax, "updateNextMaintenancePaymentDue() Adding grace period to sieged holding");
                this.acu((double)System.currentTimeMillis() + 1.728E8);
            }
        } else if (this.kxr == 0.0) {
            nhv.acv(lax, "updateNextMaintenancePaymentDue() Maintenance 0 Add one week");
            long l = System.currentTimeMillis() + 604800000L;
            nhv.acv(lax, "updateNextMaintenancePaymentDue() nextPayment: " + l);
            nhv.acv(lax, "updateNextMaintenancePaymentDue() MAINTENANCE_VULNERABLE_TIMER: 6.048E8");
            this.acu(l);
        } else {
            nhv.acv(lax, "updateNextMaintenancePaymentDue() Add one week");
            this.acu(this.kxr + 6.048E8);
        }
        this.lay.eaj();
        nhv.acv(lax, "updateNextMaintenancePaymentDue() New maintenance: " + this.kxr);
    }

    public void acu(double d) {
        this.kxr = d;
    }

    public double dzw() {
        return this.kxr;
    }

    public double aav(long l) {
        double d;
        long l2;
        double d2 = this.kxr == 0.0 ? (double)l2 : this.kxr;
        double d3 = d2 + (double)l;
        if (d3 < (d = (double)((l2 = System.currentTimeMillis()) + 60000L))) {
            d3 = d;
        }
        this.acu(d3);
        this.lay.eaj();
        nhv.acv("SFCityServer", "adjustNextMaintenancePaymentDue() delta: " + l + " new maintenance: " + this.kxr);
        return this.kxr;
    }

    public void acv(double d) {
        this.lbc = d;
    }

    private void aab(exn exn2, boolean bl) {
        if (exn2 == null) {
            return;
        }
        String string = new Timestamp((long)this.kxr).toString();
        int n = string.indexOf(46);
        if (n > 0) {
            string = string.substring(0, n);
        }
        bmz bmz2 = new bmz();
        bmz2.lbi = this.lay.dxa() != null ? this.lay.dxa() : "";
        bmz2.lbj = this.lay.dxi() == SFCityType.ClanHamlet ? "hamlet" : "city";
        bmz2.lbk = string;
        if (bl || exn2.kle() == null) {
            bmz2.dfe = 0;
            aml aml2 = new aml();
            aml2.aai = "AUTOPAY";
            this.aaa(bmz2, new aml[]{aml2});
            return;
        }
        bmz2.dfe = exn2.kle().getObjectSpaceGUID();
        int n2 = this.dah++;
        this.lbg.put(new Integer(n2), bmz2);
        amm amm2 = new amm();
        amm2.fai = bmz2.dfe;
        amm2.ehv = 4;
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
        ged2.dpi = amm2;
        ged2.nhn = n2;
        this.MessageDelegator.abd(ged2);
    }

    private void aaa(bmz bmz2, aml[] amlArray) {
        String string = "";
        if (amlArray != null && amlArray.length > 0 && amlArray[0] != null && amlArray[0].aai != null) {
            string = amlArray[0].aai;
        }
        String string2 = "INSERT INTO holding_maintenance_log (CharacterID, CharacterName, HoldingName, HoldingType, NewMaintenanceDate) VALUES(" + bmz2.dfe + ", " + ebq.aoj(string) + ", " + ebq.aoj(bmz2.lbi) + ", " + ebq.aoj(bmz2.lbj) + ", " + ebq.aoj(bmz2.lbk) + ")";
        this.aaa(string2, 870101, "Darkfall");
    }

    private void aaa(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(gee gee2) {
        bmz bmz2 = (bmz)this.lbg.remove(new Integer(gee2.nhn));
        if (bmz2 != null) {
            this.aaa(bmz2, gee2.aiww);
        }
    }
}

