// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lgy {
    private cuj bB = new cuj();
    private aex cKx = new aex();
    private lkf cKy = null;

    public lgy(lkf lkf2) {
        this.cKy = lkf2;
    }

    public Element a(Document document, lfn lfn2) {
        Element element = document.createElement("SFConstraint");
        this.a(document, lfn2, element);
        return element;
    }

    public Element b(Document document, lfn lfn2) {
        Element element = document.createElement("SFBreakableConstraint");
        this.a(document, lfn2, element);
        return element;
    }

    private void a(Document document, lfn lfn2, Element element) {
        element.appendChild(this.bB.a(document, lfn2.ckS().name(), "SFConstraintName"));
        switch (lfn2.ckS()) {
            case ATTRIBUTE_VALUE_CONSTRAINT: {
                this.a(document, (kmj)lfn2, element);
                break;
            }
            case ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT: {
                this.a(document, (gwp)lfn2, element);
                break;
            }
            case DISTANCE_TO_POSITION_CONSTRAINT: {
                this.a(document, (iwm)lfn2, element);
                break;
            }
            case DISTANCE_TO_INITIAL_POSITION_CONSTRAINT: {
                this.a(document, (gkh)lfn2, element);
                break;
            }
            case EFFECT_EVENT_CONSTRAINT: {
                this.a(document, (eyi)lfn2, element);
                break;
            }
            case EVENT_CONSTRAINT: {
                this.a(document, (bty)lfn2, element);
                break;
            }
            case INVENTORY_ITEM_CONSTRAINT: {
                this.a(document, (hjt)lfn2, element);
                break;
            }
            case PERFORMING_TIMER_CONSTRAINT: {
                this.a(document, (hec)lfn2, element);
                break;
            }
            case RESOURCE_FUNCTION_QUANTITY_CONSTRAINT: {
                this.a(document, (hpt)lfn2, element);
                break;
            }
            case RESOURCE_QUANTITY_CONSTRAINT: {
                this.a(document, (fx)lfn2, element);
                break;
            }
            case SKILL_LEVEL_VALUE_CONSTRAINT: {
                this.a(document, (eag)lfn2, element);
                break;
            }
            case SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT: {
                this.a(document, (erf)lfn2, element);
                break;
            }
            case SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT: {
                this.a(document, (div)lfn2, element);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void b(Document document, lfn lfn2, Element element) {
        element.appendChild(this.bB.a(document, lfn2.ckU(), "SFInvertCheck"));
    }

    private void a(Document document, bpe bpe2, Element element) {
        this.b(document, bpe2, element);
        element.appendChild(this.cKx.a(document, bpe2.DY()));
        element.appendChild(this.g(document, bpe2.m()));
    }

    private void a(Document document, gwp gwp2, Element element) {
        this.a(document, (bpe)gwp2, element);
        element.appendChild(this.bB.a(document, gwp2.aHw(), "SFGeneralSkillFunction"));
        element.appendChild(this.bB.a(document, gwp2.aqi(), "SFSkillFunctionName"));
    }

    private void a(Document document, kmj kmj2, Element element) {
        this.a(document, (bpe)kmj2, element);
        element.appendChild(this.bB.a(document, kmj2.ayp(), "SFLimitValue"));
    }

    private void a(Document document, gee gee2, Element element) {
        this.b(document, gee2, element);
        element.appendChild(this.bB.a(document, gee2.getMaxDistance(), "SFMaxDistance"));
        element.appendChild(this.bB.a(document, gee2.getMinDistance(), "SFMinDistance"));
    }

    private void a(Document document, iwm iwm2, Element element) {
        this.a(document, (gee)iwm2, element);
    }

    private void a(Document document, gkh gkh2, Element element) {
        this.a(document, (gee)gkh2, element);
    }

    private void a(Document document, eyi eyi2, Element element) {
        this.a(document, (bty)eyi2, element);
        element.appendChild(this.bB.a(document, eyi2.getEffectName(), "SFEffectName"));
        element.appendChild(this.g(document, eyi2.m()));
        element.appendChild(this.bB.a(document, eyi2.OQ(), "SFMagnitude"));
    }

    private void a(Document document, bty bty2, Element element) {
        this.b(document, bty2, element);
        element.appendChild(this.h(document, bty2.getEventType()));
    }

    private void a(Document document, hjt hjt2, Element element) {
        this.b(document, hjt2, element);
    }

    private void a(Document document, hec hec2, Element element) {
        this.b(document, hec2, element);
        element.appendChild(this.bB.a(document, hec2.aHw(), "SFGeneralSkillFunction"));
        element.appendChild(this.bB.a(document, dzg.nv(hec2.aqh()), "SFSkillFunctionName"));
    }

    private void a(Document document, gty gty2, Element element) {
        this.b(document, gty2, element);
        element.appendChild(this.bB.a(document, gty2.getResourceName(), "SFResourceName"));
    }

    private void a(Document document, hpt hpt2, Element element) {
        this.b(document, hpt2, element);
        element.appendChild(this.bB.a(document, hpt2.aHw(), "SFGeneralSkillFunction"));
        element.appendChild(this.bB.a(document, hpt2.aqi(), "SFSkillFunctionName"));
    }

    private void a(Document document, fx fx2, Element element) {
        this.a(document, (gty)fx2, element);
        element.appendChild(this.bB.a(document, (float)fx2.eo(), "SFQuantity"));
    }

    private void a(Document document, kk kk2, Element element) {
        this.b(document, kk2, element);
        element.appendChild(this.cKy.c(document, kk2.gQ()));
        element.appendChild(this.g(document, kk2.m()));
    }

    private void a(Document document, eag eag2, Element element) {
        this.a(document, (kk)eag2, element);
        element.appendChild(this.bB.a(document, eag2.ayp(), "SFLimitValue"));
    }

    private void a(Document document, erf erf2, Element element) {
        this.a(document, (kk)erf2, element);
        element.appendChild(this.bB.a(document, erf2.aqi(), "SFSkillFunctionName"));
    }

    private void a(Document document, div div2, Element element) {
        this.a(document, (bty)div2, element);
        element.appendChild(this.bB.a(document, div2.aqi(), "SFSkillFunctionName"));
        element.appendChild(this.cKy.c(document, div2.gQ()));
    }

    private Element g(Document document, int n2) {
        return this.bB.a(document, po.bI(n2), "SFOperatorName");
    }

    private Element h(Document document, int n2) {
        return this.bB.a(document, aid.dQ(n2), "SFEventName");
    }
}

