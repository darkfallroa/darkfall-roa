// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFListItemTree$TreeTypes;

public class fib {
    private cuj bB = new cuj();
    private aex cKx = new aex();

    public void a(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.ACTION_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    public void b(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.EFFECT_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    public void c(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.FUNCTION_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    public void d(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.OBJECT_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    public void e(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.RESOURCE_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    public void f(dux dux2, String string) {
        if (dux2.awc() != SFListItemTree$TreeTypes.SKILL_TREE) {
            return;
        }
        this.a(dux2, string, new hhc(0, 1, 0));
    }

    private void a(dux dux2, String string, hhc hhc2) {
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFListItems", hhc2);
        document.appendChild(element);
        fcv fcv2 = dux2.awh();
        Element element2 = this.a(document, fcv2);
        element.appendChild(element2);
        this.a(document, fcv2, element2, dux2);
        gbw.p(document, string);
    }

    private void a(Document document, fcv fcv2, Element element, dux dux2) {
        fcv fcv3 = dux2.d(fcv2);
        if (fcv3 == null) {
            return;
        }
        Element element2 = null;
        while (fcv3 != null) {
            element2 = this.a(document, fcv3);
            element.appendChild(element2);
            this.a(document, fcv3, element2, dux2);
            fcv3 = dux2.e(fcv3);
        }
    }

    private Element a(Document document, fcv fcv2) {
        if (fcv2 instanceof fdk) {
            return this.a(document, (fdk)fcv2);
        }
        if (fcv2 instanceof bei) {
            return this.a(document, (bei)fcv2);
        }
        if (fcv2 instanceof kwd) {
            return this.a(document, (kwd)fcv2);
        }
        if (fcv2 instanceof gdj) {
            return this.a(document, (gdj)fcv2);
        }
        if (fcv2 instanceof cex) {
            return this.a(document, (cex)fcv2);
        }
        if (fcv2 instanceof big) {
            return this.a(document, (big)fcv2);
        }
        if (fcv2 instanceof hzc) {
            return this.a(document, (hzc)fcv2);
        }
        assert (false);
        return null;
    }

    private Element a(Document document, fdk fdk2) {
        Element element = document.createElement("SFListItem");
        this.a(document, fdk2, element);
        element.appendChild(this.bB.a(document, fdk2.aNk(), "SFBooleanAction"));
        element.appendChild(this.bB.a(document, fdk2.aNl(), "SFDefaultAxisValue"));
        element.appendChild(this.bB.a(document, fdk2.aNm(), "SFTriggerOnActionStart"));
        element.appendChild(this.bB.a(document, fdk2.aNn(), "SFTriggerOnActionStop"));
        element.appendChild(this.bB.a(document, fdk2.aNo(), "SFInputTimerLength"));
        element.appendChild(this.bB.a(document, fdk2.aNp(), "SFRepeatAction"));
        return element;
    }

    private Element a(Document document, bei bei2) {
        abm[] abmArray;
        Element element = document.createElement("SFListItem");
        String string = nc.bg(bei2.getType());
        element.appendChild(this.bB.a(document, string, "SFName"));
        element.appendChild(this.bB.c(document, bei2.aNa(), "SFChildOrder"));
        element.appendChild(this.bB.a(document, bei2.getDescription(), "SFDescription"));
        if (bei2.Kk() == 0) {
            element.appendChild(this.bB.a(document, "NULL", "SFProtectionName"));
        } else {
            abmArray = nc.bg(bei2.Kk());
            element.appendChild(this.bB.a(document, (String)abmArray, "SFProtectionName"));
        }
        if (bei2.Kn()) {
            abmArray = bei2.Kl();
            Element element2 = null;
            for (int i2 = 0; i2 < abmArray.length; ++i2) {
                element2 = document.createElement("SFAttributeAlteration");
                element2.appendChild(this.bB.a(document, abmArray[i2].getAttributeName(), "SFAttributeName"));
                element2.appendChild(this.bB.a(document, abmArray[i2].ado, "SFMagnitudeFraction"));
                element.appendChild(element2);
            }
        }
        return element;
    }

    private Element a(Document document, kwd kwd2) {
        Element element = document.createElement("SFListItem");
        this.a(document, kwd2, element);
        return element;
    }

    private Element a(Document document, gdj gdj2) {
        Element element = document.createElement("SFListItem");
        this.a(document, gdj2, element);
        return element;
    }

    private Element a(Document document, cex cex2) {
        Element element = document.createElement("SFListItem");
        this.a(document, cex2, element);
        if (cex2.kS() == null || cex2.kS().Name.trim().equals("")) {
            element.appendChild(this.bB.a(document, "NULL", "SFIconFileName"));
        } else {
            element.appendChild(this.bB.a(document, cex2.kS().Name, "SFIconFileName"));
        }
        if (cex2.bv() == null || cex2.bv().trim().equals("")) {
            element.appendChild(this.bB.a(document, "NULL", "SFMeshFileName"));
        } else {
            element.appendChild(this.bB.a(document, cex2.bv(), "SFMeshFileName"));
        }
        element.appendChild(this.bB.a(document, cex2.acX().name(), "SFActivatableActionName"));
        element.appendChild(this.bB.a(document, cex2.acY(), "SFHasResourceFile"));
        element.appendChild(this.bB.a(document, cex2.zu(), "SFStackable"));
        element.appendChild(this.bB.a(document, cex2.zr().name(), "SFLayerName"));
        return element;
    }

    private Element a(Document document, big big2) {
        Element element = document.createElement("SFListItem");
        this.a(document, big2, element);
        element.appendChild(this.bB.a(document, big2.Nl(), "SFShowInGui"));
        element.appendChild(this.bB.a(document, big2.kS().Name, "SFIconFileName"));
        element.appendChild(this.bB.a(document, big2.kS().ang, "SFIconDimension"));
        element.appendChild(this.bB.a(document, big2.kT(), "SFActivatable"));
        element.appendChild(this.bB.a(document, big2.Nq(), "SFDeselectAfterUse"));
        if (big2.Nv() != null) {
            lig[] ligArray = big2.Nv();
            Element element2 = null;
            for (int i2 = 0; i2 < ligArray.length; ++i2) {
                if (ligArray[i2] == null) continue;
                element2 = document.createElement("SFResistanceInfo");
                element2.appendChild(this.bB.a(document, ligArray[i2].clZ(), "SFResistanceName"));
                element2.appendChild(this.bB.a(document, nc.bg(ligArray[i2].AttributeType), "SFResistanceAttributeName"));
                element2.appendChild(this.bB.a(document, ligArray[i2].akd, "SFResistanceMaxValue"));
                element2.appendChild(this.bB.a(document, ligArray[i2].erV, "SFResistanceMinValue"));
                element.appendChild(element2);
            }
        }
        return element;
    }

    private Element a(Document document, hzc hzc2) {
        Element element = document.createElement("SFListItem");
        this.a(document, hzc2, element);
        element.appendChild(this.bB.a(document, hzc2.bzF(), "SFSubSkill"));
        return element;
    }

    private void a(Document document, fcv fcv2, Element element) {
        element.appendChild(this.bB.a(document, fcv2.getName(), "SFName"));
        element.appendChild(this.bB.c(document, fcv2.getType(), "SFValue"));
        element.appendChild(this.bB.c(document, fcv2.aNa(), "SFChildOrder"));
        element.appendChild(this.bB.a(document, fcv2.getDescription(), "SFDescription"));
    }
}

