// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class bkz {
    private ArrayList kts = new ArrayList();

    public void aaa(bky bky2) {
        this.kts.add(bky2);
    }

    public String toString() {
        return "SFChatFilterMatchList[" + this.kts.size() + " elements]";
    }

    public boolean aac(bla bla2) {
        for (int i = 0; i < this.kts.size(); ++i) {
            if (((bky)this.kts.get(i)).aac(bla2)) continue;
            return false;
        }
        return true;
    }
}

