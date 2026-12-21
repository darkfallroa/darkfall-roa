// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxs {
    public static final nmk bilh = lxk.bikj;
    private lrs bhqy = new lrs();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bka(String string) {
    }

    private void aaa(Document document, deg deg2, Element element) {
        assert (deg2 != null);
        ddz[] ddzArray = deg2.Ingredients;
        assert (ddzArray != null);
        assert (ddzArray.length > 0);
        int n = ddzArray.length;
        for (int i = 0; i < n; ++i) {
            element.appendChild(this.aaa(document, ddzArray[i]));
        }
    }

    private Element aaa(Document document, deh deh2) {
        int n;
        ddz[][] ddzArray;
        assert (deh2 != null);
        Element element = document.createElement("SFRecipe");
        element.setAttribute("ResourceName", deh2.igd());
        element.setAttribute("Quantity", Float.toString(deh2.byd()));
        element.setAttribute("Difficulty", Float.toString(deh2.ify()));
        element.setAttribute("DurationMultiplier", Float.toString(deh2.ifz()));
        element.setAttribute("RequiredResourceName", deh2.ige());
        if (deh2.igc()) {
            element.setAttribute("Unlockable", Boolean.toString(true));
        }
        if (deh2.vzu() != null) {
            element.setAttribute("UnlockItemName", deh2.vzu());
        }
        if (deh2.xfn()) {
            element.setAttribute("BonusResourceName", SFGamelogicInfo.sby().dww(deh2.xfl()));
            element.setAttribute("BonusChance", Float.toString(deh2.xfm()));
        }
        this.aaa(document, deh2, element);
        if (deh2.xfo() != null) {
            ddzArray = deh2.xfo();
            for (n = 0; n < ddzArray.length; ++n) {
                Element element2 = document.createElement("SFCombination");
                for (int i = 0; i < ddzArray[n].length; ++i) {
                    element2.appendChild(this.aaa(document, ddzArray[n][i]));
                }
                element.appendChild(element2);
            }
        }
        if (deh2.igb() != null) {
            ddzArray = deh2.igb();
            assert (ddzArray.length > 0);
            int n2 = ddzArray.length;
            for (n = 0; n < n2; ++n) {
                element.appendChild(this.aaa(document, (dek)ddzArray[n]));
            }
        }
        return element;
    }

    private Element aaa(Document document, ddz ddz2) {
        assert (ddz2 != null);
        Element element = document.createElement("SFIngredient");
        element.setAttribute("ResourceName", ddz2.ifu());
        element.setAttribute("Quantity", Float.toString(ddz2.gjm));
        element.setAttribute("FractionLoss", Float.toString(ddz2.uao));
        if (ddz2.cona != null) {
            for (int i = 0; i < ddz2.cona.length; ++i) {
                Element element2 = document.createElement("SFAlternative");
                element2.setAttribute("ResourceName", SFGamelogicInfo.sby().dww(ddz2.cona[i]));
                element.appendChild(element2);
            }
        }
        return element;
    }

    private Element aaa(Document document, dek dek2) {
        assert (dek2 != null);
        Element element = document.createElement("SFRequiredSkill");
        element.setAttribute("SkillName", dek2.igg());
        element.setAttribute("SkillLevel", Float.toString(dek2.SkillLevel));
        element.setAttribute("InheritancePortion", Float.toString(dek2.ubr));
        element.setAttribute("UseInCraftingCheck", Boolean.toString(dek2.ubs));
        return element;
    }
}

