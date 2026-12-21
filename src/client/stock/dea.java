// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class dea {
    public int ResourceType = 0;
    public int gjm = 0;
    public int ngp = 0;
    public int ngo = 0;
    public float Probability = 0.0f;
    public afm[] caq = null;
    public ddq[] uap = null;
    public dea[] uaq = null;
    public int uar = 0;
    private int uas = SFResourceConstants.uas;
    public String tvw = "";

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String getDisplayName() {
        return SFResourceConstants.brt(this.ResourceType);
    }

    public int ifw() {
        if (this.uas < this.uar) {
            return this.uar;
        }
        return this.uas;
    }

    public void bqh(int n) {
        this.uas = n;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Arrays.hashCode(this.caq);
        n2 = 31 * n2 + Arrays.hashCode(this.uaq);
        n2 = 31 * n2 + Arrays.hashCode(this.uap);
        n2 = 31 * n2 + this.ngp;
        n2 = 31 * n2 + this.ngo;
        n2 = 31 * n2 + Float.floatToIntBits(this.Probability);
        n2 = 31 * n2 + this.gjm;
        n2 = 31 * n2 + this.ResourceType;
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        dea dea2 = (dea)object;
        if (this.ResourceType != dea2.ResourceType) {
            return false;
        }
        if (this.gjm != dea2.gjm) {
            return false;
        }
        if (this.ngp != dea2.ngp) {
            return false;
        }
        if (this.ngo != dea2.ngo) {
            return false;
        }
        if (Float.floatToIntBits(this.Probability) != Float.floatToIntBits(dea2.Probability)) {
            return false;
        }
        if (!Arrays.equals(this.caq, dea2.caq)) {
            return false;
        }
        if (!Arrays.equals(this.uaq, dea2.uaq)) {
            return false;
        }
        return Arrays.equals(this.uap, dea2.uap);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLootableItemInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        if (this.gjm > 0) {
            stringBuilder.append(" Quantity=");
            stringBuilder.append(this.gjm);
        } else {
            stringBuilder.append(" MaxQuantity=");
            stringBuilder.append(this.ngp);
            stringBuilder.append(" MinQuantity=");
            stringBuilder.append(this.ngo);
        }
        stringBuilder.append(" Probability=");
        stringBuilder.append(this.Probability);
        return stringBuilder.toString();
    }

    public static dea aab(ceo ceo2) {
        dea dea2 = new dea();
        cdi cdi2 = (cdi)ceo2.orf;
        dea2.ResourceType = cdi2.getResourceType();
        dea2.gjm = cdi2.byd();
        dea2.caq = cdi2.foe();
        if (ceo2 instanceof ccp) {
            ceo[] ceoArray = ((ccp)ceo2).ogr;
            ArrayList<dea> arrayList = new ArrayList<dea>();
            for (ceo ceo3 : ceoArray) {
                dea dea3 = dea.aab(ceo3);
                arrayList.add(dea3);
            }
            dea2.uaq = arrayList.toArray(new dea[0]);
        }
        return dea2;
    }
}

