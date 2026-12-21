// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ifq
extends jyq {
    private int ResourceType = 0;
    private int jW = 0;
    private SFGUID dD = null;
    private int iOh = 0;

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

    public SFGUID bb() {
        return this.dD;
    }

    public void g(SFGUID sFGUID) {
        this.dD = sFGUID;
    }

    public int bCy() {
        return this.iOh;
    }

    public void BS(int n2) {
        this.iOh = n2;
    }

    @Override
    public jyq vz() {
        return null;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dD);
        stringBuilder.append(" MinimumQuantityRequiredForNotification=");
        stringBuilder.append(this.iOh);
        return stringBuilder.toString();
    }
}

