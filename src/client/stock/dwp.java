// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dwp
extends duw {
    private float aaat = 100.0f;
    private SFSphereShapeRepresentationObject ayv;

    public dwp() {
        this.ObjectType = 120;
    }

    @Override
    public void initialize() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/" + this.ObjectDescriptionFilename);
        lul lul2 = new lul();
        String string = lul2.aay(lqo2);
        assert (string != null) : "ResourceName is null for GuardTower = " + this.ObjectDescriptionFilename;
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0) : "ResourceName [" + string + "] is invalid for GuardTower = " + this.ObjectDescriptionFilename;
        nhv.aav(0, this.getClass().getSimpleName(), "initialize() : ResourceName = " + string + ", ResType = " + n);
        SFAIGuardTowerInfo sFAIGuardTowerInfo = (SFAIGuardTowerInfo)SFGamelogicInfo.sdv().get(n);
        assert (sFAIGuardTowerInfo != null) : "SFAIGuardTowerInfo is null for GuardTower = " + this.ObjectDescriptionFilename;
        this.aaat = sFAIGuardTowerInfo.getRadius();
        super.initialize();
        if (SFWorldbuilderGlobals.bvyu) {
            this.jyl();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (SFWorldbuilderGlobals.bvyu) {
            if (this.ayv != null) {
                return;
            }
            this.jyl();
        } else {
            if (this.ayv == null) {
                return;
            }
            this.jyk();
        }
    }

    private void jyk() {
        if (this.ayv == null) {
            return;
        }
        this.MessageDelegator.aoi(this.ayv.getGUID());
        this.ayv = null;
    }

    private void jyl() {
        if (this.ayv != null) {
            return;
        }
        this.ayv = new SFSphereShapeRepresentationObject();
        this.ayv.setGUID(this.MessageDelegator.kbu());
        this.ayv.setPosition(this.Position);
        this.ayv.setObjectType(22);
        this.ayv.setRadius(this.aaat);
        this.ayv.aab(new SFVector3());
        this.MessageDelegator.aaa(this.ayv);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.ayv != null) {
            this.ayv.setPosition(this.Position);
            this.ayv.ati(true);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.jyk();
    }
}

