// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwp
extends izh {
    private String efg;
    private jrm efh;
    private float efi = 100.0f;
    private boolean efj;

    public cwp() {
        this.ObjectType = 53;
        this.ObjectDescriptionFilename = "gizmos\\gizmo_spawnpoint_01.xml";
    }

    @Override
    public void initialize() {
        super.initialize();
        if (act.ahB) {
            this.alb();
        }
    }

    public String akY() {
        return this.efg;
    }

    public void gf(String string) {
        this.efg = string;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (act.ahB) {
            if (this.efh != null) {
                if (this.efj) {
                    this.ala();
                    this.alb();
                    this.efj = false;
                }
                return;
            }
            this.alb();
        } else {
            if (this.efh == null) {
                return;
            }
            this.ala();
        }
    }

    public void akZ() {
        this.efj = true;
    }

    private void ala() {
        if (this.efh == null) {
            return;
        }
        this.MessageDelegator.bv(this.efh.getGUID());
        this.efh = null;
    }

    private void alb() {
        if (this.efh != null) {
            return;
        }
        this.efh = new jrm();
        this.efh.setGUID(this.MessageDelegator.DT());
        this.efh.setPosition(this.Position);
        this.efh.setObjectType(22);
        this.efh.setRadius(this.efi);
        this.efh.x(new SFVector3());
        this.MessageDelegator.a(this.efh);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.efh != null) {
            this.efh.setPosition(this.Position);
            this.efh.mM(true);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.ala();
    }

    public float alc() {
        return this.efi;
    }

    public void en(float f2) {
        this.efi = f2;
    }
}

