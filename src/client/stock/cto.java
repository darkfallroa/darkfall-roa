// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cto
extends ctq {
    private Map rgf = ner.rzk();
    private dpm rgg = null;
    private dpm rgh = null;
    private SFVector3 cyx = null;
    private dpn rgi = new dpn(1, 6);
    private dpn rgj = new dpn(this.rgi);
    private SFSpecialEffectAudio2DAtom[] rgk = null;
    private int rgl;
    private SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private float LastTime = 0.0f;
    private float rgm = 0.25f;
    private float rgn = 0.75f;

    public cto() {
        this.aop(false);
    }

    public void aaa(dpm dpm2) {
        if (dpm2 == null) {
            return;
        }
        if (this.rgf.containsKey(dpm2.jfg())) {
            return;
        }
        this.rgf.put(dpm2.jfg(), dpm2);
    }

    @Override
    public ctq hci() {
        assert (!this.Initialized);
        cto cto2 = new cto();
        for (dpm dpm2 : this.rgf.values()) {
            cto2.aaa(dpm2.jfj());
        }
        return cto2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.Initialized) {
            return;
        }
        if (this.rha == null) {
            return;
        }
        if (this.rgg != null) {
            this.rgg.anq((float)sFGameTime.TotalTime);
            assert (this.rha != null) : "Need a camera";
            this.rha.afu(this.rgg.cbw());
            this.rha.abl(this.rgg.cbx());
            if (this.rgk != null && this.rgk[0] != null && this.rgk[0].isInitialized()) {
                float f = (float)sFGameTime.TotalTime / this.rgg.getDuration();
                float f2 = (float)Math.floor(f);
                f -= f2;
                boolean bl = false;
                boolean bl2 = false;
                if (this.LastTime < this.rgm && f >= this.rgm) {
                    bl = true;
                }
                if (this.LastTime < this.rgn && f >= this.rgn) {
                    bl2 = true;
                }
                this.LastTime = f;
                int n = (int)(Math.random() + 0.5);
                int n2 = (int)(Math.random() + 0.5);
                n2 += 2;
                if (bl2 && bl) {
                    this.rgk[n2].playAudio();
                } else if (bl) {
                    this.rgk[n].playAudio();
                } else if (bl2) {
                    this.rgk[n2].playAudio();
                }
            }
        }
    }

    @Override
    public void initialize() {
        if (!this.rhb) {
            this.Initialized = true;
            return;
        }
        super.initialize();
        this.hcj();
        this.hck();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void bje(int n) {
        dpn dpn2 = new dpn(n, this.rgi.gnm());
        this.rgj = this.rgi;
        this.rgi = dpn2;
        this.aaa(dpn2);
    }

    @Override
    public void bik(int n) {
        dpn dpn2 = new dpn(this.rgi.gnl(), n);
        this.rgj = this.rgi;
        this.rgi = dpn2;
        this.aaa(dpn2);
    }

    private void aaa(dpn dpn2) {
        dpm dpm2 = null;
        if (this.rgf.containsKey(dpn2)) {
            dpm2 = (dpm)this.rgf.get(dpn2);
        }
        this.rgh = this.rgg;
        this.rgg = dpm2;
        if (this.rgg != null) {
            // empty if block
        }
    }

    private void hcj() {
        cnw cnw2 = this.rgz.goy();
        if (cnw2 == null) {
            return;
        }
        this.bje(cnw2.gnl());
        this.bik(cnw2.gnm());
    }

    public SFVector3 getVelocity() {
        return this.cyx;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.cyx = sFVector3;
    }

    private void hck() {
        this.rgl = 4;
        this.rgk = new SFSpecialEffectAudio2DAtom[4];
        this.rgk[0] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.rgk[0].setDefaultValues();
        this.rgk[0].setXMLFileName("Audio/2DMudWalk0.xml");
        this.rgk[0].setPlaying(false);
        this.rgk[0].setLooping(false);
        this.rgk[0].setPlayingOnce(false);
        this.rgk[0].setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rgk[0]);
        this.rgk[1] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.rgk[1].setDefaultValues();
        this.rgk[1].setXMLFileName("Audio/2DMudWalk1.xml");
        this.rgk[1].setPlaying(false);
        this.rgk[1].setLooping(false);
        this.rgk[1].setPlayingOnce(false);
        this.rgk[1].setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rgk[1]);
        this.rgk[2] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.rgk[2].setDefaultValues();
        this.rgk[2].setXMLFileName("Audio/2DMudWalk2.xml");
        this.rgk[2].setPlaying(false);
        this.rgk[2].setLooping(false);
        this.rgk[2].setPlayingOnce(false);
        this.rgk[2].setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rgk[2]);
        this.rgk[3] = (SFSpecialEffectAudio2DAtom)this.AtomFactory.createSpecialEffectAtom(3);
        this.rgk[3].setDefaultValues();
        this.rgk[3].setXMLFileName("Audio/2DMudWalk3.xml");
        this.rgk[3].setPlaying(false);
        this.rgk[3].setLooping(false);
        this.rgk[3].setPlayingOnce(false);
        this.rgk[3].setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rgk[3]);
    }
}

