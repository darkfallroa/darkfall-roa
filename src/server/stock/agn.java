// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class agn
extends efg {
    private Map WD = hsj.bvZ();

    public void a(Map map2, String string) {
        if (map2 == null) {
            dkh.c(5, "SFSpecialEffectWriter", "writeSpecialEffects() SpecialEffectMap is null.");
            return;
        }
        if (string == null) {
            dkh.c(5, "SFSpecialEffectWriter", "writeSpecialEffects() FileName is null.");
            return;
        }
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFXML", jal.ly);
        document.appendChild(element);
        int n2 = 1;
        for (SFSpecialEffect sFSpecialEffect : map2.values()) {
            try {
                Element element2 = null;
                if ((element2 = this.a(document, sFSpecialEffect, n2++)) == null) continue;
                element.appendChild(element2);
            }
            catch (iyg iyg2) {
                dkh.c(5, "SFSpecialEffectWriter", "writeSpecialEffects() Element for effect '" + sFSpecialEffect.getEffectClassName() + "' could not be created.");
                dkh.log("SFSpecialEffectWriter", iyg2);
                return;
            }
        }
        gbw.c(document, new jtz(string));
    }

    private Element a(Document document, jsp jsp2) {
        Element element = document.createElement("SFContainerManager");
        SFSpecialEffect[] sFSpecialEffectArray = jsp2.bUg();
        if (sFSpecialEffectArray == null || sFSpecialEffectArray.length == 0) {
            dkh.c(5, "SFSpecialEffectWriter", "createSFContainerManagerElements() SubEffects array is null or empty.");
            return null;
        }
        int n2 = sFSpecialEffectArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Element element2 = document.createElement("SFSpecialEffect");
            element2.appendChild(this.bB.a(document, sFSpecialEffectArray[i2].getEffectClassName(), "SFClassName"));
            bqk bqk2 = (bqk)this.WD.get(sFSpecialEffectArray[i2].getEffectClassName());
            if (bqk2 == null) {
                dkh.c(5, "SFSpecialEffectWriter", "createSFContainerManagerElements() A class for effectclass '" + sFSpecialEffectArray[i2].getEffectClassName() + "' was not found.");
                return null;
            }
            try {
                this.a(document, bqk2, sFSpecialEffectArray[i2], element2);
                if (sFSpecialEffectArray[i2].getContainerManager() != null && sFSpecialEffectArray[i2].getContainerManager().bUg().length > 0) {
                    Element element3 = this.a(document, sFSpecialEffectArray[i2].getContainerManager());
                    element2.appendChild(element3);
                }
                this.a(document, sFSpecialEffectArray[i2], element2);
                element.appendChild(element2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Element for subeffect '" + bqk2.Vg() + "' could not be created.", iyg2);
            }
        }
        return element;
    }

    private Element a(Document document, SFSpecialEffect sFSpecialEffect, int n2) {
        if (sFSpecialEffect == null) {
            dkh.c(5, "SFSpecialEffectWriter", "createSpecialEffectElement() Effect is null!");
            return null;
        }
        if (sFSpecialEffect.getSpecialEffectName() == null || sFSpecialEffect.getSpecialEffectName().equals("")) {
            dkh.c(5, "SFSpecialEffectWriter", "createSpecialEffectElement() SpecialEffectName is null or not set.");
            return null;
        }
        Element element = document.createElement("SFSpecialEffect");
        element = document.createElement("SFSpecialEffect");
        element.appendChild(this.bB.a(document, sFSpecialEffect.getEffectClassName(), "SFClassName"));
        element.appendChild(this.bB.a(document, sFSpecialEffect.getSpecialEffectName(), "SFName"));
        element.appendChild(this.bB.c(document, n2, "SFType"));
        bqk bqk2 = (bqk)this.WD.get(sFSpecialEffect.getEffectClassName());
        if (bqk2 == null) {
            dkh.c(5, "SFSpecialEffectWriter", "createSpecialEffectElement() A class for effectclass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
            return null;
        }
        this.a(document, bqk2, sFSpecialEffect, element);
        if (sFSpecialEffect.getContainerManager() != null && sFSpecialEffect.getContainerManager().bUg().length > 0) {
            Element element2 = this.a(document, sFSpecialEffect.getContainerManager());
            element.appendChild(element2);
        }
        this.a(document, sFSpecialEffect, element);
        return element;
    }

    private void a(Document document, SFSpecialEffect sFSpecialEffect, Element element) {
        if (sFSpecialEffect.getComponents() != null) {
            Element element2 = document.createElement("SFSpecialEffectComponents");
            element.appendChild(element2);
            for (SFSpecialEffectComponent sFSpecialEffectComponent : sFSpecialEffect.getComponents()) {
                String string = lut.a(sFSpecialEffectComponent.getComponentType());
                bqk bqk2 = (bqk)this.WD.get(string);
                if (bqk2 == null) {
                    dkh.c(5, this.getClass().getName(), "createSpecialEffectElement() : error loading special effect component " + string);
                    continue;
                }
                Element element3 = document.createElement("SFSpecialEffectComponent");
                element3.appendChild(this.bB.a(document, string, "SFClassName"));
                try {
                    this.a(document, bqk2, sFSpecialEffectComponent, element3);
                }
                catch (Exception exception) {
                    dkh.c(5, this.getClass().getName(), "createEffectComponentsElem() :" + exception);
                }
                element2.appendChild(element3);
            }
        }
    }
}

