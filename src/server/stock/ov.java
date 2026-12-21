// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class ov {
    private String Kd;
    private String[] Ke;

    public String[] ly() {
        return this.Ke;
    }

    public void d(String[] stringArray) {
        this.Ke = stringArray;
    }

    public List lz() {
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.Ke.length; ++i2) {
            String string = this.Ke[i2];
            arrayList.add(string);
        }
        return arrayList;
    }

    public String lA() {
        return this.Kd;
    }

    public void av(String string) {
        this.Kd = string;
    }

    public String toString() {
        String string = "AnimSetName = " + this.Kd + ", BoneNames = ";
        for (int i2 = 0; i2 < this.Ke.length; ++i2) {
            String string2 = this.Ke[i2];
            string = string + "[" + string2 + "], ";
        }
        return string;
    }
}

