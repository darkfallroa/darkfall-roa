// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cgq
extends esw
implements lct {
    private gqz Camera = null;
    private Map dDD = null;
    private SFVector3 dDE = new SFVector3(0.5f, 1.0f, 0.5f);
    private float dDF = 50.0f;

    public cgq() {
        this.dDD = kvs.cgz();
    }

    public void a(SFVector3 sFVector3, float f2, float f3, SFGUID sFGUID, double d2) {
        float f4;
        if (this.Camera == null) {
            return;
        }
        SFVector3 sFVector32 = new SFVector3(this.Camera.getPosition());
        sFVector32.subtract(sFVector3);
        float f5 = sFVector32.length();
        if (Math.abs(f5) > f3) {
            return;
        }
        float f6 = f5 / f3;
        f6 = (1.0f - f6) * f2;
        SFVector3 sFVector33 = new SFVector3(this.dDE);
        sFVector33.multiply(f6);
        ebi ebi2 = new ebi();
        ebi2.aC(sFVector33);
        if (d2 == -2.0) {
            f4 = f6;
            if (f6 <= 0.0f) {
                f4 = 0.05f;
            }
            ebi2.setDuration(f4);
        } else {
            ebi2.setDuration((float)d2);
        }
        f4 = f6 * this.dDF;
        if (f4 <= 0.0f) {
            f4 = 0.05f;
        }
        ebi2.ft(f4);
        this.dDD.put(sFGUID, ebi2);
    }

    public void a(SFVector3 sFVector3, float f2, float f3, SFSpecialEffect sFSpecialEffect) {
        this.a(sFVector3, f2, f3, sFSpecialEffect.getGUID(), sFSpecialEffect.getDuration());
    }

    public void b(SFVector3 sFVector3, float f2, float f3, SFGUID sFGUID, double d2) {
        float f4;
        if (this.Camera == null) {
            return;
        }
        ebi ebi2 = null;
        if (!this.dDD.containsKey(sFGUID)) {
            this.a(sFVector3, f2, f3, sFGUID, d2);
            return;
        }
        ebi2 = (ebi)this.dDD.get(sFGUID);
        assert (ebi2 != null);
        SFVector3 sFVector32 = new SFVector3(this.Camera.getPosition());
        sFVector32.subtract(sFVector3);
        float f5 = sFVector32.length();
        if (Math.abs(f5) > f3) {
            return;
        }
        float f6 = f5 / f3;
        f6 = (1.0f - f6) * f2;
        SFVector3 sFVector33 = new SFVector3(this.dDE);
        sFVector33.multiply(f6);
        ebi2.aC(sFVector33);
        if (d2 == -2.0) {
            f4 = f6;
            if (f4 <= 0.0f) {
                f4 = 0.05f;
            }
            ebi2.setDuration(f4);
        } else {
            ebi2.setDuration((float)d2);
        }
        f4 = f6 * this.dDF;
        if (f4 <= 0.0f) {
            f4 = 0.05f;
        }
        ebi2.ft(f4);
    }

    public void b(SFVector3 sFVector3, float f2, float f3, SFSpecialEffect sFSpecialEffect) {
        this.b(sFVector3, f2, f3, sFSpecialEffect.getGUID(), sFSpecialEffect.getDuration());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.w(sFGameTime);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
    }

    public void w(SFGameTime sFGameTime) {
        if (this.Camera == null) {
            return;
        }
        Iterator iterator = this.dDD.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            ebi ebi2 = (ebi)entry.getValue();
            if (!ebi2.isStarted()) {
                ebi2.fs((float)sFGameTime.TotalTime);
            }
            if (ebi2.azP() < (float)sFGameTime.TotalTime) {
                iterator.remove();
                continue;
            }
            SFVector3 sFVector3 = ebi2.m((float)sFGameTime.TotalTime, (float)sFGameTime.FrameTime);
            this.Camera.bO(sFVector3);
        }
    }

    public gqz adP() {
        return this.Camera;
    }

    public void a(gqz gqz2) {
        this.Camera = gqz2;
    }

    public SFVector3 getCameraPosition() {
        return this.Camera.getPosition();
    }

    public SFVector3 getCameraReadOnlyPosition() {
        return this.Camera.biy();
    }

    public SFVector3 getCameraDirection() {
        return new SFVector3(this.Camera.am());
    }

    public SFVector3 getCameraDirectionReadOnly() {
        return this.Camera.am();
    }
}

