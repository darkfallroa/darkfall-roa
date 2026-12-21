// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dwv
extends duw {
    private String aacc;
    private SFSphereShapeRepresentationObject ayv;
    private float aacd = 100.0f;
    private boolean aaav;

    public dwv() {
        this.ObjectType = 53;
        this.ObjectDescriptionFilename = "gizmos\\gizmo_spawnpoint_01.xml";
    }

    @Override
    public void initialize() {
        super.initialize();
        if (SFWorldbuilderGlobals.bvyu) {
            this.jyl();
        }
    }

    public String jzk() {
        return this.aacc;
    }

    public void asp(String string) {
        this.aacc = string;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (SFWorldbuilderGlobals.bvyu) {
            if (this.ayv != null) {
                if (this.aaav) {
                    this.jyk();
                    this.jyl();
                    this.aaav = false;
                }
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

    public void jym() {
        this.aaav = true;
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
        this.ayv.setRadius(this.aacd);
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

    public float jzl() {
        return this.aacd;
    }

    public void arg(float f) {
        this.aacd = f;
    }
}

