// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bri
extends cgf
implements cgj {
    private final double mlk = 180.0;
    private final int mll = 250;
    private static final float cdwc = 0.9f;
    private static final float cdwd = 0.75f;
    private static final int cdwe = 600;
    private static final int cnbm = 3600;
    private boolean mlm = true;
    private nkj mln;
    private Map mlo;
    private Random mlp = new Random();
    private ahn mlq;
    private boolean mlr;
    private pyy ccab;
    private pyy ccac;
    private static final int ccad = 64;

    public bri() {
        this.GUID = net.bpff;
    }

    private void acg(int n, boolean bl) {
        if (this.ccac == null || this.ccac.ccae == null || this.ccac.ccae.isEmpty()) {
            nhv.aav(5, this.getClass().getSimpleName(), "forceSeaStorm() no sea-storm zones configured");
            return;
        }
        Map map2 = ner.rzk();
        if (bl) {
            int n2;
            int n3 = -1;
            block0: for (n2 = 0; n2 < this.ccac.ccae.size() && n3 < 0; ++n2) {
                for (int n4 : (int[])this.ccac.ccae.get(n2)) {
                    if (n4 != n) continue;
                    n3 = n2;
                    continue block0;
                }
            }
            if (n3 < 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "forceSeaStorm() tile " + n + " is not in any sea-storm zone - not starting");
                return;
            }
            this.ccac.nmn = 8;
            this.ccac.ccak = new ArrayList(this.ccac.ccae.size());
            for (n2 = 0; n2 < this.ccac.ccae.size(); ++n2) {
                Object object = ner.rzl();
                if (n2 == n3) {
                    for (int n5 : (int[])this.ccac.ccae.get(n2)) {
                        if (!(this.mlp.nextFloat() < this.ccac.ccaj)) continue;
                        object.add(n5);
                    }
                    object.add(n);
                }
                this.ccac.ccak.add(object);
            }
            this.aaa(this.ccac, map2, list -> this.aae(list, true), list -> this.aae(list, false), this::agy);
        } else {
            this.ccac.nmn = 0;
            this.ccac.ccak = null;
            for (int[] nArray : this.ccac.ccae) {
                for (int n4 : nArray) {
                    brh brh2 = new brh();
                    ArrayList arrayList = ner.rzj();
                    this.aac(arrayList, -1, -1);
                    this.agy(arrayList);
                    for (brs brs2 : arrayList) {
                        brs2.exf();
                    }
                    brh2.mli = arrayList.toArray(new brs[arrayList.size()]);
                    map2.put(n4, brh2);
                }
            }
        }
        if (map2.isEmpty()) {
            return;
        }
        int[] nArray = new int[map2.size()];
        brh[] brhArray = new brh[map2.size()];
        int n6 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            nArray[n6] = (Integer)entry.getKey();
            brhArray[n6] = (brh)entry.getValue();
            ++n6;
        }
        nhv.aav(3, this.getClass().getSimpleName(), "forceSeaStorm(" + bl + ") distributing " + nArray.length + " storm tiles (requested tile " + n + ")");
        this.aaa(nArray, brhArray);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.mln = new nkj(this.MessageDelegator.fcs().TotalTime - 180.0 + 20.0, 180.0);
        this.ewn();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.mlm) {
            return;
        }
        if (!this.mlr && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.mlr = true;
            this.ewl();
        }
        if (this.mln != null && this.mln.aip(sFGameTime.TotalTime)) {
            nhv.aav(3, this.getClass().getSimpleName(), "doTick() : RandomWeatherTimer triggered. Randomizing weather.");
            this.mln.aiq(sFGameTime.TotalTime);
            this.ewm();
        }
    }

    private void ewl() {
        if (this.mlo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "randomizeAllWeather() : EnvironmentInfoMap is null!");
            assert (false);
            return;
        }
        Map map2 = ner.rzk();
        for (int i = 0; i < 1024; ++i) {
            int n = 100 + i;
            List list2 = (List)this.mlo.get(n);
            if (list2 == null || list2.size() <= 1) continue;
            int n2 = this.mlp.nextInt(list2.size());
            map2.put(n, n2);
        }
        this.abp(map2);
        Map map3 = ner.rzk();
        this.aaa(this.ccab, map3, list -> this.aad(list, true), list -> this.aad(list, false), this::agx);
        Map map4 = ner.rzk();
        this.aaa(this.ccac, map4, list -> this.aae(list, true), list -> this.aae(list, false), this::agy);
        int n = map2.size() + map3.size() + map4.size();
        int[] nArray = new int[n];
        brh[] brhArray = new brh[n];
        int n3 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            nArray[n3] = (Integer)entry.getKey();
            brh brh2 = new brh();
            brh2.mlh = (Integer)entry.getValue();
            this.aaa(brh2, nArray[n3]);
            brhArray[n3] = brh2;
            ++n3;
        }
        for (Map.Entry entry : map3.entrySet()) {
            nArray[n3] = (Integer)entry.getKey();
            brhArray[n3] = (brh)entry.getValue();
            ++n3;
        }
        for (Map.Entry entry : map4.entrySet()) {
            nArray[n3] = (Integer)entry.getKey();
            brhArray[n3] = (brh)entry.getValue();
            ++n3;
        }
        this.aaa(nArray, brhArray);
    }

    private void ewm() {
        Object object;
        int n;
        if (this.mlo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "randomizeWeather() : EnvironmentInfoMap is null!");
            assert (false);
            return;
        }
        Map map2 = ner.rzk();
        int n2 = 250;
        for (int i = 0; i < n2; ++i) {
            n = 100 + this.mlp.nextInt(1024);
            object = (List)this.mlo.get(n);
            if (object == null || object.size() <= 1) continue;
            int n3 = this.mlp.nextInt(object.size());
            Integer n4 = (Integer)map2.get(n);
            if (n4 != null && n4 == n3) continue;
            map2.put(n, n3);
        }
        this.abp(map2);
        Map map3 = ner.rzk();
        this.aaa(this.ccab, map3, list -> this.aad(list, true), list -> this.aad(list, false), this::agx);
        Map map4 = ner.rzk();
        this.aaa(this.ccac, map4, list -> this.aae(list, true), list -> this.aae(list, false), this::agy);
        n = map2.size() + map3.size() + map4.size();
        object = new int[n];
        brh[] brhArray = new brh[n];
        int n5 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            object[n5] = (Integer)entry.getKey();
            brh brh2 = new brh();
            brh2.mlh = (Integer)entry.getValue();
            this.aaa(brh2, (int)object[n5]);
            brhArray[n5] = brh2;
            ++n5;
        }
        for (Map.Entry entry : map3.entrySet()) {
            object[n5] = (Integer)entry.getKey();
            brhArray[n5] = (brh)entry.getValue();
            ++n5;
        }
        for (Map.Entry entry : map4.entrySet()) {
            object[n5] = (Integer)entry.getKey();
            brhArray[n5] = (brh)entry.getValue();
            ++n5;
        }
        this.aaa((int[])object, brhArray);
    }

    private void aaa(int[] nArray, brh[] brhArray) {
        int n = nArray.length;
        for (int i = 0; i < n; i += 64) {
            SFNodeInfo[] sFNodeInfoArray;
            int n2 = Math.min(i + 64, n);
            int[] nArray2 = Arrays.copyOfRange(nArray, i, n2);
            brh[] brhArray2 = Arrays.copyOfRange(brhArray, i, n2);
            if (SFDarkfallConfig.sah()) {
                sFNodeInfoArray = net.bpfe;
                SFNodeInfo[] sFNodeInfoArray2 = (SFNodeInfo[])this.MessageDelegator.aap(1806, this.GUID, (SFGUID)sFNodeInfoArray);
                sFNodeInfoArray2.mnt = nArray2;
                sFNodeInfoArray2.ahqi = brhArray2;
                this.MessageDelegator.abc((SFMessageBase)sFNodeInfoArray2);
                continue;
            }
            sFNodeInfoArray = this.mlq.atq();
            if (sFNodeInfoArray == null || sFNodeInfoArray.length == 0) {
                return;
            }
            for (SFNodeInfo sFNodeInfo : sFNodeInfoArray) {
                SFGUID sFGUID = net.acu(net.bpfe, sFNodeInfo.NodeID);
                fll fll2 = (fll)this.MessageDelegator.aap(1806, this.GUID, sFGUID);
                fll2.mnt = nArray2;
                fll2.ahqi = brhArray2;
                this.MessageDelegator.abc(fll2);
            }
        }
    }

    private void aaa(brh brh2, int n) {
        ArrayList arrayList = ner.rzj();
        SFEnvironment sFEnvironment = (SFEnvironment)((List)this.mlo.get(n)).get(brh2.mlh);
        if (sFEnvironment == null) {
            brh2.mli = new brs[0];
            nhv.aav(5, "SFEnvironmentGlobalWeatherManager", "createRandomWeather() Env is null. PROBLEM.");
            assert (false);
            return;
        }
        SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects = sFEnvironment.aaa(this.mlp);
        int n2 = -1;
        int n3 = -1;
        if (sFEnvironment$AllowedEffects == SFEnvironment$AllowedEffects.RAIN) {
            n2 = (int)(86400.0f * this.mlp.nextFloat() * 0.8f);
            n3 = n2 + this.akt(240.0 + (double)this.mlp.nextFloat() * 480.0);
        } else if (sFEnvironment$AllowedEffects == SFEnvironment$AllowedEffects.SNOW) {
            n2 = (int)(86400.0f * (0.2f + this.mlp.nextFloat() * 0.3f));
            n3 = n2 + this.akt(300.0 + (double)this.mlp.nextFloat() * 600.0);
        }
        if (n3 >= 86400) {
            n3 = 82080;
        }
        this.aac(arrayList, n2, n3);
        if (sFEnvironment$AllowedEffects == SFEnvironment$AllowedEffects.RAIN) {
            this.aad(arrayList, n2, n3);
        } else if (sFEnvironment$AllowedEffects == SFEnvironment$AllowedEffects.SNOW) {
            this.aae(arrayList, n2, n3);
        }
        this.abt(arrayList);
        brh2.mlj = 1.0f + this.mlp.nextFloat() * 0.2f;
        for (brs brs2 : arrayList) {
            brs2.exf();
        }
        brh2.mli = arrayList.toArray(new brs[arrayList.size()]);
    }

    private void abt(List list) {
        brv brv2 = null;
        brv2 = new brv();
        brv2.axw((int)(86400.0f * this.mlp.nextFloat()));
        brv2.axx(120);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv2.axy(4);
        brv2.adq(0.7f + this.mlp.nextFloat() * 0.3f);
        list.add(brv2);
    }

    private void aac(List list, int n, int n2) {
        int n3 = n >= 0 ? Math.max(0, n - 600) : -1;
        float[] fArray = new float[]{0.7f + this.mlp.nextFloat() * 0.3f, this.mlp.nextFloat(), this.mlp.nextFloat(), this.mlp.nextFloat(), 0.5f + this.mlp.nextFloat() * 0.5f};
        int[] nArray = this.anb(fArray.length, 3600);
        for (int i = 0; i < fArray.length; ++i) {
            this.aaa(list, 1, nArray[i], fArray[i], n3, n2, 0.9f, 3600);
        }
        float[] fArray2 = new float[]{0.7f + this.mlp.nextFloat() * 0.3f, 0.4f + this.mlp.nextFloat() * 0.6f, 0.4f + this.mlp.nextFloat() * 0.6f};
        int[] nArray2 = this.anb(fArray2.length, 3600);
        for (int i = 0; i < fArray2.length; ++i) {
            this.aaa(list, 2, nArray2[i], fArray2[i], n3, n2, 0.75f, 3600);
        }
        if (n >= 0) {
            this.aaa(list, 1, n3, 0.9f + this.mlp.nextFloat() * 0.100000024f, -1, -1, 0.0f, 600);
            this.aaa(list, 1, n2, 0.9f + this.mlp.nextFloat() * 0.100000024f, -1, -1, 0.0f, 600);
            this.aaa(list, 2, n3, 0.75f + this.mlp.nextFloat() * 0.25f, -1, -1, 0.0f, 600);
            this.aaa(list, 2, n2, 0.75f + this.mlp.nextFloat() * 0.25f, -1, -1, 0.0f, 600);
        }
    }

    private int[] anb(int n, int n2) {
        int n3 = 86400 - n2;
        int n4 = n3 - (n - 1) * n2;
        if (n4 < 0) {
            n4 = 0;
        }
        float[] fArray = new float[n];
        for (int i = 0; i < n; ++i) {
            fArray[i] = this.mlp.nextFloat();
        }
        Arrays.sort(fArray);
        int[] nArray = new int[n];
        for (int i = 0; i < n; ++i) {
            nArray[i] = (int)(fArray[i] * (float)n4) + i * n2;
        }
        return nArray;
    }

    private void aaa(List list, int n, int n2, float f, int n3, int n4, float f2, int n5) {
        if (n3 >= 0 && n2 >= n3 && n2 <= n4 && f < f2) {
            f = f2;
        }
        boolean bl = true;
        block0: while (bl) {
            bl = false;
            for (brs brs2 : list) {
                if (brs2.exi() != n || brs2.ewr() != n2 || brs2.ewt() != SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE) continue;
                n2 = (n2 + 1) % 86400;
                bl = true;
                continue block0;
            }
        }
        int n6 = n5;
        int n7 = 86400 - n2;
        if (n6 > n7) {
            n6 = n7;
        }
        if (n6 < 0) {
            n6 = 0;
        }
        brv brv2 = new brv();
        brv2.axw(n2);
        brv2.axx(n6);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brv2.axy(n);
        brv2.adq(f);
        list.add(brv2);
    }

    private int akt(double d) {
        int n = (int)(d * SFDarkfallConfig.bpzt);
        return Math.min(n, 21600);
    }

    private void aad(List list, int n, int n2) {
        brs brs2 = new brt();
        brs2.axw(n);
        brs2.axx(0);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brs2.axy(1);
        brs2.aji(false);
        ((brt)brs2).ajj(true);
        list.add(brs2);
        brs2 = new brt();
        brs2.axw(n2);
        brs2.axx(0);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brs2.axy(1);
        brs2.aji(false);
        ((brt)brs2).ajj(false);
        list.add(brs2);
        brs2 = new brv();
        brs2.axw(n);
        brs2.axx(0);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brs2.axy(2);
        brs2.aji(false);
        ((brv)brs2).adq(this.mlp.nextFloat() * 0.5f);
        list.add(brs2);
    }

    private void aae(List list, int n, int n2) {
        brs brs2 = new brt();
        brs2.axw(n);
        brs2.axx(120);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        brs2.axy(1);
        ((brt)brs2).ajj(true);
        list.add(brs2);
        brs2 = new brt();
        brs2.axw(n2);
        brs2.axx(120);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        brs2.axy(1);
        ((brt)brs2).ajj(false);
        list.add(brs2);
        brs2 = new brv();
        brs2.axw(n);
        brs2.axx(120);
        brs2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW);
        brs2.axy(2);
        ((brv)brs2).adq(this.mlp.nextFloat());
        list.add(brs2);
    }

    private void aad(List list, boolean bl) {
        int n = this.uix();
        int n2 = 0;
        brt brt2 = new brt();
        brt2.axw(n);
        brt2.aji(false);
        brt2.axx(n2);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SAND);
        brt2.axy(1);
        brt2.ajj(bl);
        list.add(brt2);
        brv brv2 = new brv();
        brv2.axw(n);
        brv2.aji(false);
        brv2.axx(n2);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SAND);
        brv2.axy(2);
        brv2.adq(bl ? 1.0f : 0.3f);
        list.add(brv2);
        brt brt3 = new brt();
        brt3.axw(n);
        brt3.aji(false);
        brt3.axx(n2);
        brt3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brt3.axy(8);
        brt3.ajj(true);
        list.add(brt3);
        bru bru2 = new bru();
        bru2.axw(n);
        bru2.aji(false);
        bru2.axx(n2);
        bru2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        bru2.axy(1);
        bru2.aah(new SFColorRGBA(0.78f, 0.66f, 0.48f, 1.0f));
        list.add(bru2);
        brv brv3 = new brv();
        brv3.axw(n);
        brv3.aji(false);
        brv3.axx(n2);
        brv3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv3.axy(4);
        brv3.adq(bl ? 1.0f : 0.55f);
        list.add(brv3);
        brv brv4 = new brv();
        brv4.axw(n);
        brv4.aji(false);
        brv4.axx(n2);
        brv4.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv4.axy(2);
        brv4.adq(bl ? 20.0f : 20.0f);
        list.add(brv4);
        brv brv5 = new brv();
        brv5.axw(n);
        brv5.aji(false);
        brv5.axx(n2);
        brv5.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv5.axy(3);
        brv5.adq(bl ? 50.0f : 115.0f);
        list.add(brv5);
        bru bru3 = new bru();
        bru3.axw(n);
        bru3.aji(false);
        bru3.axx(n2);
        bru3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bru3.axy(3);
        bru3.aah(new SFColorRGBA(0.74f, 0.62f, 0.44f, 1.0f));
        list.add(bru3);
    }

    private int uix() {
        SFGameTime sFGameTime = this.MessageDelegator.fcs();
        if (sFGameTime == null) {
            return 0;
        }
        return sFGameTime.getTimeInDay();
    }

    private void agx(List list) {
        int n = 0;
        int n2 = this.uix();
        brt brt2 = new brt();
        brt2.axw(n2);
        brt2.aji(false);
        brt2.axx(n);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SAND);
        brt2.axy(1);
        brt2.ajj(false);
        list.add(brt2);
        brt brt3 = new brt();
        brt3.axw(n2);
        brt3.aji(false);
        brt3.axx(n);
        brt3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brt3.axy(8);
        brt3.ajj(false);
        list.add(brt3);
        brv brv2 = new brv();
        brv2.axw(n2);
        brv2.aji(false);
        brv2.axx(n);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv2.axy(4);
        brv2.adq(0.0f);
        list.add(brv2);
        bru bru2 = new bru();
        bru2.axw(n2);
        bru2.aji(false);
        bru2.axx(n);
        bru2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bru2.axy(3);
        bru2.aah(new SFColorRGBA(0.52f, 0.65f, 0.94f, 1.0f));
        list.add(bru2);
    }

    private void aae(List list, boolean bl) {
        int n = this.uix();
        int n2 = 0;
        brt brt2 = new brt();
        brt2.axw(n);
        brt2.aji(false);
        brt2.axx(n2);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brt2.axy(1);
        brt2.ajj(true);
        list.add(brt2);
        brv brv2 = new brv();
        brv2.axw(n);
        brv2.aji(false);
        brv2.axx(n2);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brv2.axy(2);
        brv2.adq(bl ? 1.0f : 0.75f);
        list.add(brv2);
        brt brt3 = new brt();
        brt3.axw(n);
        brt3.aji(false);
        brt3.axx(n2);
        brt3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brt3.axy(8);
        brt3.ajj(true);
        list.add(brt3);
        bru bru2 = new bru();
        bru2.axw(n);
        bru2.aji(false);
        bru2.axx(n2);
        bru2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        bru2.axy(1);
        bru2.aah(new SFColorRGBA(0.25f, 0.28f, 0.32f, 1.0f));
        list.add(bru2);
        brv brv3 = new brv();
        brv3.axw(n);
        brv3.aji(false);
        brv3.axx(n2);
        brv3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv3.axy(4);
        brv3.adq(bl ? 0.62f : 0.5f);
        list.add(brv3);
        brv brv4 = new brv();
        brv4.axw(n);
        brv4.aji(false);
        brv4.axx(n2);
        brv4.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv4.axy(2);
        brv4.adq(bl ? 0.12f : 0.13f);
        list.add(brv4);
        brv brv5 = new brv();
        brv5.axw(n);
        brv5.aji(false);
        brv5.axx(n2);
        brv5.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv5.axy(3);
        brv5.adq(bl ? 0.22f : 0.35f);
        list.add(brv5);
        bru bru3 = new bru();
        bru3.axw(n);
        bru3.aji(false);
        bru3.axx(n2);
        bru3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bru3.axy(3);
        bru3.aah(new SFColorRGBA(0.18f, 0.18f, 0.22f, 1.0f));
        list.add(bru3);
        brv brv6 = new brv();
        brv6.axw(n);
        brv6.aji(false);
        brv6.axx(n2);
        brv6.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brv6.axy(1);
        brv6.adq(bl ? 1.0f : 0.9f);
        list.add(brv6);
        brv brv7 = new brv();
        brv7.axw(n);
        brv7.aji(false);
        brv7.axx(n2);
        brv7.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brv7.axy(2);
        brv7.adq(bl ? 0.95f : 0.8f);
        list.add(brv7);
        brt brt4 = new brt();
        brt4.axw(n);
        brt4.aji(false);
        brt4.axx(n2);
        brt4.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM);
        brt4.axy(1);
        brt4.ajj(true);
        list.add(brt4);
        brv brv8 = new brv();
        brv8.axw(n);
        brv8.aji(false);
        brv8.axx(n2);
        brv8.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM);
        brv8.axy(2);
        brv8.adq(bl ? 1.0f : 0.5f);
        list.add(brv8);
    }

    private void agy(List list) {
        int n = 0;
        int n2 = this.uix();
        brt brt2 = new brt();
        brt2.axw(n2);
        brt2.aji(false);
        brt2.axx(n);
        brt2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN);
        brt2.axy(1);
        brt2.ajj(false);
        list.add(brt2);
        brt brt3 = new brt();
        brt3.axw(n2);
        brt3.aji(false);
        brt3.axx(n);
        brt3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brt3.axy(8);
        brt3.ajj(false);
        list.add(brt3);
        brv brv2 = new brv();
        brv2.axw(n2);
        brv2.aji(false);
        brv2.axx(n);
        brv2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG);
        brv2.axy(4);
        brv2.adq(0.0f);
        list.add(brv2);
        bru bru2 = new bru();
        bru2.axw(n2);
        bru2.aji(false);
        bru2.axx(n);
        bru2.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        bru2.axy(3);
        bru2.aah(new SFColorRGBA(0.52f, 0.65f, 0.94f, 1.0f));
        list.add(bru2);
        brv brv3 = new brv();
        brv3.axw(n2);
        brv3.aji(false);
        brv3.axx(n);
        brv3.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brv3.axy(1);
        brv3.adq(0.3f);
        list.add(brv3);
        brv brv4 = new brv();
        brv4.axw(n2);
        brv4.aji(false);
        brv4.axx(n);
        brv4.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE);
        brv4.axy(2);
        brv4.adq(0.4f);
        list.add(brv4);
        brt brt4 = new brt();
        brt4.axw(n2);
        brt4.aji(false);
        brt4.axx(n);
        brt4.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM);
        brt4.axy(1);
        brt4.ajj(false);
        list.add(brt4);
        brv brv5 = new brv();
        brv5.axw(n2);
        brv5.aji(false);
        brv5.axx(n);
        brv5.aab(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SEASTORM);
        brv5.axy(2);
        brv5.adq(0.0f);
        list.add(brv5);
    }

    private void abp(Map map2) {
        if (this.ccab != null) {
            for (Integer n : this.ccab.ccaf) {
                map2.remove(n);
            }
        }
        if (this.ccac != null) {
            for (Integer n : this.ccac.ccaf) {
                map2.remove(n);
            }
        }
    }

    private void aaa(pyy pyy2, Map map2, pyz pyz2, pyz pyz3, pyz pyz4) {
        Object object;
        Set set2;
        boolean bl;
        if (pyy2 == null || pyy2.ccae == null) {
            return;
        }
        if (pyy2.nmn > 0) {
            bl = true;
            --pyy2.nmn;
        } else if (this.mlp.nextFloat() < pyy2.ccag) {
            bl = true;
            pyy2.nmn = pyy2.ccah + this.mlp.nextInt(pyy2.ccai);
        } else {
            bl = false;
        }
        if (!bl) {
            pyy2.ccak = null;
        } else if (pyy2.ccak == null) {
            pyy2.ccak = new ArrayList(pyy2.ccae.size());
            for (int[] nArray : pyy2.ccae) {
                set2 = ner.rzl();
                object = nArray;
                int n = ((Object)object).length;
                for (int i = 0; i < n; ++i) {
                    Object object2 = object[i];
                    if (!(this.mlp.nextFloat() < pyy2.ccaj)) continue;
                    set2.add(object2);
                }
                pyy2.ccak.add(set2);
            }
        }
        for (int i = 0; i < pyy2.ccae.size(); ++i) {
            int[] nArray;
            nArray = (int[])pyy2.ccae.get(i);
            set2 = pyy2.ccak != null ? (Set)pyy2.ccak.get(i) : ner.rzl();
            object = ner.rzl();
            for (int n : nArray) {
                object.add(n);
            }
            for (int n : nArray) {
                brh brh2 = new brh();
                brh2.mlj = pyy2.mlj;
                ArrayList arrayList = ner.rzj();
                this.aac(arrayList, -1, -1);
                if (set2.contains(n)) {
                    pyz2.generate(arrayList);
                } else if (bl && this.aaa(n, set2, (Set)object)) {
                    pyz3.generate(arrayList);
                } else {
                    pyz4.generate(arrayList);
                }
                for (brs brs2 : arrayList) {
                    brs2.exf();
                }
                brh2.mli = arrayList.toArray(new brs[arrayList.size()]);
                map2.put(n, brh2);
            }
        }
    }

    private boolean aaa(int n, Set set2, Set set3) {
        int[] nArray;
        int n2 = n - 100;
        int n3 = n2 % 32;
        boolean bl = n3 > 0;
        boolean bl2 = n3 < 31;
        for (int n4 : nArray = new int[]{n - 32, n + 32, bl ? n - 1 : -1, bl2 ? n + 1 : -1, bl ? n - 33 : -1, bl2 ? n - 31 : -1, bl ? n + 31 : -1, bl2 ? n + 33 : -1}) {
            if (n4 < 0 || !set2.contains(n4)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1807: {
                this.aaa((flf)sFMessageBase);
                break;
            }
            case 16642: {
                fdw fdw2 = (fdw)sFMessageBase;
                if (fdw2.rjq == 2) {
                    this.acg(fdw2.fne, true);
                    break;
                }
                if (fdw2.rjq != 3) break;
                this.acg(fdw2.fne, false);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flf flf2) {
        if ((flf2.ahpb & 1) != 0) {
            this.mlm = flf2.zwd;
        }
    }

    private void ewn() {
        ltx ltx2 = new ltx();
        this.mlo = ltx2.qox();
        this.ccab = new pyy(ltx2.eem(SFEnvironment$AllowedEffects.SANDSTORM.ordinal()), 0.1f, 2, 3, 0.45f);
        this.ccab.mlj = 1.0f;
        this.ccac = new pyy(ltx2.eem(SFEnvironment$AllowedEffects.SEASTORM.ordinal()), 0.07f, 7, 4, 0.45f);
    }

    public void aab(ahn ahn2) {
        this.mlq = ahn2;
    }
}

