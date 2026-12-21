// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.functionobject.combat;

import java.util.Iterator;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.functionobject.combat.SFAreaPickupSpawnerFO$SpawnerStates;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFAreaPickupSpawnerFO
extends bwh {
    private SFAreaPickupSpawnerFO$SpawnerStates nka = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
    private fnk nkb = null;
    private double nkc = 0.0;
    private bwt nkd = null;
    private int nke = 0;
    private int nkf = 0;
    private SFGUID nkg = null;

    public SFAreaPickupSpawnerFO() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.AREA_PICKUP_SPAWNER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2.kor() != 9242) {
            this.fdb();
            return;
        }
        this.nkb = (fnk)foo2;
        this.icy = this.MessageDelegator.fcs().TotalTime;
        this.nkc = this.icy + this.nkb.ahty;
        this.setRadius(this.nkb.Radius);
        this.adc(this.nkb.Position);
        this.apw(null);
        this.aax(this.nkb.nkm);
        this.ads(-2.0);
        this.fdi();
        this.nke = SFSpecialEffectConstants.yfb;
        this.nkf = SFSpecialEffectConstants.yfc;
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.nka == SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN && this.nkc < sFGameTime.TotalTime) {
            this.aae(this.nkb.dho, this.nkb.Position);
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
            this.nkc = this.icy + this.nkb.ahty;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 9219: {
                this.aab((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaa(bwt bwt2) {
        assert (bwt2 != null);
        if (this.nka == SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED) {
            assert (this.nkd == null);
            this.nkd = bwt2;
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_PICKED_UP;
            this.agj(this.nkd.dho);
        }
    }

    @Override
    public void aaa(bwt bwt2, Iterator iterator) {
        assert (bwt2 != null);
    }

    @Override
    public final void fdc() {
        if (this.nkb.lbw()) {
            this.aaa(this.nkb, false);
        }
        this.njo = false;
        this.fdb();
    }

    private void aab(fnl fnl2) {
        if (fnl2.ahuc) {
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
            this.apv(this.nkg);
            this.aad(this.nkb.dho, this.nkb.Position);
            this.nkg = null;
        } else {
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
        }
        this.nkd = null;
    }

    private void aaa(gdw gdw2) {
        assert (this.nka == SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_PICKED_UP);
        assert (this.nkd != null);
        if (gdw2.nla == null) {
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.SPAWN_CREATED;
            this.nkd = null;
            return;
        }
        this.nkd.nla = gdw2.nla;
        if (this.nkb.ahtz > 0) {
            this.aad(this.nkd.nla, this.nkb.ahtz, this.nkb.ahub);
            this.nka = SFAreaPickupSpawnerFO$SpawnerStates.AWAITING_SPAWN;
            this.apv(this.nkg);
            this.aad(this.nkb.dho, this.nkb.Position);
            this.nkg = null;
            this.nkd = null;
        } else if (this.nkb.ahua > 0) {
            ddr[] ddrArray = new ddr[]{new ddr()};
            ddrArray[0].ResourceType = this.nkb.ahua;
            ddrArray[0].gjm = 1;
            ddrArray[0].twr = false;
            this.aaa(this.nkd.nla, ddrArray);
        }
    }

    private void aad(SFGUID sFGUID, int n, float f) {
        assert (sFGUID != null);
        assert (n > 0);
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 1;
        eoc2.AttributeType = n;
        eoc2.afrx = f;
        this.MessageDelegator.abd(eoc2);
    }

    private void aaa(SFGUID sFGUID, ddr[] ddrArray) {
        assert (sFGUID != null);
        assert (ddrArray != null);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 8;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = sFGUID;
        fnr2.TargetObjectGUID = sFGUID;
        fnr2.nra = ddrArray;
        this.MessageDelegator.abd(fnr2);
    }

    private void agj(SFGUID sFGUID) {
        assert (sFGUID != null);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.avf(true);
        gdv2.cqr(1);
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.ays(false);
        gsk2.aix(sFGUID);
        gsk2.setTargetObjectGUID(sFGUID2);
        gsk2.adm(sFVector3);
        this.MessageDelegator.abd(gsk2);
    }

    private void apv(SFGUID sFGUID) {
        assert (sFGUID != null);
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd(gsm2);
    }

    private void aad(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.nke > 0);
        this.aaa(this.nke, null, sFGUID, sFVector3);
    }

    private void aae(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.nkf > 0);
        assert (this.nkg == null);
        this.nkg = this.MessageDelegator.azx(net.bpfx);
        this.aaa(this.nkf, this.nkg, sFGUID, sFVector3);
    }
}

