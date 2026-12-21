// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class lwb {
    private final String bihu = SFDarkfallConfig.bprh + "xml-files/objectspace/";
    protected lwk bihc = new lwk();
    private final nmk bihv = new nmk(0, 1);
    protected boolean bihw = false;
    private String ouw = null;
    private String bihx = null;

    public void aag(dxg dxg2) {
        String string = this.bihu + dxg2.getObjectDescriptionFilename();
        dxg2.setObjectDescriptionFilename(dxg2.getObjectDescriptionFilename());
        lqo lqo2 = new lqo(string);
        if (!lqo2.qlu().exists()) {
            lqq.aag(lqo2.qlu());
        }
        this.bihx = lqo2.qlu().getName();
        this.ouw = dxg2.getObjectDescriptionFilename();
        assert (this.ouw != null);
        boolean bl = false;
        Document document = this.bihc.qnj();
        Element element = document.createElement("SFObjectSpace");
        document.appendChild(element);
        this.aaa(element, this.bihc.aab(document, dxg2.getGUID()));
        this.aaa(element, this.bihc.aab(document, this.bihv));
        this.aaa(element, this.bihc.aaa(document, dxg2.isActive(), "Active"));
        this.aaa(element, this.bihc.aaa(document, dxg2.btd(), "Locked"));
        this.aaa(element, this.bihc.aaa(document, this.bihw, "Inlined"));
        this.aaa(element, this.bihc.aaa(document, dxg2.kca(), "ObjectSpaceType"));
        ArrayList arrayList = null;
        List list = dxg2.kbq();
        arrayList = list == null ? new ArrayList() : new ArrayList(list);
        ArrayList arrayList2 = new ArrayList(dxg2.kbr());
        ArrayList arrayList3 = ner.rzj();
        for (SFObject sFObject : arrayList2) {
            if (!(sFObject instanceof bps)) continue;
            arrayList3.addAll(this.aaa((bps)sFObject, arrayList2, arrayList));
        }
        arrayList2.removeAll(arrayList3);
        arrayList.removeAll(arrayList3);
        Object object = null;
        for (int i = 0; i < arrayList2.size(); ++i) {
            object = (SFObject)arrayList2.get(i);
            if (object instanceof bvw || !((SFObject)object).isWorldbuilderSaveable()) continue;
            this.aaa(bl, document, element, arrayList, arrayList2, (SFObject)object);
        }
        for (dyr dyr2 : arrayList) {
            if (dyr2.getRelationType() == 1028) continue;
            this.aaa(element, this.bihc.aaa(document, dyr2, bl));
        }
        lrr.aaa(document, lqo2);
    }

    protected void aaa(boolean bl, Document document, Element element, List list, List list2, SFObject sFObject) {
        int n = sFObject.getObjectType();
        switch (n) {
            case 29: 
            case 38: {
                int n2 = ((bps)sFObject).esk();
                if (!this.bihw) {
                    this.aaa(element, this.bihc.aaa(document, (bps)sFObject, bl));
                    break;
                }
                list2.addAll(this.aab((bps)sFObject));
                break;
            }
            case 10: {
                this.aaa(element, this.bihc.aaa(document, (dwd)sFObject, bl));
                break;
            }
            case 5: 
            case 24: {
                this.aaa(element, this.bihc.aaa(document, (duw)sFObject, bl));
                break;
            }
            case 13: {
                this.aaa(element, this.bihc.aaa(document, (SFAnimatedMeshObjectClient)sFObject, bl));
                break;
            }
            case 3: {
                this.aaa(element, this.bihc.aaa(document, (dpv)sFObject, bl));
                break;
            }
            case 8: {
                this.aaa(element, this.bihc.aaa(document, (dwg)sFObject, bl));
                break;
            }
            case 33: {
                this.aaa(element, this.bihc.aaa(document, (dvx)sFObject, bl));
                break;
            }
            case 9: {
                this.aaa(element, this.bihc.aaa(document, (dwi)sFObject, bl));
                break;
            }
            case 37: {
                if (((dyr)sFObject).getRelationType() == 1028) break;
                this.aaa(element, this.bihc.aaa(document, (dyr)sFObject, bl));
                break;
            }
            case 28: {
                this.aaa(element, this.bihc.aaa(document, (cgf)sFObject, bl));
                break;
            }
            case 35: {
                this.aaa(element, this.bihc.aaa(document, (dvy)sFObject, bl));
                break;
            }
            case 36: {
                this.aaa(element, this.bihc.aaa(document, (dwj)sFObject, bl));
                break;
            }
            case 47: {
                this.aaa(element, this.bihc.aaa(document, (dwk)sFObject, bl));
                break;
            }
            case 50: {
                this.aaa(element, this.bihc.aaa(document, (dvo)sFObject, bl));
                break;
            }
            case 51: {
                this.aaa(element, this.bihc.aaa(document, (dvp)sFObject, bl));
                break;
            }
            case 58: {
                this.aaa(element, this.bihc.aaa(document, (dvq)sFObject, bl));
                break;
            }
            case 59: {
                this.aaa(element, this.bihc.aaa(document, (dvs)sFObject, bl));
                break;
            }
            case 23: {
                this.aaa(element, this.bihc.aaa(document, (dwy)sFObject, this.bihx, bl));
                break;
            }
            case 69: {
                this.aaa(element, this.bihc.aaa(document, (dwe)sFObject, bl));
                break;
            }
            case 74: {
                this.aaa(element, this.bihc.aaa(document, (dwh)sFObject, bl));
                break;
            }
            case 53: {
                dwv dwv2 = (dwv)sFObject;
                if (dwv2.getObjectDescriptionFilename() == null || dwv2.getObjectDescriptionFilename().equals("n/a")) break;
                this.aaa(element, this.bihc.aaa(document, dwv2, bl));
                break;
            }
            case 135: {
                this.aaa(element, this.bihc.aaa(document, (SFAISpawntile)sFObject, bl));
                break;
            }
            case 46: {
                this.aaa(element, this.bihc.aaa(document, (dww)sFObject, bl));
                break;
            }
            case 45: {
                this.aaa(element, this.bihc.aaa(document, (dwx)sFObject, bl));
                break;
            }
            case 106: {
                this.aaa(element, this.bihc.aaa(document, (SFSphereShapeRepresentationObject)sFObject, bl));
                break;
            }
            case 94: {
                this.aaa(element, this.bihc.aaa(document, (dwl)sFObject, bl));
                break;
            }
            case 158: {
                this.aaa(element, this.bihc.aaa(document, (dwn)sFObject, bl));
                break;
            }
            case 120: {
                this.aaa(element, this.bihc.aaa(document, (dwp)sFObject, bl));
                break;
            }
            case 151: {
                this.aaa(element, this.bihc.aaa(document, (dwq)sFObject, bl));
                break;
            }
            case 121: {
                this.aaa(element, this.bihc.aaa(document, (dwr)sFObject, bl));
                break;
            }
            case 140: {
                this.aaa(element, this.bihc.aaa(document, (dwo)sFObject, bl));
                break;
            }
            case 144: {
                this.aaa(element, this.bihc.aaa(document, (dwu)sFObject, bl));
                break;
            }
            case 168: {
                this.aaa(element, this.bihc.aaa(document, (rsb)sFObject, bl));
                break;
            }
            case 141: {
                this.aaa(element, this.bihc.aaa(document, (dwt)sFObject, bl));
                break;
            }
            case 142: {
                break;
            }
        }
    }

    private List aab(bps bps2) {
        ArrayList arrayList = ner.rzj();
        Map map2 = bps2.esn();
        Iterator iterator = map2.values().iterator();
        Object var5_5 = null;
        while (iterator.hasNext()) {
            List list;
            Object v = iterator.next();
            if (!(v instanceof SFObject)) continue;
            if (v instanceof cgf && (list = ((cgf)v).getObserverObjects()) != null && !list.isEmpty()) {
                Object var8_8 = null;
                dyr dyr2 = null;
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    dyr2 = new dyr(((cgf)v).getGUID(), (SFGUID)list.get(i), 1025);
                    dyr2.setGUID(ngb.sbn().dwy(((cgf)v).getGUID().getObjectSpaceGUID()).kbu());
                    arrayList.add(dyr2);
                }
            }
            arrayList.add(v);
        }
        return arrayList;
    }

    protected void aaa(Element element, Element element2) {
        if (element != null && element2 != null) {
            element.appendChild(element2);
        }
    }

    private List aaa(bps bps2, List list, List list2) {
        ArrayList arrayList = ner.dwb(50);
        this.aab(bps2, list, arrayList);
        return arrayList;
    }

    private void aab(bps bps2, List list, List list2) {
        List list3 = bps2.esm();
        SFObject sFObject = null;
        SFObject sFObject2 = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            sFObject = (SFObject)list.get(i);
            int n2 = list3.size();
            for (int j = 0; j < n2; ++j) {
                sFObject2 = (SFObject)list3.get(j);
                if (sFObject2 instanceof bps && !list2.contains(sFObject2)) {
                    this.aab((bps)sFObject2, list, list2);
                }
                if (!sFObject.equals(sFObject2) || list2.contains(sFObject)) continue;
                list2.add(sFObject2);
            }
        }
    }

    public boolean qpq() {
        return this.bihw;
    }

    public void bjg(boolean bl) {
        this.bihw = bl;
    }
}

