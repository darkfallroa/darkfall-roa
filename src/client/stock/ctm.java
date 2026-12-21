// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ctm
extends ctk {
    private static final long cnwd = 4000L;
    private long cnwe = 0L;
    private long cnwf = 0L;
    private csk ret = new csk(this);
    private final ctg rfz = new ctg(this);
    private cdp rev = new cdp();
    private cpx opn = new cpx();
    private ajr rew = null;
    private SFGUID rex = null;
    private boolean rey = false;
    private boolean rez = false;

    public final boolean xaa() {
        if (this.xab()) {
            return true;
        }
        long l = this.cnwf != 0L ? this.cnwf : this.cnwe;
        return l != 0L && System.currentTimeMillis() - l <= 750L;
    }

    public final boolean xab() {
        return this.cnwe != 0L && System.currentTimeMillis() < this.cnwe;
    }

    public ctm() {
        super(true);
    }

    @Override
    public final csk hao() {
        return this.ret;
    }

    @Override
    public final cso hap() {
        return this.rfz;
    }

    public final ctg hcc() {
        return this.rfz;
    }

    @Override
    public final cdl hag() {
        return this.rev;
    }

    @Override
    public final void aab(cdl cdl2) {
        this.rev = (cdp)cdl2;
    }

    @Override
    public final cps hcb() {
        return this.opn;
    }

    @Override
    public final void aaa(cps cps2) {
        this.opn = (cpx)cps2;
    }

    @Override
    public final ajr has() {
        return this.rew;
    }

    @Override
    public final void aaa(ajr ajr2) {
        this.rew = ajr2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ret != null) {
            this.ret.doTick(sFGameTime);
        }
    }

    public final dnx hcd() {
        if (this.rew == null) {
            return null;
        }
        return ((ajt)this.rew).ben();
    }

    public final dnx xac() {
        if (this.rew == null) {
            return null;
        }
        return ((ajt)this.rew).wkn();
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.rev.foq() == null);
        assert (this.rev.fgb().fmd() == null);
        if (ResourceTree.adz(this.getResourceType(), SFResourceConstants.ucl)) {
            this.ret.aeq(this.MessageDelegator.fcs().TotalTime);
            this.ret.adh(352, 416);
            if (this.gvx().acw(384)) {
                this.ret.adh(384, 448);
            }
            if (this.gvx().acw(400)) {
                this.ret.adh(400, 464);
            }
            if (this.gvx().acw(1504)) {
                this.ret.gzp();
            }
        }
        ((cdx)this.rev.fgb()).aab(this.opn);
        this.rev.aab(this);
        this.rev.setObjectType(118);
        this.MessageDelegator.aaa(this.rev);
        this.aam(1032, this.GUID, this.rev.getGUID());
        this.opn.setGUID(this.MessageDelegator.kbu());
        this.opn.aaa(this);
        this.MessageDelegator.aaa(this.opn);
        this.aam(1034, this.GUID, this.opn.getGUID());
        Iterator iterator = this.rcs.itf().values().iterator();
        while (iterator.hasNext()) {
            this.MessageDelegator.aaa((SFObject)iterator.next());
        }
        this.rfz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfz);
    }

    private void aaa(elo elo2) {
        this.bhq(elo2.jbr);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 13312: {
                switch (sFMessageBase.kor()) {
                    case 13332: {
                        this.aaa((ekz)sFMessageBase);
                        break;
                    }
                    case 13334: {
                        this.aaa((elo)sFMessageBase);
                        break;
                    }
                    default: {
                        this.aab((eli)sFMessageBase);
                    }
                }
                return;
            }
            case 20480: {
                this.rfz.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 11010: {
                this.aaa((gyf)sFMessageBase);
                break;
            }
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 5123: {
                this.rfz.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.aoi(this.rfz.getGUID());
        if (this.hag() != null) {
            this.MessageDelegator.aoi(this.rev.getGUID());
        }
        if (this.opn != null) {
            this.MessageDelegator.aoi(this.opn.getGUID());
        }
    }

    private void aaa(ekz ekz2) {
        if (!this.rfv.goy().fnf()) {
            return;
        }
        boolean bl = this.xab();
        long l = this.cnwe = ekz2.afms && ekz2.glg == 218103931 ? System.currentTimeMillis() + 4000L : 0L;
        if (this.cnwe != 0L) {
            this.cnwf = 0L;
        } else if (bl) {
            this.cnwf = System.currentTimeMillis();
        }
        if (ekz2.afms) {
            this.rfv.gme().bff(ekz2.glg);
        } else {
            this.rfv.gme().gle();
        }
    }

    private void aab(eli eli2) {
        eli2.aal(this.GUID);
        eli2.bfa(this.hbg().ity());
        this.MessageDelegator.abd(eli2);
    }

    private void aaa(gyf gyf2) {
        cnw cnw2 = gyf2.qlu;
        if (cnw2 == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleObjectStateUpdateMessage() ObjectState received from client " + String.valueOf(gyf2.aej()) + " is null.");
            return;
        }
        if (gyf2.qjl == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleObjectStateUpdateMessage() ActiveDirections array received from client " + String.valueOf(gyf2.aej()) + " is null.");
            return;
        }
        this.rfv.aad(gyf2.qjl);
        this.rfv.gos().aaa(cnw2, true, false);
    }

    @Override
    public void aaf(afu afu2) {
        if (this.rew == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleFloatAttributeBelowMin() Object " + String.valueOf(this.GUID) + " does not have a sessionobject.");
            return;
        }
        if (afu2.getType() == 352) {
            if (!this.gwi()) {
                return;
            }
            this.aah(afu2);
        } else {
            super.aaf(afu2);
        }
    }

    @Override
    public final void hbp() {
        super.hbp();
        if (this.rfv.gmz()) {
            assert (!this.rey);
            this.rey = true;
        } else {
            this.rew.bea();
        }
    }

    @Override
    public final void aol(boolean bl) {
        assert (this.rex == null);
        super.aol(bl);
        float f = 2.0f;
        if (f == 0.0f) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleMonsterObjectDying() DeathAnimationTimerLength is invalid.");
            this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.ajj(f);
        this.rew.adr(bl);
    }

    public void hbt() {
        assert (this.rey);
        this.rew.bea();
        this.rey = false;
        this.rez = false;
    }

    private void aah(afu afu2) {
        assert (afu2 != null);
        assert (afu2.getType() == 352);
        bse bse2 = this.rgb.exz();
        if (bse2 == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "checkLifeModeStatus() LastEventOccured is null. IMPOSSIBLE!");
            this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            return;
        }
        SFGUID sFGUID = bse2.hjk;
        int n = bse2.hjl;
        if (!SFResourceConstants.buq(n)) {
            SFGUID sFGUID2;
            boolean bl = this.rew instanceof ajt;
            SFGUID sFGUID3 = sFGUID2 = bl ? ((ajt)this.rew).wko() : null;
            if (sFGUID2 != null) {
                sFGUID = sFGUID2;
                n = SFResourceConstants.ucs;
            }
        }
        if (ctm.adq(sFGUID, n) && !this.xap()) {
            sFGUID = net.boys;
            n = this.getResourceType();
        }
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            this.rgb.aaa(5, sFGUID, n, bsc2.hjm, bsc2.AttributeType, bsc2.EffectType, bsc2.Magnitude, true, bsc2.hjo);
            this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        } else {
            this.rgb.aab(5, sFGUID, n);
            this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        }
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleTimerCreateResponse() TimerGUID is null. LifeModeTimer could not be created.");
            this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.rex = null;
            return;
        }
        this.rex = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        SFGUID sFGUID = hbt2.evk;
        if (sFGUID == null) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!sFGUID.equals(this.rex)) {
            nhv.aav(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID is not equal to LifeModeTimerGUID.");
            nhv.aav(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(sFGUID) + " LifeModeTimerGUID=" + String.valueOf(this.rex));
            return;
        }
        this.rex = null;
        cnw cnw2 = this.rfv.goy();
        switch (cnw2.gnk()) {
            case 2: {
                this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                break;
            }
            case 3: {
                this.rfv.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                nhv.aav(5, "SFGroundedMonsterServer", "sendTimerCreateMessage() Unhandled lifemode provided: '" + cnw2.gns() + "'");
                return;
            }
        }
    }
}

