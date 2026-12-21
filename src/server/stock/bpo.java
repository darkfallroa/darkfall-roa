// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class bpo {
    public static final hhc ly = dpl.ly;
    private cuj bB = new cuj();

    public void ek(String string) {
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFXML", ly);
        document.appendChild(element);
        for (Object k2 : hsj.bvU().keySet()) {
            if (!(k2 instanceof String)) continue;
            aod aod2 = (aod)hsj.bvU().get(k2);
            element.appendChild(this.a(document, aod2));
        }
        gbw.b(document, new jtz(string));
    }

    private Element a(Document document, aod aod2) {
        Element element = document.createElement("SFMissileInfo");
        element.appendChild(this.bB.a(document, aod2.getName(), "SFName"));
        element.appendChild(this.bB.c(document, aod2.getType(), "SFType"));
        if (aod2.gQ() > 0) {
            element.appendChild(this.bB.a(document, aod2.getSkillName(), "SFSkillName"));
        } else {
            element.appendChild(this.bB.a(document, "NULL", "SFSkillName"));
        }
        if (aod2.br() > 0) {
            element.appendChild(this.bB.a(document, aod2.getResourceName(), "SFResourceName"));
        } else {
            element.appendChild(this.bB.a(document, "NULL", "SFResourceName"));
        }
        element.appendChild(this.bB.a(document, aod2.bO(), "SFRotateObject"));
        element.appendChild(this.bB.a(document, aod2.At(), "SFUsePhysicsVelocityAutoTimer"));
        element.appendChild(this.bB.a(document, aod2.bH(), "SFLineLength"));
        element.appendChild(this.bB.a(document, aod2.Au(), "SFUnitAdvancePerSecond"));
        element.appendChild(this.bB.a(document, aod2.bJ(), "SFMass"));
        element.appendChild(this.bB.a(document, aod2.bK(), "SFStartVelocity"));
        element.appendChild(this.bB.a(document, aod2.getMaxVelocity(), "SFMaxVelocity"));
        element.appendChild(this.bB.a(document, aod2.bG(), "SFMaxDistanceTravel"));
        if (aod2.Av() != null) {
            md[] mdArray = aod2.Av();
            for (int i2 = 0; i2 < mdArray.length; ++i2) {
                element.appendChild(this.a(document, mdArray[i2]));
            }
        }
        if (aod2.Aw() != null) {
            element.appendChild(this.a(document, aod2.Aw()));
        }
        return element;
    }

    private Element a(Document document, md md2) {
        Element element = document.createElement("SFMissileSpecialEffect");
        element.appendChild(this.bB.a(document, md2.io(), "SFMissileStateName"));
        element.appendChild(this.bB.a(document, md2.getSpecialEffectName(), "SFSpecialEffectName"));
        return element;
    }

    private Element a(Document document, idn idn2) {
        Element element = document.createElement("SFNaturalMissileInfo");
        element.setAttribute("Name", idn2.iLA.name());
        element.setAttribute("EffectName", idn2.getEffectName());
        return element;
    }
}

