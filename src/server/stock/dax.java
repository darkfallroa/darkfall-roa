// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class dax {
    public static final hhc eln = jtj.eln;
    private cuj bB = new cuj();
    private dux ResourceTree = hsj.bvJ();

    public void a(String string, Map map2) {
        dkh.c(0, "SFPaperDollWriter", "writePaperdollItemMap() FilePath: '" + string + "'");
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "XML", eln);
        document.appendChild(element);
        ArrayList arrayList = kvs.cgy();
        Iterator<Object> iterator = map2.values().iterator();
        int n2 = this.ResourceTree.getType("r_Armor Full Plate");
        while (iterator.hasNext()) {
            kzt kzt2 = (kzt)iterator.next();
            arrayList.add(kzt2);
        }
        Collections.sort(arrayList, new atd(this));
        for (kzt kzt2 : arrayList) {
            Element element2 = this.a(document, kzt2);
            element.appendChild(element2);
        }
        gbw.b(document, new jtz(string));
    }

    public void b(String string, Map map2) {
        dkh.c(0, "SFPaperDollWriter", "writePaperdollItemNPCMap() FilePath: '" + string + "'");
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "XML", eln);
        document.appendChild(element);
        ArrayList arrayList = kvs.cgy();
        for (foz foz2 : map2.values()) {
            arrayList.add(foz2);
        }
        Collections.sort(arrayList, new atc(this));
        for (foz foz2 : arrayList) {
            Element element2 = this.a(document, foz2);
            element.appendChild(element2);
        }
        gbw.b(document, new jtz(string));
    }

    private Element a(Document document, kzt kzt2) {
        assert (kzt2 != null);
        Element element = document.createElement("SFPaperdollItem");
        element.setAttribute("ResourceName", kzt2.getResourceName());
        jie[] jieArray = kzt2.cjh();
        int n2 = jieArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            element.appendChild(this.a(document, jieArray[i2]));
        }
        return element;
    }

    private Element a(Document document, foz foz2) {
        assert (foz2 != null);
        Element element = document.createElement("SFPaperdollItemNPC");
        element.setAttribute("ResourceName", foz2.getResourceName());
        element.setAttribute("NPCName", foz2.mN());
        jie[] jieArray = foz2.cjh();
        int n2 = jieArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            element.appendChild(this.a(document, jieArray[i2]));
        }
        return element;
    }

    private Element a(Document document, jie jie2) {
        assert (jie2 != null);
        Element element = document.createElement("SFMeshItem");
        switch (jie2.bQk()) {
            case ATTACHED_MESHITEM: {
                gxi gxi2 = (gxi)jie2;
                this.a(document, gxi2, element);
                element.setAttribute("PriorityLevelName", gxi2.aKc().name());
                element.setAttribute("AttachPointName", gxi2.getAttachPointName());
                element.setAttribute("FileName", gxi2.getFileName());
                break;
            }
            case DUMMY_MESHITEM: {
                hdh hdh2 = (hdh)jie2;
                this.a(document, hdh2, element);
                element.setAttribute("PriorityLevelName", hdh2.boL().name());
                break;
            }
            case SUBSET_MESHITEM: {
                cca cca2 = (cca)jie2;
                this.a(document, cca2, element);
                element.setAttribute("PriorityLevelName", cca2.abu().name());
                element.setAttribute("FileName", cca2.getFileName());
                break;
            }
            default: {
                dkh.c(5, "SFPaperDollWriter", "createSFMeshItemElement() Invalid meshitem found: " + (Object)((Object)jie2.bQk()));
                assert (false);
                break;
            }
        }
        return element;
    }

    private Element a(Document document, jie jie2, Element element) {
        assert (jie2 != null);
        assert (jie2.bQl() != null);
        assert (element != null);
        element.setAttribute("MeshItemName", jie2.getName());
        element.setAttribute("SubsetName", jie2.bQn());
        sd[] sdArray = jie2.bQl();
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            element.appendChild(this.a(document, sdArray[i2]));
        }
        return element;
    }

    private Element a(Document document, sd sd2) {
        assert (sd2 != null);
        Element element = document.createElement("SFMaterialShaderPair");
        element.setAttribute("MaterialID", Integer.toString(sd2.aQ()));
        element.setAttribute("PriorityLevelName", sd2.mY().name());
        element.appendChild(this.a(document, sd2.mZ()));
        element.appendChild(this.a(document, sd2.na()));
        return element;
    }

    private Element a(Document document, cc cc2) {
        assert (cc2 != null);
        assert (cc2.aR().length <= 1);
        Element element = document.createElement("SFMaterialItem");
        String[] stringArray = cc2.aR();
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 == 0) {
                element.setAttribute("TextureName", stringArray[i2]);
                continue;
            }
            element.setAttribute("TextureName" + (i2 + 1), stringArray[i2]);
        }
        return element;
    }

    private Element a(Document document, ksa ksa2) {
        assert (ksa2 != null);
        Element element = document.createElement("SFShaderItem");
        element.setAttribute("ShaderName", ksa2.kG());
        return element;
    }
}

