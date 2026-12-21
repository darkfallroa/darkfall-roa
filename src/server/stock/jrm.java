// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject$RepresentationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jrm
extends izh {
    private SFSphereShapeRepresentationObject$RepresentationTypes jOz = SFSphereShapeRepresentationObject$RepresentationTypes.NORMAL;
    private float Radius = 10.0f;
    private SFGUID jOA;
    private boolean jOB = false;

    public jrm() {
        switch (this.jOz) {
            case NORMAL: {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_arrows01.xml";
                break;
            }
            case CITY_SPHERE: {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_clan_city_marker_01.xml";
            }
        }
        this.ObjectType = 106;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bTN();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.jOB) {
            this.bTN();
            this.jOB = false;
        }
    }

    @Override
    protected void a(bdj bdj2) {
        super.a(bdj2);
        this.bTN();
    }

    @Override
    protected void a(dit dit2) {
        super.a(dit2);
        this.bTN();
    }

    private void bTN() {
        if (this.jOA != null) {
            this.bTO();
        }
        this.jOA = this.MessageDelegator.DT();
        cnp cnp2 = new cnp();
        cnp2.setGUID(this.jOA);
        cnp2.lV(1);
        cnp2.setScale(1.0f);
        cnp2.setWidth(0.0f);
        cnp2.bT(0.0f);
        cnp2.bU(0.0f);
        cnp2.setRadius(this.Radius);
        cnp2.bS(0.0f);
        cnp2.gD(0);
        cnp2.gC(0);
        cnp2.gA(20);
        cnp2.gB(20);
        cnp2.setPosition(new SFVector3(this.Position));
        cnp2.setRotation(new jei(this.Rotation));
        this.MessageDelegator.a(cnp2);
    }

    private void bTO() {
        if (this.jOA != null) {
            this.MessageDelegator.bv(this.jOA);
            this.jOA = null;
        }
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
        this.jOB = true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bTO();
    }
}

