// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bnt
extends cgf
implements bnk {
    public static final String ljd = "SFClanGlobalAttributeBonusManager";
    private bnl lje;
    private Map ljf = ner.rzk();

    public bnt(bnl bnl2) {
        this.lje = bnl2;
    }

    @Override
    public void aaa(bnv bnv2) {
        if (bnv2.bla()) {
            this.alc(bnv2.ego());
        } else {
            this.ald(bnv2.ego());
        }
    }

    @Override
    public void aab(bnv bnv2) {
        this.alf(bnv2.ego());
    }

    @Override
    public void akf(SFGUID sFGUID) {
        this.alg(sFGUID);
    }

    @Override
    public void aaa(SFGUID sFGUID, int[] nArray, float[] fArray) {
        this.aac(sFGUID, nArray);
        this.aab(sFGUID, nArray, fArray);
    }

    private void alc(SFGUID sFGUID) {
        this.ale(sFGUID);
    }

    private void ald(SFGUID sFGUID) {
        this.alf(sFGUID);
    }

    private void ale(SFGUID sFGUID) {
        ArrayList arrayList = ner.rzj();
        for (SFGUID sFGUID2 : this.ljf.keySet()) {
            Map map2 = (Map)this.ljf.get(sFGUID2);
            for (Integer n : map2.keySet()) {
                nhz nhz2 = (nhz)map2.get(n);
                float f = ((Float)nhz2.bszw).floatValue();
                SFGUID sFGUID3 = (SFGUID)nhz2.bszv;
                azz azz2 = this.aaa(n, f, sFGUID3);
                arrayList.add(azz2);
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        azz[] azzArray = new azz[arrayList.size()];
        arrayList.toArray(azzArray);
        this.aaa(azzArray, sFGUID);
    }

    private azz aaa(int n, float f, SFGUID sFGUID) {
        azz azz2 = new azz();
        azz2.aiu(sFGUID);
        azz2.abc(-2.0);
        azz2.aou(6);
        azz2.aiv(this.lje.getGUID());
        azz2.aox(SFResourceConstants.uxx);
        azz2.apa(n);
        azz2.aov(2);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.whc);
        return azz2;
    }

    private void aaa(azz[] azzArray, SFGUID sFGUID) {
        gbd gbd2 = (gbd)this.lje.getMessageDelegator().aap(5377, this.lje.getGUID(), sFGUID);
        gbd2.airo = true;
        gbd2.airp = azzArray;
        this.lje.getMessageDelegator().abd(gbd2);
    }

    private void alf(SFGUID sFGUID) {
        ArrayList arrayList = ner.rzj();
        for (SFGUID sFGUID2 : this.ljf.keySet()) {
            Map map2 = (Map)this.ljf.get(sFGUID2);
            for (Integer n : map2.keySet()) {
                nhz nhz2 = (nhz)map2.get(n);
                SFGUID sFGUID3 = (SFGUID)nhz2.bszv;
                arrayList.add(sFGUID3);
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[arrayList.size()];
        arrayList.toArray(sFGUIDArray);
        this.aaa(sFGUIDArray, sFGUID);
    }

    private void aaa(SFGUID[] sFGUIDArray, SFGUID sFGUID) {
        gbh gbh2 = (gbh)this.lje.getMessageDelegator().aap(5379, this.lje.getGUID(), sFGUID);
        gbh2.nlw = sFGUIDArray;
        gbh2.airo = true;
        gbh2.xqc = null;
        this.lje.getMessageDelegator().abd(gbh2);
    }

    private void aab(SFGUID sFGUID, int[] nArray, float[] fArray) {
        for (int i = 0; i < nArray.length; ++i) {
            nhz nhz2 = this.aav(sFGUID, nArray[i]);
            if (nhz2 == null) {
                this.aaa(sFGUID, nArray[i], fArray[i]);
                continue;
            }
            if (((Float)nhz2.bszw).floatValue() == fArray[i]) continue;
            this.aab(sFGUID, nArray[i], fArray[i]);
        }
    }

    private void aac(SFGUID sFGUID, int[] nArray) {
        Set set2 = ner.rzl();
        for (int i = 0; i < nArray.length; ++i) {
            set2.add(nArray[i]);
        }
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (Integer n : map2.keySet()) {
            if (set2.contains(n)) continue;
            arrayList.add(n);
        }
        for (Integer n : arrayList) {
            this.aau(sFGUID, n);
        }
    }

    private void aaa(SFGUID sFGUID, int n, float f) {
        SFGUID sFGUID2 = this.aac(sFGUID, n, f);
        if (sFGUID2 == null) {
            nhv.acz(ljd, String.format("addGlobalAttribute: Failed to register a modifierGUID for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return;
        }
        azz azz2 = this.aaa(n, f, sFGUID2);
        azz[] azzArray = new azz[]{azz2};
        Set set2 = this.egm();
        for (SFGUID sFGUID3 : set2) {
            this.aaa(azzArray, sFGUID3);
        }
    }

    private void alg(SFGUID sFGUID) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(map2.keySet());
        for (Integer n : arrayList) {
            this.aau(sFGUID, n);
        }
    }

    private void aau(SFGUID sFGUID, int n) {
        nhz nhz2 = this.aaw(sFGUID, n);
        if (nhz2 == null) {
            nhv.acz(ljd, String.format("removeGlobalAttributeModifierFromMapAndPlayers: Failed to find a modifier for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{(SFGUID)nhz2.bszv};
        this.aah(sFGUIDArray);
    }

    private void aab(SFGUID sFGUID, int n, float f) {
        nhz nhz2 = this.aav(sFGUID, n);
        if (nhz2 == null) {
            nhv.acz(ljd, String.format("updateGlobalAttributeModifierInMapAndPlayers: Failed to find a modifier for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return;
        }
        nhz2.abv(Float.valueOf(f));
        Set set2 = this.egm();
        for (SFGUID sFGUID2 : set2) {
            gbi gbi2 = (gbi)this.lje.getMessageDelegator().aap(5380, this.lje.getGUID(), sFGUID2);
            gbi2.cxi = (SFGUID)nhz2.bszv;
            gbi2.hix = f;
            this.lje.getMessageDelegator().abd(gbi2);
        }
    }

    private void aah(SFGUID[] sFGUIDArray) {
        Set set2 = this.egm();
        for (SFGUID sFGUID : set2) {
            this.aaa(sFGUIDArray, sFGUID);
        }
    }

    private Set egm() {
        Set set2 = ner.rzl();
        for (bnv bnv2 : this.lje.efb().values()) {
            if (!bnv2.bla()) continue;
            set2.add(bnv2.ego());
        }
        return set2;
    }

    private nhz aav(SFGUID sFGUID, int n) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (nhz)map2.get(n);
    }

    private nhz aaw(SFGUID sFGUID, int n) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (nhz)map2.remove(n);
    }

    private SFGUID aac(SFGUID sFGUID, int n, float f) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            map2 = ner.rzk();
            this.ljf.put(sFGUID, map2);
        }
        if (map2.containsKey(n)) {
            nhv.acz(ljd, String.format("registerNewModifierInMap: Modifier already exists for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return null;
        }
        SFGUID sFGUID2 = this.lje.getMessageDelegator().kbu();
        nhz nhz2 = new nhz(sFGUID2, Float.valueOf(f));
        map2.put(n, nhz2);
        return sFGUID2;
    }

    private Map alh(SFGUID sFGUID) {
        return (Map)this.ljf.get(sFGUID);
    }
}

