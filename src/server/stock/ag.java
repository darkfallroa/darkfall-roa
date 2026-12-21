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
import spenefett.util.SFGameTime;

public abstract class ag {
    public static boolean aN = true;
    protected jtq aO = jtq.bUz();
    protected static final aej aP = new aej("MB");
    protected SFObjectLogicModuleManager aQ = null;
    protected fno aR = null;

    public ag() {
        dkh.aqz().a(cze.ams());
    }

    public void a(SFMessageBase sFMessageBase) {
        if (this.aQ != null) {
            this.aQ.M(sFMessageBase);
        }
    }

    public SFMessageBase g(int n2) {
        if (this.aQ != null) {
            return this.aQ.g(n2);
        }
        return null;
    }

    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        dkh.c(5, this.getClass().getSimpleName(), "initialize() : DO NOT CALL HERE.");
        assert (false);
    }

    public abstract boolean a(SFGameTime var1);

    public boolean b(SFGameTime sFGameTime) {
        return this.aO.bUA();
    }

    protected void a(String string) {
        boolean bl2 = false;
        fvk fvk2 = new fvk();
        if (string == null) {
            dkh.c(0, this.getClass().getName(), "parseConfigValues() : Config Filename == null. Parsing default config file");
            bl2 = fvk2.dq();
        } else {
            bl2 = fvk2.A(string);
        }
        if (!bl2) {
            dkh.c(5, this.getClass().getName(), "Config SFFile [<install-dir>" + string + "] could not be parsed.");
            assert (false);
        }
    }

    protected void a(List list, String string, int n2) {
        List list2 = this.aO.E(string, n2);
        if (list != null && list2 != null) {
            list.addAll(list2);
        } else {
            dkh.c(0, this.getClass().getName(), "requestModule() : ModuleList is null for: " + jtq.jQs);
        }
    }

    protected void r() {
    }

    public void s() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void t() {
        ArrayList arrayList;
        block10: {
            if (hip.ieO == 3) {
                jtq.jQs = "spenefett.gamelogic.SFObjectLogicModuleManagerWorldbuilder";
            }
            arrayList = kvs.cgy();
            try {
                this.a(arrayList, jtq.jQs, 1);
                if (!hip.bqD()) {
                    if (hip.iee) {
                        this.a(arrayList, jtq.jQw, 1);
                    }
                    if (hip.ikb) {
                        this.a(arrayList, jtq.jQu, 1);
                    }
                    if (hip.ieO == 3) {
                        this.a(arrayList, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 1);
                    }
                    break block10;
                }
                if (hip.bqy()) {
                    // empty if block
                }
            }
            catch (Exception exception) {
                throw new haf(exception);
            }
        }
        dkh.print("\n-###################### Requested Modules returned START #################-");
        Iterator iterator = arrayList.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                dkh.print("\n-###################### Requested Modules returned END ##################-\n");
                return;
            }
            iex iex2 = (iex)iterator.next();
            dkh.print(iex2.bCs().getName());
        }
    }

    protected abstract void c(SFGameTime var1);

    protected void u() {
        kot kot2;
        this.aO.d(jtq.jQt, jtq.jQs, 7, 2);
        gz gz2 = (gz)this.aO.d("", jtq.jQs, 216, 2);
        if (gz2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : Native2Java ResponsePipe is null.");
            throw new haf("Pipe is null!");
        }
        kto kto2 = (kto)this.aO.d(jtq.jQs, "", 116, 2);
        if (kto2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : Java2Native RequestPipe is null.");
            throw new haf("Pipe is null!");
        }
        this.aO.d("", jtq.jQs, 218, 2);
        this.aO.d(jtq.jQs, "", 123, 2);
        this.aO.d(jtq.jQt, jtq.jQs, 27, 2);
        this.aO.d(jtq.jQs, jtq.jQt, 30, 2);
        this.aO.d(jtq.jQt, jtq.jQs, 12, 2);
        if (hip.ieO != 3) {
            kot2 = (xo)this.aO.d(jtq.jQs, "", 117, 2);
            assert (kot2 != null);
            this.aO.d(jtq.jQs, "", 118, 2);
            this.aO.d("", jtq.jQs, 217, 2);
            this.aO.d("", jtq.jQs, 219, 2);
            this.aO.d("", jtq.jQs, 225, 2);
        }
        if (!hip.bqD()) {
            kot kot3;
            if (hip.ikb) {
                this.aO.d(jtq.jQx, jtq.jQs, 22, 2);
                this.aO.d(jtq.jQs, jtq.jQx, 22, 2);
            }
            if (hip.ikb && !hip.bqD()) {
                kot2 = (cod)this.aO.d(jtq.jQs, jtq.jQu, 12, 2);
                assert (kot2 != null);
                kot3 = (cod)this.aO.d(jtq.jQu, jtq.jQs, 12, 2);
                assert (kot3 != null);
                kot kot4 = this.aO.d(jtq.jQu, jtq.jQs, 21, 2);
                assert (kot4 != null);
                kot kot5 = this.aO.d(jtq.jQs, jtq.jQu, 34, 2);
                assert (kot5 != null);
                this.aO.d(jtq.jQt, jtq.jQu, 30, 2);
                this.aO.d(jtq.jQu, jtq.jQt, 30, 2);
            }
            if ((kot2 = (ioy)this.aO.d("", jtq.jQx, 126, 2)) == null) {
                dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : IRP or J2N_IRP is null!");
                assert (false);
                throw new haf("Pipe is null!");
            }
            kot2 = (jtm)this.aO.d("", jtq.jQx, 221, 2);
            if (kot2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : IRP or N2J_IRP is null!");
                assert (false);
                throw new haf("Pipe is null!");
            }
            if (hip.ikb && hip.ieO != 3 && (kot2 = (kha)this.aO.d("", jtq.jQu, 127, 2)) == null) {
                dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : IRP or J2N_IRP is null!");
                assert (false);
                throw new haf("Pipe is null!");
            }
            if (hip.ikb && hip.ieO != 3 && (kot2 = (ecz)this.aO.d("", jtq.jQu, 222, 2)) == null) {
                dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : IRP or N2J_IRP is null!");
                assert (false);
                throw new haf("Pipe is null!");
            }
            kot2 = (cqh)this.aO.d(jtq.jQs, "", 125, 2);
            if (kot2 == null) {
                dkh.c(5, this.getClass().getName(), "JavaToNative RenderRequestPipe is null!!");
            }
            if ((kot2 = (bja)this.aO.d("", jtq.jQs, 220, 2)) == null) {
                dkh.c(5, this.getClass().getName(), "RenderResponsePipe RenderModule <-- Native Render Module is null!");
                assert (false);
                throw new haf("Pipe is null!");
            }
            if (hip.ikb) {
                kot2 = this.aO.d(jtq.jQu, jtq.jQs, 38, 2);
                assert (kot2 != null) : "*MB* see spam above";
                kot3 = this.aO.d(jtq.jQs, jtq.jQu, 39, 2);
                assert (kot3 != null) : "*MB* see spam above";
            }
            if (hip.ief && hip.bqA()) {
                if (hip.ieh) {
                    this.aO.d("", jtq.jQs, 50, 2);
                    this.aO.d(jtq.jQs, "", 50, 2);
                }
                if (hip.ieg) {
                    this.aO.d("", jtq.jQs, 51, 2);
                    this.aO.d(jtq.jQs, "", 51, 2);
                }
            }
            if (hip.ieO == 3) {
                this.aO.d("spenefett.worldbuilder.SFWorldbuilderModuleManager", jtq.jQs, 12, 2);
                this.aO.d("spenefett.worldbuilder.SFWorldbuilderModuleManager", jtq.jQs, 301, 2);
                this.aO.d(jtq.jQs, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 301, 2);
                this.aO.d(jtq.jQs, "spenefett.worldbuilder.SFWorldbuilderModuleManager", 28, 2);
                this.aR = (fno)this.aO.d("", jtq.jQs, 22, 2);
            }
        }
        if (!hip.bqD() || !hip.bqy()) {
            // empty if block
        }
        if ((kot2 = (cwu)this.aO.d(jtq.jQs, "", 129, 2)) == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : AIReqPipe or J2N_AIReqPipe is null!");
            assert (false);
            throw new haf("Pipe is null!");
        }
        kot2 = (ahc)this.aO.d("", jtq.jQs, 224, 2);
        if (kot2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setupPipes() : AIResPipe or N2J_AIResPipe is null!");
            assert (false);
            throw new haf("Pipe is null!");
        }
    }

    protected abstract void d(SFGameTime var1);

    public SFObjectLogicModuleManager v() {
        return this.aQ;
    }

    public boolean a(SFModuleBase.ModuleStates moduleStates) {
        return this.aO.e(moduleStates);
    }

    public void b(SFModuleBase.ModuleStates moduleStates) {
        this.aO.d(moduleStates);
    }
}

