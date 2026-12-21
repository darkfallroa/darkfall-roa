// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;

public class azw
extends azx {
    private SFAttributeTypes$AttributeBlockingTypes cyg = null;

    public SFAttributeTypes$AttributeBlockingTypes apk() {
        return this.cyg;
    }

    public void aaa(SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        assert (sFAttributeTypes$AttributeBlockingTypes != null);
        this.cyg = sFAttributeTypes$AttributeBlockingTypes;
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        azw azw2 = (azw)baa2;
        azw2.aaa(this.cyg);
    }
}

