// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;

public class hqu
implements ndu {
    private static final hhq anyr = hhq.akxy;
    private final SFGuiDarkfall anys;
    private final Map anyt = new HashMap();
    private rxy crkd;
    private final ndk anyu = new hqv(this);
    private boolean amkw;

    private rxy xun() {
        if (this.crkd == null) {
            this.crkd = new rxy(this.anys);
            this.anys.anux.aal(this.crkd);
        }
        return this.crkd;
    }

    public hqu(SFGuiDarkfall sFGuiDarkfall) {
        this.anys = sFGuiDarkfall;
        this.amkw = true;
        this.bal(true);
    }

    public void dispose() {
        assert (this.amkw);
        for (hqy hqy2 : this.anyt.values()) {
            hqy2.mhb();
        }
        this.anyt.clear();
        this.bal(false);
        this.amkw = false;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        assert (nfe.ahn(sFPersistence));
        return false;
    }

    private void bal(boolean bl) {
        this.anys.mfz().aogk.oge().aaa(bl, this.anyu);
    }

    void mha() {
        Object object;
        bpx[] bpxArray = this.anys.mfz().aogk.ogf();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < bpxArray.length; ++i) {
            Iterator<Object> iterator = bpxArray[i];
            SFGUID sFGUID = ((bpx)((Object)iterator)).mew;
            if (sFGUID == null) continue;
            hashMap.put(sFGUID, iterator);
        }
        LinkedList<SFGUID> linkedList = new LinkedList<SFGUID>();
        for (SFGUID sFGUID : this.anyt.keySet()) {
            if (hashMap.containsKey(sFGUID)) continue;
            linkedList.add(sFGUID);
        }
        for (SFGUID sFGUID : linkedList) {
            object = (hqy)this.anyt.get(sFGUID);
            ((hqy)object).mhb();
            this.anyt.remove(sFGUID);
        }
        for (SFGUID sFGUID : hashMap.keySet()) {
            if (this.anyt.containsKey(sFGUID)) continue;
            object = (bpx)hashMap.get(sFGUID);
            assert (((bpx)object).mew == sFGUID);
            hqy hqy2 = this.aaa((bpx)object);
            if (hqy2 == null) continue;
            this.anyt.put(sFGUID, hqy2);
        }
    }

    private hqy aaa(bpx bpx2) {
        if (bpx2 instanceof bpy) {
            return this.aaa((bpy)bpx2);
        }
        assert (false) : "unknown confirmation request: " + String.valueOf(bpx2);
        return null;
    }

    private hqy aaa(bpy bpy2) {
        boolean bl = false;
        if (bpy2.mez.length == 0) {
            return null;
        }
        if (bpy2.mez.length >= 2) {
            bl = true;
        }
        String string = bpy2.Title == null ? "Confirmation" : bpy2.Title;
        String string2 = bpy2.Caption == null ? "" : bpy2.Caption;
        int n = string2.indexOf("::");
        if (n >= 0) {
            if (bpy2.Title == null) {
                string = string2.substring(0, n);
            }
            string2 = string2.substring(n + 2);
        }
        return new hqw(this.anys, this.xun(), bpy2.mew, bpy2.mez, string, string2, bpy2.mex);
    }
}

