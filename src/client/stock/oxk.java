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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

class oxk
extends MouseAdapter {
    final /* synthetic */ oxh bzad;

    oxk(oxh oxh2) {
        this.bzad = oxh2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        Object e = this.bzad.byyu.getSelectedValue();
        if (e != null) {
            this.bzad.byzq.clear();
            this.bzad.byyt.setListData(this.bzad.byzq);
            this.bzad.byzr.clear();
            this.bzad.byzf.setListData(this.bzad.byzr);
            String string = "r_" + e.toString();
            int n = SFGamelogicInfo.sby().arm(string);
            Map map2 = SFGamelogicInfo.sdk();
            deb deb2 = (deb)map2.get(n);
            if (deb2 != null) {
                List list;
                Object object;
                List list2 = deb2.uat;
                if (list2 != null) {
                    for (int i = 0; i < list2.size(); ++i) {
                        Object e2 = list2.get(i);
                        if (e2 instanceof dea) {
                            object = (dea)e2;
                            int n2 = ((dea)object).ResourceType;
                            float f = ((dea)object).Probability;
                            String string2 = SFResourceConstants.brt(n2);
                            this.bzad.byzq.add(string2 + " : " + f);
                            continue;
                        }
                        if (!(e2 instanceof ArrayList)) continue;
                        object = (ArrayList)e2;
                        for (dea dea2 : object) {
                            int n3 = dea2.ResourceType;
                            float f = dea2.Probability;
                            String string3 = SFResourceConstants.brt(n3);
                            this.bzad.byzq.add("Random : " + string3 + " : " + f);
                        }
                    }
                    this.bzad.byyt.setListData(this.bzad.byzq);
                }
                if ((list = deb2.uau) != null) {
                    for (int i = 0; i < list.size(); ++i) {
                        Object object2;
                        object = list.get(i);
                        if (object instanceof dea) {
                            object2 = (dea)object;
                            int n4 = ((dea)object2).ResourceType;
                            float f = ((dea)object2).Probability;
                            String string4 = SFResourceConstants.brt(n4);
                            this.bzad.byzr.add(string4 + " : " + f);
                            continue;
                        }
                        object2 = (ArrayList)object;
                        Iterator iterator = ((ArrayList)object2).iterator();
                        while (iterator.hasNext()) {
                            dea dea3 = (dea)iterator.next();
                            int n5 = dea3.ResourceType;
                            float f = dea3.Probability;
                            String string5 = SFResourceConstants.brt(n5);
                            this.bzad.byzr.add("Random : " + string5 + " : " + f);
                        }
                    }
                    this.bzad.byzf.setListData(this.bzad.byzr);
                }
            }
        }
    }
}

