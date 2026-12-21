// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.functionobject.combat.SFAreaPickupSpawnerFO$SpawnerStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class izt
extends cdd {
    private SFAreaPickupSpawnerFO$SpawnerStates jru = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
    private kum jrv = null;
    private double jrw = 0.0;
    private lfc jrx = null;
    private int jry = 0;
    private int jrz = 0;
    private SFGUID jrA = null;

    public izt() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.AREA_PICKUP_SPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2.caC() != 9242) {
            this.aAC();
            return;
        }
        this.jrv = (kum)ayz2;
        this.aye = this.MessageDelegator.yx().TotalTime;
        this.jrw = this.aye + this.jrv.kKY;
        this.setRadius(this.jrv.Radius);
        this.ag(this.jrv.Position);
        this.eq(null);
        this.o(this.jrv.cOv);
        this.T(-2.0);
        this.abR();
        this.jry = lut.lxJ;
        this.jrz = lut.lxK;
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.jru == SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN && this.jrw < sFGameTime.TotalTime) {
            this.h(this.jrv.bp, this.jrv.Position);
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
            this.jrw = this.aye + this.jrv.kKY;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 9219: {
                this.b((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(lfc lfc2) {
        assert (lfc2 != null);
        if (this.jru == SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED) {
            assert (this.jrx == null);
            this.jrx = lfc2;
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_PICKED_UP;
            this.hN(this.jrx.bp);
        }
    }

    @Override
    protected void a(lfc lfc2, Iterator iterator) {
        assert (lfc2 != null);
    }

    @Override
    protected final void abT() {
        if (this.jrv.Cq()) {
            this.a(this.jrv, false);
        }
        this.dzb = false;
        this.aAC();
    }

    private void b(aw aw2) {
        if (aw2.bs) {
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
            this.is(this.jrA);
            this.g(this.jrv.bp, this.jrv.Position);
            this.jrA = null;
        } else {
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
        }
        this.jrx = null;
    }

    private void b(apm apm2) {
        assert (this.jru == SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_PICKED_UP);
        assert (this.jrx != null);
        if (apm2.aau == null) {
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
            this.jrx = null;
            return;
        }
        this.jrx.aau = apm2.aau;
        if (this.jrv.kKZ > 0) {
            this.b(this.jrx.aau, this.jrv.kKZ, this.jrv.kLb);
            this.jru = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
            this.is(this.jrA);
            this.g(this.jrv.bp, this.jrv.Position);
            this.jrA = null;
            this.jrx = null;
        } else if (this.jrv.kLa > 0) {
            ft[] ftArray = new ft[]{new ft()};
            ftArray[0].ResourceType = this.jrv.kLa;
            ftArray[0].jW = 1;
            ftArray[0].jX = false;
            this.a(this.jrx.aau, ftArray);
        }
    }

    private void b(SFGUID sFGUID, int n2, float f2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 1;
        cds2.AttributeType = n2;
        cds2.dzS = f2;
        this.MessageDelegator.w(cds2);
    }

    private void a(SFGUID sFGUID, ft[] ftArray) {
        assert (sFGUID != null);
        assert (ftArray != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.aYS = 8;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = sFGUID;
        itz2.TargetObjectGUID = sFGUID;
        itz2.ctM = ftArray;
        this.MessageDelegator.w(itz2);
    }

    private void hN(SFGUID sFGUID) {
        assert (sFGUID != null);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.mP(true);
        ggn2.wb(1);
        this.MessageDelegator.w(ggn2);
    }

    private void a(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        assert (n2 > 0);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.kt(false);
        gmp2.fL(sFGUID);
        gmp2.setTargetObjectGUID(sFGUID2);
        gmp2.setTargetPosition(sFVector3);
        this.MessageDelegator.w(gmp2);
    }

    private void is(SFGUID sFGUID) {
        assert (sFGUID != null);
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZc);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.MessageDelegator.w(cvu2);
    }

    private void g(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.jry > 0);
        this.a(this.jry, null, sFGUID, sFVector3);
    }

    private void h(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.jrz > 0);
        assert (this.jrA == null);
        this.jrA = this.MessageDelegator.bk(bvd.cZc);
        this.a(this.jrz, this.jrA, sFGUID, sFVector3);
    }
}

