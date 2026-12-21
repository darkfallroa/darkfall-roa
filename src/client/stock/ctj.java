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

public class ctj
extends cth {
    private csk ret = new csk(this);
    private final cte rft = new cte(this);
    private cdp rev = new cdp();
    private ajr rew = null;
    private SFGUID rex = null;
    private boolean rey = false;
    private boolean rez = false;

    public ctj() {
        super(true);
    }

    @Override
    public final csk hao() {
        return this.ret;
    }

    @Override
    public final cso hap() {
        return this.rft;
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
        this.rev.aab(this);
        this.rev.setObjectType(118);
        this.MessageDelegator.aaa(this.rev);
        this.aam(1032, this.GUID, this.rev.getGUID());
        Iterator iterator = this.rcs.itf().values().iterator();
        while (iterator.hasNext()) {
            this.MessageDelegator.aaa((SFObject)iterator.next());
        }
        this.rft.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rft);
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
                this.rft.receiveMessage(sFMessageBase);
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.aoi(this.rft.getGUID());
        if (this.hag() != null) {
            this.MessageDelegator.aoi(this.rev.getGUID());
        }
    }

    private void aaa(ekz ekz2) {
        if (!this.rfq.goy().fnf()) {
            return;
        }
        if (ekz2.afms) {
            this.rfq.gme().bff(ekz2.glg);
        } else {
            this.rfq.gme().gle();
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
            return;
        }
        if (gyf2.qjl == null) {
            return;
        }
        this.rfq.aad(gyf2.qjl);
        this.rfq.gos().aaa(cnw2, true, false);
    }

    @Override
    public void aaf(afu afu2) {
        if (this.rew == null) {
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
        if (this.rfq.gmr()) {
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
        float f = 10.0f;
        if (f == 0.0f) {
            this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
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
            this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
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
        if (ctj.adq(sFGUID, n) && !this.xap()) {
            sFGUID = net.boys;
            n = this.getResourceType();
        }
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            this.rgb.aaa(5, sFGUID, n, bsc2.hjm, bsc2.AttributeType, bsc2.EffectType, bsc2.Magnitude, true, bsc2.hjo);
            this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        } else {
            this.rgb.aab(5, sFGUID, n);
            this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        }
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.rex = null;
            return;
        }
        this.rex = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        SFGUID sFGUID = hbt2.evk;
        if (sFGUID == null) {
            return;
        }
        if (!sFGUID.equals(this.rex)) {
            return;
        }
        this.rex = null;
        cnw cnw2 = this.rfq.goy();
        switch (cnw2.gnk()) {
            case 2: {
                this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                break;
            }
            case 3: {
                this.rfq.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                return;
            }
        }
    }
}

