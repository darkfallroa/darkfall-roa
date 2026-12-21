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
import spenefett.util.SFGUID;

public class hrh {
    private final String aca = hip.igT + "xml-files/objectspace/";
    protected krm aD = new krm();
    private final hhc bA = new hhc(0, 1);
    protected boolean ivw = false;
    private String erm = null;
    private String ivx = null;

    public void d(guv guv2) {
        String string = this.aca + guv2.getObjectDescriptionFilename();
        guv2.setObjectDescriptionFilename(guv2.getObjectDescriptionFilename());
        jtz jtz2 = new jtz(string);
        if (!jtz2.bUC().exists()) {
            kqo.ap(jtz2.bUC());
        }
        this.ivx = jtz2.bUC().getName();
        this.erm = guv2.getObjectDescriptionFilename();
        assert (this.erm != null);
        boolean bl2 = false;
        Document document = this.aD.ajB();
        Element element = document.createElement("SFObjectSpace");
        document.appendChild(element);
        this.a(element, this.aD.b(document, guv2.getGUID()));
        this.a(element, this.aD.a(document, this.bA));
        this.a(element, this.aD.a(document, guv2.isActive(), "Active"));
        this.a(element, this.aD.a(document, guv2.isLocked(), "Locked"));
        this.a(element, this.aD.a(document, this.ivw, "Inlined"));
        this.a(element, this.aD.c(document, guv2.bkB(), "ObjectSpaceType"));
        ArrayList arrayList = null;
        List list = guv2.DU();
        arrayList = list == null ? new ArrayList() : new ArrayList(list);
        ArrayList arrayList2 = new ArrayList(guv2.bky());
        ArrayList arrayList3 = kvs.cgy();
        for (kof kof2 : arrayList2) {
            if (!(kof2 instanceof gqn)) continue;
            arrayList3.addAll(this.a((gqn)kof2, arrayList2, arrayList));
        }
        arrayList2.removeAll(arrayList3);
        arrayList.removeAll(arrayList3);
        Object object = null;
        for (int i2 = 0; i2 < arrayList2.size(); ++i2) {
            object = (kof)arrayList2.get(i2);
            if (object instanceof bgm || !((kof)object).isWorldbuilderSaveable()) continue;
            this.a(bl2, document, element, arrayList, arrayList2, (kof)object);
        }
        for (abg abg2 : arrayList) {
            if (abg2.getRelationType() == 1028) continue;
            this.a(element, this.aD.a(document, abg2, bl2));
        }
        gbw.b(document, jtz2);
    }

