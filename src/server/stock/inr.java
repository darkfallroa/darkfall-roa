// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class inr {
    private cuj bB = new cuj();
    private aex cKx = new aex();
    private lkf cKy = null;

    public inr(lkf lkf2) {
        this.cKy = lkf2;
    }

    public Element a(Document document, igd igd2) {
        dkh.c(0, "SFModifierWriter", "createSFModifierElement() Creating element for modifier " + igd2);
        Element element = document.createElement("SFModifier");
        if (igd2 instanceof cfs) {
            element.appendChild(this.bB.a(document, "SFBooleanAttributeModifier", "SFModifierClassName"));
            this.a(document, (cfs)igd2, element);
            return element;
        }
        if (igd2 instanceof dsr) {
            element.appendChild(this.bB.a(document, "SFFloatAttributeModifier", "SFModifierClassName"));
            this.a(document, (dsr)igd2, element);
            return element;
        }
        dkh.c(5, "SFModifierWriter", "createSFModifierElement() Unhandled modifierclass: " + igd2.getClass().getName());
        assert (false);
        return null;
    }

    private void a(Document document, igd igd2, Element element) {
        element.appendChild(this.bB.c(document, igd2.bDC()));
        element.appendChild(this.bB.a(document, igd2.bDA()));
        element.appendChild(this.e(document, igd2.We()));
        element.appendChild(this.f(document, igd2.aaB()));
        element.appendChild(this.bB.c(document, igd2.bDB(), "SFNumberOfTicks"));
        if (igd2.bDC() != null) {
            element.appendChild(this.bB.b(document, igd2.bDC(), "SFCauseObjectGUID"));
            element.appendChild(this.cKy.d(document, igd2.bDE(), "SFCauseSkillName"));
            element.appendChild(this.bB.c(document, igd2.BO(), "SFSessionID"));
        }
    }

    private void a(Document document, bxz bxz2, Element element) {
        this.a(document, (igd)bxz2, element);
        element.appendChild(this.cKx.a(document, bxz2.DY()));
    }

    private void a(Document document, cfs cfs2, Element element) {
        this.a(document, (bxz)cfs2, element);
        element.appendChild(this.bB.a(document, cfs2.adh(), "SFModifierValue"));
    }

    private void a(Document document, dsr dsr2, Element element) {
        this.a(document, (bxz)dsr2, element);
        element.appendChild(this.bB.a(document, dsr2.aue(), "SFModifierValue"));
        element.appendChild(this.bB.a(document, dsr2.auf(), "SFTickIncrease"));
    }

    public Element e(Document document, int n2) {
        return this.bB.a(document, iwi.Ee(n2), "SFModifierLayerName");
    }

    public Element f(Document document, int n2) {
        boolean bl2 = (n2 & 1) > 0;
        boolean bl3 = (n2 & 4) > 0;
        Element element = document.createElement("SFModifierConfigType");
        element.appendChild(this.bB.a(document, bl2, "SFConvertToPermanentModification"));
        element.appendChild(this.bB.a(document, bl3, "SFTickToChangeValue"));
        return element;
    }
}

