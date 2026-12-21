// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;

public class lzl
extends lwv {
    private Map bitq = SFGamelogicInfo.scn();

    public void aah(Map map2, String string) {
        if (map2 == null) {
            nhv.aav(5, "SFSpecialEffectWriter", "writeSpecialEffects() SpecialEffectMap is null.");
            return;
        }
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectWriter", "writeSpecialEffects() FileName is null.");
            return;
        }
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFXML", lzj.bito);
        document.appendChild(element);
        int n = 1;
        for (SFSpecialEffect sFSpecialEffect : map2.values()) {
            try {
                Element element2 = null;
                if ((element2 = this.aaa(document, sFSpecialEffect, n++)) == null) continue;
                element.appendChild(element2);
            }
            catch (acf acf2) {
                nhv.aav(5, "SFSpecialEffectWriter", "writeSpecialEffects() Element for effect '" + sFSpecialEffect.getEffectClassName() + "' could not be created.");
                nhv.aad("SFSpecialEffectWriter", acf2);
                return;
            }
        }
        lrr.aab(document, new lqo(string));
    }

    private Element aaa(Document document, dpo dpo2) {
        Element element = document.createElement("SFContainerManager");
        SFSpecialEffect[] sFSpecialEffectArray = dpo2.jfl();
        if (sFSpecialEffectArray == null || sFSpecialEffectArray.length == 0) {
            nhv.aav(5, "SFSpecialEffectWriter", "createSFContainerManagerElements() SubEffects array is null or empty.");
            return null;
        }
        int n = sFSpecialEffectArray.length;
        for (int i = 0; i < n; ++i) {
            Element element2 = document.createElement("SFSpecialEffect");
            element2.appendChild(this.bhqy.aaa(document, sFSpecialEffectArray[i].getEffectClassName(), "SFClassName"));
            dyl dyl2 = (dyl)this.bitq.get(sFSpecialEffectArray[i].getEffectClassName());
            if (dyl2 == null) {
                nhv.aav(5, "SFSpecialEffectWriter", "createSFContainerManagerElements() A class for effectclass '" + sFSpecialEffectArray[i].getEffectClassName() + "' was not found.");
                return null;
            }
            try {
                this.aaa(document, dyl2, sFSpecialEffectArray[i], element2);
                if (sFSpecialEffectArray[i].getContainerManager() != null && sFSpecialEffectArray[i].getContainerManager().jfl().length > 0) {
                    Element element3 = this.aaa(document, sFSpecialEffectArray[i].getContainerManager());
                    element2.appendChild(element3);
                }
                this.aaa(document, sFSpecialEffectArray[i], element2);
                element.appendChild(element2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Element for subeffect '" + dyl2.kek() + "' could not be created.", acf2);
            }
        }
        return element;
    }

    private Element aaa(Document document, SFSpecialEffect sFSpecialEffect, int n) {
        if (sFSpecialEffect == null) {
            nhv.aav(5, "SFSpecialEffectWriter", "createSpecialEffectElement() Effect is null!");
            return null;
        }
        if (sFSpecialEffect.getSpecialEffectName() == null || sFSpecialEffect.getSpecialEffectName().equals("")) {
            nhv.aav(5, "SFSpecialEffectWriter", "createSpecialEffectElement() SpecialEffectName is null or not set.");
            return null;
        }
        Element element = document.createElement("SFSpecialEffect");
        element = document.createElement("SFSpecialEffect");
        element.appendChild(this.bhqy.aaa(document, sFSpecialEffect.getEffectClassName(), "SFClassName"));
        element.appendChild(this.bhqy.aaa(document, sFSpecialEffect.getSpecialEffectName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, n, "SFType"));
        dyl dyl2 = (dyl)this.bitq.get(sFSpecialEffect.getEffectClassName());
        if (dyl2 == null) {
            nhv.aav(5, "SFSpecialEffectWriter", "createSpecialEffectElement() A class for effectclass '" + sFSpecialEffect.getEffectClassName() + "' was not found.");
            return null;
        }
        this.aaa(document, dyl2, sFSpecialEffect, element);
        if (sFSpecialEffect.getContainerManager() != null && sFSpecialEffect.getContainerManager().jfl().length > 0) {
            Element element2 = this.aaa(document, sFSpecialEffect.getContainerManager());
            element.appendChild(element2);
        }
        this.aaa(document, sFSpecialEffect, element);
        return element;
    }

    private void aaa(Document document, SFSpecialEffect sFSpecialEffect, Element element) {
        if (sFSpecialEffect.getComponents() != null) {
            Element element2 = document.createElement("SFSpecialEffectComponents");
            element.appendChild(element2);
            for (SFSpecialEffectComponent sFSpecialEffectComponent : sFSpecialEffect.getComponents()) {
                String string = SFSpecialEffectConstants.aaa(sFSpecialEffectComponent.getComponentType());
                dyl dyl2 = (dyl)this.bitq.get(string);
                if (dyl2 == null) {
                    nhv.aav(5, this.getClass().getName(), "createSpecialEffectElement() : error loading special effect component " + string);
                    continue;
                }
                Element element3 = document.createElement("SFSpecialEffectComponent");
                element3.appendChild(this.bhqy.aaa(document, string, "SFClassName"));
                try {
                    this.aaa(document, dyl2, sFSpecialEffectComponent, element3);
                }
                catch (Exception exception) {
                    nhv.aav(5, this.getClass().getName(), "createEffectComponentsElem() :" + String.valueOf(exception));
                }
                element2.appendChild(element3);
            }
        }
    }
}

