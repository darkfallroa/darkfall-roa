// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFListItemTree;
import spenefett.util.SFListItemTree$TreeTypes;

public class lsn {
    private lrs bhqy = new lrs();
    private lxr bhso = new lxr();

    public void aaa(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.ACTION_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    public void aab(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.EFFECT_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    public void aac(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.FUNCTION_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    public void aad(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.OBJECT_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    public void aae(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.RESOURCE_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    public void aaf(SFListItemTree sFListItemTree, String string) {
        if (sFListItemTree.sge() != SFListItemTree$TreeTypes.SKILL_TREE) {
            return;
        }
        this.aaa(sFListItemTree, string, new nmk(0, 1, 0));
    }

    private void aaa(SFListItemTree sFListItemTree, String string, nmk nmk2) {
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFListItems", nmk2);
        document.appendChild(element);
        ngx ngx2 = sFListItemTree.sgl();
        Element element2 = this.aaa(document, ngx2);
        element.appendChild(element2);
        this.aaa(document, ngx2, element2, sFListItemTree);
        lrr.aaa(document, string);
    }

    private void aaa(Document document, ngx ngx2, Element element, SFListItemTree sFListItemTree) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        if (ngx3 == null) {
            return;
        }
        Element element2 = null;
        while (ngx3 != null) {
            element2 = this.aaa(document, ngx3);
            element.appendChild(element2);
            this.aaa(document, ngx3, element2, sFListItemTree);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private Element aaa(Document document, ngx ngx2) {
        if (ngx2 instanceof ned) {
            return this.aaa(document, (ned)ngx2);
        }
        if (ngx2 instanceof nfl) {
            return this.aaa(document, (nfl)ngx2);
        }
        if (ngx2 instanceof nfy) {
            return this.aaa(document, (nfy)ngx2);
        }
        if (ngx2 instanceof nht) {
            return this.aaa(document, (nht)ngx2);
        }
        if (ngx2 instanceof njb) {
            return this.aaa(document, (njb)ngx2);
        }
        if (ngx2 instanceof njq) {
            return this.aaa(document, (njq)ngx2);
        }
        if (ngx2 instanceof njz) {
            return this.aaa(document, (njz)ngx2);
        }
        assert (false);
        return null;
    }

    private Element aaa(Document document, ned ned2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, ned2, element);
        element.appendChild(this.bhqy.aaa(document, ned2.ryy(), "SFBooleanAction"));
        element.appendChild(this.bhqy.aaa(document, ned2.ryz(), "SFDefaultAxisValue"));
        element.appendChild(this.bhqy.aaa(document, ned2.rza(), "SFTriggerOnActionStart"));
        element.appendChild(this.bhqy.aaa(document, ned2.rzb(), "SFTriggerOnActionStop"));
        element.appendChild(this.bhqy.aaa(document, ned2.rzc(), "SFInputTimerLength"));
        element.appendChild(this.bhqy.aaa(document, ned2.rzd(), "SFRepeatAction"));
        return element;
    }

    private Element aaa(Document document, nfl nfl2) {
        neh[] nehArray;
        Element element = document.createElement("SFListItem");
        String string = SFAttributeTypes.adx(nfl2.getType());
        element.appendChild(this.bhqy.aaa(document, string, "SFName"));
        element.appendChild(this.bhqy.aaa(document, nfl2.sgd(), "SFChildOrder"));
        element.appendChild(this.bhqy.aaa(document, nfl2.getDescription(), "SFDescription"));
        if (nfl2.sat() == 0) {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFProtectionName"));
        } else {
            nehArray = SFAttributeTypes.adx(nfl2.sat());
            element.appendChild(this.bhqy.aaa(document, (String)nehArray, "SFProtectionName"));
        }
        if (nfl2.saw()) {
            nehArray = nfl2.sau();
            Element element2 = null;
            for (int i = 0; i < nehArray.length; ++i) {
                element2 = document.createElement("SFAttributeAlteration");
                element2.appendChild(this.bhqy.aaa(document, nehArray[i].getAttributeName(), "SFAttributeName"));
                element2.appendChild(this.bhqy.aaa(document, nehArray[i].bopc, "SFMagnitudeFraction"));
                element.appendChild(element2);
            }
        }
        return element;
    }

    private Element aaa(Document document, nfy nfy2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, nfy2, element);
        return element;
    }

    private Element aaa(Document document, nht nht2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, nht2, element);
        return element;
    }

    private Element aaa(Document document, njb njb2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, njb2, element);
        if (njb2.fja() == null || njb2.fja().btxv.trim().equals("")) {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFIconFileName"));
        } else {
            element.appendChild(this.bhqy.aaa(document, njb2.fja().btxv, "SFIconFileName"));
        }
        if (njb2.kfe() == null || njb2.kfe().trim().equals("")) {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFMeshFileName"));
        } else {
            element.appendChild(this.bhqy.aaa(document, njb2.kfe(), "SFMeshFileName"));
        }
        element.appendChild(this.bhqy.aaa(document, njb2.sjd().name(), "SFActivatableActionName"));
        element.appendChild(this.bhqy.aaa(document, njb2.sjf(), "SFHasResourceFile"));
        element.appendChild(this.bhqy.aaa(document, njb2.fnz(), "SFStackable"));
        element.appendChild(this.bhqy.aaa(document, njb2.fnn().name(), "SFLayerName"));
        return element;
    }

    private Element aaa(Document document, njq njq2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, njq2, element);
        element.appendChild(this.bhqy.aaa(document, njq2.mjr(), "SFShowInGui"));
        element.appendChild(this.bhqy.aaa(document, njq2.fja().btxv, "SFIconFileName"));
        element.appendChild(this.bhqy.aaa(document, njq2.fja().btxx, "SFIconDimension"));
        element.appendChild(this.bhqy.aaa(document, njq2.ftt(), "SFActivatable"));
        element.appendChild(this.bhqy.aaa(document, njq2.sjv(), "SFDeselectAfterUse"));
        if (njq2.ska() != null) {
            dmy[] dmyArray = njq2.ska();
            Element element2 = null;
            for (int i = 0; i < dmyArray.length; ++i) {
                if (dmyArray[i] == null) continue;
                element2 = document.createElement("SFResistanceInfo");
                element2.appendChild(this.bhqy.aaa(document, dmyArray[i].izr(), "SFResistanceName"));
                element2.appendChild(this.bhqy.aaa(document, SFAttributeTypes.adx(dmyArray[i].AttributeType), "SFResistanceAttributeName"));
                element2.appendChild(this.bhqy.aaa(document, dmyArray[i].gnw, "SFResistanceMaxValue"));
                element2.appendChild(this.bhqy.aaa(document, dmyArray[i].hbl, "SFResistanceMinValue"));
                element.appendChild(element2);
            }
        }
        return element;
    }

    private Element aaa(Document document, njz njz2) {
        Element element = document.createElement("SFListItem");
        this.aaa(document, njz2, element);
        element.appendChild(this.bhqy.aaa(document, njz2.iok(), "SFSubSkill"));
        return element;
    }

    private void aaa(Document document, ngx ngx2, Element element) {
        element.appendChild(this.bhqy.aaa(document, ngx2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, ngx2.getType(), "SFValue"));
        element.appendChild(this.bhqy.aaa(document, ngx2.sgd(), "SFChildOrder"));
        element.appendChild(this.bhqy.aaa(document, ngx2.getDescription(), "SFDescription"));
    }
}

