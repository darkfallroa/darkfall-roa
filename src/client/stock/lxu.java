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
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxu {
    public static final nmk bill = lxk.bikj;
    private lrs bhqy = new lrs();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void aad(String string, Map map2) {
        nhv.aav(0, "SFPaperDollWriter", "writePaperdollItemMap() FilePath: '" + string + "'");
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "XML", bill);
        document.appendChild(element);
        ArrayList arrayList = ner.rzj();
        Iterator<Object> iterator = map2.values().iterator();
        int n = this.ResourceTree.arm("r_Armor Full Plate");
        while (iterator.hasNext()) {
            cpo cpo2 = (cpo)iterator.next();
            arrayList.add(cpo2);
        }
        Collections.sort(arrayList, new lxv(this));
        for (cpo cpo2 : arrayList) {
            Element element2 = this.aaa(document, cpo2);
            element.appendChild(element2);
        }
        lrr.aaa(document, new lqo(string));
    }

    public void aae(String string, Map map2) {
        nhv.aav(0, "SFPaperDollWriter", "writePaperdollItemNPCMap() FilePath: '" + string + "'");
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "XML", bill);
        document.appendChild(element);
        ArrayList arrayList = ner.rzj();
        for (cpq cpq2 : map2.values()) {
            arrayList.add(cpq2);
        }
        Collections.sort(arrayList, new lxw(this));
        for (cpq cpq2 : arrayList) {
            Element element2 = this.aaa(document, cpq2);
            element.appendChild(element2);
        }
        lrr.aaa(document, new lqo(string));
    }

    private Element aaa(Document document, cpo cpo2) {
        assert (cpo2 != null);
        Element element = document.createElement("SFPaperdollItem");
        element.setAttribute("ResourceName", cpo2.gsl());
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        int n = sFMeshItemArray.length;
        for (int i = 0; i < n; ++i) {
            element.appendChild(this.aaa(document, sFMeshItemArray[i]));
        }
        return element;
    }

    private Element aaa(Document document, cpq cpq2) {
        assert (cpq2 != null);
        Element element = document.createElement("SFPaperdollItemNPC");
        element.setAttribute("ResourceName", cpq2.gsl());
        element.setAttribute("NPCName", cpq2.dyz());
        SFMeshItem[] sFMeshItemArray = cpq2.gsg();
        int n = sFMeshItemArray.length;
        for (int i = 0; i < n; ++i) {
            element.appendChild(this.aaa(document, sFMeshItemArray[i]));
        }
        return element;
    }

    private Element aaa(Document document, SFMeshItem sFMeshItem) {
        assert (sFMeshItem != null);
        Element element = document.createElement("SFMeshItem");
        switch (sFMeshItem.grk()) {
            case ATTACHED_MESHITEM: {
                cox cox2 = (cox)sFMeshItem;
                this.aaa(document, cox2, element);
                element.setAttribute("PriorityLevelName", cox2.gqm().name());
                element.setAttribute("AttachPointName", cox2.getAttachPointName());
                element.setAttribute("FileName", cox2.gqn());
                if (!cox2.wxp()) break;
                element.setAttribute("HidesShoulders", "1");
                break;
            }
            case DUMMY_MESHITEM: {
                cpd cpd2 = (cpd)sFMeshItem;
                this.aaa(document, cpd2, element);
                element.setAttribute("PriorityLevelName", cpd2.gqw().name());
                break;
            }
            case SUBSET_MESHITEM: {
                cqb cqb2 = (cqb)sFMeshItem;
                this.aaa(document, cqb2, element);
                element.setAttribute("PriorityLevelName", cqb2.gub().name());
                element.setAttribute("FileName", cqb2.guc());
                break;
            }
            default: {
                nhv.aav(5, "SFPaperDollWriter", "createSFMeshItemElement() Invalid meshitem found: " + String.valueOf((Object)sFMeshItem.grk()));
                assert (false);
                break;
            }
        }
        return element;
    }

    private Element aaa(Document document, SFMeshItem sFMeshItem, Element element) {
        assert (sFMeshItem != null);
        assert (sFMeshItem.grm() != null);
        assert (element != null);
        element.setAttribute("MeshItemName", sFMeshItem.gro());
        element.setAttribute("SubsetName", sFMeshItem.grp());
        cpj[] cpjArray = sFMeshItem.grm();
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            element.appendChild(this.aaa(document, cpjArray[i]));
        }
        return element;
    }

    private Element aaa(Document document, cpj cpj2) {
        assert (cpj2 != null);
        Element element = document.createElement("SFMaterialShaderPair");
        element.setAttribute("MaterialID", Integer.toString(cpj2.gra()));
        element.setAttribute("PriorityLevelName", cpj2.gre().name());
        element.appendChild(this.aaa(document, cpj2.grf()));
        element.appendChild(this.aaa(document, cpj2.grg()));
        return element;
    }

    private Element aaa(Document document, cpi cpi2) {
        assert (cpi2 != null);
        assert (cpi2.grb().length <= 1);
        Element element = document.createElement("SFMaterialItem");
        String[] stringArray = cpi2.grb();
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            if (i == 0) {
                element.setAttribute("TextureName", stringArray[i]);
                continue;
            }
            element.setAttribute("TextureName" + (i + 1), stringArray[i]);
        }
        return element;
    }

    private Element aaa(Document document, cpz cpz2) {
        assert (cpz2 != null);
        Element element = document.createElement("SFShaderItem");
        element.setAttribute("ShaderName", cpz2.gtz());
        return element;
    }
}

