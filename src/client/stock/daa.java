// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class daa
implements dtt {
    public static final String taw = "SFTimedDamageTrackerForVillage";
    private final Map tax = ner.rzk();
    private final nfo tay = new nfo();
    static final SFGUID taz = SFGUID.DUMMY_GUID;
    private static final double tba = 1.0;

    @Override
    public void aab(dtx dtx2) {
        nhv.acv(taw, String.format("onDamageEventInfoHarvested() Adding %f damage, player info: %s ", dtx2.jny(), dtx2.jnz()));
        this.aaa(dtx2.jnz(), dtx2.jny());
    }

    @Override
    public void aac(dtx dtx2) {
        nhv.acv(taw, String.format("onDamageEventInfoHarvested() Removing %f damage, player info: %s ", dtx2.jny(), dtx2.jnz()));
        this.aaa(dtx2.jnz(), -dtx2.jny());
    }

    private void aaa(dty dty2, double d) {
        daf daf2;
        double d2 = -d;
        SFGUID sFGUID = dty2.azj();
        if (sFGUID == null) {
            sFGUID = taz;
        }
        if ((daf2 = (daf)this.tax.get(sFGUID)) == null) {
            daf2 = new daf();
            this.tax.put(sFGUID, daf2);
        }
        daf2.aab(dty2, d2);
    }

    @Override
    public void apw(boolean bl) {
        this.tay.bpe(true);
    }

    public void aaa(ndk ndk2) {
        this.tay.aaa(true, ndk2);
    }

    public void aab(ndk ndk2) {
        this.tay.aaa(false, ndk2);
    }

    public daj hyi() {
        SFGUID sFGUID = this.hyj();
        if (sFGUID == null) {
            nhv.acz(taw, "getWinningPlayers() null winner party guid");
            return daj.hzf();
        }
        daf daf2 = (daf)this.tax.get(sFGUID);
        Map map2 = daf2.hyw();
        Set set2 = ner.rzl();
        if (sFGUID == taz) {
            ArrayList arrayList = new ArrayList(map2.entrySet());
            Collections.sort(arrayList, new dab(this));
            dty dty2 = (dty)arrayList.get(0).getKey();
            set2.add(dty2);
            return new daj(set2, dty2.auz());
        }
        for (Map.Entry entry : map2.entrySet()) {
            if ((Double)entry.getValue() < 1.0) continue;
            set2.add((dty)entry.getKey());
        }
        return new daj(set2, daf2.hyx());
    }

    private SFGUID hyj() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.tax.entrySet()) {
            if (!(((daf)entry.getValue()).hyv() > 1.0)) continue;
            arrayList.add(entry);
        }
        Collections.sort(arrayList, new dac(this));
        return arrayList.isEmpty() ? null : (SFGUID)((Map.Entry)arrayList.get(0)).getKey();
    }
}

