// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo;
import spenefett.util.SFGamelogicInfo;

public class lze {
    public static final nmk bisz = lyp.bipv;
    private lrs bhqy = new lrs();

    public void blb(String string) {
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFXML", bisz);
        document.appendChild(element);
        for (Object k : SFGamelogicInfo.sci().keySet()) {
            if (!(k instanceof String)) continue;
            cku cku2 = (cku)SFGamelogicInfo.sci().get(k);
            element.appendChild(this.aaa(document, cku2));
        }
        lrr.aaa(document, new lqo(string));
    }

    private Element aaa(Document document, cku cku2) {
        Element element = document.createElement("SFMissileInfo");
        element.appendChild(this.bhqy.aaa(document, cku2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, cku2.getType(), "SFType"));
        if (cku2.aod() > 0) {
            element.appendChild(this.bhqy.aaa(document, cku2.ghr(), "SFSkillName"));
        } else {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFSkillName"));
        }
        if (cku2.getResourceType() > 0) {
            element.appendChild(this.bhqy.aaa(document, cku2.ghs(), "SFResourceName"));
        } else {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFResourceName"));
        }
        element.appendChild(this.bhqy.aaa(document, cku2.ghh(), "SFRotateObject"));
        element.appendChild(this.bhqy.aaa(document, cku2.ghi(), "SFUsePhysicsVelocityAutoTimer"));
        element.appendChild(this.bhqy.aaa(document, cku2.ggz(), "SFLineLength"));
        element.appendChild(this.bhqy.aaa(document, cku2.ghj(), "SFUnitAdvancePerSecond"));
        element.appendChild(this.bhqy.aaa(document, cku2.ghk(), "SFMass"));
        element.appendChild(this.bhqy.aaa(document, cku2.ghm(), "SFStartVelocity"));
        element.appendChild(this.bhqy.aaa(document, cku2.getMaxVelocity(), "SFMaxVelocity"));
        element.appendChild(this.bhqy.aaa(document, cku2.ghl(), "SFMaxDistanceTravel"));
        if (cku2.ghn() != null) {
            ckz[] ckzArray = cku2.ghn();
            for (int i = 0; i < ckzArray.length; ++i) {
                element.appendChild(this.aaa(document, ckzArray[i]));
            }
        }
        if (cku2.gho() != null) {
            element.appendChild(this.aaa(document, cku2.gho()));
        }
        return element;
    }

    private Element aaa(Document document, ckz ckz2) {
        Element element = document.createElement("SFMissileSpecialEffect");
        element.appendChild(this.bhqy.aaa(document, ckz2.gie(), "SFMissileStateName"));
        element.appendChild(this.bhqy.aaa(document, ckz2.cja(), "SFSpecialEffectName"));
        return element;
    }

    private Element aaa(Document document, SFNaturalMissileInfo sFNaturalMissileInfo) {
        Element element = document.createElement("SFNaturalMissileInfo");
        element.setAttribute("Name", sFNaturalMissileInfo.pwv.name());
        element.setAttribute("EffectName", sFNaturalMissileInfo.getEffectName());
        return element;
    }
}

