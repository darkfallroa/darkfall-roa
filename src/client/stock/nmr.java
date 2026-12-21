// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class nmr {
    private ekm MessageDelegator;
    private SFGUID GUID;
    private SFGUID bueq;
    private ArrayList buer = ner.rzj();
    private ArrayList bues = ner.rzj();
    private boolean buet = false;
    private boolean ilc = false;
    private boolean bueu = false;

    public Object clone() {
        nmr nmr2 = new nmr();
        if (this.GUID != null) {
            nmr2.GUID = (SFGUID)this.GUID.clone();
        }
        if (this.bueq != null) {
            nmr2.bueq = (SFGUID)this.bueq.clone();
        }
        for (Object object : this.buer) {
            nmr2.buer.add((nmt)((nmt)object).clone());
        }
        for (Object object : this.bues) {
            nmr2.bues.add((nms)((nms)object).clone());
        }
        nmr2.buet = this.buet;
        nmr2.ilc = this.ilc;
        nmr2.bueu = this.bueu;
        return nmr2;
    }

    public void bpq(boolean bl) {
        this.bueu = bl;
    }

    public ArrayList smy() {
        return this.buer;
    }

    public ArrayList smz() {
        return this.bues;
    }

    public void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2, float f) {
        this.MessageDelegator = ekm2;
        this.GUID = sFGUID;
        this.bueq = this.MessageDelegator.kbu();
        this.ilc = true;
        this.aao(sFGUID2, f);
    }

    private SFSpecialEffectAudio3DAtom btm(String string) {
        if (!this.ilc) {
            return null;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.MessageDelegator.kbu());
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
        this.MessageDelegator.aaa(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    public void sna() {
        if (!this.ilc) {
            return;
        }
        for (nms nms2 : this.bues) {
            for (String string : nms2.buew) {
                nms2.buex.add(this.btm(string));
            }
        }
        this.buet = false;
    }

    public void snb() {
        if (!this.ilc) {
            return;
        }
        if (this.buet) {
            return;
        }
        for (nms nms2 : this.bues) {
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : nms2.buex) {
                if (sFSpecialEffectAudio3DAtom.isResourceAssembledOK()) continue;
                return;
            }
        }
        for (nms nms2 : this.bues) {
            if (nms2.buex.size() < 1) continue;
            mfv mfv2 = (mfv)this.MessageDelegator.aae(3087);
            mfv2.blu(this.GUID);
            mfv2.ahm(this.bueq);
            mfv2.bkek = new SFGUID[nms2.buex.size()];
            int n = 0;
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : nms2.buex) {
                mfv2.bkek[n] = sFSpecialEffectAudio3DAtom.getGUID();
                ++n;
            }
            mfv2.bkel = nms2.buev;
            mfv2.ajol = nms2.Type;
            this.MessageDelegator.aaa(mfv2);
        }
        this.buet = true;
    }

    public void aac(nni nni2) {
        if (!this.ilc) {
            return;
        }
        for (nmt nmt2 : this.buer) {
            ArrayList arrayList;
            if (nmt2.buey.size() < 1 || (arrayList = nni2.abe(nmt2.buey)).size() < 1) continue;
            mfx mfx2 = (mfx)this.MessageDelegator.aae(3086);
            mfx2.bken = new String[arrayList.size()];
            arrayList.toArray(mfx2.bken);
            mfx2.blu(this.GUID);
            mfx2.ahm(this.bueq);
            mfx2.bkeo = nmt2.buez;
            mfx2.bkep = nmt2.bufa;
            mfx2.bkes = nmt2.bufc;
            mfx2.bker = nmt2.bufb;
            mfx2.ajol = nmt2.Type;
            mfx2.bkeq = this.bueu ? nmt2.bufd : 100;
            this.MessageDelegator.aaa(mfx2);
        }
    }

    private void snc() {
        if (!this.ilc) {
            return;
        }
        mfu mfu2 = (mfu)this.MessageDelegator.aae(3088);
        mfu2.blu(this.GUID);
        mfu2.ahm(this.bueq);
        this.MessageDelegator.aaa(mfu2);
    }

    private void aao(SFGUID sFGUID, float f) {
        if (!this.ilc) {
            return;
        }
        mfw mfw2 = (mfw)this.MessageDelegator.aae(3089);
        mfw2.blu(this.GUID);
        mfw2.ahm(sFGUID);
        mfw2.aob = this.bueq;
        mfw2.zoc = f;
        mfw2.bkem = "texgroups/tg_config.xml";
        this.MessageDelegator.aaa(mfw2);
    }

    public void clear() {
        if (!this.ilc) {
            return;
        }
        this.snc();
        this.MessageDelegator.bel(this.bueq);
        for (nms nms2 : this.bues) {
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : nms2.buex) {
                this.MessageDelegator.aoi(sFSpecialEffectAudio3DAtom.getGUID());
                this.MessageDelegator.bel(sFSpecialEffectAudio3DAtom.getGUID());
            }
        }
        this.bues.clear();
        this.buer.clear();
    }
}

