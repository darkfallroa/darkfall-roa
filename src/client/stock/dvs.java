// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dvs
extends dvk
implements cgj {
    private static final boolean zsf = false;
    public static final int zsg = 1;
    public static final int zsh = 2;
    public static final int zsi = 3;
    public static final int zsj = 4;
    public static final int zsk = 5;
    private float zsl;
    private float jij;
    private float zsm;
    private float Speed;
    private SFVector3 Direction;

    public dvs() {
        this.ObjectType = 59;
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_WIND;
        brk.aad(this.zpf);
        this.jtz();
    }

    private void jtz() {
        this.zsl = 0.33f;
        this.jij = 0.26f;
        this.zsm = 0.2f;
        this.Speed = 0.15f;
        this.Direction = new SFVector3(0.2f, 0.0f, -0.2f);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.ats(true);
            this.Initialized = true;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.ats(false);
        }
    }

    public float jut() {
        return this.zsl;
    }

    public void apt(float f) {
        this.zsl = f;
        this.znf |= 2;
    }

    public float jff() {
        return this.jij;
    }

    public void anp(float f) {
        this.jij = f;
        this.znf |= 4;
    }

    public float juu() {
        return this.zsm;
    }

    public void apu(float f) {
        this.zsm = f;
        this.znf |= 8;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f) {
        this.Speed = f;
        this.znf |= 0x10;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.znf |= 0x20;
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator == null) {
            nhv.aav(4, "SFWorldEnvironmentGlobalWindObject", "cleanUp() Could not cleanUp. MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1798: {
                this.aaa((flm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flm flm2) {
        int n = flm2.lbe();
        if ((n & 8) != 0) {
            this.agl(flm2.jho());
        }
        if ((n & 0x10) != 0) {
            this.apu(flm2.juu());
        }
        if ((n & 0x20) != 0) {
            this.setSpeed(flm2.getSpeed());
        }
        if ((n & 4) != 0) {
            this.anp(flm2.jff());
        }
        if ((n & 2) != 0) {
            this.apt(flm2.jut());
        }
        this.ats(false);
    }

    private void ats(boolean bl) {
        mic mic2 = (mic)this.MessageDelegator.aae(1802);
        mic2.bmg(this.GUID);
        mic2.blu(this.GUID);
        if (bl) {
            mic2.cnx(1);
            mic2.ayg(false);
            mic2.bjk(true);
            mic2.apt(this.zsl);
            mic2.anp(this.jij);
            mic2.apu(this.zsm);
            mic2.setSpeed(this.Speed);
            mic2.agl(this.Direction);
            this.MessageDelegator.aaa(mic2);
            this.znf = 0;
            return;
        }
        if ((this.znf & 2) != 0) {
            mic2.cnx(mic2.lbe() | 2);
            mic2.apt(this.zsl);
        }
        if ((this.znf & 4) != 0) {
            mic2.cnx(mic2.lbe() | 4);
            mic2.anp(this.jij);
        }
        if ((this.znf & 8) != 0) {
            mic2.cnx(mic2.lbe() | 0x10);
            mic2.apu(this.zsm);
        }
        if ((this.znf & 0x10) != 0) {
            mic2.cnx(mic2.lbe() | 0x20);
            mic2.setSpeed(this.Speed);
        }
        if ((this.znf & 0x20) != 0) {
            mic2.cnx(mic2.lbe() | 8);
            mic2.agl(this.Direction);
        }
        this.MessageDelegator.aaa(mic2);
        this.znf = 0;
    }

    @Override
    public void aaa(int n, Object object) {
    }

    @Override
    public Object aqk(int n) {
        return null;
    }
}

