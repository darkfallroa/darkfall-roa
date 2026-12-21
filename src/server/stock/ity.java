// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class ity {
    private static final String jhp = hip.igT + "xml-files/gamelogicinfo/" + "cannoninfolist.xml";
    public static final hhc ly = dpl.ly;
    private cuj bB = new cuj();

    public void bKg() {
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFXML", ly);
        document.appendChild(element);
        Iterator iterator = hsj.bvV().keySet().iterator();
        cvt cvt2 = null;
        while (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            cvt2 = (cvt)hsj.bvV().get(n2);
            element.appendChild(this.a(document, cvt2));
        }
        gbw.b(document, new jtz(jhp));
    }

    private Element a(Document document, cvt cvt2) {
        assert (false) : "NOT UPDATED!";
        Element element = document.createElement("SFCannonInfo");
        String string = hsj.bvJ().getName(cvt2.br());
        String string2 = cvt2.akl();
        String string3 = hsj.bvG().getName(cvt2.aki());
        String string4 = hsj.bvG().getName(cvt2.aks());
        int n2 = cvt2.akn();
        float f2 = cvt2.ako();
        float f3 = cvt2.akq();
        float f4 = cvt2.akp();
        float f5 = cvt2.akm();
        float f6 = cvt2.akr();
        String string5 = cvt2.akv();
        String string6 = cvt2.akt();
        String string7 = cvt2.aku();
        String string8 = cvt2.akw();
        element.appendChild(this.bB.a(document, string, "SFResourceName"));
        element.appendChild(this.bB.a(document, string2, "SFMissileInfoName"));
        element.appendChild(this.bB.a(document, cvt2.akj(), "SFMissileRadius"));
        element.appendChild(this.bB.a(document, string3, "SFDamageName"));
        element.appendChild(this.bB.a(document, string4, "SFDamageName2"));
        element.appendChild(this.bB.a(document, cvt2.akh(), "SFDamage"));
        element.appendChild(this.bB.c(document, n2, "SFCannonInfoAmmo"));
        element.appendChild(this.bB.a(document, f2, "SFCannonInfoMaxSpeed"));
        element.appendChild(this.bB.a(document, f3, "SFCannonInfoYawTurnAngle"));
        element.appendChild(this.bB.a(document, f4, "SFCannonInfoPitchTurnAngle"));
        element.appendChild(this.bB.a(document, f5, "SFCannonInfoAccelerationTime"));
        element.appendChild(this.bB.a(document, f6, "SFCannonInfoReloadTimer"));
        element.appendChild(this.bB.a(document, string5, "SFCannonInfoSpawnEffect"));
        element.appendChild(this.bB.a(document, string6, "SFCannonInfoDamageEffect"));
        element.appendChild(this.bB.a(document, string7, "SFCannonInfoKillEffect"));
        element.appendChild(this.bB.a(document, string8, "SFCannonInfoNoAmmoEffect"));
        return element;
    }
}

