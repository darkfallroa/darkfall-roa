// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dmi {
    private exv MessageDelegator;
    private SFGUID GUID;
    private SFGUID ewa;
    private ArrayList ewb = kvs.cgy();
    private ArrayList ewc = kvs.cgy();
    private boolean ewd = false;
    private boolean WV = false;
    private boolean ewe = false;

    public Object clone() {
        dmi dmi2 = new dmi();
        if (this.GUID != null) {
            dmi2.GUID = (SFGUID)this.GUID.clone();
        }
        if (this.ewa != null) {
            dmi2.ewa = (SFGUID)this.ewa.clone();
        }
        for (Object object : this.ewb) {
            dmi2.ewb.add((cig)((cig)object).clone());
        }
        for (Object object : this.ewc) {
            dmi2.ewc.add((gnd)((gnd)object).clone());
        }
        dmi2.ewd = this.ewd;
        dmi2.WV = this.WV;
        dmi2.ewe = this.ewe;
        return dmi2;
    }

    public void fr(boolean bl2) {
        this.ewe = bl2;
    }

    public ArrayList ark() {
        return this.ewb;
    }

    public ArrayList arl() {
        return this.ewc;
    }

    public void a(exv exv2, SFGUID sFGUID, SFGUID sFGUID2, float f2) {
        this.MessageDelegator = exv2;
        this.GUID = sFGUID;
        this.ewa = this.MessageDelegator.DT();
        this.WV = true;
        this.c(sFGUID2, f2);
    }

    private SFSpecialEffectAudio3DAtom gG(String string) {
        if (!this.WV) {
            return null;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.DT());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(new SFVector3(0.0f, 1.0f, 0.0f));
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(0L);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(360);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(360);
        sFSpecialEffectAudio3DAtom.setLooping(false);
        sFSpecialEffectAudio3DAtom.setPlaying(false);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(false);
        sFSpecialEffectAudio3DAtom.setMaxDistance(10.0f);
        sFSpecialEffectAudio3DAtom.setMinDistance(0.75f);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setAudioPosition(new SFVector3());
        this.MessageDelegator.a(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    public void arm() {
        if (!this.WV) {
            return;
        }
        for (gnd gnd2 : this.ewc) {
            for (String string : gnd2.hur) {
                gnd2.hus.add(this.gG(string));
            }
        }
        this.ewd = false;
    }

    public void arn() {
        if (!this.WV) {
            return;
        }
        if (this.ewd) {
            return;
        }
        for (gnd gnd2 : this.ewc) {
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : gnd2.hus) {
                if (sFSpecialEffectAudio3DAtom.isResourceAssembledOK()) continue;
                return;
            }
        }
        for (gnd gnd2 : this.ewc) {
            if (gnd2.hus.size() < 1) continue;
            hdy hdy2 = (hdy)this.MessageDelegator.ef(3087);
            hdy2.i(this.GUID);
            hdy2.c(this.ewa);
            hdy2.hVs = new SFGUID[gnd2.hus.size()];
            int n2 = 0;
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : gnd2.hus) {
                hdy2.hVs[n2] = sFSpecialEffectAudio3DAtom.getGUID();
                ++n2;
            }
            hdy2.hVt = gnd2.huq;
            hdy2.type = gnd2.Type;
            this.MessageDelegator.a(hdy2);
        }
        this.ewd = true;
    }

    public void c(jny jny2) {
        if (!this.WV) {
            return;
        }
        for (cig cig2 : this.ewb) {
            ArrayList arrayList;
            if (cig2.dFE.size() < 1 || (arrayList = jny2.v(cig2.dFE)).size() < 1) continue;
            cg cg2 = (cg)this.MessageDelegator.ef(3086);
            cg2.dl = new String[arrayList.size()];
            arrayList.toArray(cg2.dl);
            cg2.i(this.GUID);
            cg2.c(this.ewa);
            cg2.dm = cig2.dFF;
            cg2.dn = cig2.dFG;
            cg2.dq = cig2.dFI;
            cg2.dp = cig2.dFH;
            cg2.type = cig2.Type;
            cg2.do = this.ewe ? cig2.dFJ : 100;
            this.MessageDelegator.a(cg2);
        }
    }

    private void aro() {
        if (!this.WV) {
            return;
        }
        aus aus2 = (aus)this.MessageDelegator.ef(3088);
        aus2.i(this.GUID);
        aus2.c(this.ewa);
        this.MessageDelegator.a(aus2);
    }

    private void c(SFGUID sFGUID, float f2) {
        if (!this.WV) {
            return;
        }
        iwt iwt2 = (iwt)this.MessageDelegator.ef(3089);
        iwt2.i(this.GUID);
        iwt2.c(sFGUID);
        iwt2.wp = this.ewa;
        iwt2.bqB = f2;
        iwt2.jkH = "texgroups/tg_config.xml";
        this.MessageDelegator.a(iwt2);
    }

    public void clear() {
        if (!this.WV) {
            return;
        }
        this.aro();
        this.MessageDelegator.gA(this.ewa);
        for (gnd gnd2 : this.ewc) {
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : gnd2.hus) {
                this.MessageDelegator.bv(sFSpecialEffectAudio3DAtom.getGUID());
                this.MessageDelegator.gA(sFSpecialEffectAudio3DAtom.getGUID());
            }
        }
        this.ewc.clear();
        this.ewb.clear();
    }
}

