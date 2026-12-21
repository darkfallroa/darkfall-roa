// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public class klh {
    private Map kzy = kvs.cgz();

    private void initialize() {
    }

    public abg o(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        abg abg2 = null;
        switch (n2) {
            case 768: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1025: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1026: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1027: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1028: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1029: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1030: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1031: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1032: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1033: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1034: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1035: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            case 1036: {
                abg2 = new abg();
                abg2.setRelationType(n2);
                break;
            }
            default: {
                dkh.c(5, "SFRelationFactory", "createRelationObject() Invalid RelationType provided: " + n2);
                return null;
            }
        }
        abg2.aI(sFGUID);
        abg2.aJ(sFGUID2);
        return abg2;
    }

    private void h(abg abg2) {
        abg2.reset();
        if (this.kzy.containsKey(new Integer(abg2.getRelationType()))) {
            List list = (List)this.kzy.get(abg2.getRelationType());
            list.add(abg2);
        } else {
            ArrayList arrayList = kvs.cgy();
            arrayList.add(abg2);
            this.kzy.put(abg2.getRelationType(), arrayList);
        }
    }
}

