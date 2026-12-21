// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;

public class dkx
extends bxz {
    private SFAttributeTypes$AttributeBlockingTypes cxo = null;

    public SFAttributeTypes$AttributeBlockingTypes OW() {
        return this.cxo;
    }

    public void a(SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        assert (sFAttributeTypes$AttributeBlockingTypes != null);
        this.cxo = sFAttributeTypes$AttributeBlockingTypes;
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        dkx dkx2 = (dkx)igd2;
        dkx2.a(this.cxo);
    }
}

