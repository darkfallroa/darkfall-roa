// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class qwn {
    private static final String cjou = "SFObeliskTerritoryBuffManager";
    private final aiq cjov;
    private final Map cjow = ner.rzk();
    private final Map cjox = ner.rzk();
    private int cjoy = Integer.MIN_VALUE;
    private int cjoz = Integer.MIN_VALUE;
    private SFGUID cjpa = null;
    private int cjpb = Integer.MIN_VALUE;

    public qwn(aiq aiq2) {
        this.cjov = aiq2;
    }

    public void afj(int n) {
        int n2;
        int n3 = qbx.qrp();
        SFGUID sFGUID = this.cjov.auz();
        int n4 = n2 = this.cjov.bbc() != null ? this.cjov.bbc().ordinal() : 0;
        if (n3 == this.cjoy && n == this.cjoz && n2 == this.cjpb && qwn.adh(sFGUID, this.cjpa)) {
            return;
        }
        this.cjoy = n3;
        this.cjoz = n;
        this.cjpa = sFGUID;
        this.cjpb = n2;
        this.aaf(n, sFGUID, n2);
    }

    public void bjr() {
        this.ahi(new ArrayList(this.cjow.keySet()));
        this.cjoy = Integer.MIN_VALUE;
        this.cjoz = Integer.MIN_VALUE;
        this.cjpa = null;
        this.cjpb = Integer.MIN_VALUE;
    }

    private void aaf(int n, SFGUID sFGUID, int n2) {
        Map map2 = qbx.aag(n, sFGUID, n2);
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry entry : this.cjox.entrySet()) {
            Float object = (Float)map2.get(entry.getKey());
            if (object != null && object.floatValue() == ((Float)entry.getValue()).floatValue()) continue;
            arrayList.add((Integer)entry.getKey());
        }
        this.ahi(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map2.entrySet()) {
            if (this.cjow.containsKey(entry.getKey())) continue;
            SFGUID sFGUID2 = this.cjov.getMessageDelegator().kbu();
            azz azz2 = this.aaa((Integer)entry.getKey(), ((Float)entry.getValue()).floatValue(), sFGUID2, sFGUID);
            if (azz2 == null) continue;
            this.cjow.put((Integer)entry.getKey(), sFGUID2);
            this.cjox.put((Integer)entry.getKey(), (Float)entry.getValue());
            arrayList2.add(azz2);
        }
        if (!arrayList2.isEmpty()) {
            Map.Entry entry;
            entry = (gbd)this.cjov.getMessageDelegator().aap(5377, this.cjov.getGUID(), this.cjov.getGUID());
            ((gbd)((Object)entry)).airo = true;
            ((gbd)((Object)entry)).airp = arrayList2.toArray(new azz[arrayList2.size()]);
            this.cjov.getMessageDelegator().abd((SFMessageBase)((Object)entry));
        }
    }

    private void ahi(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        for (Integer n : list) {
            SFGUID sFGUID = (SFGUID)this.cjow.remove(n);
            this.cjox.remove(n);
            if (sFGUID == null) continue;
            arrayList.add(sFGUID);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        gbh gbh2 = (gbh)this.cjov.getMessageDelegator().aap(5379, this.cjov.getGUID(), this.cjov.getGUID());
        gbh2.nlw = arrayList.toArray(new SFGUID[arrayList.size()]);
        gbh2.airo = true;
        gbh2.xqc = null;
        this.cjov.getMessageDelegator().abd(gbh2);
    }

    private azz aaa(int n, float f, SFGUID sFGUID, SFGUID sFGUID2) {
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        if (nfl2 == null || nfl2.sau() == null || nfl2.sau().length == 0) {
            nhv.aav(5, cjou, "createObeliskModifier() effect tree has no entry for type " + n + " -- buff skipped");
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(sFGUID);
        azz2.abc(-2.0);
        azz2.aou(6);
        azz2.aiv(sFGUID2 != null ? sFGUID2 : this.cjov.getGUID());
        azz2.aox(SFResourceConstants.uxx);
        azz2.apa(n);
        azz2.aov(2);
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.whc);
        return azz2;
    }

    private static boolean adh(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return sFGUID2 == null;
        }
        return sFGUID.equals(sFGUID2);
    }
}

