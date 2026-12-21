// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class nmp {
    private String buek;
    private String[] btpw;

    public String[] sjq() {
        return this.btpw;
    }

    public void aca(String[] stringArray) {
        this.btpw = stringArray;
    }

    public List smq() {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.btpw.length; ++i) {
            String string = this.btpw[i];
            arrayList.add(string);
        }
        return arrayList;
    }

    public String smr() {
        return this.buek;
    }

    public void btk(String string) {
        this.buek = string;
    }

    public String toString() {
        String string = "AnimSetName = " + this.buek + ", BoneNames = ";
        for (int i = 0; i < this.btpw.length; ++i) {
            String string2 = this.btpw[i];
            string = string + "[" + string2 + "], ";
        }
        return string;
    }
}

