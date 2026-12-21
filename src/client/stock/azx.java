// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public abstract class azx
extends baa {
    private int AttributeType = 0;

    public final int cif() {
        return this.AttributeType;
    }

    public final void aot(int n) {
        this.AttributeType = n;
    }

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        azx azx2 = (azx)baa2;
        azx2.aot(this.AttributeType);
    }
}

