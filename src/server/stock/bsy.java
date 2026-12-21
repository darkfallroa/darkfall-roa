// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bsy {
    private int ResourceType;
    private int cOU = -1;
    private String AttachPointName;
    private List cOV = kvs.cgy();

    public void je(int n2) {
        this.cOV.add(n2);
    }

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final int VR() {
        return this.cOU;
    }

    public final void jf(int n2) {
        this.cOU = n2;
    }

    public final String getAttachPointName() {
        return this.AttachPointName;
    }

    public final void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public final List VS() {
        return this.cOV;
    }

    public final void P(List list) {
        this.cOV = list;
    }
}

