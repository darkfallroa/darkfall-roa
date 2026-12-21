// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class brn
extends brk {
    private static final double ccbn = 2.0;
    private static final float ccbo = 0.3f;
    private static final float ccbp = 1.0f;
    private static final float ccbq = 0.83f;
    private static final float ccbr = 0.55f;
    private Map mnl = ner.rzk();
    private Map mnm = ner.rzk();
    private Map ccbs = ner.rzk();
    private double ccbt = 0.0;
    private final pza ccbu = new pza();
    private Map mlo;
    private Map mnn = ner.rzk();
    private bry mno;
    private boolean mnp = true;
    private double mnq;
    private double mnr;
    private double mns = 3600.0;
    private int[] mnt;

    public float ehf(int n) {
        Float f = (Float)this.ccbs.get(n);
        return f != null ? f.floatValue() : 0.0f;
    }

    public brn() {
        this.mlo = ner.rzk();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.exc();
            this.mno = new bry();
            this.mno.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.mno);
            this.mnq = this.MessageDelegator.fcs().TotalTime;
            this.mnr = this.mnq + this.mns;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.mkt) {
            this.mkt = false;
        }
        this.acy(sFGameTime);
        if (this.ccbs != null) {
            this.ccbu.aaa(this.ccbs, sFGameTime, this.MessageDelegator);
        }
    }

    private void acy(SFGameTime sFGameTime) {
        if (sFGameTime == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (d < this.ccbt) {
            return;
        }
        this.ccbt = d + 2.0;
        if (this.ccbs.isEmpty() || this.mnl.isEmpty()) {
            return;
        }
        for (bro bro2 : this.mnl.values()) {
            Float f;
            if (bro2 == null || (f = (Float)this.ccbs.get(bro2.mnw)) == null || f.floatValue() < 0.3f) continue;
            this.aap(bro2.dbz, f.floatValue());
        }
    }

    private void aap(SFGUID sFGUID, float f) {
        if (sFGUID == null) {
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof aiq)) {
            return;
        }
        aiq aiq2 = (aiq)sFObject;
        if (!aiq2.awu()) {
            return;
        }
        cux cux2 = aiq2.axi();
        if (cux2 == null || cux2.hfk() == null) {
            return;
        }
        cnw cnw2 = cux2.hfk().goy();
        if (cnw2 == null || !cnw2.goc()) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(0.83f, 0.0f, 0.55f);
        sFVector3.normalize();
        gqs gqs2 = (gqs)this.MessageDelegator.aap(4622, this.GUID, net.bpck);
        if (gqs2 == null) {
            return;
        }
        gqs2.dho = cux2.getGUID();
        gqs2.Direction = sFVector3;
        gqs2.xtt = 1.0f * f;
        this.MessageDelegator.abd(gqs2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1801: {
                this.aaa((flp)sFMessageBase);
                break;
            }
            case 11034: {
                break;
            }
            case 1806: {
                this.aaa((fll)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fll fll2) {
        int[] nArray = fll2.mnt;
        brh[] brhArray = fll2.ahqi;
        if (nArray == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : AreaIDs is null.");
            assert (false);
            return;
        }
        if (brhArray == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : WeatherConfigs is null.");
            assert (false);
            return;
        }
        if (nArray.length != brhArray.length) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalWeatherSetMessage() : TileIds.length [" + this.mnt.length + "] !=  WeatherConfigs.length [" + brhArray.length + "}");
            assert (false);
            return;
        }
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            this.mnn.put(nArray[i], brhArray[i]);
            Object object = brhArray[i].mli;
            if (object == null) {
                nhv.aav(5, "SFEnvironmentManagerServer", "handleEnvironmentGlobalWeatherSetMessage() Records is null. BAD");
                assert (false);
                continue;
            }
            for (brs brs2 : object) {
                brs2.exg();
            }
            this.aaa(nArray[i], (brs[])object);
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (n = 0; n < nArray.length; ++n) {
            hashSet.add(nArray[n]);
        }
        for (Object object : this.mnl.values()) {
            if (object == null || !hashSet.contains(object.mnw)) continue;
            this.aaa((bro)object);
        }
    }

    private void aaa(int n, brs[] brsArray) {
        float f;
        boolean bl = false;
        boolean bl2 = false;
        float f2 = 0.0f;
        for (brs brs2 : brsArray) {
            if (brs2 == null || brs2.ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM) continue;
            if (brs2.exi() == 1 && brs2 instanceof brt) {
                bl = true;
                bl2 = (Boolean)((brt)brs2).anl();
                continue;
            }
            if (brs2.exi() != 2 || !(brs2 instanceof brv)) continue;
            bl = true;
            f2 = ((Float)((brv)brs2).anl()).floatValue();
        }
        if (!bl) {
            return;
        }
        float f3 = f = bl2 ? f2 : 0.0f;
        if (f > 0.0f) {
            this.ccbs.put(n, Float.valueOf(f));
        } else {
            this.ccbs.remove(n);
        }
        pzi pzi2 = (pzi)this.MessageDelegator.aae(1807);
        if (pzi2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "sendSeaStormToEngineServers() : request factory returned null for SEASTORM request");
            return;
        }
        pzi2.bmg(new SFGUID(65531, SFGUID.RESERVED_GUID.getObjectSpaceGUID(), SFGUID.RESERVED_GUID.getObjectGUID()));
        pzi2.blu(this.GUID);
        pzi2.een(2);
        pzi2.bci(bl2 ? f2 : 0.0f);
        SFGameTime sFGameTime = this.MessageDelegator.fcs();
        if (sFGameTime != null) {
            pzi2.bcj((float)sFGameTime.TotalTime);
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "sendSeaStormToEngineServers() : no current time available for storm clock stamp");
            pzi2.bcj(0.0f);
        }
        pzi2.eeo(n);
        pzi2.btd(true);
        this.MessageDelegator.aaa(pzi2);
    }

    private void aaa(flp flp2) {
        switch (flp2.lbf()) {
            case 0: {
                this.aab(flp2);
                break;
            }
            case 1: {
                this.aac(flp2);
                break;
            }
            case 2: {
                this.aad(flp2);
                break;
            }
            case 3: {
                this.aad(flp2);
                break;
            }
            default: {
                assert (false) : "Invalid getEnvironmentPSOGUIDResponseMessageType !";
                break;
            }
        }
    }

    private void aab(flp flp2) {
        Object object;
        assert (!this.mnl.containsKey(flp2.aej())) : "Tried to add already existing client!";
        Object object2 = this.mnl.entrySet().iterator();
        while (object2.hasNext()) {
            object = (bro)object2.next().getValue();
            if (object == null || ((bro)object).mnv != flp2.euu()) continue;
            List list = (List)this.mnm.get(((bro)object).mnw);
            if (list != null) {
                list.remove(((bro)object).dbz);
            }
            object2.remove();
        }
        object2 = new bro(this);
        ((bro)object2).mnw = flp2.ewc();
        ((bro)object2).mnv = flp2.euu();
        ((bro)object2).dbz = flp2.aej();
        this.mnl.put(((bro)object2).dbz, object2);
        object = (List)this.mnm.get(((bro)object2).mnw);
        if (object == null) {
            object = ner.rzj();
            this.mnm.put(((bro)object2).mnw, object);
        }
        object.add(((bro)object2).dbz);
        this.aaa((bro)object2);
    }

    private void aac(flp flp2) {
        boolean bl;
        bro bro2 = (bro)this.mnl.remove(flp2.aej());
        if (bro2 == null) {
            String string = "Trying to remove non-existing client!";
            return;
        }
        List list = (List)this.mnm.get(bro2.mnw);
        if (list != null && !(bl = list.remove(bro2.dbz))) {
            return;
        }
    }

    private void aad(flp flp2) {
        boolean bl;
        bro bro2 = (bro)this.mnl.get(flp2.aej());
        if (bro2 == null) {
            return;
        }
        List list = (List)this.mnm.get(bro2.mnw);
        if (list != null && !(bl = list.remove(bro2.dbz))) {
            return;
        }
        bro2.mnw = flp2.ewc();
        list = (List)this.mnm.get(bro2.mnw);
        if (list == null) {
            list = ner.rzj();
            this.mnm.put(bro2.mnw, list);
        }
        list.add(bro2.dbz);
        this.aaa(bro2);
    }

    private void aaa(bro bro2) {
        int n;
        Object object;
        SFGUID sFGUID = net.acu(net.bpfe, bro2.mnv);
        fld fld2 = (fld)this.MessageDelegator.aap(1802, this.GUID, sFGUID);
        List list = (List)this.mlo.get(bro2.mnw);
        if (list == null) {
            nhv.aav(5, "SFEnvironmentManagerServer", "sendEnvironmentInfoToClient(): Environment is null for area ID " + bro2.mnw);
            assert (false);
            return;
        }
        brh brh2 = (brh)this.mnn.get(bro2.mnw);
        int n2 = 0;
        if (brh2 != null) {
            n2 = brh2.mlh;
        }
        if (n2 >= list.size()) {
            String string = " ActiveWeatherIndex = " + n2 + ", EnvList.Size() = " + list.size();
            assert (false) : string;
            return;
        }
        SFEnvironment sFEnvironment = (SFEnvironment)list.get(n2);
        if (sFEnvironment == null) {
            nhv.aav(5, "SFEnvironmentManagerServer", "sendEnvironmentInfoToClient() Environment is null. Not updating client.");
            assert (false);
            return;
        }
        if (sFEnvironment.ewi() == null || sFEnvironment.uiw() != brh2) {
            object = sFEnvironment.ewj();
            object = (TreeSet)((TreeSet)object).clone();
            if (brh2 != null) {
                this.aaa((TreeSet)object, brh2);
            }
            sFEnvironment.aaa(((AbstractCollection)object).toArray(new brs[((TreeSet)object).size()]));
            sFEnvironment.aaa(brh2);
        }
        object = sFEnvironment.ewi();
        for (n = 0; n < ((brs[])object).length; ++n) {
            ((brs)object[n]).exf();
            if (((brs)object[n]).ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN) continue;
        }
        fld2.aab((brs[])object);
        fld2.axr(bro2.mnw);
        fld2.ags(this.mnq);
        fld2.agr(this.mnr);
        n = this.aab(brh2);
        fld2.cns(n);
        this.MessageDelegator.abd(fld2);
    }

    private int aab(brh brh2) {
        if (brh2 == null || brh2.mli == null) {
            return SFEnvironment$AllowedEffects.NONE.ordinal();
        }
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        for (brs brs2 : brh2.mli) {
            if (brs2 == null) continue;
            SFEnvironmentObjectTypes sFEnvironmentObjectTypes = brs2.ewt();
            if (sFEnvironmentObjectTypes == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN) {
                bl = true;
                continue;
            }
            if (sFEnvironmentObjectTypes == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW) {
                bl2 = true;
                continue;
            }
            if (sFEnvironmentObjectTypes != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM || brs2.exi() != 1 || !(brs2 instanceof brt) || !Boolean.TRUE.equals(((brt)brs2).anl())) continue;
            bl3 = true;
        }
        if (bl3) {
            return SFEnvironment$AllowedEffects.SEASTORM.ordinal();
        }
        if (bl) {
            return SFEnvironment$AllowedEffects.RAIN.ordinal();
        }
        if (bl2) {
            return SFEnvironment$AllowedEffects.SNOW.ordinal();
        }
        return SFEnvironment$AllowedEffects.NONE.ordinal();
    }

    private void aaa(TreeSet treeSet, brh brh2) {
        brs[] brsArray = brh2.mli;
        if (brsArray == null) {
            nhv.aav(5, "SFEnvironmentManagerServer", "addCustomWeatherSettings() CustomRecords is null.");
            assert (false);
            return;
        }
        for (brs brs2 : brsArray) {
            treeSet.add(brs2);
        }
        ArrayList arrayList = ner.rzj();
        Iterator iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            brs brs3 = (brs)iterator.next();
            if (brs3.ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG || brs3.exi() != 2) continue;
            float f = ((Float)((brv)brs3).anl()).floatValue();
            brv brv2 = ((brv)brs3).exj();
            brv2.adq(f * brh2.mlj);
            iterator.remove();
            arrayList.add(brv2);
        }
        treeSet.addAll(arrayList);
    }

    @Override
    public void cleanUp() {
        this.ccbu.shutdown();
        super.cleanUp();
    }

    private void exc() {
        ltx ltx2 = new ltx();
        this.mlo = ltx2.qox();
    }
}

