// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class dys {
    private Map aaoz = ner.rzk();

    private void initialize() {
    }

    public dyr aat(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        dyr dyr2 = null;
        switch (n) {
            case 768: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1025: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1026: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1027: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1028: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1029: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1030: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1031: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1032: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1033: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1034: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1035: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            case 1036: {
                dyr2 = new dyr();
                dyr2.setRelationType(n);
                break;
            }
            default: {
                nhv.aav(5, "SFRelationFactory", "createRelationObject() Invalid RelationType provided: " + n);
                return null;
            }
        }
        dyr2.aiq(sFGUID);
        dyr2.air(sFGUID2);
        return dyr2;
    }

    private void aac(dyr dyr2) {
        dyr2.reset();
        if (this.aaoz.containsKey(new Integer(dyr2.getRelationType()))) {
            List list = (List)this.aaoz.get(dyr2.getRelationType());
            list.add(dyr2);
        } else {
            ArrayList arrayList = ner.rzj();
            arrayList.add(dyr2);
            this.aaoz.put(dyr2.getRelationType(), arrayList);
        }
    }
}

