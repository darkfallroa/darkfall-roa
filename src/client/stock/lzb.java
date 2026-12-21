// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class lzb {
    private lrs bhqy = new lrs();
    private lxr bhso = new lxr();
    private lzf bilj = null;

    public lzb(lzf lzf2) {
        this.bilj = lzf2;
    }

    public Element aaa(Document document, axn axn2) {
        Element element = document.createElement("SFConstraint");
        this.aaa(document, axn2, element);
        return element;
    }

    public Element aab(Document document, axn axn2) {
        Element element = document.createElement("SFBreakableConstraint");
        this.aaa(document, axn2, element);
        return element;
    }

    private void aaa(Document document, axn axn2, Element element) {
        element.appendChild(this.bhqy.aaa(document, axn2.cej().name(), "SFConstraintName"));
        switch (axn2.cej()) {
            case ATTRIBUTE_VALUE_CONSTRAINT: {
                this.aaa(document, (axk)axn2, element);
                break;
            }
            case ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT: {
                this.aaa(document, (axf)axn2, element);
                break;
            }
            case DISTANCE_TO_POSITION_CONSTRAINT: {
                this.aaa(document, (axu)axn2, element);
                break;
            }
            case DISTANCE_TO_INITIAL_POSITION_CONSTRAINT: {
                this.aaa(document, (axt)axn2, element);
                break;
            }
            case EFFECT_EVENT_CONSTRAINT: {
                this.aaa(document, (axw)axn2, element);
                break;
            }
            case EVENT_CONSTRAINT: {
                this.aaa(document, (axy)axn2, element);
                break;
            }
            case INVENTORY_ITEM_CONSTRAINT: {
                this.aaa(document, (aya)axn2, element);
                break;
            }
            case PERFORMING_TIMER_CONSTRAINT: {
                this.aaa(document, (ayi)axn2, element);
                break;
            }
            case RESOURCE_FUNCTION_QUANTITY_CONSTRAINT: {
                this.aaa(document, (ayo)axn2, element);
                break;
            }
            case RESOURCE_QUANTITY_CONSTRAINT: {
                this.aaa(document, (ayp)axn2, element);
                break;
            }
            case SKILL_LEVEL_VALUE_CONSTRAINT: {
                this.aaa(document, (ayw)axn2, element);
                break;
            }
            case SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT: {
                this.aaa(document, (ayv)axn2, element);
                break;
            }
            case SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT: {
                this.aaa(document, (ayt)axn2, element);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aab(Document document, axn axn2, Element element) {
        element.appendChild(this.bhqy.aaa(document, axn2.cel(), "SFInvertCheck"));
    }

    private void aaa(Document document, axe axe2, Element element) {
        this.aab(document, axe2, element);
        element.appendChild(this.bhso.aab(document, axe2.cdr()));
        element.appendChild(this.aag(document, axe2.cds()));
    }

    private void aaa(Document document, axf axf2, Element element) {
        this.aaa(document, (axe)axf2, element);
        element.appendChild(this.bhqy.aaa(document, axf2.cdz(), "SFGeneralSkillFunction"));
        element.appendChild(this.bhqy.aaa(document, axf2.ceb(), "SFSkillFunctionName"));
    }

    private void aaa(Document document, axk axk2, Element element) {
        this.aaa(document, (axe)axk2, element);
        element.appendChild(this.bhqy.aaa(document, axk2.cei(), "SFLimitValue"));
    }

    private void aaa(Document document, axs axs2, Element element) {
        this.aab(document, axs2, element);
        element.appendChild(this.bhqy.aaa(document, axs2.getMaxDistance(), "SFMaxDistance"));
        element.appendChild(this.bhqy.aaa(document, axs2.cfb(), "SFMinDistance"));
    }

    private void aaa(Document document, axu axu2, Element element) {
        this.aaa(document, (axs)axu2, element);
    }

    private void aaa(Document document, axt axt2, Element element) {
        this.aaa(document, (axs)axt2, element);
    }

    private void aaa(Document document, axw axw2, Element element) {
        this.aaa(document, (axy)axw2, element);
        element.appendChild(this.bhqy.aaa(document, axw2.getEffectName(), "SFEffectName"));
        element.appendChild(this.aag(document, axw2.cdl()));
        element.appendChild(this.bhqy.aaa(document, axw2.cfg(), "SFMagnitude"));
    }

    private void aaa(Document document, axy axy2, Element element) {
        this.aab(document, axy2, element);
        element.appendChild(this.aah(document, axy2.cfm()));
    }

    private void aaa(Document document, aya aya2, Element element) {
        this.aab(document, aya2, element);
    }

    private void aaa(Document document, ayi ayi2, Element element) {
        this.aab(document, ayi2, element);
        element.appendChild(this.bhqy.aaa(document, ayi2.cdz(), "SFGeneralSkillFunction"));
        element.appendChild(this.bhqy.aaa(document, SFSkillFunctionConstants.anp(ayi2.cea()), "SFSkillFunctionName"));
    }

    private void aaa(Document document, aym aym2, Element element) {
        this.aab(document, aym2, element);
        element.appendChild(this.bhqy.aaa(document, aym2.cgl(), "SFResourceName"));
    }

    private void aaa(Document document, ayo ayo2, Element element) {
        this.aab(document, ayo2, element);
        element.appendChild(this.bhqy.aaa(document, ayo2.cdz(), "SFGeneralSkillFunction"));
        element.appendChild(this.bhqy.aaa(document, ayo2.ceb(), "SFSkillFunctionName"));
    }

    private void aaa(Document document, ayp ayp2, Element element) {
        this.aaa(document, (aym)ayp2, element);
        element.appendChild(this.bhqy.aaa(document, (float)ayp2.byd(), "SFQuantity"));
    }

    private void aaa(Document document, ayu ayu2, Element element) {
        this.aab(document, ayu2, element);
        element.appendChild(this.bilj.aaf(document, ayu2.cgr()));
        element.appendChild(this.aag(document, ayu2.cgs()));
    }

    private void aaa(Document document, ayw ayw2, Element element) {
        this.aaa(document, (ayu)ayw2, element);
        element.appendChild(this.bhqy.aaa(document, ayw2.cei(), "SFLimitValue"));
    }

    private void aaa(Document document, ayv ayv2, Element element) {
        this.aaa(document, (ayu)ayv2, element);
        element.appendChild(this.bhqy.aaa(document, ayv2.ceb(), "SFSkillFunctionName"));
    }

    private void aaa(Document document, ayt ayt2, Element element) {
        this.aaa(document, (axy)ayt2, element);
        element.appendChild(this.bhqy.aaa(document, ayt2.ceb(), "SFSkillFunctionName"));
        element.appendChild(this.bilj.aaf(document, ayt2.aod()));
    }

    private Element aag(Document document, int n) {
        return this.bhqy.aaa(document, SFConstraintConstants.anq(n), "SFOperatorName");
    }

    private Element aah(Document document, int n) {
        return this.bhqy.aaa(document, bsf.amb(n), "SFEventName");
    }
}

