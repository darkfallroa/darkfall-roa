// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwr
extends cgf {
    private List sca = ner.rzj();
    private List scb = ner.rzj();
    private List scc = ner.rzj();
    private static Map scd = null;
    private SFGameTime sce = null;
    private cuv oxy = null;
    private double scf = 3.0;
    private double scg = 0.2;
    private double sch = -2.0;
    private int sci = -2;
    private static float MaxDistance = 30.0f;
    private static float MinDistance = 5.0f;
    private static int InsideConeAngle = 360;
    private static int OutsideConeAngle = 360;
    private static SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private static long ConeOutsideVolume = 0L;
    private static boolean Looping = false;
    private static boolean PlayingOnce = false;
    private static String[] scj = null;
    private double sck = 0.0;
    private double scl = 0.6;
    private double scm = 0.4;
    private boolean scn = false;
    private Random sco = new Random();

    public cuv fvk() {
        return this.oxy;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (scd == null) {
            this.hml();
        }
        if (scj == null) {
            this.hmj();
        }
    }

    @Override
    public void cleanUp() {
        Object object2;
        super.cleanUp();
        Iterator iterator = this.sca.iterator();
        while (iterator.hasNext()) {
            object2 = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.aoi(((SFObject)object2).getGUID());
        }
        iterator = this.scb.iterator();
        while (iterator.hasNext()) {
            object2 = (SFSpecialEffectAudio3DAtom)iterator.next();
            iterator.remove();
            this.MessageDelegator.aoi(((SFObject)object2).getGUID());
        }
        for (Object object2 : this.scc) {
            mld mld2 = (mld)this.MessageDelegator.aae(776);
            mld2.ayg(false);
            mld2.bls(false);
            mld2.bjk(false);
            mld2.avf(true);
            mld2.bnb(false);
            mld2.bim((SFGUID)object2);
            mld2.bin((SFGUID)object2);
            mld2.axs((SFGUID)object2);
            mld2.blu(this.getGUID());
            mld2.drp(2);
            this.MessageDelegator.aaa(mld2);
        }
        this.sca = null;
        this.scb = null;
        this.scc = null;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.sce = sFGameTime;
        if (this.oxy == null) {
            return;
        }
        this.hmb();
        this.hmi();
    }

    private void hmb() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        if (!scd.containsKey(new Integer(sFAnimatedMeshObjectClient.gba()))) {
            return;
        }
        neg neg2 = sFAnimatedMeshObjectClient.gct();
        if (neg2 == null || neg2.booy == null) {
            return;
        }
        if (neg2.booz == null) {
            return;
        }
        int n = nnk.dzi(neg2.booz.sol());
        if (neg2.bopb == this.sch && neg2.booz.soi() == this.sci) {
            return;
        }
        this.sci = neg2.booz.soi();
        this.sch = neg2.bopb;
        switch (n) {
            case 851968: 
            case 0x1000000: {
                if (this.scg < Math.random()) {
                    return;
                }
                this.hme();
                break;
            }
            case 0xB000000: {
                this.hmf();
                break;
            }
            case 0x3000000: {
                this.hmh();
                break;
            }
            case 0xA000000: {
                this.hmg();
                break;
            }
        }
    }

    private void hmc() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        neg neg2 = sFAnimatedMeshObjectClient.gct();
        if (neg2 == null || neg2.booy == null) {
            return;
        }
        int n = nnk.dzi(neg2.booy.sol());
        switch (n) {
            case 983040: {
                if (this.scb.isEmpty()) {
                    return;
                }
                if (this.sck + this.scl > this.sce.TotalTime) {
                    return;
                }
                this.sck = this.sce.TotalTime;
                int n2 = this.sco.nextInt(this.scb.size());
                SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.scb.get(n2);
                sFSpecialEffectAudio3DAtom.play();
                break;
            }
            case 0x100000: {
                if (this.scb.isEmpty()) {
                    return;
                }
                if (this.sck + this.scm > this.sce.TotalTime) {
                    return;
                }
                this.sck = this.sce.TotalTime;
                int n3 = this.sco.nextInt(this.scb.size());
                SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.scb.get(n3);
                sFSpecialEffectAudio3DAtom.play();
                break;
            }
        }
    }

    public void hmd() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        this.aab(sFAnimatedMeshObjectClient.gav(), "audio/misc/df_item_drop_on_ground.xml");
    }

    private void hme() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        List list = (List)scd.get(new Integer(sFAnimatedMeshObjectClient.gba()));
        assert (list != null);
        if (list.isEmpty()) {
            return;
        }
        int n = this.sco.nextInt(list.size());
        String string = (String)list.get(n);
        this.aab(sFAnimatedMeshObjectClient.gav(), string);
    }

    private void hmf() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        this.aab(sFAnimatedMeshObjectClient.gav(), scj[1]);
    }

    private void hmg() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        this.aab(sFAnimatedMeshObjectClient.gav(), scj[0]);
    }

    private void hmh() {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.oxy.gdz();
        this.aab(sFAnimatedMeshObjectClient.gav(), scj[2]);
    }

    public void aaa(SFVector3 sFVector3, String string, float f, float f2) {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.kbu());
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(Looping);
        sFSpecialEffectAudio3DAtom.setPlaying(true);
        sFSpecialEffectAudio3DAtom.setMaxDistance(f);
        sFSpecialEffectAudio3DAtom.setMinDistance(f2);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(PlayingOnce);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setAudioPosition(sFVector3);
        this.MessageDelegator.aaa(sFSpecialEffectAudio3DAtom);
        sFSpecialEffectAudio3DAtom.setStartTime(this.sce.TotalTime);
        this.sca.add(sFSpecialEffectAudio3DAtom);
    }

    private void aab(SFVector3 sFVector3, String string) {
        this.aaa(sFVector3, string, MaxDistance, MinDistance);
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

    private void hmj() {
        String[] stringArray = new String[]{"Audio/3dbow_pullback.xml", "Audio/3dbow_preshootloop.xml", "Audio/3dbow_powershot.xml"};
        scj = stringArray;
    }

    private void hmk() {
        Object object;
        int n;
        String[] stringArray = new String[]{"Audio/sand_walk05.xml", "Audio/sand_walk02.xml", "Audio/sand_walk03.xml", "Audio/sand_walk06.xml"};
        for (n = 0; n < stringArray.length; ++n) {
            object = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
            ((SFObject)object).setGUID(this.MessageDelegator.kbu());
            ((cgf)object).setActive(true);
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
            ((SFSpecialEffectAudioAtom)object).setXMLFileName(stringArray[n]);
            ((SFSpecialEffectAudio3DAtom)object).setAudioPosition(new SFVector3());
            this.MessageDelegator.aaa((SFObject)object);
            this.scb.add(object);
        }
        for (n = 0; n < stringArray.length; ++n) {
            object = this.MessageDelegator.kbu();
            SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.scb.get(n);
            assert (sFSpecialEffectAudio3DAtom != null);
            mld mld2 = (mld)this.MessageDelegator.aae(776);
            mld2.ayg(false);
            mld2.bls(false);
            mld2.bjk(false);
            mld2.avf(true);
            mld2.bnb(true);
            mld2.bim(this.oxy.gwd());
            mld2.bin(sFSpecialEffectAudio3DAtom.getGUID());
            mld2.axs((SFGUID)object);
            mld2.blu(this.getGUID());
            mld2.drp(9);
            mld2.abu(new SFVector3());
            mld2.aac(new nir());
            this.MessageDelegator.aaa(mld2);
            this.scc.add(object);
        }
        this.scn = true;
    }

    private void hml() {
        scd = ner.rzk();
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
        ArrayList arrayList = ner.ahm(objectArray6);
        ArrayList arrayList2 = ner.ahm(objectArray5);
        scd.put(new Integer(SFResourceConstants.uer), arrayList);
        scd.put(new Integer(SFResourceConstants.ues), arrayList2);
        ArrayList arrayList3 = ner.ahm(objectArray7);
        ArrayList arrayList4 = ner.ahm(objectArray8);
        scd.put(new Integer(SFResourceConstants.uet), arrayList4);
        scd.put(new Integer(SFResourceConstants.ueu), arrayList3);
        ArrayList arrayList5 = ner.ahm(objectArray2);
        ArrayList arrayList6 = ner.ahm(objectArray);
        scd.put(new Integer(SFResourceConstants.uev), arrayList6);
        scd.put(new Integer(SFResourceConstants.uew), arrayList5);
        ArrayList arrayList7 = ner.ahm(objectArray9);
        ArrayList arrayList8 = ner.ahm(objectArray10);
        scd.put(new Integer(SFResourceConstants.uex), arrayList8);
        scd.put(new Integer(SFResourceConstants.uey), arrayList7);
        ArrayList arrayList9 = ner.ahm(objectArray11);
        ArrayList arrayList10 = ner.ahm(objectArray12);
        scd.put(new Integer(SFResourceConstants.uez), arrayList10);
        scd.put(new Integer(SFResourceConstants.ufa), arrayList9);
        ArrayList arrayList11 = ner.ahm(objectArray3);
        ArrayList arrayList12 = ner.ahm(objectArray4);
        scd.put(new Integer(SFResourceConstants.ufb), arrayList12);
        scd.put(new Integer(SFResourceConstants.ufc), arrayList11);
    }
}

