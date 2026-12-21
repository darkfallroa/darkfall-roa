// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public abstract class aar {
    public static boolean adh = true;
    protected max adi = max.qrt();
    protected static final nhw adj = new nhw("MB");
    protected SFObjectLogicModuleManager adk = null;
    protected mef adl = null;
    protected static long adm = 0L;

    public aar() {
        nhv.sgx().aaa(nsf.sum());
    }

    public void aaa(SFMessageBase sFMessageBase) {
        if (this.adk != null) {
            this.adk.aab(sFMessageBase);
        }
    }

    public SFMessageBase aac(int n) {
        if (this.adk != null) {
            return this.adk.aac(n);
        }
        return null;
    }

    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        nhv.aav(5, this.getClass().getSimpleName(), "initialize() : DO NOT CALL HERE.");
        assert (false);
    }

    public abstract boolean aaa(SFGameTime var1);

    public boolean aab(SFGameTime sFGameTime) {
        return this.adi.qru();
    }

    protected void aah(String string) {
        boolean bl = false;
        lry lry2 = new lry();
        if (string == null) {
            nhv.aav(0, this.getClass().getName(), "parseConfigValues() : Config Filename == null. Parsing default config file");
            bl = lry2.aad();
        } else {
            bl = lry2.aaa(string);
        }
        if (!bl) {
            nhv.aav(5, this.getClass().getName(), "Config SFFile [<install-dir>" + string + "] could not be parsed.");
            assert (false);
        }
    }

    protected void aaa(List list, String string, int n) {
        List list2 = this.adi.abh(string, n);
        if (list != null && list2 != null) {
            list.addAll(list2);
        } else {
            nhv.aav(0, this.getClass().getName(), "requestModule() : ModuleList is null for: " + max.bize);
        }
    }

    protected void aas() {
    }

    public void aat() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void aau() {
        ArrayList arrayList;
        block10: {
            if (SFDarkfallConfig.bpmh == 3) {
                max.bize = "spenefett.gamelogic.SFObjectLogicModuleManagerWorldbuilder";
            }
            arrayList = ner.rzj();
            try {
                this.aaa(arrayList, max.bize, 1);
                if (!SFDarkfallConfig.sal()) {
                    if (SFDarkfallConfig.bpkx) {
                        this.aaa(arrayList, max.bizi, 1);
                    }
                    if (SFDarkfallConfig.bpye) {
                        this.aaa(arrayList, max.bizg, 1);
                    }
                    if (SFDarkfallConfig.bpmh == 3) {
                        this.aaa(arrayList, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 1);
                    }
                    break block10;
                }
                if (SFDarkfallConfig.saf()) {
                    // empty if block
                }
            }
            catch (Exception exception) {
                throw new acr(exception);
            }
        }
        nhv.brk("\n-###################### Requested Modules returned START #################-");
        Iterator iterator = arrayList.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                nhv.brk("\n-###################### Requested Modules returned END ##################-\n");
                return;
            }
            SFModuleBase sFModuleBase = (SFModuleBase)iterator.next();
            nhv.brk(sFModuleBase.qrf().getName());
        }
    }

    protected abstract void aac(SFGameTime var1);

    protected void aav() {
        mcz mcz2;
        this.adi.aad(max.bizf, max.bize, 7, 2);
        mdt mdt2 = (mdt)this.adi.aad("", max.bize, 216, 2);
        if (mdt2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : Native2Java ResponsePipe is null.");
            throw new acr("Pipe is null!");
        }
        mdj mdj2 = (mdj)this.adi.aad(max.bize, "", 116, 2);
        if (mdj2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : Java2Native RequestPipe is null.");
            throw new acr("Pipe is null!");
        }
        this.adi.aad("", max.bize, 218, 2);
        this.adi.aad(max.bize, "", 123, 2);
        this.adi.aad(max.bizf, max.bize, 27, 2);
        this.adi.aad(max.bize, max.bizf, 30, 2);
        this.adi.aad(max.bizf, max.bize, 12, 2);
        if (SFDarkfallConfig.bpmh != 3) {
            mcz2 = (mdg)this.adi.aad(max.bize, "", 117, 2);
            assert (mcz2 != null);
            this.adi.aad(max.bize, "", 118, 2);
            this.adi.aad("", max.bize, 217, 2);
            this.adi.aad("", max.bize, 219, 2);
            this.adi.aad("", max.bize, 225, 2);
        }
        if (!SFDarkfallConfig.sal()) {
            mcz mcz3;
            if (SFDarkfallConfig.bpye) {
                this.adi.aad(max.bizj, max.bize, 22, 2);
                this.adi.aad(max.bize, max.bizj, 22, 2);
            }
            if (SFDarkfallConfig.bpye && !SFDarkfallConfig.sal()) {
                mcz2 = (meg)this.adi.aad(max.bize, max.bizg, 12, 2);
                assert (mcz2 != null);
                mcz3 = (meg)this.adi.aad(max.bizg, max.bize, 12, 2);
                assert (mcz3 != null);
                mcz mcz4 = this.adi.aad(max.bizg, max.bize, 21, 2);
                assert (mcz4 != null);
                mcz mcz5 = this.adi.aad(max.bize, max.bizg, 34, 2);
                assert (mcz5 != null);
                this.adi.aad(max.bizf, max.bizg, 30, 2);
                this.adi.aad(max.bizg, max.bizf, 30, 2);
            }
            if ((mcz2 = (mdf)this.adi.aad("", max.bizj, 126, 2)) == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : IRP or J2N_IRP is null!");
                assert (false);
                throw new acr("Pipe is null!");
            }
            mcz2 = (mdp)this.adi.aad("", max.bizj, 221, 2);
            if (mcz2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : IRP or N2J_IRP is null!");
                assert (false);
                throw new acr("Pipe is null!");
            }
            if (SFDarkfallConfig.bpye && SFDarkfallConfig.bpmh != 3 && (mcz2 = (mdk)this.adi.aad("", max.bizg, 127, 2)) == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : IRP or J2N_IRP is null!");
                assert (false);
                throw new acr("Pipe is null!");
            }
            if (SFDarkfallConfig.bpye && SFDarkfallConfig.bpmh != 3 && (mcz2 = (mdu)this.adi.aad("", max.bizg, 222, 2)) == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : IRP or N2J_IRP is null!");
                assert (false);
                throw new acr("Pipe is null!");
            }
            mcz2 = (mdi)this.adi.aad(max.bize, "", 125, 2);
            if (mcz2 == null) {
                nhv.aav(5, this.getClass().getName(), "JavaToNative RenderRequestPipe is null!!");
            }
            if ((mcz2 = (mds)this.adi.aad("", max.bize, 220, 2)) == null) {
                nhv.aav(5, this.getClass().getName(), "RenderResponsePipe RenderModule <-- Native Render Module is null!");
                assert (false);
                throw new acr("Pipe is null!");
            }
            if (SFDarkfallConfig.bpye) {
                mcz2 = this.adi.aad(max.bizg, max.bize, 38, 2);
                assert (mcz2 != null) : "*MB* see spam above";
                mcz3 = this.adi.aad(max.bize, max.bizg, 39, 2);
                assert (mcz3 != null) : "*MB* see spam above";
            }
            if (SFDarkfallConfig.bpky && SFDarkfallConfig.sah()) {
                if (SFDarkfallConfig.bpla) {
                    this.adi.aad("", max.bize, 50, 2);
                    this.adi.aad(max.bize, "", 50, 2);
                }
                if (SFDarkfallConfig.bpkz) {
                    this.adi.aad("", max.bize, 51, 2);
                    this.adi.aad(max.bize, "", 51, 2);
                }
            }
            if (SFDarkfallConfig.bpmh == 3) {
                this.adi.aad("spenefett.worldbuilder.SFWorldbuilderModuleManager", max.bize, 12, 2);
                this.adi.aad("spenefett.worldbuilder.SFWorldbuilderModuleManager", max.bize, 301, 2);
                this.adi.aad(max.bize, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 301, 2);
                this.adi.aad(max.bize, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 28, 2);
                this.adl = (mef)this.adi.aad("", max.bize, 22, 2);
            }
        }
        if (!SFDarkfallConfig.sal() || !SFDarkfallConfig.saf()) {
            // empty if block
        }
        if ((mcz2 = (mde)this.adi.aad(max.bize, "", 129, 2)) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : AIReqPipe or J2N_AIReqPipe is null!");
            assert (false);
            throw new acr("Pipe is null!");
        }
        mcz2 = (mdn)this.adi.aad("", max.bize, 224, 2);
        if (mcz2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupPipes() : AIResPipe or N2J_AIResPipe is null!");
            assert (false);
            throw new acr("Pipe is null!");
        }
    }

    protected abstract void aad(SFGameTime var1);

    public SFObjectLogicModuleManager aaw() {
        return this.adk;
    }

    public boolean aaa(SFModuleBase.ModuleStates moduleStates) {
        return this.adi.aae(moduleStates);
    }

    public void aab(SFModuleBase.ModuleStates moduleStates) {
        this.adi.aad(moduleStates);
    }

    public static void aax() {
        long l = System.currentTimeMillis();
        if (l < adm || l > adm + 600000L) {
            nhv.aav(2, "SFCentralControlUnit", String.format("Java totalMemory=%dMb freeMemory=%dMb", Runtime.getRuntime().totalMemory() / 0x100000L, Runtime.getRuntime().freeMemory() / 0x100000L));
            adm = l;
        }
    }
}

