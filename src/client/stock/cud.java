// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cud
extends csq
implements cub {
    public static int rkx = 0x320000;
    public static boolean rky = true;
    private final SFCollisionSchemeManager rkz;
    private int dhz = 0;
    private SFGUID dhy = null;
    private SFGUID rks = null;
    private SFGUID rkt = null;
    private int dia = 0;
    private int rku = 0;
    private boolean rla = false;
    private fhs rlb = null;
    private SFGUID cnxf = null;
    private boolean cnxg = false;
    private double cnxh = 0.0;
    private static final double cnxi = 5.0;
    private boolean rlc = false;
    private int rld = -1;
    private nip rle;
    private SFGUID chyt = null;
    private double rlf = 0.0;
    private int alwg = 0;
    private double alwh = 0.0;
    private static final long cnxj = 3600000L;
    private static final long cnxk = 3600000L;
    private static final long cnxl = 15000L;
    private static final float cnxm = 1.0f;
    private SFVector3 cnxn = null;
    private long cnxo = 0L;
    private long cnxp = 0L;
    private long cnxq = 0L;
    private long cnxr = 0L;
    private int cnxs = 0;

    public cud(cuu cuu2) {
        super(cuu2);
        this.rkz = new SFCollisionSchemeManager(cuu2);
    }

    @Override
    public final SFCollisionSchemeManager hdm() {
        return this.rkz;
    }

    @Override
    public final SFGUID hdp() {
        return this.dhy;
    }

    @Override
    public final SFGUID hdn() {
        return this.rks;
    }

    @Override
    public SFGUID hdo() {
        return this.rkt;
    }

    public int hdw() {
        return this.dia;
    }

    public final int hdz() {
        return this.rku;
    }

    @Override
    public final cys dtp() {
        nhv.aav(5, "SFControllerManagerPlayerServer", "getExternalObject() Should not be called on the server.");
        assert (false);
        return null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rkz.doTick(sFGameTime);
        if (this.cnxg) {
            this.amp(sFGameTime.TotalTime);
        }
        this.xas();
        if (rky && this.rle != null && this.rcd != null && this.rcd.hah().goy().gob()) {
            this.rle = null;
            return;
        }
        if (!this.rlc) {
            return;
        }
        if (nsl.ajp(this.MessageDelegator.fcs().TotalTime) == this.rld) {
            return;
        }
        this.hea();
    }

    private void hea() {
        if (this.rcd == null) {
            return;
        }
        if (this.rcd.gdz() == null) {
            return;
        }
        nip nip2 = new nip(nsl.ajp(this.MessageDelegator.fcs().TotalTime), new nmm(this.rcd.gdz().gav()), this.rcd.gdz().gax(), true);
        SFGUID sFGUID = this.rcd.gdz().getGUID();
        this.rld = nip2.btmc;
        this.aaa(sFGUID, nip2);
    }

    public void heb() {
        if (this.rcd == null) {
            return;
        }
        if (this.rcd.gdz() == null) {
            return;
        }
        this.rlc = true;
        if (this.MessageDelegator != null) {
            this.rld = nsl.ajp(this.MessageDelegator.fcs().TotalTime);
        }
    }

    public void wgw() {
        this.rlc = false;
        this.rle = null;
        if (this.rcd == null || this.rcd.gdz() == null || this.MessageDelegator == null) {
            return;
        }
        this.hea();
    }

    public void xar() {
        if (this.dhz != 0 || !this.rla) {
            return;
        }
        if (this.rcd == null || this.rcd.gdz() == null || this.MessageDelegator == null || this.rcd.hah().goy().gob()) {
            nhv.aav(3, "SFControllerManagerPlayerServer", "resendPendingDetachForResume() [#478] unconfirmed detach for " + String.valueOf(this.GUID) + " but no meshobject / in limbo - retrying after limbo");
            this.cnxg = true;
            this.cnxh = 0.0;
            return;
        }
        SFGUID sFGUID = this.rcd.hbg().ity();
        if (sFGUID == null) {
            return;
        }
        nhv.aav(2, "SFControllerManagerPlayerServer", "resendPendingDetachForResume() [#478] re-sending unconfirmed detach from " + String.valueOf(this.cnxf) + " to the resumed client of " + String.valueOf(this.rcd.getGUID()));
        fhs fhs2 = (fhs)this.MessageDelegator.aap(5121, this.GUID, sFGUID);
        fhs2.mfs = 9;
        fhs2.dhy = this.cnxf;
        this.MessageDelegator.abc(fhs2);
    }

    private void amp(double d) {
        if (this.dhz != 0 || !this.rla) {
            this.cnxg = false;
            this.cnxh = 0.0;
            return;
        }
        if (this.rcd == null || this.rcd.gdz() == null || this.rcd.hah().goy().gob()) {
            this.cnxh = 0.0;
            return;
        }
        if (this.cnxh <= 0.0) {
            this.cnxh = d + 5.0;
            return;
        }
        if (d < this.cnxh) {
            return;
        }
        this.cnxg = false;
        this.cnxh = 0.0;
        this.xar();
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (!this.rcd.dpd()) {
            this.rkz.initialize();
        }
    }

    public final boolean hec() {
        return this.dhz != 0;
    }

    @Override
    public final boolean hdq() {
        return this.dhz == 1;
    }

    @Override
    public final boolean hdr() {
        return this.dhz == 3;
    }

    @Override
    public final boolean hds() {
        return this.dhz == 5;
    }

    @Override
    public final boolean hdt() {
        return this.dhz == 4;
    }

    @Override
    public void bij(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "notifyLifeModeChanged() LifeMode is invalid.");
            return;
        }
        this.rkz.bij(n);
    }

    @Override
    public final void bik(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "notifyPostureModeChanged() PostureMode is invalid.");
            return;
        }
        this.rkz.bik(n);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5121: {
                this.aaa((fhs)sFMessageBase);
                break;
            }
            case 5122: {
                this.aaa((fht)sFMessageBase);
                break;
            }
            case 20482: {
                this.aaa((gch)sFMessageBase);
                break;
            }
            case 20484: {
                this.aaa((gcg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5385: {
                this.rkz.aaa((msn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void aaa(gck gck2) {
        Object object;
        if (gck2.pql == null) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        nip nip2 = gck2.pql;
        nip nip3 = gck2.chzg;
        SFGUID sFGUID = gck2.chzf;
        if (!(sFGUID == null || nip3 != null && qxp.aap(nip3))) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() implausible deck-lock offset, relaying absolute only: " + String.valueOf(nip3));
            sFGUID = null;
            nip3 = null;
        }
        if (!nip2.shi().smk()) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() WorldPosition NOT in valid range: " + String.valueOf(nip2.shi()));
            return;
        }
        if (!nip2.shj().shl()) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() Rotation not unit: " + String.valueOf(nip2.shj()));
            return;
        }
        if (this.rlc) {
            return;
        }
        cnw cnw2 = this.rcd.hah().goy();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (cnw2.gnz()) {
            return;
        }
        if (this.rcd.gdz() == null) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        if (qxp.aap(nip2)) {
            object = this.rcd.gdz().gav();
            float f = 14400.0f;
            if (object != null && ((SFVector3)object).x * ((SFVector3)object).x + ((SFVector3)object).y * ((SFVector3)object).y + ((SFVector3)object).z * ((SFVector3)object).z > f && this.alwg < 3) {
                ++this.alwg;
                if (this.MessageDelegator != null && this.MessageDelegator.fcs().TotalTime - this.alwh > 5.0) {
                    this.alwh = this.MessageDelegator.fcs().TotalTime;
                    nhv.aav(4, "SFControllerManagerPlayerServer", "handleMovementObjectMessage() rejected deck-offset pose sent as absolute: " + String.valueOf(nip2.shh()) + " known " + String.valueOf(object) + " parent " + String.valueOf(sFGUID) + " step " + nip2.btmc);
                }
                return;
            }
        }
        this.alwg = 0;
        this.aah(nip2);
        object = this.rcd.gdz().getGUID();
        if (sFGUID != null) {
            this.aaa((SFGUID)object, nip2, sFGUID, nip3);
            this.chyt = sFGUID;
        } else if (this.chyt != null) {
            this.aae((SFGUID)object, nip2);
            this.chyt = null;
        } else {
            this.aaa((SFGUID)object, nip2);
        }
        SFVector3 sFVector3 = nip2.shh();
        nir nir2 = nip2.shj();
        this.rcd.gdz().aak(sFVector3, nir2);
        ((cux)this.rcd).hgu();
    }

    private void aaa(fhs fhs2) {
        this.rle = null;
        if (fhs2.mfs <= 0) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerUnlockMessage() ControllerType is invalid.");
            return;
        }
        if (this.rla) {
            if (this.rlb == null) {
                this.rlb = fhs2;
            } else {
                assert (this.rlb.dhy.equals(fhs2.dhy));
                assert (this.rlb.mfs != fhs2.mfs);
                this.rlb = null;
            }
            return;
        }
        switch (fhs2.mfs) {
            case 1: {
                break;
            }
            case 8: {
                assert (this.dhz == 0);
                assert (this.dhy == null);
                if (fhs2.dhy == null) {
                    nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalObjectGUID is null.");
                    return;
                }
                if (fhs2.rks == null) {
                    nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalMeshObjectGUID is null.");
                    return;
                }
                if (fhs2.dia <= 0) {
                    nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() ExternalObjectResourceType is invalid.");
                    return;
                }
                switch (fhs2.dhz) {
                    case 1: 
                    case 3: 
                    case 4: 
                    case 5: {
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() Invalid externalobjecttype provided: " + fhs2.dhz);
                        assert (false);
                        return;
                    }
                }
                this.dhz = fhs2.dhz;
                this.dhy = fhs2.dhy;
                this.rks = fhs2.rks;
                this.rkt = fhs2.rkt;
                this.dia = fhs2.dia;
                this.rku = fhs2.rku;
                this.rla = true;
                break;
            }
            case 9: {
                assert (this.dhz != 0);
                assert (this.dhy != null);
                this.cnxf = fhs2.dhy;
                this.dhz = 0;
                this.dhy = null;
                this.rks = null;
                this.rkt = null;
                this.dia = 0;
                this.rku = 0;
                this.rla = true;
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeMessage() Invalid controllertype provided: " + fhs2.mfs);
                return;
            }
        }
        SFGUID sFGUID = this.rcd.hbg().ity();
        fhs2.aal(this.GUID);
        fhs2.bfa(sFGUID);
        this.MessageDelegator.abc(fhs2);
    }

    private void aaa(fht fht2) {
        if (fht2.mfs <= 0) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeResultMessage() ControllerType is invalid.");
            return;
        }
        assert (this.rla);
        switch (fht2.mfs) {
            case 8: {
                this.rla = false;
                break;
            }
            case 9: {
                this.rla = false;
                this.cnxf = null;
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerPlayerServer", "handleControllerChangeResultMessage() Unhandled controllertype provided: " + fht2.mfs);
                return;
            }
        }
        if (this.rlb != null) {
            fhs fhs2 = this.rlb;
            this.rlb = null;
            this.aaa(fhs2);
        }
    }

    private void aaa(gcg gcg2) {
        if (this.dhz == 0) {
            return;
        }
        cnw cnw2 = this.rcd.hah().goy();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (!cnw2.gnz()) {
            return;
        }
        if (this.rcd.gdz() == null) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementAttachedObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        assert (this.dhy != null);
        assert (this.rks != null);
        assert (this.dia > 0);
        this.aaa(this.gzu().gdz().getGUID(), gcg2.pql);
        if (this.rcd.gwi()) {
            this.rcd.gdz().ado(gcg2.pql.shh());
            ((cux)this.rcd).hgu();
        }
    }

    private void aaa(gch gch2) {
        if (gch2.pql == null) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() PositionalData is null.");
            return;
        }
        if (!gch2.pql.shi().smk()) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() WorldPosition NOT in valid range: " + String.valueOf(gch2.pql.shi()));
            return;
        }
        if (!gch2.pql.shj().shl()) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() Rotation not unit: " + String.valueOf(gch2.pql.shj()));
            return;
        }
        if (this.dhz == 0) {
            return;
        }
        cnw cnw2 = this.rcd.hah().goy();
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (!cnw2.gnz()) {
            return;
        }
        if (this.rcd.gdz() == null) {
            nhv.aav(5, "SFControllerManagerPlayerServer", "handleMovementExternalObjectMessage() MeshObject is null in playerobject.");
            return;
        }
        assert (this.dhy != null);
        assert (this.rks != null);
        assert (this.dia > 0);
        this.aab(this.dhy, gch2.pql);
        this.aaa(this.rks, gch2.pql);
        this.aah(gch2.pql);
        this.aaa(this.gzu().gdz().getGUID(), gch2.pql);
        if (this.rcd.gwi()) {
            this.rcd.gdz().ado(gch2.pql.shh());
            ((cux)this.rcd).hgu();
        }
    }

    private void aab(SFGUID sFGUID, nip nip2) {
        gch gch2 = (gch)this.MessageDelegator.aap(20482, this.GUID, sFGUID);
        gch2.pql = nip2;
        this.MessageDelegator.abc(gch2);
    }

    private void xas() {
        long l = System.currentTimeMillis();
        if (l < this.cnxp) {
            return;
        }
        this.cnxp = l + 15000L;
        if (this.rlc || this.rcd == null || this.rcd.gdz() == null || this.MessageDelegator == null || this.rcd.bes() == null || this.rcd.bes().azx().ordinal() > SFPlayerAccessLevelType.PLAYER.ordinal() || this.rcd.hah().goy().gob()) {
            this.aeu(l);
            return;
        }
        SFVector3 sFVector3 = this.rcd.gdz().gaw();
        if (sFVector3 == null) {
            return;
        }
        if (this.cnxn == null || SFVector3.distance(this.cnxn, sFVector3) > 1.0f) {
            this.aeu(l);
            this.cnxn = new SFVector3(sFVector3);
            return;
        }
        if (this.cnxq == 0L) {
            if (l - this.cnxo >= 3600000L) {
                this.aet(l);
            }
        } else if (l - this.cnxr >= 3600000L) {
            this.clf("UPDATE player_idle_log SET LastSeenIdle = " + cud.aev(l) + " WHERE CharacterID = " + this.cnxs + " AND IdleStart = " + cud.aev(this.cnxq));
            this.cnxr = l;
        }
    }

    private void aet(long l) {
        aiq aiq2 = this.rcd.bes();
        this.cnxs = aiq2.aek().getObjectSpaceGUID();
        this.cnxq = this.cnxo;
        this.cnxr = l;
        String string = SFDarkfallConfig.ajh(this.cnxn);
        String string2 = cud.amw(this.cnxn);
        this.clf("INSERT INTO player_idle_log (AccountID, CharacterID, Tile, Coordinates, IdleStart, LastSeenIdle) VALUES(" + aiq2.aei() + ", " + this.cnxs + ", " + ebq.aoj(string) + ", " + ebq.aoj(string2) + ", " + cud.aev(this.cnxq) + ", " + cud.aev(l) + ")");
        eva eva2 = (eva)this.MessageDelegator.aap(2346, this.getGUID(), net.bozb);
        eva2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal();
        eva2.agbr = "'" + aiq2.awb() + "' has not moved for " + (l - this.cnxq) / 60000L + " min at " + string2 + " (" + string + ")";
        this.MessageDelegator.abc(eva2);
    }

    private void aeu(long l) {
        if (this.cnxq != 0L && this.MessageDelegator != null) {
            this.clf("UPDATE player_idle_log SET LastSeenIdle = " + cud.aev(l) + ", IdleEnd = " + cud.aev(l) + " WHERE CharacterID = " + this.cnxs + " AND IdleStart = " + cud.aev(this.cnxq));
        }
        this.cnxq = 0L;
        this.cnxn = null;
        this.cnxo = l;
    }

    private void clf(String string) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    public void xat() {
        this.aeu(System.currentTimeMillis());
    }

    private static String aev(long l) {
        return "FROM_UNIXTIME(" + l / 1000L + ")";
    }

    private static String amw(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajn(sFVector3);
        String string = ngk2.qdc() < 0 ? -ngk2.qdc() / 60 + "'" + -ngk2.qdc() % 60 + "W" : ngk2.qdc() / 60 + "'" + ngk2.qdc() % 60 + "E";
        string = ngk2.qdd() < 0 ? string + " " + -ngk2.qdd() / 60 + "'" + -ngk2.qdd() % 60 + "N" : string + " " + ngk2.qdd() / 60 + "'" + ngk2.qdd() % 60 + "S";
        return string;
    }

    private void aah(nip nip2) {
        if (!rky) {
            this.rle = null;
            return;
        }
        if (this.rcd.bes() == null) {
            return;
        }
        if (nip2 != null && this.rle != null) {
            int n = this.rle.btme - nip2.btme;
            int n2 = this.rle.btmg - nip2.btmg;
            if (n < 0) {
                n = -n;
            }
            if (n2 < 0) {
                n2 = -n2;
            }
            if (this.rcd != null && (n > rkx || n2 > rkx)) {
                nhv.aav(4, "SFControllerManagerPlayerServer", "checkPositionDeltas(): [" + String.valueOf(this.rcd.getGUID()) + "] LastPS " + this.rle.btmc + " CurPS " + nip2.btmc + " Previous " + String.valueOf(new nmm(this.rle.btme, this.rle.btmf, this.rle.btmg).sml()) + " New " + String.valueOf(new nmm(nip2.btme, nip2.btmf, nip2.btmg).sml()));
                if (this.MessageDelegator != null && this.MessageDelegator.fcs().TotalTime - this.rlf > 5.0 && this.rcd.bes().azx().ordinal() <= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    SFVector3 sFVector3 = this.rle.shh();
                    SFVector3 sFVector32 = nip2.shh();
                    String string = ((cux)this.rcd).bes().awb();
                    String string2 = SFDarkfallConfig.ajh(sFVector3);
                    String string3 = SFDarkfallConfig.ajh(sFVector32);
                    String string4 = cud.amw(sFVector3);
                    String string5 = cud.amw(sFVector32);
                    float f = SFVector3.distance(sFVector3, sFVector32);
                    eva eva2 = (eva)this.MessageDelegator.aap(2346, this.getGUID(), net.bozb);
                    eva2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal();
                    eva2.agbr = "Potential " + (int)f + "m teleport by '" + string + "'. Previous position " + string4 + " (" + string2 + "), New position " + string5 + " (" + string3 + ")";
                    this.MessageDelegator.abc(eva2);
                    int n3 = ((cux)this.rcd).bes().aei();
                    int n4 = ((cux)this.rcd).bes().aek().getObjectSpaceGUID();
                    String string6 = "" + f;
                    String string7 = "INSERT INTO suspicious_position_log(AccountID, CharacterID, Distance, OldCoordinates, NewCoordinates) values(" + n3 + ", " + n4 + ", " + ebq.aoj(string6) + ", " + ebq.aoj(string4) + ", " + ebq.aoj(string5) + ")";
                    mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                    mam2.blg("Darkfall");
                    mam2.dmf(861337);
                    mam2.blh(string7);
                    this.MessageDelegator.aab(mam2);
                    this.rlf = this.MessageDelegator.fcs().TotalTime;
                }
            }
        }
        this.rle = nip2;
    }
}

