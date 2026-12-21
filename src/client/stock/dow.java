// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dow
extends cgf
implements cgj {
    private List sca = ner.rzj();
    private Map scd = ner.rzk();
    private SFGameTime sce = null;
    private double scf = 2.0;
    private float MaxDistance = 30.0f;
    private float MinDistance = 5.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private long ConeOutsideVolume = 0L;
    private boolean Looping = false;
    private boolean PlayingOnce = false;
    private float yie = 0.2f;

    public dow() {
        this.hml();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.sce = sFGameTime;
        this.hmi();
    }

    public void aab(SFGUID sFGUID, SFVector3 sFVector3, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        if (bl && !niu.six().agu(this.yie)) {
            return;
        }
        String string = this.bca(sFGUID);
        if (string == null) {
            return;
        }
        this.aab(sFVector3, string);
    }

    private void aab(SFVector3 sFVector3, String string) {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.kbu());
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(this.ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(this.ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(this.InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(this.Looping);
        sFSpecialEffectAudio3DAtom.setPlaying(true);
        sFSpecialEffectAudio3DAtom.setMaxDistance(this.MaxDistance);
        sFSpecialEffectAudio3DAtom.setMinDistance(this.MinDistance);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(this.OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(this.PlayingOnce);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setAudioPosition(sFVector3);
        this.MessageDelegator.aaa(sFSpecialEffectAudio3DAtom);
        sFSpecialEffectAudio3DAtom.setStartTime(this.sce.TotalTime);
        this.sca.add(sFSpecialEffectAudio3DAtom);
    }

    private void hmi() {
        if (this.sca.isEmpty()) {
            return;
        }
        Iterator iterator = this.sca.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)iterator.next();
            if (!(sFSpecialEffectAudio3DAtom.getStartTime() + this.scf < this.sce.TotalTime)) continue;
            iterator.remove();
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectAudio3DAtom);
        }
    }

    private String bca(SFGUID sFGUID) {
        cjc cjc2 = (cjc)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (cjc2 == null) {
            return null;
        }
        if (!this.scd.containsKey(cjc2.gba())) {
            return null;
        }
        List list = (List)this.scd.get(cjc2.gba());
        assert (list != null);
        if (list.isEmpty()) {
            return null;
        }
        int n = (int)((float)list.size() * niu.six().siy());
        if (n >= list.size()) {
            n = list.size() - 1;
        }
        return (String)list.get(n);
    }

    private void hml() {
        Object[] objectArray = new String[]{"audio/player/human/female/df_human_female_pain_1.xml", "audio/player/human/female/df_human_female_pain_2.xml", "audio/player/human/female/df_human_female_pain_3.xml", "audio/player/human/female/df_human_female_pain_4.xml", "audio/player/human/female/df_human_female_pain_5.xml", "audio/player/human/female/df_human_female_pain_6.xml", "audio/player/human/female/df_human_female_pain_7.xml", "audio/player/human/female/df_human_female_pain_8.xml"};
        Object[] objectArray2 = new String[]{"audio/player/human/male/df_human_male_pain_1.xml", "audio/player/human/male/df_human_male_pain_2.xml", "audio/player/human/male/df_human_male_pain_3.xml", "audio/player/human/male/df_human_male_pain_4.xml", "audio/player/human/male/df_human_male_pain_5.xml", "audio/player/human/male/df_human_male_pain_6.xml", "audio/player/human/male/df_human_male_pain_7.xml", "audio/player/human/male/df_human_male_pain_8.xml"};
        Object[] objectArray3 = new String[]{"audio/player/ork/male/df_ork_male_pain_1.xml", "audio/player/ork/male/df_ork_male_pain_2.xml", "audio/player/ork/male/df_ork_male_pain_3.xml", "audio/player/ork/male/df_ork_male_pain_4.xml", "audio/player/ork/male/df_ork_male_pain_5.xml", "audio/player/ork/male/df_ork_male_pain_6.xml", "audio/player/ork/male/df_ork_male_pain_7.xml", "audio/player/ork/male/df_ork_male_pain_8.xml"};
        Object[] objectArray4 = new String[]{"audio/player/ork/female/df_ork_female_pain_1.xml", "audio/player/ork/female/df_ork_female_pain_2.xml", "audio/player/ork/female/df_ork_female_pain_3.xml", "audio/player/ork/female/df_ork_female_pain_4.xml", "audio/player/ork/female/df_ork_female_pain_5.xml", "audio/player/ork/female/df_ork_female_pain_6.xml", "audio/player/ork/female/df_ork_female_pain_7.xml", "audio/player/ork/female/df_ork_female_pain_8.xml"};
        Object[] objectArray5 = new String[]{"audio/player/alfar/male/df_alfar_male_pain_1.xml", "audio/player/alfar/male/df_alfar_male_pain_2.xml", "audio/player/alfar/male/df_alfar_male_pain_3.xml", "audio/player/alfar/male/df_alfar_male_pain_4.xml", "audio/player/alfar/male/df_alfar_male_pain_5.xml", "audio/player/alfar/male/df_alfar_male_pain_6.xml", "audio/player/alfar/male/df_alfar_male_pain_7.xml", "audio/player/alfar/male/df_alfar_male_pain_8.xml"};
        Object[] objectArray6 = new String[]{"audio/player/alfar/female/df_alfar_female_pain_1.xml", "audio/player/alfar/female/df_alfar_female_pain_2.xml", "audio/player/alfar/female/df_alfar_female_pain_3.xml", "audio/player/alfar/female/df_alfar_female_pain_4.xml", "audio/player/alfar/female/df_alfar_female_pain_5.xml", "audio/player/alfar/female/df_alfar_female_pain_6.xml", "audio/player/alfar/female/df_alfar_female_pain_7.xml", "audio/player/alfar/female/df_alfar_female_pain_8.xml"};
        Object[] objectArray7 = new String[]{"audio/player/dwarf/male/df_dwarf_male_pain_1.xml", "audio/player/dwarf/male/df_dwarf_male_pain_2.xml", "audio/player/dwarf/male/df_dwarf_male_pain_3.xml", "audio/player/dwarf/male/df_dwarf_male_pain_4.xml", "audio/player/dwarf/male/df_dwarf_male_pain_5.xml", "audio/player/dwarf/male/df_dwarf_male_pain_6.xml", "audio/player/dwarf/male/df_dwarf_male_pain_7.xml", "audio/player/dwarf/male/df_dwarf_male_pain_8.xml"};
        Object[] objectArray8 = new String[]{"audio/player/dwarf/female/df_dwarf_female_pain_1.xml", "audio/player/dwarf/female/df_dwarf_female_pain_2.xml", "audio/player/dwarf/female/df_dwarf_female_pain_3.xml", "audio/player/dwarf/female/df_dwarf_female_pain_4.xml", "audio/player/dwarf/female/df_dwarf_female_pain_5.xml", "audio/player/dwarf/female/df_dwarf_female_pain_6.xml", "audio/player/dwarf/female/df_dwarf_female_pain_7.xml", "audio/player/dwarf/female/df_dwarf_female_pain_8.xml"};
        Object[] objectArray9 = new String[]{"audio/player/mahirim/male/df_wolf_male_pain_1.xml", "audio/player/mahirim/male/df_wolf_male_pain_2.xml", "audio/player/mahirim/male/df_wolf_male_pain_3.xml", "audio/player/mahirim/male/df_wolf_male_pain_4.xml", "audio/player/mahirim/male/df_wolf_male_pain_5.xml", "audio/player/mahirim/male/df_wolf_male_pain_6.xml", "audio/player/mahirim/male/df_wolf_male_pain_7.xml", "audio/player/mahirim/male/df_wolf_male_pain_8.xml"};
        Object[] objectArray10 = new String[]{"audio/player/mahirim/female/df_wolf_female_pain_1.xml", "audio/player/mahirim/female/df_wolf_female_pain_2.xml", "audio/player/mahirim/female/df_wolf_female_pain_3.xml", "audio/player/mahirim/female/df_wolf_female_pain_4.xml", "audio/player/mahirim/female/df_wolf_female_pain_5.xml", "audio/player/mahirim/female/df_wolf_female_pain_6.xml", "audio/player/mahirim/female/df_wolf_female_pain_7.xml", "audio/player/mahirim/female/df_wolf_female_pain_8.xml"};
        Object[] objectArray11 = new String[]{"audio/player/mirdain/male/df_mirdain_male_pain_1.xml", "audio/player/mirdain/male/df_mirdain_male_pain_2.xml", "audio/player/mirdain/male/df_mirdain_male_pain_3.xml", "audio/player/mirdain/male/df_mirdain_male_pain_4.xml", "audio/player/mirdain/male/df_mirdain_male_pain_5.xml", "audio/player/mirdain/male/df_mirdain_male_pain_6.xml", "audio/player/mirdain/male/df_mirdain_male_pain_7.xml", "audio/player/mirdain/male/df_mirdain_male_pain_8.xml"};
        Object[] objectArray12 = new String[]{"audio/player/mirdain/female/df_mirdain_female_pain_1.xml", "audio/player/mirdain/female/df_mirdain_female_pain_2.xml", "audio/player/mirdain/female/df_mirdain_female_pain_3.xml", "audio/player/mirdain/female/df_mirdain_female_pain_4.xml", "audio/player/mirdain/female/df_mirdain_female_pain_5.xml", "audio/player/mirdain/female/df_mirdain_female_pain_6.xml", "audio/player/mirdain/female/df_mirdain_female_pain_7.xml", "audio/player/mirdain/female/df_mirdain_female_pain_8.xml"};
        ArrayList arrayList = ner.ahm(objectArray6);
        ArrayList arrayList2 = ner.ahm(objectArray5);
        this.scd.put(new Integer(SFResourceConstants.uer), arrayList);
        this.scd.put(new Integer(SFResourceConstants.ues), arrayList2);
        ArrayList arrayList3 = ner.ahm(objectArray7);
        ArrayList arrayList4 = ner.ahm(objectArray8);
        this.scd.put(new Integer(SFResourceConstants.uet), arrayList4);
        this.scd.put(new Integer(SFResourceConstants.ueu), arrayList3);
        ArrayList arrayList5 = ner.ahm(objectArray2);
        ArrayList arrayList6 = ner.ahm(objectArray);
        this.scd.put(new Integer(SFResourceConstants.uev), arrayList6);
        this.scd.put(new Integer(SFResourceConstants.uew), arrayList5);
        ArrayList arrayList7 = ner.ahm(objectArray9);
        ArrayList arrayList8 = ner.ahm(objectArray10);
        this.scd.put(new Integer(SFResourceConstants.uex), arrayList8);
        this.scd.put(new Integer(SFResourceConstants.uey), arrayList7);
        ArrayList arrayList9 = ner.ahm(objectArray11);
        ArrayList arrayList10 = ner.ahm(objectArray12);
        this.scd.put(new Integer(SFResourceConstants.uez), arrayList10);
        this.scd.put(new Integer(SFResourceConstants.ufa), arrayList9);
        ArrayList arrayList11 = ner.ahm(objectArray3);
        ArrayList arrayList12 = ner.ahm(objectArray4);
        this.scd.put(new Integer(SFResourceConstants.ufb), arrayList12);
        this.scd.put(new Integer(SFResourceConstants.ufc), arrayList11);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        Iterator iterator = this.sca.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.aoi(sFSpecialEffectAudio3DAtom.getGUID());
        }
    }
}

