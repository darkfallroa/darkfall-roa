// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lxt {
    private lrs bhqy = new lrs();
    private lxr bhso = new lxr();
    private lzf bilj = null;

    public lxt(lzf lzf2) {
        this.bilj = lzf2;
    }

    public Element aaa(Document document, baa baa2) {
        nhv.aav(0, "SFModifierWriter", "createSFModifierElement() Creating element for modifier " + String.valueOf(baa2));
        Element element = document.createElement("SFModifier");
        if (baa2 instanceof azy) {
            element.appendChild(this.bhqy.aaa(document, "SFBooleanAttributeModifier", "SFModifierClassName"));
            this.aaa(document, (azy)baa2, element);
            return element;
        }
        if (baa2 instanceof azz) {
            element.appendChild(this.bhqy.aaa(document, "SFFloatAttributeModifier", "SFModifierClassName"));
            this.aaa(document, (azz)baa2, element);
            return element;
        }
        nhv.aav(5, "SFModifierWriter", "createSFModifierElement() Unhandled modifierclass: " + baa2.getClass().getName());
        assert (false);
        return null;
    }

    private void aaa(Document document, baa baa2, Element element) {
        element.appendChild(this.bhqy.aac(document, baa2.cip()));
        element.appendChild(this.bhqy.aaa(document, baa2.cil()));
        element.appendChild(this.aac(document, baa2.cim()));
        element.appendChild(this.aad(document, baa2.cin()));
        element.appendChild(this.bhqy.aaa(document, baa2.cio(), "SFNumberOfTicks"));
        if (baa2.cip() != null) {
            element.appendChild(this.bhqy.aab(document, baa2.cip(), "SFCauseObjectGUID"));
            element.appendChild(this.bilj.aad(document, baa2.cir(), "SFCauseSkillName"));
            element.appendChild(this.bhqy.aaa(document, baa2.ciu(), "SFSessionID"));
        }
    }

    private void aaa(Document document, azx azx2, Element element) {
        this.aaa(document, (baa)azx2, element);
        element.appendChild(this.bhso.aab(document, azx2.cif()));
    }

    private void aaa(Document document, azy azy2, Element element) {
        this.aaa(document, (azx)azy2, element);
        element.appendChild(this.bhqy.aaa(document, azy2.cig(), "SFModifierValue"));
    }

    private void aaa(Document document, azz azz2, Element element) {
        this.aaa(document, (azx)azz2, element);
        element.appendChild(this.bhqy.aaa(document, azz2.cih(), "SFModifierValue"));
        element.appendChild(this.bhqy.aaa(document, azz2.cii(), "SFTickIncrease"));
    }

    public Element aac(Document document, int n) {
        return this.bhqy.aaa(document, bac.apg(n), "SFModifierLayerName");
    }

    public Element aad(Document document, int n) {
        boolean bl = (n & 1) > 0;
        boolean bl2 = (n & 4) > 0;
        Element element = document.createElement("SFModifierConfigType");
        element.appendChild(this.bhqy.aaa(document, bl, "SFConvertToPermanentModification"));
        element.appendChild(this.bhqy.aaa(document, bl2, "SFTickToChangeValue"));
        return element;
    }
}

