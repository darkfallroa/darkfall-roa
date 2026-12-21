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
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fk
extends esw {
    private List iG = kvs.cgy();
    private List iH = kvs.cgy();
    private List iI = kvs.cgy();
    private static Map iJ = null;
    private SFGameTime iK = null;
    private dll iL = null;
    private double iM = 3.0;
    private double iN = 0.2;
    private double iO = -2.0;
    private int iP = -2;
    private static float MaxDistance = 30.0f;
    private static float MinDistance = 5.0f;
    private static int InsideConeAngle = 360;
    private static int OutsideConeAngle = 360;
    private static SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private static long ConeOutsideVolume = 0L;
    private static boolean Looping = false;
    private static boolean PlayingOnce = false;
    private static String[] iQ = null;
    private double iR = 0.0;
    private double iS = 0.6;
    private double iT = 0.4;
    private boolean iU = false;
    private Random iV = new Random();

    public dll dy() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (iJ == null) {
            this.dI();
        }
        if (iQ == null) {
            this.dG();
        }
    }

    @Override
    public void cleanUp() {
        Object object2;
        super.cleanUp();
        Iterator iterator = this.iG.iterator();
        while (iterator.hasNext()) {
            object2 = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.bv(((kof)object2).getGUID());
        }
        iterator = this.iH.iterator();
        while (iterator.hasNext()) {
            object2 = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.bv(((kof)object2).getGUID());
        }
        for (Object object2 : this.iI) {
            ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
            ixf2.b(false);
            ixf2.mN(false);
            ixf2.ey(false);
            ixf2.mP(true);
            ixf2.my(false);
            ixf2.bh((SFGUID)object2);
            ixf2.bi((SFGUID)object2);
            ixf2.G((SFGUID)object2);
            ixf2.i(this.getGUID());
            ixf2.Eo(2);
            this.MessageDelegator.a(ixf2);
        }
        this.iG = null;
        this.iH = null;
        this.iI = null;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.iK = sFGameTime;
        if (this.iL == null) {
            return;
        }
        this.dz();
        this.dF();
    }

    private void dz() {
        igg igg2 = (igg)this.iL.bu();
        if (!iJ.containsKey(new Integer(igg2.br()))) {
            return;
        }
        igo igo2 = igg2.bEk();
        if (igo2 == null || igo2.iQE == null) {
            return;
        }
        if (igo2.iQF == null) {
            return;
        }
        int n2 = byg.ks(igo2.iQF.fm());
        if (igo2.iQH == this.iO && igo2.iQF.fk() == this.iP) {
            return;
        }
        this.iP = igo2.iQF.fk();
        this.iO = igo2.iQH;
        switch (n2) {
            case 851968: 
            case 0x1000000: {
                if (this.iN < Math.random()) {
                    return;
                }
                this.dB();
                break;
            }
            case 0xB000000: {
                this.dC();
                break;
            }
            case 0x3000000: {
                this.dE();
                break;
            }
            case 0xA000000: {
                this.dD();
                break;
            }
        }
    }

    private void dA() {
        igg igg2 = (igg)this.iL.bu();
        igo igo2 = igg2.bEk();
        if (igo2 == null || igo2.iQE == null) {
            return;
        }
        int n2 = byg.ks(igo2.iQE.fm());
        switch (n2) {
            case 983040: {
                if (this.iH.isEmpty()) {
                    return;
                }
                if (this.iR + this.iS > this.iK.TotalTime) {
                    return;
                }
                this.iR = this.iK.TotalTime;
                int n3 = this.iV.nextInt(this.iH.size());
                SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.iH.get(n3);
                sFSpecialEffectAudio3DAtom.play();
                break;
            }
            case 0x100000: {
                if (this.iH.isEmpty()) {
                    return;
                }
                if (this.iR + this.iT > this.iK.TotalTime) {
                    return;
                }
                this.iR = this.iK.TotalTime;
                int n4 = this.iV.nextInt(this.iH.size());
                SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.iH.get(n4);
                sFSpecialEffectAudio3DAtom.play();
                break;
            }
        }
    }

    private void dB() {
        igg igg2 = (igg)this.iL.bu();
        List list = (List)iJ.get(new Integer(igg2.br()));
        assert (list != null);
        if (list.isEmpty()) {
            return;
        }
        int n2 = this.iV.nextInt(list.size());
        String string = (String)list.get(n2);
        this.a(igg2.getPosition(), string);
    }

    private void dC() {
        igg igg2 = (igg)this.iL.bu();
        this.a(igg2.getPosition(), iQ[1]);
    }

    private void dD() {
        igg igg2 = (igg)this.iL.bu();
        this.a(igg2.getPosition(), iQ[0]);
    }

    private void dE() {
        igg igg2 = (igg)this.iL.bu();
        this.a(igg2.getPosition(), iQ[2]);
    }

    private void a(SFVector3 sFVector3, String string) {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.DT());
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(Looping);
        sFSpecialEffectAudio3DAtom.setPlaying(true);
        sFSpecialEffectAudio3DAtom.setMaxDistance(MaxDistance);
        sFSpecialEffectAudio3DAtom.setMinDistance(MinDistance);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(PlayingOnce);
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

    private void dG() {
        String[] stringArray = new String[]{"Audio/3dbow_pullback.xml", "Audio/3dbow_preshootloop.xml", "Audio/3dbow_powershot.xml"};
        iQ = stringArray;
    }

    private void dH() {
        Object object;
        int n2;
        String[] stringArray = new String[]{"Audio/sand_walk05.xml", "Audio/sand_walk02.xml", "Audio/sand_walk03.xml", "Audio/sand_walk06.xml"};
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            object = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
            ((kof)object).setGUID(this.MessageDelegator.DT());
            ((esw)object).setActive(true);
            ((SFSpecialEffectAudio3DAtom)object).setConeOrientation(ConeOrientation);
            ((SFSpecialEffectAudio3DAtom)object).setConeOutsideVolume(ConeOutsideVolume);
            ((SFSpecialEffectAudio3DAtom)object).setInsideConeAngle(InsideConeAngle);
            ((SFSpecialEffectAudioAtom)object).setLooping(false);
            ((SFSpecialEffectAudioAtom)object).setPlaying(false);
            ((SFSpecialEffectAudio3DAtom)object).setMaxDistance(5.0f);
            ((SFSpecialEffectAudio3DAtom)object).setMinDistance(1.0f);
            ((SFSpecialEffectAudio3DAtom)object).setMode(0);
            ((SFSpecialEffectAudio3DAtom)object).setOutsideConeAngle(OutsideConeAngle);
            ((SFSpecialEffectAudioAtom)object).setPlayingOnce(PlayingOnce);
            ((SFSpecialEffectAudio3DAtom)object).setVelocity(new SFVector3());
            ((SFSpecialEffectAudioAtom)object).setXMLFileName(stringArray[n2]);
            ((SFSpecialEffectAudio3DAtom)object).setAudioPosition(new SFVector3());
            this.MessageDelegator.a((kof)object);
            this.iH.add(object);
        }
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            object = this.MessageDelegator.DT();
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.iH.get(n2);
            assert (sFSpecialEffectAudio3DAtom != null);
            ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
            ixf2.b(false);
            ixf2.mN(false);
            ixf2.ey(false);
            ixf2.mP(true);
            ixf2.my(true);
            ixf2.bh(this.iL.cp());
            ixf2.bi(sFSpecialEffectAudio3DAtom.getGUID());
            ixf2.G((SFGUID)object);
            ixf2.i(this.getGUID());
            ixf2.Eo(9);
            ixf2.setDeltaPos(new SFVector3());
            ixf2.setDeltaRot(new jei());
            this.MessageDelegator.a(ixf2);
            this.iI.add(object);
        }
        this.iU = true;
    }

    private void dI() {
        iJ = kvs.cgz();
        Object[] objectArray = new String[]{"audio/player/human/female/df_human_female_aggro_1.xml", "audio/player/human/female/df_human_female_aggro_2.xml", "audio/player/human/female/df_human_female_aggro_3.xml", "audio/player/human/female/df_human_female_aggro_4.xml", "audio/player/human/female/df_human_female_aggro_5.xml", "audio/player/human/female/df_human_female_aggro_6.xml", "audio/player/human/female/df_human_female_aggro_7.xml", "audio/player/human/female/df_human_female_aggro_8.xml"};
        Object[] objectArray2 = new String[]{"audio/player/human/male/df_human_male_aggro_1.xml", "audio/player/human/male/df_human_male_aggro_2.xml", "audio/player/human/male/df_human_male_aggro_3.xml", "audio/player/human/male/df_human_male_aggro_4.xml", "audio/player/human/male/df_human_male_aggro_5.xml", "audio/player/human/male/df_human_male_aggro_6.xml", "audio/player/human/male/df_human_male_aggro_7.xml", "audio/player/human/male/df_human_male_aggro_8.xml"};
        Object[] objectArray3 = new String[]{"audio/player/ork/male/df_ork_male_aggro_1.xml", "audio/player/ork/male/df_ork_male_aggro_2.xml", "audio/player/ork/male/df_ork_male_aggro_3.xml", "audio/player/ork/male/df_ork_male_aggro_4.xml", "audio/player/ork/male/df_ork_male_aggro_5.xml", "audio/player/ork/male/df_ork_male_aggro_6.xml", "audio/player/ork/male/df_ork_male_aggro_7.xml", "audio/player/ork/male/df_ork_male_aggro_8.xml"};
        Object[] objectArray4 = new String[]{"audio/player/ork/female/df_ork_female_aggro_1.xml", "audio/player/ork/female/df_ork_female_aggro_2.xml", "audio/player/ork/female/df_ork_female_aggro_3.xml", "audio/player/ork/female/df_ork_female_aggro_4.xml", "audio/player/ork/female/df_ork_female_aggro_5.xml", "audio/player/ork/female/df_ork_female_aggro_6.xml", "audio/player/ork/female/df_ork_female_aggro_7.xml", "audio/player/ork/female/df_ork_female_aggro_8.xml"};
        Object[] objectArray5 = new String[]{"audio/player/alfar/male/df_alfar_male_aggro_1.xml", "audio/player/alfar/male/df_alfar_male_aggro_2.xml", "audio/player/alfar/male/df_alfar_male_aggro_3.xml", "audio/player/alfar/male/df_alfar_male_aggro_4.xml", "audio/player/alfar/male/df_alfar_male_aggro_5.xml", "audio/player/alfar/male/df_alfar_male_aggro_6.xml", "audio/player/alfar/male/df_alfar_male_aggro_7.xml", "audio/player/alfar/male/df_alfar_male_aggro_8.xml"};
        Object[] objectArray6 = new String[]{"audio/player/alfar/female/df_alfar_female_aggro_1.xml", "audio/player/alfar/female/df_alfar_female_aggro_2.xml", "audio/player/alfar/female/df_alfar_female_aggro_3.xml", "audio/player/alfar/female/df_alfar_female_aggro_4.xml", "audio/player/alfar/female/df_alfar_female_aggro_5.xml", "audio/player/alfar/female/df_alfar_female_aggro_6.xml", "audio/player/alfar/female/df_alfar_female_aggro_7.xml", "audio/player/alfar/female/df_alfar_female_aggro_8.xml"};
        Object[] objectArray7 = new String[]{"audio/player/dwarf/male/df_dwarf_male_aggro_1.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_2.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_3.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_4.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_5.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_6.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_7.xml", "audio/player/dwarf/male/df_dwarf_male_aggro_8.xml"};
        Object[] objectArray8 = new String[]{"audio/player/dwarf/female/df_dwarf_female_aggro_1.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_2.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_3.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_4.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_5.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_6.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_7.xml", "audio/player/dwarf/female/df_dwarf_female_aggro_8.xml"};
        Object[] objectArray9 = new String[]{"audio/player/mahirim/male/df_wolf_male_aggro_1.xml", "audio/player/mahirim/male/df_wolf_male_aggro_2.xml", "audio/player/mahirim/male/df_wolf_male_aggro_3.xml", "audio/player/mahirim/male/df_wolf_male_aggro_4.xml", "audio/player/mahirim/male/df_wolf_male_aggro_5.xml", "audio/player/mahirim/male/df_wolf_male_aggro_6.xml", "audio/player/mahirim/male/df_wolf_male_aggro_7.xml", "audio/player/mahirim/male/df_wolf_male_aggro_8.xml"};
        Object[] objectArray10 = new String[]{"audio/player/mahirim/female/df_wolf_female_aggro_1.xml", "audio/player/mahirim/female/df_wolf_female_aggro_2.xml", "audio/player/mahirim/female/df_wolf_female_aggro_3.xml", "audio/player/mahirim/female/df_wolf_female_aggro_4.xml", "audio/player/mahirim/female/df_wolf_female_aggro_5.xml", "audio/player/mahirim/female/df_wolf_female_aggro_6.xml", "audio/player/mahirim/female/df_wolf_female_aggro_7.xml", "audio/player/mahirim/female/df_wolf_female_aggro_8.xml"};
        Object[] objectArray11 = new String[]{"audio/player/mirdain/male/df_mirdain_male_aggro_1.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_2.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_3.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_4.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_5.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_6.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_7.xml", "audio/player/mirdain/male/df_mirdain_male_aggro_8.xml"};
        Object[] objectArray12 = new String[]{"audio/player/mirdain/female/df_mirdain_female_aggro_1.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_2.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_3.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_4.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_5.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_6.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_7.xml", "audio/player/mirdain/female/df_mirdain_female_aggro_8.xml"};
        ArrayList arrayList = kvs.bA(objectArray6);
        ArrayList arrayList2 = kvs.bA(objectArray5);
        iJ.put(new Integer(lft.kYL), arrayList);
        iJ.put(new Integer(lft.kYM), arrayList2);
        ArrayList arrayList3 = kvs.bA(objectArray7);
        ArrayList arrayList4 = kvs.bA(objectArray8);
        iJ.put(new Integer(lft.kYN), arrayList4);
        iJ.put(new Integer(lft.kYO), arrayList3);
        ArrayList arrayList5 = kvs.bA(objectArray2);
        ArrayList arrayList6 = kvs.bA(objectArray);
        iJ.put(new Integer(lft.kYP), arrayList6);
        iJ.put(new Integer(lft.kYQ), arrayList5);
        ArrayList arrayList7 = kvs.bA(objectArray9);
        ArrayList arrayList8 = kvs.bA(objectArray10);
        iJ.put(new Integer(lft.kYR), arrayList8);
        iJ.put(new Integer(lft.kYS), arrayList7);
        ArrayList arrayList9 = kvs.bA(objectArray11);
        ArrayList arrayList10 = kvs.bA(objectArray12);
        iJ.put(new Integer(lft.kYT), arrayList10);
        iJ.put(new Integer(lft.kYU), arrayList9);
        ArrayList arrayList11 = kvs.bA(objectArray3);
        ArrayList arrayList12 = kvs.bA(objectArray4);
        iJ.put(new Integer(lft.kYV), arrayList12);
        iJ.put(new Integer(lft.kYW), arrayList11);
    }
}

