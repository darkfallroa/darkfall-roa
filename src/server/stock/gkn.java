// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gkn
extends aay {
    private Map hqz = kvs.cgz();
    private gow hqA = null;
    private gow hqB = null;
    private SFVector3 Vt = null;
    private fyd hqC = new fyd(1, 6);
    private fyd hqD = new fyd(this.hqC);
    private SFSpecialEffectAudio2DAtom[] geS = null;
    private int geT;
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private float LastTime = 0.0f;
    private float hqE = 0.25f;
    private float hqF = 0.75f;

    public gkn() {
        this.av(false);
    }

    public void a(gow gow2) {
        if (gow2 == null) {
            return;
        }
        if (this.hqz.containsKey(gow2.bhv())) {
            return;
        }
        this.hqz.put(gow2.bhv(), gow2);
    }

    @Override
    public aay bF() {
        assert (!this.Initialized);
        gkn gkn2 = new gkn();
        for (gow gow2 : this.hqz.values()) {
            gkn2.a(gow2.bhy());
        }
        return gkn2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.acF == null) {
            return;
        }
        if (this.hqA != null) {
            this.hqA.gK((float)sFGameTime.TotalTime);
            assert (this.acF != null) : "Need a camera";
            this.acF.bO(this.hqA.pB());
            this.acF.I(this.hqA.Pc());
            if (this.geS != null && this.geS[0] != null && this.geS[0].isInitialized()) {
                float f2 = (float)sFGameTime.TotalTime / this.hqA.getDuration();
                float f3 = (float)Math.floor(f2);
                f2 -= f3;
                boolean bl2 = false;
                boolean bl3 = false;
                if (this.LastTime < this.hqE && f2 >= this.hqE) {
                    bl2 = true;
                }
                if (this.LastTime < this.hqF && f2 >= this.hqF) {
                    bl3 = true;
                }
                this.LastTime = f2;
                int n2 = (int)(Math.random() + 0.5);
                int n3 = (int)(Math.random() + 0.5);
                n3 += 2;
                if (bl3 && bl2) {
                    this.geS[n3].playAudio();
                } else if (bl2) {
                    this.geS[n2].playAudio();
                } else if (bl3) {
                    this.geS[n3].playAudio();
                }
            }
        }
    }

    @Override
    public void initialize() {
        if (!this.acG) {
            this.Initialized = true;
            return;
        }
        super.initialize();
        this.bfk();
        this.aQi();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void cE(int n2) {
        fyd fyd2 = new fyd(n2, this.hqC.aYH());
        this.hqD = this.hqC;
        this.hqC = fyd2;
        this.a(fyd2);
    }

    @Override
    public void cF(int n2) {
        fyd fyd2 = new fyd(this.hqC.aYG(), n2);
        this.hqD = this.hqC;
        this.hqC = fyd2;
        this.a(fyd2);
    }

    private void a(fyd fyd2) {
        gow gow2 = null;
        if (this.hqz.containsKey(fyd2)) {
            gow2 = (gow)this.hqz.get(fyd2);
        }
        this.hqB = this.hqA;
        this.hqA = gow2;
        if (this.hqA != null) {
            // empty if block
        }
    }

    private void bfk() {
        keb keb2 = this.acE.LI();
        if (keb2 == null) {
            return;
        }
        this.cE(keb2.aYG());
        this.cF(keb2.aYH());
    }

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    private void aQi() {
        this.geT = 4;
        this.geS = new SFSpecialEffectAudio2DAtom[4];
        this.geS[0] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.geS[0].setDefaultValues();
        this.geS[0].setXMLFileName("Audio/2DMudWalk0.xml");
        this.geS[0].setPlaying(false);
        this.geS[0].setLooping(false);
        this.geS[0].setPlayingOnce(false);
        this.geS[0].setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.geS[0]);
        this.geS[1] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.geS[1].setDefaultValues();
        this.geS[1].setXMLFileName("Audio/2DMudWalk1.xml");
        this.geS[1].setPlaying(false);
        this.geS[1].setLooping(false);
        this.geS[1].setPlayingOnce(false);
        this.geS[1].setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.geS[1]);
        this.geS[2] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.geS[2].setDefaultValues();
        this.geS[2].setXMLFileName("Audio/2DMudWalk2.xml");
        this.geS[2].setPlaying(false);
        this.geS[2].setLooping(false);
        this.geS[2].setPlayingOnce(false);
        this.geS[2].setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.geS[2]);
        this.geS[3] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.geS[3].setDefaultValues();
        this.geS[3].setXMLFileName("Audio/2DMudWalk3.xml");
        this.geS[3].setPlaying(false);
        this.geS[3].setLooping(false);
        this.geS[3].setPlayingOnce(false);
        this.geS[3].setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.geS[3]);
    }
}

