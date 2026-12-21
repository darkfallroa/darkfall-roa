// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class aoy
extends gsz {
    public aoy(gcu gcu2) {
        super(gcu2);
    }

    @Override
    protected void a(kcj kcj2) {
        assert (kcj2 != null);
        super.a(kcj2);
        if (kcj2.IW.equals(bvd.cVR)) {
            return;
        }
        this.a(kcj2.IW, kcj2);
    }

    @Override
    protected void a(SFGUID sFGUID, kcj kcj2) {
        assert (kcj2 != null);
        kpu kpu2 = (kpu)this.acg.getMessageDelegator().a(12548, this.acg.getGUID(), sFGUID);
        kpu2.kGu = kcj2;
        kpu2.Position = this.acg.bu() != null ? this.acg.bu().getPosition() : new SFVector3(igs.iRz);
        this.acg.getMessageDelegator().w(kpu2);
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            this.a(fsm2);
        }
    }

    private void a(fsm fsm2) {
        if (fsm2.IW == null) {
            dkh.c(5, "SFEventManagerResource", "checkEffectEvent() CauseObjectGUID is null.");
            return;
        }
        if (!(this.acg instanceof aje || this.acg instanceof khe || this.acg instanceof feg || this.acg instanceof ihj)) {
            dkh.c(5, "SFEventManagerResource", "checkEffectEvent() Resource '" + this.acg.getResourceName() + "' is invalid.");
            return;
        }
        assert (this.acg instanceof mp);
        mp mp2 = (mp)this.acg;
        if (mp2.iG() == null) {
            dkh.c(5, "SFEventManagerResource", "checkEffectEvent() FaunaObjectServerLockedGUID is null.");
            return;
        }
        SFGUID sFGUID = bvd.dO(fsm2.IW);
        SFGUID sFGUID2 = bvd.dO(mp2.iG());
        if (!hip.bqA() && sFGUID2.equals(sFGUID)) {
            dkh.c(5, "SFEventManagerResource", "checkEffectEvent() OwnerGUID equals CauseObjectGUID.");
            return;
        }
        switch (fsm2.Type) {
            case 2: 
            case 5: 
            case 6: {
                day day2 = (day)this.acg.getMessageDelegator().a(23304, this.acg.getGUID(), bvd.cXx);
                day2.elo = sFGUID2;
                day2.elp = sFGUID;
                this.acg.getMessageDelegator().w(day2);
                break;
            }
            default: {
                dkh.c(5, "SFEventManagerResource", "checkEffectEvent() Unknown eventtype provided: '" + fsm2.getName() + "'");
                return;
            }
        }
    }
}

