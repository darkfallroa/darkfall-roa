// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFAIGenericPhysicalObjectAnimator {
    private final double jaw;
    private SFVector3 jax;
    private final double jay;
    private SFVector3 jaz;
    private SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState irz;
    private final bfu jba = bfu.dlj();
    private final float jbb;
    private final float jbc;
    private final int jbd;
    private double jbe = 0.1;
    private nir jbf;
    private nir jbg;

    public SFAIGenericPhysicalObjectAnimator(int n, double d, double d2, float f, float f2) {
        this.jbd = n;
        this.jaw = d;
        this.jay = d2;
        this.jbc = f;
        this.jbb = f2;
        this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
    }

    public boolean dle() {
        if (this.irz != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE) {
            return false;
        }
        this.aaa(this.jax, this.jaz, this.jbg, this.jbf, this.jaw);
        this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD;
        return true;
    }

    public double getDuration() {
        return this.jaw;
    }

    public SFVector3 dlf() {
        return this.jax;
    }

    public double dlg() {
        return this.jay;
    }

    public boolean dlh() {
        if (this.irz != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD) {
            return false;
        }
        this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
        return true;
    }

    public boolean acj(SFVector3 sFVector3) {
        return this.aad(sFVector3, false);
    }

    public boolean aad(SFVector3 sFVector3, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.irz != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING) {
            return false;
        }
        if (!this.jba.aso(this.jbd)) {
            return false;
        }
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.y += this.jbc;
        SFVector3 sFVector33 = sFVector3.createCopy();
        sFVector33.y += this.jbb;
        nir nir2 = null;
        nir2 = !bl ? new nir(0.0f, SFAIConstants.dkw() * (float)Math.PI, 0.0f) : new nir(0.0f, 0.0f, 0.0f);
        this.aaa(sFVector32, sFVector33, nir2, nir2, this.jaw);
        return true;
    }

    public void ack(double d) {
        this.jbe = d;
    }

    public void aaa(SFVector3 sFVector3, SFVector3 sFVector32, nir nir2, nir nir3, double d) {
        if (sFVector3 == null) {
            return;
        }
        if (sFVector32 == null) {
            return;
        }
        if (nir2 == null) {
            return;
        }
        if (nir3 == null) {
            return;
        }
        SFGUID sFGUID = this.jba.asn(this.jbd);
        if (sFGUID == null) {
            return;
        }
        this.irz = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE;
        this.jaz = sFVector3;
        this.jax = sFVector32;
        this.jbf = nir2;
        this.jbg = nir3;
        gdl gdl2 = (gdl)this.jba.getMessageDelegator().aap(1038, this.jba.getGUID(), sFGUID);
        gdl2.StartTime = this.jba.getMessageDelegator().fcs().TotalTime + this.jbe;
        gdl2.Duration = d;
        gdl2.StartPosition = this.jaz;
        gdl2.EndPosition = this.jax;
        gdl2.aivs = this.jbf;
        gdl2.aivt = this.jbg;
        this.jba.getMessageDelegator().abd(gdl2);
    }
}

