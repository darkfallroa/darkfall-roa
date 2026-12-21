// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dou
extends cgf
implements cgj {
    private dpv Camera = null;
    private Map xwe = null;
    private SFVector3 xwf = new SFVector3(0.5f, 1.0f, 0.5f);
    private float xwg = 50.0f;

    public dou() {
        this.xwe = ner.rzk();
    }

    public void aaa(SFVector3 sFVector3, float f, float f2, SFGUID sFGUID, double d) {
    }

    public void aaa(SFVector3 sFVector3, float f, float f2, SFSpecialEffect sFSpecialEffect) {
        this.aaa(sFVector3, f, f2, sFSpecialEffect.getGUID(), sFSpecialEffect.getDuration());
    }

    public void aab(SFVector3 sFVector3, float f, float f2, SFGUID sFGUID, double d) {
        if (!SFDarkfallConfig.dep.isGM()) {
            float f3;
            if (this.Camera == null) {
                return;
            }
            dpu dpu2 = null;
            if (!this.xwe.containsKey(sFGUID)) {
                this.aaa(sFVector3, f, f2, sFGUID, d);
                return;
            }
            dpu2 = (dpu)this.xwe.get(sFGUID);
            assert (dpu2 != null);
            SFVector3 sFVector32 = new SFVector3(this.Camera.getPosition());
            sFVector32.subtract(sFVector3);
            float f4 = sFVector32.length();
            if (Math.abs(f4) > f2) {
                return;
            }
            float f5 = f4 / f2;
            f5 = (1.0f - f5) * f;
            SFVector3 sFVector33 = new SFVector3(this.xwf);
            sFVector33.multiply(f5);
            dpu2.afp(sFVector33);
            if (d == -2.0) {
                f3 = f5;
                if (f3 <= 0.0f) {
                    f3 = 0.05f;
                }
                dpu2.setDuration(f3);
            } else {
                dpu2.setDuration((float)d);
            }
            f3 = f5 * this.xwg;
            if (f3 <= 0.0f) {
                f3 = 0.05f;
            }
            dpu2.ajr(f3);
        }
    }

    public void aab(SFVector3 sFVector3, float f, float f2, SFSpecialEffect sFSpecialEffect) {
        this.aab(sFVector3, f, f2, sFSpecialEffect.getGUID(), sFSpecialEffect.getDuration());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!SFDarkfallConfig.dep.isGM()) {
            this.abq(sFGameTime);
        }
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

    public void abq(SFGameTime sFGameTime) {
        if (this.Camera == null) {
            return;
        }
        Iterator iterator = this.xwe.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            dpu dpu2 = (dpu)entry.getValue();
            if (!dpu2.jhe()) {
                dpu2.aoa((float)sFGameTime.TotalTime);
            }
            if (dpu2.jhd() < (float)sFGameTime.TotalTime) {
                iterator.remove();
                continue;
            }
            SFVector3 sFVector3 = dpu2.abc((float)sFGameTime.TotalTime, (float)sFGameTime.FrameTime);
            this.Camera.afu(sFVector3);
        }
    }

    public dpv jcs() {
        return this.Camera;
    }

    public void aaa(dpv dpv2) {
        this.Camera = dpv2;
    }

    public SFVector3 getCameraPosition() {
        return this.Camera.getPosition();
    }

    public SFVector3 getCameraReadOnlyPosition() {
        return this.Camera.jhy();
    }

    public SFVector3 getCameraDirection() {
        return new SFVector3(this.Camera.jho());
    }

    public SFVector3 getCameraDirectionReadOnly() {
        return this.Camera.jho();
    }
}

