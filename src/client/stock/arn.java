// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class arn
extends cgf
implements cgj {
    public static final int gfh = 0;
    public static final int gfi = 1;
    public static final int gfj = 2;
    public static final int gfk = 3;
    public static final int gfl = 4;
    public static final int gfm = 5;
    public static final int gfn = 6;
    private final aiq gfo;
    private fjn gfp = null;
    private SFVector3 gfq = null;
    private nir gfr = null;
    private int gfs = -1;
    private SFGUID gft = null;
    private SFGUID gfu = null;
    private Map gfv = ner.rzk();
    private Map gfw = ner.rzk();
    private arl gfx;
    private static final SFVector3 gfy = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float gfz = 0.75f;
    private static final float gga = 0.5f;
    private static final SFVector3 ggb = new SFVector3(0.0f, 1.0f, 0.0f);
    private static final float ggc = 3.0f;
    private static final float ggd = 0.25f;
    private int gge = 1;
    private boolean ggf = true;

    public arn(aiq aiq2) {
        this.gfo = aiq2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gfx = new arl(this);
        this.gfx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.gfx);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.gfx.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26372: {
                this.aaa((fjn)sFMessageBase);
                break;
            }
            case 26370: {
                this.aaa((fjj)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 3076: {
                this.aaa((epy)sFMessageBase);
                break;
            }
            case 3079: {
                this.aaa((eqb)sFMessageBase);
                break;
            }
            case 3078: {
                this.aaa((eqa)sFMessageBase);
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
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private boolean bxi() {
        if (this.gfo.axi() == null) {
            return false;
        }
        if (!this.gfo.awu() || this.gfo.avm()) {
            return false;
        }
        if (!this.gfo.axi().hfk().goy().fnf()) {
            return false;
        }
        if (this.gfo.axi().gdz() == null) {
            return false;
        }
        return this.gfo.axi().gdz().gaw() != null;
    }

    private void aaa(fjn fjn2) {
        if (!this.bxi()) {
            return;
        }
        if (this.gfp != null) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_PLAYER_ALREADY_DEPLOYING_OBJECT);
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.sck().get(fjn2.gdu);
        if (ark2 == null) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_NOT_A_DEPLOYABLE_ITEM);
            return;
        }
        assert (ark2.bxd() != null);
        if (this.gfo.azx().ordinal() < ark2.bxd().ordinal()) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_PLAYER_ACCESS_LEVEL_NOT_SATISFIED);
            return;
        }
        ngj ngj2 = (ngj)this.gfv.get(ark2.bwz());
        if (ngj2 != null && ngj2.sfm() >= ark2.bxa() && this.gfo.azx().ordinal() < SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TOO_MANY_OBJECTS_PLACED_BY_PLAYER, new nmc(Integer.toString(ark2.bxa())), SFResourceConstants.bru(ark2.bwz()));
            return;
        }
        this.gfp = fjn2;
        SFVector3 sFVector3 = this.gfo.axi().gdz().gav();
        sFVector3.y += 0.5f;
        this.ggf = true;
        this.aab(sFVector3, gfy, 0.75f);
    }

    private void aab(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector32);
        mhp2.setLength(f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null) {
            this.gfp = null;
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.gfp = null;
            return;
        }
        if (!this.bxi()) {
            this.gfp = null;
            return;
        }
        if (SFResourceConstants.bts(this.gfp.gdu)) {
            this.aad(mrn2);
            return;
        }
        if (this.ggf) {
            int n = -1;
            float f = Float.MAX_VALUE;
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                if (mrn2.ResourceTypes[i] != SFResourceConstants.ulj && mrn2.ResourceTypes[i] != SFResourceConstants.uni && mrn2.ResourceTypes[i] != SFResourceConstants.ulk || !(mrn2.bldl[i] < f)) continue;
                f = mrn2.bldl[i];
                n = i;
            }
            if (n < 0) {
                this.gfp = null;
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
                return;
            }
            this.gfq = mrn2.aghs[n];
            this.gfr = this.gfo.axi().gdz().gax();
            SFVector3 sFVector3 = new SFVector3(this.gfq);
            sFVector3.y += 0.25f;
            this.ggf = false;
            this.aab(sFVector3, ggb, 3.0f);
            return;
        }
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.ucg)) continue;
            n = i;
            break;
        }
        if (n >= 0) {
            this.gfp = null;
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            return;
        }
        this.bxj();
    }

    private void aad(mrn mrn2) {
        int n;
        if (!SFResourceConstants.bts(this.gfp.gdu)) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "handleDeployableShipStrongboxRequest() This is not a ship spawnable item : " + SFGamelogicInfo.sby().dww(this.gfp.gdu));
            assert (false);
            this.gfp = null;
            return;
        }
        int n2 = SFResourceConstants.btz(this.gfp.gdu);
        SFGUID sFGUID = null;
        boolean bl = false;
        float f = Float.MAX_VALUE;
        boolean bl2 = false;
        for (n = 0; n < mrn2.ResourceTypes.length; ++n) {
            boolean bl3 = SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.uub);
            if (!bl3) continue;
            bl2 = true;
            if (!SFResourceConstants.ads(mrn2.ResourceTypes[n], n2) || !(f > mrn2.bldl[n])) continue;
            bl = true;
            sFGUID = mrn2.bncs[n];
            f = mrn2.bldl[n];
        }
        if (!bl || sFGUID == null) {
            this.gfp = null;
            if (!bl2) {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_COULD_NOT_FIND_SUITABLE_PLACEMENT);
            } else {
                nly nly2 = new nly(SFResourceConstants.brt(n2));
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_CAN_NOT_DEPLOY_OBJECT, nly2);
            }
            return;
        }
        n = net.dwh(sFGUID.getObjectSpaceGUID());
        this.gft = net.acu(sFGUID, n);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.gft);
        gdv2.cqr(1);
        gdv2.aiwr = true;
        this.MessageDelegator.abd(gdv2);
    }

    private void aab(gdw gdw2) {
        this.gfu = gdw2.nla;
        this.gfs = this.gfp.gdu;
        epx epx2 = (epx)this.MessageDelegator.aap(3075, this.getGUID(), this.gfu);
        epx2.acom = true;
        epx2.afth = SFResourceConstants.btz(this.gfp.gdu);
        epx2.rjq = 0;
        this.MessageDelegator.abd(epx2);
    }

    private void aaa(epy epy2) {
        switch (epy2.agn) {
            case 1: {
                this.bxj();
                return;
            }
            case 6: {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_NO_VALID_REQUEST);
                break;
            }
            case 3: {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_NO_VALID_RESOURCE);
                break;
            }
            case 5: {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_ALREADY_DEPLOYING);
                break;
            }
            case 4: {
                int n = SFResourceConstants.btz(this.gfp.gdu);
                boolean bl = SFResourceConstants.btu(n) || SFResourceConstants.btv(n);
                nly nly2 = n != -1 ? new nly(SFResourceConstants.brt(n)) : new nly("");
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_HAVE_ALREADY_THE_OBJECT, nly2);
                break;
            }
            case 2: {
                int n = SFResourceConstants.btz(this.gfp.gdu);
                nly nly3 = n != -1 ? new nly(SFResourceConstants.bsl(n)) : new nly("");
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_BOAT_CAN_NOT_DEPLOY_OBJECT, nly3);
                break;
            }
        }
        this.gfp = null;
        this.gfu = null;
        this.gft = null;
        this.gfs = -1;
    }

    private void aaa(eqb eqb2) {
        int n = eqb2.aftj;
        if (!(SFResourceConstants.btu(n) || SFResourceConstants.btw(n) || SFResourceConstants.btv(n))) {
            assert (false);
            return;
        }
        int n2 = eqb2.aftq;
        SFVector3 sFVector3 = eqb2.aftr;
        nlg nlg2 = SFResourceConstants.bru(n);
        switch (n2) {
            case 3: {
                nmc nmc2 = sFVector3 != null ? new nmc(SFDarkfallConfig.ajk(sFVector3)) : new nmc("Unknown");
                nmc nmc3 = new nmc(Integer.toString(eqb2.aftu));
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_HEALTH_CHANGED, nlg2, nmc2, nmc3);
                break;
            }
            case 0: {
                nmc nmc4 = new nmc(Integer.toString(eqb2.afts));
                nmc nmc5 = sFVector3 != null ? new nmc(SFDarkfallConfig.ajk(sFVector3)) : new nmc("Unknown");
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMEOUT_WARNING, nlg2, nmc5, nmc4);
                break;
            }
            case 1: {
                nmc nmc6;
                boolean bl = eqb2.aftv;
                nmc nmc7 = nmc6 = sFVector3 != null ? new nmc(SFDarkfallConfig.ajk(sFVector3)) : new nmc("Unknown");
                if (SFResourceConstants.btu(n)) {
                    if (!bl) {
                        this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMED_OUT, nlg2, nmc6);
                        break;
                    }
                    this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, nlg2, nmc6);
                    this.aaf(n, sFVector3);
                    break;
                }
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, nlg2);
                this.aaf(n, sFVector3);
                break;
            }
            case 2: {
                nmc nmc8;
                boolean bl = eqb2.aftv;
                bse bse2 = eqb2.aftt;
                nmc nmc9 = nmc8 = sFVector3 != null ? new nmc(SFDarkfallConfig.ajk(sFVector3)) : new nmc("Unknown");
                if (bse2 == null || bse2.hjk == null) {
                    if (bl) {
                        this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, nlg2, nmc8);
                        this.aaf(n, sFVector3);
                        break;
                    }
                    this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, nlg2, nmc8);
                    break;
                }
                if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucn)) {
                    if (bl) {
                        this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER, nlg2, SFResourceConstants.bru(bse2.hjl), nmc8);
                        this.aaf(n, sFVector3);
                        break;
                    }
                    this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER_LOOTABLE, nlg2, SFResourceConstants.bru(bse2.hjl), nmc8);
                    break;
                }
                SFGUID sFGUID = net.bmt(bse2.hjk);
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
                ery2.blt(this.gge);
                this.MessageDelegator.abd(ery2);
                this.gfw.put(this.gge, n);
                ++this.gge;
                if (!bl) {
                    this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, nlg2, nmc8);
                    break;
                }
                this.aaf(n, sFVector3);
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, nlg2, nmc8);
                break;
            }
            case 4: {
                this.aaf(n, sFVector3);
            }
        }
    }

    private void aaa(eqa eqa2) {
        if (eqa2.aftk != 1) {
            this.ako(eqa2.aftj);
        }
    }

    private void bxj() {
        if (this.gfp == null) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "notifyDeployPositionFound() ERROR ERROR!");
            assert (false);
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.sck().get(this.gfp.gdu);
        if (ark2 == null) {
            assert (false);
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_NOT_A_DEPLOYABLE_ITEM);
            if (SFResourceConstants.bts(this.gfp.gdu)) {
                this.bxk();
                this.gft = null;
                this.gfu = null;
                this.gfs = -1;
            }
            this.gfp = null;
            return;
        }
        if (this.gfq != null && SFGamelogicInfo.sby().adz(ark2.bwz(), SFResourceConstants.umm) && this.gfq.getY() < -1000.0f) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_NOT_ALLOWED_IN_DUNGEON);
            this.gfp = null;
            return;
        }
        if (ark2.bxb()) {
            if (SFResourceConstants.bts(this.gfp.gdu)) {
                nhv.aav(5, "SFPersonalDeployableObjectManager", "notifyDeployPositionFound() You can not send a message to global manager for a ship strong box!");
                this.bxk();
                this.gft = null;
                this.gfu = null;
                this.gfs = -1;
                assert (false);
                return;
            }
            fji fji2 = (fji)this.MessageDelegator.aap(26369, this.getGUID(), net.bpgt);
            fji2.gdu = this.gfp.gdu;
            fji2.ahne = this.gfq;
            this.MessageDelegator.abd(fji2);
            return;
        }
        if (!this.aab(ark2)) {
            if (SFResourceConstants.bts(this.gfp.gdu)) {
                this.bxk();
                this.gft = null;
                this.gfu = null;
                this.gfs = -1;
            }
            this.gfp = null;
            return;
        }
        this.gfp = null;
        this.aaa(ark2);
    }

    private void aaa(ark ark2) {
        if (this.gfq == null && !SFResourceConstants.btt(ark2.bwz())) {
            assert (false);
            return;
        }
        this.akn(ark2.bwz());
        if (!SFResourceConstants.btt(ark2.bwz())) {
            this.gfx.aaa(ark2, this.gfq, this.gfr, this.gfo.getGUID());
        } else {
            this.bxl();
        }
    }

    private void akn(int n) {
        if (SFResourceConstants.btp(n) || SFResourceConstants.btw(n)) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "increaseDeployableResourceCounter() Lootable object :" + SFGamelogicInfo.sby().dww(n));
            assert (false);
            return;
        }
        if (SFResourceConstants.btt(n)) {
            return;
        }
        ngj ngj2 = (ngj)this.gfv.get(n);
        if (ngj2 == null) {
            ngj2 = new ngj(0);
            this.gfv.put(n, ngj2);
        }
        ngj2.setValue(ngj2.sfm() + 1);
    }

    private void ako(int n) {
        if (SFResourceConstants.btp(n) || SFResourceConstants.btw(n)) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "decreaseDeployableResourceCounter() Lootable object :" + SFGamelogicInfo.sby().dww(n));
            assert (false);
            return;
        }
        if (SFResourceConstants.btt(n)) {
            return;
        }
        ngj ngj2 = (ngj)this.gfv.get(n);
        if (ngj2 == null) {
            assert (false);
            return;
        }
        ngj2.setValue(ngj2.sfm() - 1);
        if (ngj2.sfm() < 0) {
            assert (false);
            ngj2.setValue(0);
        }
    }

    private void aaa(fjj fjj2) {
        assert (fjj2.agn != 0);
        if (this.gfp == null) {
            assert (false);
            assert (this.gfu == null);
            if (this.gfu != null) {
                this.bxk();
                this.gft = null;
                this.gfu = null;
                this.gfs = -1;
            }
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.sck().get(this.gfp.gdu);
        if (ark2 == null) {
            assert (false);
            this.gfp = null;
            return;
        }
        switch (fjj2.agn) {
            case 0: 
            case 1: {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECTS_TOO_MANY_OBJECTS_IN_AREA, SFResourceConstants.bru(ark2.bwz()));
                this.gfp = null;
                return;
            }
        }
        assert (fjj2.agn == 3);
        if (!this.bxi()) {
            this.aae(this.gfp.gdu, this.gfq);
            this.gfp = null;
            return;
        }
        if (!this.aab(ark2)) {
            this.aae(this.gfp.gdu, this.gfq);
            this.gfp = null;
            return;
        }
        this.gfp = null;
        this.aaa(ark2);
    }

    private void bxk() {
        epx epx2 = (epx)this.MessageDelegator.aap(3075, this.getGUID(), this.gfu);
        epx2.acom = true;
        epx2.rjq = 1;
        this.MessageDelegator.abd(epx2);
    }

    private void bxl() {
        if (this.gfu == null) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "sendShipStrongBoxCreateRequestMessage() BoatOwnerGUID is null.");
            assert (false);
            return;
        }
        if (this.gfs == -1) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "sendShipStrongBoxCreateRequestMessage() Unknown Resource Type.");
            assert (false);
            return;
        }
        epz epz2 = (epz)this.MessageDelegator.aap(3077, this.getGUID(), this.gfu);
        epz2.aftj = this.gfs;
        epz2.afti = this.gfo.getGUID();
        this.MessageDelegator.abd(epz2);
    }

    private void aaa(erz erz2) {
        Integer n = (Integer)this.gfw.remove(erz2.hqo());
        if (n == null) {
            assert (false);
            return;
        }
        if (erz2.auz() != null) {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_CLAN_PLAYER, SFResourceConstants.bru(n), new nmc(erz2.avw() + " " + erz2.avy()), SFClanAccessLevelType.getClanAccessLevelTypeFromType(erz2.ava()), new nmc(erz2.awc()));
        } else {
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_PLAYER, SFResourceConstants.bru(n), new nmc(erz2.avw() + " " + erz2.avy()));
        }
    }

    private void aae(int n, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFVector3 != null);
        fjk fjk2 = (fjk)this.MessageDelegator.aap(26371, this.getGUID(), net.bpgt);
        fjk2.gdu = n;
        fjk2.ahne = sFVector3;
        this.MessageDelegator.abd(fjk2);
    }

    private boolean aab(ark ark2) {
        return this.gfo.axi().hag().fgb().fmk().acv(ark2.bwy(), 1);
    }

    public void aaa(SFPhysicalObject sFPhysicalObject, bse bse2, boolean bl) {
        if (bse2 == null || bse2.hjk == null) {
            nmc nmc2 = sFPhysicalObject.gdz() != null && sFPhysicalObject.gdz().gaw() != null ? new nmc(SFDarkfallConfig.ajk(sFPhysicalObject.gdz().gaw())) : new nmc("Unknown");
            if (bl) {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER, SFResourceConstants.bru(sFPhysicalObject.getResourceType()), nmc2);
            } else if (SFResourceConstants.bto(sFPhysicalObject.getResourceType())) {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, SFResourceConstants.bru(sFPhysicalObject.getResourceType()), nmc2);
            }
            if (!SFResourceConstants.bto(sFPhysicalObject.getResourceType()) || bl) {
                this.aaf(sFPhysicalObject.getResourceType(), sFPhysicalObject.gdz().gav());
            }
            return;
        }
        if (SFGamelogicInfo.sby().adz(bse2.hjl, SFResourceConstants.ucn)) {
            if (bl) {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER, SFResourceConstants.bru(sFPhysicalObject.getResourceType()), SFResourceConstants.bru(bse2.hjl));
            } else if (SFResourceConstants.bto(sFPhysicalObject.getResourceType())) {
                this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_BY_MONSTER_LOOTABLE, SFResourceConstants.bru(sFPhysicalObject.getResourceType()), SFResourceConstants.bru(bse2.hjl));
            }
            if (!SFResourceConstants.bto(sFPhysicalObject.getResourceType()) || bl) {
                this.aaf(sFPhysicalObject.getResourceType(), sFPhysicalObject.gdz().gav());
            }
            return;
        }
        SFGUID sFGUID = net.bmt(bse2.hjk);
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(this.gge);
        this.MessageDelegator.abd(ery2);
        this.gfw.put(this.gge, sFPhysicalObject.getResourceType());
        ++this.gge;
        if (!SFResourceConstants.bto(sFPhysicalObject.getResourceType()) || bl) {
            this.aaf(sFPhysicalObject.getResourceType(), sFPhysicalObject.gdz().gav());
        }
        if (SFResourceConstants.bto(sFPhysicalObject.getResourceType()) && !bl) {
            nmc nmc3 = sFPhysicalObject.gdz() != null && sFPhysicalObject.gdz().gaw() != null ? new nmc(SFDarkfallConfig.ajk(sFPhysicalObject.gdz().gaw())) : new nmc("Unknown");
            this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_DESTROYED_UNKNOWN_KILLER_LOOTABLE, SFResourceConstants.bru(sFPhysicalObject.getResourceType()), nmc3);
        }
    }

    public void aab(SFPhysicalObject sFPhysicalObject, boolean bl) {
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFPersonalDeployableObjectManager", "notifyObjectTimedOut() PO == NULL");
            assert (false);
            return;
        }
        if (bl) {
            this.aaf(sFPhysicalObject.getResourceType(), sFPhysicalObject.gdz().gav());
        }
        this.gfo.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMED_OUT, SFResourceConstants.bru(sFPhysicalObject.getResourceType()));
    }

    public void aaf(int n, SFVector3 sFVector3) {
        if (SFResourceConstants.btp(n)) {
            n = SFResourceConstants.btr(n);
        } else if (SFResourceConstants.btw(n)) {
            n = SFResourceConstants.bty(n);
        }
        ark ark2 = (ark)SFGamelogicInfo.scl().get(n);
        if (ark2 == null) {
            assert (false);
            return;
        }
        if (ark2.bxb()) {
            if (SFResourceConstants.btu(ark2.bwy()) || SFResourceConstants.btv(ark2.bwy())) {
                assert (false);
            } else if (sFVector3 != null) {
                this.aae(ark2.bwy(), sFVector3);
            } else assert (false) : "Position is null for Item " + ark2.bwz();
        }
        this.ako(ark2.bwz());
    }

    public final aiq bxm() {
        return this.gfo;
    }
}

