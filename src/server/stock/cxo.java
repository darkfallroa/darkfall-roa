// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cxo {
    public SFGUID GUID = null;
    public SFGUID cKV = null;
    public String FirstName = null;
    public String LastName = null;
    public String K = null;
    public String aFl = null;
    public String egd = null;

    public void b(enm[] enmArray) {
        assert (enmArray != null);
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2] == null) {
                dkh.c(5, "SFTitleCollection", "handlePropertyUpdates() PropertyUpdate " + i2 + " is null for object " + this.GUID);
                continue;
            }
            this.b(enmArray[i2]);
        }
    }

    private void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.FirstName = ((cho)enm2).Value;
                break;
            }
            case 2: {
                this.LastName = ((cho)enm2).Value;
                break;
            }
            case 3: {
                this.K = ((cho)enm2).Value;
                break;
            }
            case 4: {
                this.aFl = ((cho)enm2).Value;
                break;
            }
            case 5: {
                this.egd = ((cho)enm2).Value;
                break;
            }
            default: {
                dkh.c(5, "SFTitleCollection", "handlePropertyUpdate() Invalid propertyID provided: " + enm2.tj);
                assert (false);
                return;
            }
        }
    }
}

