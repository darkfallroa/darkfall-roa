// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class sgg {
    final SFGuiManagerDarkfall cvkh;
    private final njj cvki;
    private final ndf cvkj = new sgh(this);

    public sgg(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.cvkh = sFGuiManagerDarkfall;
        this.cvki = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    void cqv(String string) {
        List list = jtc.chu(string);
        SFGuiDarkfall sFGuiDarkfall = this.cvkh.mkz();
        if (list.isEmpty() || sFGuiDarkfall == null) {
            return;
        }
        String[] stringArray = new String[list.size()];
        ndk[] ndkArray = new ndk[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            String string2 = ((String[])list.get(i))[0];
            stringArray[i] = ((String[])list.get(i))[1];
            ndkArray[i] = new sgi(this, string2);
        }
        sFGuiDarkfall.aaa(stringArray, ndkArray);
    }

    private void bal(boolean bl) {
        this.cvki.btpz.aab(bl, feg.class, this.cvkj);
    }
}

