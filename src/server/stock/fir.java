// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class fir
extends izh {
    private kzr geb = null;
    private boolean gec = false;

    public fir(kzr kzr2) {
        this.geb = kzr2;
        this.ObjectType = 142;
    }

    @Override
    public void initialize() {
        if (!hip.iep) {
            dkh.c(5, this.getClass().getName(), "initialize() : road control point objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_road_marker_01.xml";
        this.Rotation = new jei();
        super.initialize();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 516) {
            dit dit2 = (dit)sFResponseBase;
            this.Position = dit2.getPosition();
            this.geb.ciS();
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.GS(16);
            kef2.eq(this.ckF);
            kef2.a(this.getGUID());
            kef2.i(this.getGUID());
            kef2.ey(false);
            kef2.mP(true);
            this.MessageDelegator.a(kef2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ckF != null && !this.gec) {
            this.gec = true;
            kef kef2 = (kef)this.MessageDelegator.ef(517);
            kef2.b(false);
            kef2.mN(false);
            kef2.mP(true);
            kef2.ey(false);
            kef2.a(this.getGUID());
            kef2.i(this.getGUID());
            kef2.eq(this.ckF);
            kef2.GU(1);
            kef2.GV(1);
            kef2.GS(1);
            kef2.GT(3);
            kef2.ep(50);
            this.MessageDelegator.a(kef2);
        }
    }
}

