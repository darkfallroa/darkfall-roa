// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class izk
extends esw
implements lct {
    private final double jqq = 300.0;
    private final int jqr = 50;
    private boolean jqs = true;
    private irf jqt;
    private Map fdu;
    private Random jqu = new Random();
    private ewj jqv;
    private boolean jqw;

    public izk() {
        this.GUID = bvd.cYK;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jqt = new irf(this.MessageDelegator.yx().TotalTime - 300.0 + 20.0, 300.0);
        this.bMH();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.jqs) {
            return;
        }
        if (!this.jqw && this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.jqw = true;
            this.bMF();
        }
        if (this.jqt != null && this.jqt.bs(sFGameTime.TotalTime)) {
            dkh.c(3, this.getClass().getSimpleName(), "doTick() : RandomWeatherTimer triggered. Randomizing weather.");
            this.jqt.bt(sFGameTime.TotalTime);
            this.bMG();
        }
    }

    private void bMF() {
        if (this.fdu == null) {
            dkh.c(5, this.getClass().getSimpleName(), "randomizeAllWeather() : EnvironmentInfoMap is null!");
            assert (false);
            return;
        }
        Map map2 = kvs.cgz();
        for (int i2 = 0; i2 < 1024; ++i2) {
            int n2 = 100 + i2;
            List list = (List)this.fdu.get(n2);
            if (list == null || list.size() <= 1) continue;
            int n3 = this.jqu.nextInt(list.size());
            map2.put(n2, n3);
        }
        int[] nArray = new int[map2.size()];
        jgh[] jghArray = new jgh[map2.size()];
        int n4 = 0;
        SFNodeInfo[] sFNodeInfoArray = map2.entrySet().iterator();
        while (sFNodeInfoArray.hasNext()) {
            Map.Entry object = sFNodeInfoArray.next();
            nArray[n4] = (Integer)object.getKey();
            jgh jgh2 = new jgh();
            jgh2.jzn = (Integer)object.getValue();
            this.a(jgh2, nArray[n4]);
            jghArray[n4] = jgh2;
            ++n4;
        }
        if (hip.bqA()) {
            sFNodeInfoArray = bvd.cYJ;
            les les2 = (les)this.MessageDelegator.a(1806, this.GUID, (SFGUID)sFNodeInfoArray);
            les2.fdB = nArray;
            les2.kWm = jghArray;
            this.MessageDelegator.d(les2);
            return;
        }
        for (SFNodeInfo sFNodeInfo : sFNodeInfoArray = this.jqv.aJN()) {
            SFGUID sFGUID = bvd.i(bvd.cYJ, sFNodeInfo.NodeID);
            les les3 = (les)this.MessageDelegator.a(1806, this.GUID, sFGUID);
            les3.fdB = nArray;
            les3.kWm = jghArray;
            this.MessageDelegator.d(les3);
        }
    }

    private void bMG() {
        Object object;
        Object object2;
        int n2;
        if (this.fdu == null) {
            dkh.c(5, this.getClass().getSimpleName(), "randomizeWeather() : EnvironmentInfoMap is null!");
            assert (false);
            return;
        }
        Map map2 = kvs.cgz();
        int n3 = 50;
        for (int i2 = 0; i2 < n3; ++i2) {
            n2 = 100 + this.jqu.nextInt(1024);
            object2 = (List)this.fdu.get(n2);
            if (object2 == null || object2.size() <= 1) continue;
            int n4 = this.jqu.nextInt(object2.size());
            object = (Integer)map2.get(n2);
            if (object != null && (Integer)object == n4) continue;
            map2.put(n2, n4);
        }
        int[] nArray = new int[map2.size()];
        jgh[] jghArray = new jgh[map2.size()];
        n2 = 0;
        object2 = map2.entrySet().iterator();
        while (object2.hasNext()) {
            Map.Entry entry = (Map.Entry)object2.next();
            nArray[n2] = (Integer)entry.getKey();
            object = new jgh();
            ((jgh)object).jzn = (Integer)entry.getValue();
            this.a((jgh)object, nArray[n2]);
            jghArray[n2] = object;
            ++n2;
        }
        if (hip.bqA()) {
            object2 = bvd.cYJ;
            les les2 = (les)this.MessageDelegator.a(1806, this.GUID, (SFGUID)object2);
            les2.fdB = nArray;
            les2.kWm = jghArray;
            this.MessageDelegator.d(les2);
            return;
        }
        for (SFNodeInfo sFNodeInfo : object2 = this.jqv.aJN()) {
            SFGUID sFGUID = bvd.i(bvd.cYJ, sFNodeInfo.NodeID);
            les les3 = (les)this.MessageDelegator.a(1806, this.GUID, sFGUID);
            les3.fdB = nArray;
            les3.kWm = jghArray;
            this.MessageDelegator.d(les3);
        }
    }

    private void a(jgh jgh2, int n2) {
        ArrayList arrayList = kvs.cgy();
        fvx fvx2 = (fvx)((List)this.fdu.get(n2)).get(jgh2.jzn);
        if (fvx2 == null) {
            jgh2.jzo = new fio[0];
            dkh.c(5, "SFEnvironmentGlobalWeatherManager", "createRandomWeather() Env is null. PROBLEM.");
            assert (false);
            return;
        }
        this.aW(arrayList);
        if (this.jqu.nextFloat() >= 0.0f && fvx2.Wi() == SFEnvironment$AllowedEffects.RAIN) {
            this.aX(arrayList);
        }
        if (this.jqu.nextFloat() >= 0.0f && fvx2.Wi() == SFEnvironment$AllowedEffects.SNOW) {
            this.aY(arrayList);
        }
        this.aV(arrayList);
        jgh2.jzp = 1.0f + this.jqu.nextFloat() * 0.2f;
        for (fio fio2 : arrayList) {
            fio2.aPg();
        }
        jgh2.jzo = arrayList.toArray(new fio[arrayList.size()]);
    }

    private void aV(List list) {
        bnu bnu2 = null;
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        bnu2.th(4);
        bnu2.setValue(0.7f + this.jqu.nextFloat() * 0.3f);
        list.add(bnu2);
    }

    private void aW(List list) {
        bnu bnu2 = null;
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(1);
        bnu2.setValue(0.7f + this.jqu.nextFloat() * 0.3f);
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(1);
        bnu2.setValue(this.jqu.nextFloat());
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(1);
        bnu2.setValue(this.jqu.nextFloat());
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(1);
        bnu2.setValue(this.jqu.nextFloat());
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(1);
        bnu2.setValue(0.5f + this.jqu.nextFloat() * 0.5f);
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(2);
        bnu2.setValue(0.7f + this.jqu.nextFloat() * 0.3f);
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(2);
        bnu2.setValue(0.4f + this.jqu.nextFloat() * 0.6f);
        list.add(bnu2);
        bnu2 = new bnu();
        bnu2.eR((int)(86400.0f * this.jqu.nextFloat()));
        bnu2.tg(120);
        bnu2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bnu2.th(2);
        bnu2.setValue(0.4f + this.jqu.nextFloat() * 0.6f);
        list.add(bnu2);
    }

    private void aX(List list) {
        float f2 = this.jqu.nextFloat() * 0.8f;
        float f3 = f2 + 0.02f + this.jqu.nextFloat() * 0.18f;
        if (f3 >= 1.0f) {
            f3 = 0.95f;
        }
        fio fio2 = new csf();
        fio2.eR((int)(86400.0f * f2));
        fio2.tg(0);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        fio2.th(1);
        fio2.bs(false);
        ((csf)fio2).setValue(true);
        list.add(fio2);
        fio2 = new csf();
        fio2.eR((int)(86400.0f * f3));
        fio2.tg(0);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        fio2.th(1);
        fio2.bs(false);
        ((csf)fio2).setValue(false);
        list.add(fio2);
        fio2 = new bnu();
        fio2.eR((int)(86400.0f * f2));
        fio2.tg(0);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        fio2.th(2);
        fio2.bs(false);
        ((bnu)fio2).setValue(this.jqu.nextFloat() * 0.5f);
        list.add(fio2);
    }

    private void aY(List list) {
        float f2 = 0.2f + this.jqu.nextFloat() * 0.3f;
        float f3 = f2 + 0.02f + this.jqu.nextFloat() * 0.28f;
        if (f3 >= 1.0f) {
            f3 = 0.9f;
        }
        fio fio2 = new csf();
        fio2.eR((int)(86400.0f * f2));
        fio2.tg(120);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        fio2.th(1);
        ((csf)fio2).setValue(true);
        list.add(fio2);
        fio2 = new csf();
        fio2.eR((int)(86400.0f * f3));
        fio2.tg(120);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        fio2.th(1);
        ((csf)fio2).setValue(false);
        list.add(fio2);
        fio2 = new bnu();
        fio2.eR((int)(86400.0f * f2));
        fio2.tg(120);
        fio2.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        fio2.th(2);
        ((bnu)fio2).setValue(this.jqu.nextFloat());
        list.add(fio2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1807: {
                this.a((bmz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bmz bmz2) {
        if ((bmz2.cFh & 1) != 0) {
            this.jqs = bmz2.Sk;
        }
    }

    private void bMH() {
        gyv gyv2 = new gyv();
        this.fdu = gyv2.bmh();
    }

    public void b(ewj ewj2) {
        this.jqv = ewj2;
    }
}

