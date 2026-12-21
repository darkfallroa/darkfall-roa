// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class gif {
    private ArrayList hpo = new ArrayList();

    public void a(dgx dgx2) {
        this.hpo.add(dgx2);
    }

    public String toString() {
        return "SFChatFilterMatchList[" + this.hpo.size() + " elements]";
    }

    public boolean a(gul gul2) {
        for (int i2 = 0; i2 < this.hpo.size(); ++i2) {
            if (((dgx)this.hpo.get(i2)).a(gul2)) continue;
            return false;
        }
        return true;
    }
}

