// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class hxg {
    public static final hhc eln = jtj.eln;
    private cuj bB = new cuj();
    private dux ResourceTree = hsj.bvJ();

    public void mV(String string) {
    }

    private void a(Document document, sb sb2, Element element) {
        assert (sb2 != null);
        hou[] houArray = sb2.Ingredients;
        assert (houArray != null);
        assert (houArray.length > 0);
        int n2 = houArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            element.appendChild(this.a(document, houArray[i2]));
        }
    }

    private Element a(Document document, aax aax2) {
        assert (aax2 != null);
        Element element = document.createElement("SFRecipe");
        element.setAttribute("ResourceName", aax2.getResourceName());
        element.setAttribute("Quantity", Float.toString(aax2.eo()));
        element.setAttribute("Difficulty", Float.toString(aax2.rm()));
        element.setAttribute("DurationMultiplier", Float.toString(aax2.rn()));
        element.setAttribute("RequiredResourceName", aax2.hQ());
        this.a(document, aax2, element);
        if (aax2.rp() != null) {
            jhw[] jhwArray = aax2.rp();
            assert (jhwArray.length > 0);
            int n2 = jhwArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                element.appendChild(this.a(document, jhwArray[i2]));
            }
        }
        return element;
    }

    private Element a(Document document, hou hou2) {
        assert (hou2 != null);
        Element element = document.createElement("SFIngredient");
        element.setAttribute("ResourceName", hou2.getResourceName());
        element.setAttribute("Quantity", Float.toString(hou2.jW));
        element.setAttribute("FractionLoss", Float.toString(hou2.itE));
        return element;
    }

    private Element a(Document document, jhw jhw2) {
        assert (jhw2 != null);
        Element element = document.createElement("SFRequiredSkill");
        element.setAttribute("SkillName", jhw2.getSkillName());
        element.setAttribute("SkillLevel", Float.toString(jhw2.SkillLevel));
        element.setAttribute("InheritancePortion", Float.toString(jhw2.iVx));
        element.setAttribute("UseInCraftingCheck", Boolean.toString(jhw2.jAE));
        return element;
    }
}

