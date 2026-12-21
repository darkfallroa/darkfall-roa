// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public class lxr {
    private final lrs bilg = new lrs();

    public Element aaa(Document document, afm afm2) {
        switch (afm2.ane()) {
            case 0: {
                return this.aaa(document, (afs)afm2);
            }
            case 1: {
                return this.aaa(document, (aft)afm2);
            }
            case 2: {
                return this.aaa(document, (afu)afm2);
            }
            case 3: {
                return this.aaa(document, (afx)afm2);
            }
            case 4: {
                return this.aaa(document, (afw)afm2);
            }
            case 5: {
                return this.aaa(document, (agg)afm2);
            }
            case 6: {
                return this.aaa(document, (agj)afm2);
            }
            case 7: {
                return this.aaa(document, (agi)afm2);
            }
        }
        return null;
    }

    public Element aaa(Document document, afm afm2, SFPhysicalObject sFPhysicalObject) {
        switch (afm2.ane()) {
            case 2: {
                return this.aaa(document, (afu)afm2, sFPhysicalObject);
            }
        }
        return this.aaa(document, afm2);
    }

    public Element aab(Document document, int n) {
        return this.bilg.aaa(document, SFAttributeTypes.adx(n), "SFAttributeName");
    }

    public Element aab(Document document, int n, String string) {
        return this.bilg.aaa(document, SFAttributeTypes.adx(n), string);
    }

    private Element aaa(Document document, afs afs2) {
        Element element = document.createElement("SFBooleanAttribute");
        element.appendChild(this.aab(document, afs2.getType()));
        element.appendChild(this.bilg.aaa(document, afs2.aoa(), "SFValue"));
        return element;
    }

    private Element aaa(Document document, aft aft2) {
        Element element = document.createElement("SFEnchantmentAttribute");
        element.appendChild(this.aab(document, aft2.getType()));
        element.appendChild(this.bilg.aaa(document, aft2.getEnchantmentName(), "SFEnchantmentName"));
        element.appendChild(this.bilg.aaa(document, aft2.aog(), "SFEnchantmentStrength"));
        return element;
    }

    private Element aaa(Document document, afu afu2) {
        Element element = document.createElement("SFFloatAttribute");
        element.appendChild(this.aab(document, afu2.getType()));
        element.appendChild(this.bilg.aaa(document, afu2.aom(), "SFValue"));
        return element;
    }

    private Element aaa(Document document, afu afu2, SFPhysicalObject sFPhysicalObject) {
        Element element = document.createElement("SFFloatAttribute");
        element.appendChild(this.aab(document, afu2.getType()));
        if (SFAttributeTypes.aec(afu2.getType())) {
            aga aga2 = (aga)afu2;
            element.appendChild(this.bilg.aaa(document, aga2.aon(), "SFValue"));
            int n = SFAttributeTypes.aan(afu2.getType(), 4);
            afu afu3 = sFPhysicalObject.gvx().adb(n);
            element.appendChild(this.bilg.aaa(document, afu3.aom(), "SFMaxMaxValue"));
            n = SFAttributeTypes.aan(afu2.getType(), 2);
            afu3 = sFPhysicalObject.gvx().adb(n);
            element.appendChild(this.bilg.aaa(document, ((aga)afu3).aon(), "SFMaxValue"));
            n = SFAttributeTypes.aan(afu2.getType(), 1);
            afu3 = sFPhysicalObject.gvx().adb(n);
            element.appendChild(this.bilg.aaa(document, afu3.aom(), "SFMinValue"));
        } else {
            element.appendChild(this.bilg.aaa(document, afu2.aom(), "SFValue"));
        }
        return element;
    }

    private Element aaa(Document document, afw afw2) {
        Element element = document.createElement("SFGUIDAttribute");
        element.appendChild(this.aab(document, afw2.getType()));
        if (afw2.aoo() != null) {
            element.appendChild(this.bilg.aaa(document, afw2.aoo().toString(), "SFValue"));
        } else {
            element.appendChild(this.bilg.aaa(document, "NULL", "SFValue"));
        }
        return element;
    }

    private Element aaa(Document document, afx afx2) {
        Element element = document.createElement("SFIntegerAttribute");
        element.appendChild(this.aab(document, afx2.getType()));
        element.appendChild(this.bilg.aaa(document, afx2.aop(), "SFValue"));
        return element;
    }

    private Element aaa(Document document, agg agg2) {
        Element element = document.createElement("SFPositionalInfoAttribute");
        element.appendChild(this.aab(document, agg2.getType()));
        return element;
    }

    private Element aaa(Document document, agi agi2) {
        Element element = document.createElement("SFStringAttribute");
        element.appendChild(this.aab(document, agi2.getType()));
        if (agi2.aqc() != null) {
            element.appendChild(this.bilg.aaa(document, agi2.aqc(), "SFValue"));
        } else {
            element.appendChild(this.bilg.aaa(document, "NULL", "SFValue"));
        }
        return element;
    }

    private Element aaa(Document document, agj agj2) {
        if (agj2.aqe() == null) {
            // empty if block
        }
        Element element = document.createElement("SFVector3Attribute");
        element.appendChild(this.aab(document, agj2.getType()));
        if (agj2.aqe() != null) {
            element.appendChild(this.bilg.aaa(document, agj2.aqe(), "SFValue"));
        } else {
            element.appendChild(this.bilg.aaa(document, "NULL", "SFVector3"));
        }
        return element;
    }
}

