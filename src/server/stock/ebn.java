// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ebn
extends ejd {
    private Map fds = kvs.cgz();
    private Map fdt = kvs.cgz();
    private Map fdu;
    private Map fdv = kvs.cgz();
    private aol fdw;
    private boolean fdx = true;
    private double fdy;
    private double fdz;
    private double fdA = 3600.0;
    private int[] fdB;

    public ebn() {
        this.fdu = kvs.cgz();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.azS();
            this.fdw = new aol();
            this.fdw.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.fdw);
            this.fdy = this.MessageDelegator.yx().TotalTime;
            this.fdz = this.fdy + this.fdA;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.foz) {
            this.foz = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1801: {
                this.a((hak)sFMessageBase);
                break;
            }
            case 11034: {
                break;
            }
            case 1806: {
                this.a((les)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(les les2) {
        Iterator iterator;
        int n2;
        int[] nArray = les2.fdB;
        jgh[] jghArray = les2.kWm;
        if (nArray == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : AreaIDs is null.");
            assert (false);
            return;
        }
        if (jghArray == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : WeatherConfigs is null.");
            assert (false);
            return;
        }
        if (nArray.length != jghArray.length) {
            dkh.c(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : TileIds.length [" + this.fdB.length + "] !=  WeatherConfigs.length [" + jghArray.length + "}");
            assert (false);
            return;
        }
        int n3 = nArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            this.fdv.put(nArray[n2], jghArray[n2]);
            iterator = jghArray[n2].jzo;
            if (iterator == null) {
                dkh.c(5, "SFEnvironmentManagerServer", "handleEnvironmentGlobalWeatherSetMessage() Records is null. BAD");
                assert (false);
                continue;
            }
            for (Object object : iterator) {
                ((fio)object).aPh();
            }
        }
        n3 = nArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            iterator = (List)this.fdt.get(nArray[n2]);
            if (iterator == null) continue;
            Iterator iterator2 = iterator.iterator();
            while (iterator2.hasNext()) {
                SFGUID sFGUID = (SFGUID)iterator2.next();
                hjs hjs2 = (hjs)this.fds.get(sFGUID);
                if (hjs2 == null) continue;
                this.a(hjs2, true);
            }
        }
    }

    private void a(hak hak2) {
        switch (hak2.bnb()) {
            case 0: {
                this.b(hak2);
                break;
            }
            case 1: {
                this.c(hak2);
                break;
            }
            case 2: {
                this.d(hak2);
                break;
            }
            case 3: {
                this.d(hak2);
                break;
            }
            default: {
                assert (false) : "Invalid getEnvironmentPSOGUIDResponseMessageType !";
                break;
            }
        }
    }

    private void b(hak hak2) {
        assert (!this.fds.containsKey(hak2.cC())) : "Tried to add already existing client!";
        hjs hjs2 = new hjs(this, null);
        hjs.a(hjs2, hak2.aWS());
        hjs.b(hjs2, hak2.bnc());
        hjs.a(hjs2, hak2.cC());
        this.fds.put(hjs.a(hjs2), hjs2);
        List list = (List)this.fdt.get(hjs.b(hjs2));
        if (list == null) {
            list = kvs.cgy();
            this.fdt.put(hjs.b(hjs2), list);
        }
        list.add(hjs.a(hjs2));
        this.a(hjs2, false);
    }

    private void c(hak hak2) {
        boolean bl2;
        hjs hjs2 = (hjs)this.fds.remove(hak2.cC());
        if (hjs2 == null) {
            String string = "Trying to remove non-existing client!";
            return;
        }
        List list = (List)this.fdt.get(hjs.b(hjs2));
        if (list != null && !(bl2 = list.remove(hjs.a(hjs2)))) {
            return;
        }
    }

    private void d(hak hak2) {
        boolean bl2;
        hjs hjs2 = (hjs)this.fds.get(hak2.cC());
        if (hjs2 == null) {
            return;
        }
        List list = (List)this.fdt.get(hjs.b(hjs2));
        if (list != null && !(bl2 = list.remove(hjs.a(hjs2)))) {
            return;
        }
        hjs.a(hjs2, hak2.aWS());
        list = (List)this.fdt.get(hjs.b(hjs2));
        if (list == null) {
            list = kvs.cgy();
            this.fdt.put(hjs.b(hjs2), list);
        }
        list.add(hjs.a(hjs2));
        this.a(hjs2, false);
    }

    private void a(hjs hjs2, boolean bl2) {
        Object object;
        SFGUID sFGUID = bvd.i(bvd.cYJ, hjs.c(hjs2));
        ktc ktc2 = (ktc)this.MessageDelegator.a(1802, this.GUID, sFGUID);
        List list = (List)this.fdu.get(hjs.b(hjs2));
        if (list == null) {
            dkh.c(5, "SFEnvironmentManagerServer", "sendEnvironmentInfoToClient(): Environment is null for area ID " + hjs.b(hjs2));
            assert (false);
            return;
        }
        jgh jgh2 = (jgh)this.fdv.get(hjs.b(hjs2));
        int n2 = 0;
        if (jgh2 != null) {
            n2 = jgh2.jzn;
        }
        if (n2 >= list.size()) {
            String string = " ActiveWeatherIndex = " + n2 + ", EnvList.Size() = " + list.size();
            assert (false) : string;
            return;
        }
        fvx fvx2 = (fvx)list.get(n2);
        if (fvx2 == null) {
            dkh.c(5, "SFEnvironmentManagerServer", "sendEnvironmentInfoToClient() Environment is null. Not updating client.");
            assert (false);
            return;
        }
        if (bl2 && jgh2 != null || fvx2.aWX() == null) {
            object = fvx2.aWY();
            object = (TreeSet)((TreeSet)object).clone();
            if (jgh2 != null) {
                this.a((TreeSet)object, jgh2);
            }
            fvx2.a(((AbstractCollection)object).toArray(new fio[((TreeSet)object).size()]));
        }
        object = fvx2.aWX();
        for (int i2 = 0; i2 < ((fio[])object).length; ++i2) {
            ((fio)object[i2]).aPg();
            if (((fio)object[i2]).Bu() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN) continue;
        }
        ktc2.b((fio[])object);
        ktc2.uC(hjs.b(hjs2));
        ktc2.bO(this.fdy);
        ktc2.bN(this.fdz);
        this.MessageDelegator.w(ktc2);
    }

    private void a(TreeSet treeSet, jgh jgh2) {
        fio[] fioArray = jgh2.jzo;
        if (fioArray == null) {
            dkh.c(5, "SFEnvironmentManagerServer", "addCustomWeatherSettings() CustomRecords is null.");
            assert (false);
            return;
        }
        for (fio fio2 : fioArray) {
            treeSet.add(fio2);
        }
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            fio fio3 = (fio)iterator.next();
            if (fio3.Bu() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG || fio3.aPj() != 2) continue;
            float f2 = ((Float)((bnu)fio3).getValue()).floatValue();
            bnu bnu2 = ((bnu)fio3).TQ();
            bnu2.setValue(f2 * jgh2.jzp);
            iterator.remove();
            arrayList.add(bnu2);
        }
        treeSet.addAll(arrayList);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void azS() {
        gyv gyv2 = new gyv();
        this.fdu = gyv2.bmh();
    }
}

