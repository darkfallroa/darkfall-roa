// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gcv
extends esw
implements lct {
    private List iG = kvs.cgy();
    private Map iJ = kvs.cgz();
    private SFGameTime iK = null;
    private double iM = 2.0;
    private float MaxDistance = 30.0f;
    private float MinDistance = 5.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private long ConeOutsideVolume = 0L;
    private boolean Looping = false;
    private boolean PlayingOnce = false;
    private double iN = 0.6f;
    private Random iV = new Random();

    public gcv() {
        this.dI();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.iK = sFGameTime;
        this.dF();
    }

    public void b(SFGUID sFGUID, SFVector3 sFVector3, boolean bl2) {
        double d2;
        if (sFGUID == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        if (bl2 && (d2 = Math.random()) > this.iN) {
            return;
        }
        String string = this.hI(sFGUID);
        if (string == null) {
            return;
        }
        this.a(sFVector3, string);
    }

    private void a(SFVector3 sFVector3, String string) {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.DT());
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
        this.MessageDelegator.a(sFSpecialEffectAudio3DAtom);
        sFSpecialEffectAudio3DAtom.setStartTime(this.iK.TotalTime);
        this.iG.add(sFSpecialEffectAudio3DAtom);
    }

    private void dF() {
        if (this.iG.isEmpty()) {
            return;
        }
        Iterator iterator = this.iG.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)iterator.next();
            if (!(sFSpecialEffectAudio3DAtom.getStartTime() + this.iM < this.iK.TotalTime)) continue;
            iterator.remove();
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectAudio3DAtom);
        }
    }

    private String hI(SFGUID sFGUID) {
        bdf bdf2 = (bdf)this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (bdf2 == null) {
            return null;
        }
        if (!this.iJ.containsKey(bdf2.br())) {
            return null;
        }
        List list = (List)this.iJ.get(bdf2.br());
        assert (list != null);
        if (list.isEmpty()) {
            return null;
        }
        int n2 = this.iV.nextInt(list.size());
        return (String)list.get(n2);
    }

    private void dI() {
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
        ArrayList arrayList = kvs.bA(objectArray6);
        ArrayList arrayList2 = kvs.bA(objectArray5);
        this.iJ.put(new Integer(lft.kYL), arrayList);
        this.iJ.put(new Integer(lft.kYM), arrayList2);
        ArrayList arrayList3 = kvs.bA(objectArray7);
        ArrayList arrayList4 = kvs.bA(objectArray8);
        this.iJ.put(new Integer(lft.kYN), arrayList4);
        this.iJ.put(new Integer(lft.kYO), arrayList3);
        ArrayList arrayList5 = kvs.bA(objectArray2);
        ArrayList arrayList6 = kvs.bA(objectArray);
        this.iJ.put(new Integer(lft.kYP), arrayList6);
        this.iJ.put(new Integer(lft.kYQ), arrayList5);
        ArrayList arrayList7 = kvs.bA(objectArray9);
        ArrayList arrayList8 = kvs.bA(objectArray10);
        this.iJ.put(new Integer(lft.kYR), arrayList8);
        this.iJ.put(new Integer(lft.kYS), arrayList7);
        ArrayList arrayList9 = kvs.bA(objectArray11);
        ArrayList arrayList10 = kvs.bA(objectArray12);
        this.iJ.put(new Integer(lft.kYT), arrayList10);
        this.iJ.put(new Integer(lft.kYU), arrayList9);
        ArrayList arrayList11 = kvs.bA(objectArray3);
        ArrayList arrayList12 = kvs.bA(objectArray4);
        this.iJ.put(new Integer(lft.kYV), arrayList12);
        this.iJ.put(new Integer(lft.kYW), arrayList11);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        Iterator iterator = this.iG.iterator();
        while (iterator.hasNext()) {
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.bv(sFSpecialEffectAudio3DAtom.getGUID());
        }
    }
}

