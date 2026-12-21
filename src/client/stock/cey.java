// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cey {
    private SFGUID odg = null;
    private int ResourceType = 0;
    private int gjm = 0;
    private cej[] oba = null;
    private ngg[] osj = null;

    public SFGUID fqq() {
        return this.odg;
    }

    public void att(SFGUID sFGUID) {
        this.odg = sFGUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public cej[] fqw() {
        return this.oba;
    }

    public ngg[] ftl() {
        return this.osj;
    }

    public void aah(cej cej2) {
        if (cej2 == null) {
            return;
        }
        assert (cej2.GUID != null);
        assert (cej2.ResourceType > 0);
        assert (cej2.gjm > 0);
        assert (!this.atu(cej2.GUID));
        if (this.oba == null) {
            this.oba = new cej[]{cej2};
            return;
        }
        cej[] cejArray = new cej[this.oba.length + 1];
        System.arraycopy(this.oba, 0, cejArray, 0, this.oba.length);
        cejArray[this.oba.length] = cej2;
        this.oba = cejArray;
    }

    public void aaa(ngg ngg2) {
        if (ngg2 == null) {
            return;
        }
        assert (!this.aab(ngg2));
        if (this.osj == null) {
            this.osj = new ngg[]{ngg2};
            return;
        }
        ngg[] nggArray = new ngg[this.osj.length + 1];
        System.arraycopy(this.osj, 0, nggArray, 0, this.osj.length);
        nggArray[this.osj.length] = ngg2;
        this.osj = nggArray;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        assert (this.ResourceType > 0);
        assert (this.gjm > 0);
        assert (this.oba != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceQueryInfo: InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" ItemInfos=[");
        int n = this.oba.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.oba[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private boolean atu(SFGUID sFGUID) {
        if (this.oba == null) {
            return false;
        }
        int n = this.oba.length;
        for (int i = 0; i < n; ++i) {
            if (!this.oba[i].GUID.equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    private boolean aab(ngg ngg2) {
        if (this.osj == null) {
            return false;
        }
        int n = this.osj.length;
        for (int i = 0; i < n; ++i) {
            if (!this.osj[i].equals(ngg2)) continue;
            return true;
        }
        return false;
    }
}

