// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class chs {
    public SFGUID GUID = null;
    public SFGUID pdx = null;
    public String FirstName = null;
    public String LastName = null;
    public String fjk = null;
    public String han = null;
    public String hao = null;
    public String hap = null;
    public String haq = null;
    public boolean pdy = false;

    public void aaa(asq[] asqArray) {
        assert (asqArray != null);
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) {
                nhv.aav(5, "SFTitleCollection", "handlePropertyUpdates() PropertyUpdate " + i + " is null for object " + String.valueOf(this.GUID));
                continue;
            }
            this.aaa(asqArray[i]);
        }
    }

    private void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.FirstName = ((asu)asq2).Value;
                break;
            }
            case 2: {
                this.LastName = ((asu)asq2).Value;
                break;
            }
            case 3: {
                this.fjk = ((asu)asq2).Value;
                break;
            }
            case 4: {
                this.han = ((asu)asq2).Value;
                break;
            }
            case 5: {
                this.hao = ((asu)asq2).Value;
                break;
            }
            case 6: {
                this.hap = ((asu)asq2).Value;
                break;
            }
            case 7: {
                this.haq = ((asu)asq2).Value;
                break;
            }
            default: {
                nhv.aav(5, "SFTitleCollection", "handlePropertyUpdate() Invalid propertyID provided: " + asq2.dhv);
                assert (false);
                return;
            }
        }
    }
}

