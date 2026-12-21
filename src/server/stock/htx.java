// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class htx
extends fbd {
    private final float izv = 4.0f;
    private SFVector3 izw = new SFVector3(0.0f, 0.2f, 0.0f);
    private Map izx = kvs.cgz();
    private Map izy = kvs.cgz();
    private static final int izz = 65535;
    private static final int izA = Integer.MAX_VALUE;
    private int jV = 0;
    private int izB = 65535;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4622: {
                this.a((bla)sFMessageBase);
                break;
            }
            case 4623: {
                this.a((kzk)sFMessageBase);
                break;
            }
            case 4621: {
                this.a((gfx)sFMessageBase);
                break;
            }
            case 5636: {
                this.c((apm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        if (lpv2.lqP == -1) {
            return;
        }
        aox aox2 = (aox)this.izx.remove(lpv2.lqP);
        if (aox2 != null) {
            return;
        }
        aox2 = (aox)this.izy.remove(lpv2.lqP);
        if (aox2 == null) {
            return;
        }
    }

    private void c(apm apm2) {
        assert (apm2.ac() != -1);
        if (apm2.ac() < 65535) {
            if (apm2.aNP == null) {
                return;
            }
            aox aox2 = (aox)this.izx.remove(apm2.ac());
            if (aox2 == null) {
                return;
            }
            switch (aox2.caC()) {
                case 4621: {
                    gfx gfx2 = (gfx)aox2;
                    this.a(apm2.aNP, apm2.aNP.getNodeID(), gfx2.ecX, gfx2.Center, gfx2.cCz, gfx2.Radius);
                    break;
                }
                case 4622: {
                    bla bla2 = (bla)aox2;
                    this.a(bla2.Direction, apm2.aNP.getNodeID(), apm2.aNP, bla2.cCz);
                    break;
                }
            }
        } else {
            aox aox3 = (aox)this.izy.remove(apm2.ac());
            if (aox3 == null) {
                return;
            }
            if (apm2.aau == null) {
                return;
            }
            this.izx.put(this.jV, aox3);
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), apm2.aau);
            ggn2.j(this.jV);
            ggn2.mP(true);
            ggn2.hkm = false;
            ggn2.wb(64);
            this.MessageDelegator.w(ggn2);
            ++this.jV;
            if (this.jV == 65535) {
                this.jV = 0;
            }
        }
    }

    private void a(bla bla2) {
        this.izy.put(this.izB, bla2);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), bla2.bp);
        ggn2.j(this.izB);
        ggn2.mP(true);
        ggn2.hkm = false;
        ggn2.wb(1);
        this.MessageDelegator.w(ggn2);
        ++this.izB;
        if (this.izB == Integer.MAX_VALUE) {
            this.izB = 65535;
        }
    }

    private void a(kzk kzk2) {
    }

    private void a(SFVector3 sFVector3, int n2, SFGUID sFGUID, float f2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.multiply(f2 * 4.0f);
        SFGUID sFGUID2 = this.by(n2, sFGUID.getObjectSpaceGUID());
        kzk kzk2 = (kzk)this.MessageDelegator.a(4623, this.getGUID(), sFGUID2);
        kzk2.kQW = sFVector32;
        kzk2.gQ = sFGUID;
        this.MessageDelegator.w(kzk2);
    }

    private void a(gfx gfx2) {
        this.izy.put(this.izB, gfx2);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), gfx2.gQ);
        ggn2.j(this.izB);
        ggn2.mP(true);
        ggn2.hkm = false;
        ggn2.wb(1);
        this.MessageDelegator.w(ggn2);
        ++this.izB;
        if (this.izB == Integer.MAX_VALUE) {
            this.izB = 65535;
        }
    }

    private void a(SFGUID sFGUID, int n2, SFVector3 sFVector3, SFVector3 sFVector32, float f2, float f3) {
        SFVector3 sFVector33 = this.a(sFVector3, sFVector32, f2, f3);
        SFGUID sFGUID2 = this.by(n2, sFGUID.getObjectSpaceGUID());
        kzk kzk2 = (kzk)this.MessageDelegator.a(4623, this.getGUID(), sFGUID2);
        kzk2.kQW = sFVector33;
        kzk2.gQ = sFGUID;
        this.MessageDelegator.w(kzk2);
    }

    private SFGUID by(int n2, int n3) {
        return bvd.f(bvd.cXz, n2, n3);
    }

    private SFVector3 a(SFVector3 sFVector3, SFVector3 sFVector32, float f2, float f3) {
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(this.izw);
        sFVector33.subtract(sFVector32);
        float f4 = sFVector33.length();
        if (f4 > f3) {
            f4 = f3;
        }
        float f5 = 1.0f - Math.abs(f4) / f3;
        sFVector33.normalize();
        sFVector33.multiply(f5 * f2 * 4.0f);
        return sFVector33;
    }
}

