// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.TreeSet;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class SFSpecialEffectPropOverlay
extends SFSpecialEffect {
    private String Props = "";
    private String OverlaySuffix = "";
    private float Radius = 100.0f;
    private boolean Shown = false;
    private boolean cdwa = false;

    SFSpecialEffectPropOverlay() {
        this.EffectClassType = 108;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.Shown = false;
        this.cdwa = false;
        if (this.ServerObject || !SFDarkfallConfig.sag()) {
            return;
        }
        this.pzv();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.cdwa) {
            this.pzv();
        }
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.cdwa = false;
        if (this.Shown) {
            rio.afb(this);
            this.Shown = false;
        }
    }

    private void pzv() {
        SFVector3 sFVector3 = this.getTargetPosition();
        if (sFVector3 == null) {
            sFVector3 = this.getSourcePosition();
        }
        if (sFVector3 == null) {
            this.cdwa = true;
            return;
        }
        this.cdwa = false;
        TreeSet<String> treeSet = new TreeSet<String>();
        if (this.Props != null) {
            for (String string : this.Props.split(",")) {
                if (string.trim().isEmpty()) continue;
                treeSet.add(string.trim());
            }
        }
        if (treeSet.isEmpty() || this.OverlaySuffix == null || this.OverlaySuffix.trim().isEmpty()) {
            nhv.aav(5, "SFSpecialEffectPropOverlay", "show() '" + this.getSpecialEffectName() + "' names no Props or no OverlaySuffix");
            return;
        }
        rio.aaa(this, treeSet, this.OverlaySuffix.trim(), new SFVector3(sFVector3), this.Radius);
        this.Shown = true;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Props = "";
        this.OverlaySuffix = "";
        this.Radius = 100.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectPropOverlay sFSpecialEffectPropOverlay = (SFSpecialEffectPropOverlay)sFSpecialEffect;
        sFSpecialEffectPropOverlay.Props = this.Props;
        sFSpecialEffectPropOverlay.OverlaySuffix = this.OverlaySuffix;
        sFSpecialEffectPropOverlay.Radius = this.Radius;
        sFSpecialEffectPropOverlay.Shown = false;
        sFSpecialEffectPropOverlay.cdwa = false;
    }

    public String getProps() {
        return this.Props;
    }

    public void setProps(String string) {
        this.Props = string;
    }

    public String getOverlaySuffix() {
        return this.OverlaySuffix;
    }

    public void setOverlaySuffix(String string) {
        this.OverlaySuffix = string;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }
}

