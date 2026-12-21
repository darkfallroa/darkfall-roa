// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dpe
extends dt
implements lct {
    private static final boolean bX = false;
    public static final int eyw = 1;
    public static final int xe = 2;
    public static final int eyx = 3;
    public static final int eyy = 4;
    public static final int cNt = 5;
    private float eyz;
    private float UR;
    private float eyA;
    private float Speed;
    private SFVector3 Direction;

    public dpe() {
        this.ObjectType = 59;
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_WIND;
        ejd.c(this.gg);
        this.asc();
    }

    private void asc() {
        this.eyz = 0.33f;
        this.UR = 0.26f;
        this.eyA = 0.2f;
        this.Speed = 0.15f;
        this.Direction = new SFVector3(0.2f, 0.0f, -0.2f);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.fv(true);
            this.Initialized = true;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.fv(false);
        }
    }

    public float asd() {
        return this.eyz;
    }

    public void eY(float f2) {
        this.eyz = f2;
        this.ge |= 2;
    }

    public float oL() {
        return this.UR;
    }

    public void an(float f2) {
        this.UR = f2;
        this.ge |= 4;
    }

    public float ase() {
        return this.eyA;
    }

    public void eZ(float f2) {
        this.eyA = f2;
        this.ge |= 8;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
        this.ge |= 0x10;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.ge |= 0x20;
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator == null) {
            dkh.c(4, "SFWorldEnvironmentGlobalWindObject", "cleanUp() Could not cleanUp. MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1798: {
                this.a((hqp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hqp hqp2) {
        int n2 = hqp2.avO();
        if ((n2 & 8) != 0) {
            this.Y(hqp2.am());
        }
        if ((n2 & 0x10) != 0) {
            this.eZ(hqp2.ase());
        }
        if ((n2 & 0x20) != 0) {
            this.setSpeed(hqp2.getSpeed());
        }
        if ((n2 & 4) != 0) {
            this.an(hqp2.oL());
        }
        if ((n2 & 2) != 0) {
            this.eY(hqp2.asd());
        }
        this.fv(false);
    }

    private void fv(boolean bl2) {
        duj duj2 = (duj)this.MessageDelegator.ef(1802);
        duj2.nf(this.GUID);
        duj2.i(this.GUID);
        if (bl2) {
            duj2.oQ(1);
            duj2.b(false);
            duj2.ey(true);
            duj2.eY(this.eyz);
            duj2.an(this.UR);
            duj2.eZ(this.eyA);
            duj2.setSpeed(this.Speed);
            duj2.Y(this.Direction);
            this.MessageDelegator.a(duj2);
            this.ge = 0;
            return;
        }
        if ((this.ge & 2) != 0) {
            duj2.oQ(duj2.avO() | 2);
            duj2.eY(this.eyz);
        }
        if ((this.ge & 4) != 0) {
            duj2.oQ(duj2.avO() | 4);
            duj2.an(this.UR);
        }
        if ((this.ge & 8) != 0) {
            duj2.oQ(duj2.avO() | 0x10);
            duj2.eZ(this.eyA);
        }
        if ((this.ge & 0x10) != 0) {
            duj2.oQ(duj2.avO() | 0x20);
            duj2.setSpeed(this.Speed);
        }
        if ((this.ge & 0x20) != 0) {
            duj2.oQ(duj2.avO() | 8);
            duj2.Y(this.Direction);
        }
        this.MessageDelegator.a(duj2);
        this.ge = 0;
    }

    @Override
    public void a(int n2, Object object) {
    }

    @Override
    public Object C(int n2) {
        return null;
    }
}