    protected void a(boolean bl2, Document document, Element element, List list, List list2, kof kof2) {
        int n2 = kof2.getObjectType();
        switch (n2) {
            case 29: 
            case 38: {
                int n3 = ((gqn)kof2).bif();
                if (!this.ivw) {
                    this.a(element, this.aD.a(document, (gqn)kof2, bl2));
                    break;
                }
                list2.addAll(this.a((gqn)kof2));
                break;
            }
            case 10: {
                this.a(element, this.aD.a(document, (brk)kof2, bl2));
                break;
            }
            case 5: 
            case 24: {
                this.a(element, this.aD.a(document, (izh)kof2, bl2));
                break;
            }
            case 13: {
                this.a(element, this.aD.a(document, (igg)kof2, bl2));
                break;
            }
            case 3: {
                this.a(element, this.aD.a(document, (gqz)kof2, bl2));
                break;
            }
            case 8: {
                this.a(element, this.aD.a(document, (afc)kof2, bl2));
                break;
            }
            case 33: {
                this.a(element, this.aD.a(document, (izm)kof2, bl2));
                break;
            }
            case 9: {
                this.a(element, this.aD.a(document, (hyj)kof2, bl2));
                break;
            }
            case 37: {
                if (((abg)kof2).getRelationType() == 1028) break;
                this.a(element, this.aD.a(document, (abg)kof2, bl2));
                break;
            }
            case 28: {
                this.a(element, this.aD.a(document, (esw)kof2, bl2));
                break;
            }
            case 35: {
                this.a(element, this.aD.a(document, (gsb)kof2, bl2));
                break;
            }
            case 36: {
                this.a(element, this.aD.a(document, (bjs)kof2, bl2));
                break;
            }
            case 47: {
                this.a(element, this.aD.a(document, (arf)kof2, bl2));
                break;
            }
            case 50: {
                this.a(element, this.aD.a(document, (kbh)kof2, bl2));
                break;
            }
            case 51: {
                this.a(element, this.aD.a(document, (drw)kof2, bl2));
                break;
            }
            case 58: {
                this.a(element, this.aD.a(document, (gbc)kof2, bl2));
                break;
            }
            case 59: {
                this.a(element, this.aD.a(document, (dpe)kof2, bl2));
                break;
            }
            case 23: {
                this.a(element, this.aD.a(document, (dwv)kof2, this.ivx, bl2));
                break;
            }
            case 69: {
                this.a(element, this.aD.a(document, (esk)kof2, bl2));
                break;
            }
            case 74: {
                this.a(element, this.aD.a(document, (lyr)kof2, bl2));
                break;
            }
            case 53: {
                cwp cwp2 = (cwp)kof2;
                if (cwp2.getObjectDescriptionFilename() == null || cwp2.getObjectDescriptionFilename().equals("n/a")) break;
                this.a(element, this.aD.a(document, cwp2, bl2));
                break;
            }
            case 135: {
                this.a(element, this.aD.a(document, (lhm)kof2, bl2));
                break;
            }
            case 46: {
                this.a(element, this.aD.a(document, (fy)kof2, bl2));
                break;
            }
            case 45: {
                this.a(element, this.aD.a(document, (hnl)kof2, bl2));
                break;
            }
            case 106: {
                this.a(element, this.aD.a(document, (jrm)kof2, bl2));
                break;
            }
            case 94: {
                this.a(element, this.aD.a(document, (dcy)kof2, bl2));
                break;
            }
            case 120: {
                this.a(element, this.aD.a(document, (foe)kof2, bl2));
                break;
            }
            case 121: {
                this.a(element, this.aD.a(document, (gjn)kof2, bl2));
                break;
            }
            case 140: {
                this.a(element, this.aD.a(document, (jta)kof2, bl2));
                break;
            }
            case 144: {
                this.a(element, this.aD.a(document, (ibx)kof2, bl2));
                break;
            }
            case 141: {
                this.a(element, this.aD.a(document, (kzr)kof2, bl2));
                break;
            }
            case 142: {
                break;
            }
        }
    }

    private List a(gqn gqn2) {
        ArrayList arrayList = kvs.cgy();
        Map map2 = gqn2.bii();
        Iterator iterator = map2.values().iterator();
        Object var5_5 = null;
        while (iterator.hasNext()) {
            List list;
            Object v2 = iterator.next();
            if (!(v2 instanceof kof)) continue;
            if (v2 instanceof esw && (list = ((esw)v2).getObserverObjects()) != null && !list.isEmpty()) {
                Object var8_8 = null;
                abg abg2 = null;
                int n2 = list.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    abg2 = new abg(((esw)v2).getGUID(), (SFGUID)list.get(i2), 1025);
                    abg2.setGUID(lp.hR().aO(((esw)v2).getGUID().getObjectSpaceGUID()).DT());
                    arrayList.add(abg2);
                }
            }
            arrayList.add(v2);
        }
        return arrayList;
    }

    protected void a(Element element, Element element2) {
        if (element != null && element2 != null) {
            element.appendChild(element2);
        }
    }

    private List a(gqn gqn2, List list, List list2) {
        ArrayList arrayList = kvs.Il(50);
        this.b(gqn2, list, arrayList);
        return arrayList;
    }

    private void b(gqn gqn2, List list, List list2) {
        List list3 = gqn2.bih();
        kof kof2 = null;
        kof kof3 = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kof2 = (kof)list.get(i2);
            int n3 = list3.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                kof3 = (kof)list3.get(i3);
                if (kof3 instanceof gqn && !list2.contains(kof3)) {
                    this.b((gqn)kof3, list, list2);
                }
                if (!kof2.equals(kof3) || list2.contains(kof2)) continue;
                list2.add(kof3);
            }
        }
    }

    public boolean buj() {
        return this.ivw;
    }

    public void lw(boolean bl2) {
        this.ivw = bl2;
    }
}

