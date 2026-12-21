// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jbd {
    public dbt EJ(int n2) {
        dbt dbt2 = null;
        switch (n2) {
            case 9473: {
                dkh.c(5, "SFCollectionMessageFactory", "createMessage() Can't create CollectionCreateMessage.");
                break;
            }
            case 9474: {
                dbt2 = new ehc();
                break;
            }
            case 9475: {
                dbt2 = new khn();
                break;
            }
            case 9476: {
                dbt2 = new hdk();
                break;
            }
            default: {
                dkh.c(5, "SFCollectionMessageFactory", "createMessage() Unhandled messagetype provided: " + n2);
                return null;
            }
        }
        return dbt2;
    }
}

