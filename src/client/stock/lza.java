// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lza {
    private static final String bisv = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/cannoninfolist.xml";
    public static final nmk bisw = lyp.bipv;
    private lrs bhqy = new lrs();

    public void qqc() {
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFXML", bisw);
        document.appendChild(element);
        Iterator iterator = SFGamelogicInfo.scj().keySet().iterator();
        cks cks2 = null;
        while (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            cks2 = (cks)SFGamelogicInfo.scj().get(n);
            element.appendChild(this.aaa(document, cks2));
        }
        lrr.aaa(document, new lqo(bisv));
    }

    private Element aaa(Document document, cks cks2) {
        assert (false) : "NOT UPDATED!";
        Element element = document.createElement("SFCannonInfo");
        String string = SFGamelogicInfo.sby().dww(cks2.getResourceType());
        String string2 = cks2.gga();
        String string3 = SFGamelogicInfo.sbv().dww(cks2.gfx());
        String string4 = SFGamelogicInfo.sbv().dww(cks2.ggh());
        int n = cks2.ggc();
        float f = cks2.ggd();
        float f2 = cks2.ggf();
        float f3 = cks2.gge();
        float f4 = cks2.ggb();
        float f5 = cks2.ggg();
        String string5 = cks2.ggk();
        String string6 = cks2.ggi();
        String string7 = cks2.ggj();
        String string8 = cks2.ggl();
        element.appendChild(this.bhqy.aaa(document, string, "SFResourceName"));
        element.appendChild(this.bhqy.aaa(document, string2, "SFMissileInfoName"));
        element.appendChild(this.bhqy.aaa(document, cks2.gfy(), "SFMissileRadius"));
        element.appendChild(this.bhqy.aaa(document, string3, "SFDamageName"));
        element.appendChild(this.bhqy.aaa(document, string4, "SFDamageName2"));
        element.appendChild(this.bhqy.aaa(document, cks2.eyh(), "SFDamage"));
        element.appendChild(this.bhqy.aaa(document, n, "SFCannonInfoAmmo"));
        element.appendChild(this.bhqy.aaa(document, f, "SFCannonInfoMaxSpeed"));
        element.appendChild(this.bhqy.aaa(document, f2, "SFCannonInfoYawTurnAngle"));
        element.appendChild(this.bhqy.aaa(document, f3, "SFCannonInfoPitchTurnAngle"));
        element.appendChild(this.bhqy.aaa(document, f4, "SFCannonInfoAccelerationTime"));
        element.appendChild(this.bhqy.aaa(document, f5, "SFCannonInfoReloadTimer"));
        element.appendChild(this.bhqy.aaa(document, string5, "SFCannonInfoSpawnEffect"));
        element.appendChild(this.bhqy.aaa(document, string6, "SFCannonInfoDamageEffect"));
        element.appendChild(this.bhqy.aaa(document, string7, "SFCannonInfoKillEffect"));
        element.appendChild(this.bhqy.aaa(document, string8, "SFCannonInfoNoAmmoEffect"));
        return element;
    }
}

