// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class iup {
    private SFGUID aNO = null;
    private int ResourceType = 0;
    private int jW = 0;
    private gkw[] lv = null;
    private ajo[] eJx = null;

    public SFGUID brV() {
        return this.aNO;
    }

    public void kp(SFGUID sFGUID) {
        this.aNO = sFGUID;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    public gkw[] apb() {
        return this.lv;
    }

    public ajo[] bKv() {
        return this.eJx;
    }

    public void c(gkw gkw2) {
        if (gkw2 == null) {
            return;
        }
        assert (gkw2.GUID != null);
        assert (gkw2.ResourceType > 0);
        assert (gkw2.jW > 0);
        assert (!this.kq(gkw2.GUID));
        if (this.lv == null) {
            this.lv = new gkw[]{gkw2};
            return;
        }
        gkw[] gkwArray = new gkw[this.lv.length + 1];
        System.arraycopy(this.lv, 0, gkwArray, 0, this.lv.length);
        gkwArray[this.lv.length] = gkw2;
        this.lv = gkwArray;
    }

    public void a(ajo ajo2) {
        if (ajo2 == null) {
            return;
        }
        assert (!this.b(ajo2));
        if (this.eJx == null) {
            this.eJx = new ajo[]{ajo2};
            return;
        }
        ajo[] ajoArray = new ajo[this.eJx.length + 1];
        System.arraycopy(this.eJx, 0, ajoArray, 0, this.eJx.length);
        ajoArray[this.eJx.length] = ajo2;
        this.eJx = ajoArray;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        assert (this.ResourceType > 0);
        assert (this.jW > 0);
        assert (this.lv != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceQueryInfo: InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" ItemInfos=[");
        int n2 = this.lv.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.lv[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private boolean kq(SFGUID sFGUID) {
        if (this.lv == null) {
            return false;
        }
        int n2 = this.lv.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.lv[i2].GUID.equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    private boolean b(ajo ajo2) {
        if (this.eJx == null) {
            return false;
        }
        int n2 = this.eJx.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.eJx[i2].equals(ajo2)) continue;
            return true;
        }
        return false;
    }
}

