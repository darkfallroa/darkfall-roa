// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.structure.SFStructureModifierScope;

public class hjo {
    private SFStructureModifierScope imr;
    private int AttributeType;
    private float ake;

    private hjo() {
    }

    public hjo(SFStructureModifierScope sFStructureModifierScope, String string, float f2) {
        this.a(sFStructureModifierScope);
        this.setAttributeType(string);
        this.setValue(f2);
    }

    public int DY() {
        return this.AttributeType;
    }

    public void setAttributeType(String string) {
        this.AttributeType = nc.ai(string);
        assert (this.AttributeType >= 0);
    }

    public SFStructureModifierScope brm() {
        return this.imr;
    }

    public void a(SFStructureModifierScope sFStructureModifierScope) {
        this.imr = sFStructureModifierScope;
    }

    public float getValue() {
        return this.ake;
    }

    public void setValue(float f2) {
        this.ake = f2;
    }

    public boolean brn() {
        return this.AttributeType == 9824;
    }

    public boolean bro() {
        return this.imr == SFStructureModifierScope.GlobalPlayerScope;
    }
}

