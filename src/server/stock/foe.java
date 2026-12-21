// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class foe
extends izh {
    private float gka = 100.0f;
    private jrm efh;

    public foe() {
        this.ObjectType = 120;
    }

    @Override
    public void initialize() {
        jtz jtz2 = new jtz(hip.igT + "xml/" + this.ObjectDescriptionFilename);
        rq rq2 = new rq();
        String string = rq2.s(jtz2);
        assert (string != null) : "ResourceName is null for GuardTower = " + this.ObjectDescriptionFilename;
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0) : "ResourceName [" + string + "] is invalid for GuardTower = " + this.ObjectDescriptionFilename;
        dkh.c(0, this.getClass().getSimpleName(), "initialize() : ResourceName = " + string + ", ResType = " + n2);
        elt elt2 = (elt)hsj.bwB().get(n2);
        assert (elt2 != null) : "SFAIGuardTowerInfo is null for GuardTower = " + this.ObjectDescriptionFilename;
        this.gka = elt2.getRadius();
        super.initialize();
        if (act.ahB) {
            this.alb();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (act.ahB) {
            if (this.efh != null) {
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
        this.efh.setRadius(this.gka);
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
}

