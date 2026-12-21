// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class hsl
extends idi {
    public SFVector3 Position;

    public hsl(SFVector3 sFVector3, float f2) {
        super(f2);
        this.Position = sFVector3;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cp(this.Position);
    }

    public final void ci(SFVector3 sFVector3) {
        if (this.ab == null) {
            dkh.c(5, "SFEngineAOI", "modifyStaticPosition(): " + this.getGUID() + ": No sensor GUID");
            return;
        }
        if (this.Position == null) {
            dkh.c(5, "SFEngineAOI", "modifyStaticPosition(): " + this.getGUID() + ": Current position == null");
            return;
        }
        if (sFVector3 == null) {
            dkh.c(5, "SFEngineAOI", "modifyStaticPosition(): " + this.getGUID() + ": New position == null");
            return;
        }
        if (this.Position.equalsEpsilon(sFVector3)) {
            return;
        }
        this.Position = sFVector3;
        jlc jlc2 = (jlc)this.MessageDelegator.ef(541);
        jlc2.i(this.GUID);
        jlc2.mP(false);
        jlc2.ey(false);
        jlc2.b(false);
        jlc2.c(false);
        jlc2.a(this.ab);
        jlc2.c(true);
        jlc2.gmY = this.Position;
        this.MessageDelegator.a(jlc2);
    }
}

