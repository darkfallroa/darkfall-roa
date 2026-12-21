// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cqd
extends cpb {
    public boolean gph = false;
    public float qmg = 0.0f;
    private cpa qmi = null;

    @Override
    public final cpa gqg() {
        return this.qmi;
    }

    public final void gum() {
        assert (this.qmi == null);
        this.qmi = new cpa();
    }

    public cqd gun() {
        cqd cqd2 = new cqd();
        cqd2.GUID = this.GUID;
        cqd2.ResourceType = this.ResourceType;
        cqd2.gph = this.gph;
        cqd2.qmg = this.qmg;
        cqd2.qno = this.qno;
        return cqd2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.gqv());
        stringBuilder.append("' Sheathed=");
        stringBuilder.append(this.gph);
        return stringBuilder.toString();
    }
}

