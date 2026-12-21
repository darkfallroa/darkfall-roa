// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bsm
extends bsh {
    public bsm(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
    }

    @Override
    protected void aad(bse bse2) {
        assert (bse2 != null);
        super.aad(bse2);
        if (bse2.hjk.equals(net.boys)) {
            return;
        }
        this.aaa(bse2.hjk, bse2);
    }

    @Override
    protected void aaa(SFGUID sFGUID, bse bse2) {
        assert (bse2 != null);
        fme fme2 = (fme)this.msw.getMessageDelegator().aap(12548, this.msw.getGUID(), sFGUID);
        fme2.ahsd = bse2;
        fme2.Position = this.msw.gdz() != null ? this.msw.gdz().gav() : new SFVector3(SFDarkfallConstants.alk);
        this.msw.getMessageDelegator().abd(fme2);
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            this.aab(bsc2);
        }
    }

    private void aab(bsc bsc2) {
        if (bsc2.hjk == null) {
            nhv.aav(5, "SFEventManagerResource", "checkEffectEvent() CauseObjectGUID is null.");
            return;
        }
        if (!(this.msw instanceof cyl || this.msw instanceof cyr || this.msw instanceof cyg || this.msw instanceof cyn)) {
            nhv.aav(5, "SFEventManagerResource", "checkEffectEvent() Resource '" + this.msw.gwa() + "' is invalid.");
            return;
        }
        assert (this.msw instanceof cys);
        cys cys2 = (cys)this.msw;
        if (cys2.htl() == null) {
            nhv.aav(5, "SFEventManagerResource", "checkEffectEvent() FaunaObjectServerLockedGUID is null.");
            return;
        }
        SFGUID sFGUID = net.bmt(bsc2.hjk);
        SFGUID sFGUID2 = net.bmt(cys2.htl());
        if (!SFDarkfallConfig.sah() && sFGUID2.equals(sFGUID)) {
            nhv.aav(5, "SFEventManagerResource", "checkEffectEvent() OwnerGUID equals CauseObjectGUID.");
            return;
        }
        switch (bsc2.Type) {
            case 2: 
            case 5: 
            case 6: 
            case 17: {
                int n = -1;
                if (this.msw.gdz() != null) {
                    SFGamelogicInfo.ajq(this.msw.gdz().gav()).ordinal();
                }
                emk emk2 = (emk)this.msw.getMessageDelegator().aap(23304, this.msw.getGUID(), net.bpcj);
                emk2.afoy = sFGUID2;
                emk2.afoo = sFGUID;
                emk2.afnz = n;
                this.msw.getMessageDelegator().abd(emk2);
                break;
            }
            default: {
                nhv.aav(5, "SFEventManagerResource", "checkEffectEvent() Unknown eventtype provided: '" + bsc2.exw() + "'");
                return;
            }
        }
    }
}

