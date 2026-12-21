// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public abstract class cvl
extends SFPhysicalObject
implements cgj {
    protected SFAIGuardTowerInfo icz = null;
    protected bbl qvu = null;

    public cvl(boolean bl) {
        super(bl);
    }

    @Override
    public void gwm() {
        super.gwm();
        SFAIGuardTowerInfo sFAIGuardTowerInfo = (SFAIGuardTowerInfo)SFGamelogicInfo.sdv().get(new Integer(this.getResourceType()));
        if (sFAIGuardTowerInfo == null) {
            assert (false);
            return;
        }
        this.aaa(sFAIGuardTowerInfo);
        bbl bbl2 = (bbl)SFGamelogicInfo.sdp().get(this.getResourceType());
        if (bbl2 == null) {
            assert (false);
            return;
        }
        this.aaa(bbl2);
    }

    public SFAIGuardTowerInfo hii() {
        return this.icz;
    }

    public void aaa(SFAIGuardTowerInfo sFAIGuardTowerInfo) {
        this.icz = sFAIGuardTowerInfo;
    }

    public bbl gwy() {
        return this.qvu;
    }

    public void aaa(bbl bbl2) {
        this.qvu = bbl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

