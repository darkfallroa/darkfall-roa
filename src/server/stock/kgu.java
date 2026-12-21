// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class kgu
extends MouseAdapter {
    final /* synthetic */ bwc aze;

    kgu(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        Object e2 = bwc.a(this.aze).getSelectedValue();
        if (e2 != null) {
            bwc.b(this.aze).clear();
            bwc.c(this.aze).setListData(bwc.b(this.aze));
            bwc.d(this.aze).clear();
            bwc.e(this.aze).setListData(bwc.d(this.aze));
            String string = "r_" + e2.toString();
            int n2 = hsj.bvJ().getType(string);
            Map map2 = hsj.bwv();
            csg csg2 = (csg)map2.get(n2);
            if (csg2 != null) {
                List list;
                Object object;
                List list2 = csg2.dYz;
                if (list2 != null) {
                    for (int i2 = 0; i2 < list2.size(); ++i2) {
                        Object e3 = list2.get(i2);
                        if (e3 instanceof imr) {
                            object = (imr)e3;
                            int n3 = ((imr)object).ResourceType;
                            float f2 = ((imr)object).Probability;
                            String string2 = lft.Jn(n3);
                            bwc.b(this.aze).add(string2 + " : " + f2);
                            continue;
                        }
                        if (!(e3 instanceof ArrayList)) continue;
                        object = (ArrayList)e3;
                        for (imr imr2 : object) {
                            int n4 = imr2.ResourceType;
                            float f3 = imr2.Probability;
                            String string3 = lft.Jn(n4);
                            bwc.b(this.aze).add("Random : " + string3 + " : " + f3);
                        }
                    }
                    bwc.c(this.aze).setListData(bwc.b(this.aze));
                }
                if ((list = csg2.dYA) != null) {
                    for (int i3 = 0; i3 < list.size(); ++i3) {
                        Object object2;
                        object = list.get(i3);
                        if (object instanceof imr) {
                            object2 = (imr)object;
                            int n5 = ((imr)object2).ResourceType;
                            float f4 = ((imr)object2).Probability;
                            String string4 = lft.Jn(n5);
                            bwc.d(this.aze).add(string4 + " : " + f4);
                            continue;
                        }
                        object2 = (ArrayList)object;
                        Iterator iterator = ((ArrayList)object2).iterator();
                        while (iterator.hasNext()) {
                            imr imr3 = (imr)iterator.next();
                            int n6 = imr3.ResourceType;
                            float f5 = imr3.Probability;
                            String string5 = lft.Jn(n6);
                            bwc.d(this.aze).add("Random : " + string5 + " : " + f5);
                        }
                    }
                    bwc.e(this.aze).setListData(bwc.d(this.aze));
                }
            }
        }
    }
}

