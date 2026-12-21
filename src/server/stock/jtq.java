// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class jtq {
    public static String jQs = "spenefett.gamelogic.SFObjectLogicModuleManager";
    public static String jQt = "spenefett.io.SFIOManager";
    public static String jQu = "spenefett.gui.SFGuiModuleManager";
    public static String jQv = "spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager";
    public static String jQw = "spenefett.audio.SFAudioModuleManager";
    public static String jQx = "spenefett.input.SFInputModuleManager";
    public static final String jQy = "spenefett.worldbuilder.SFWorldbuilderModuleManager";
    public static final jtq jQz = new jtq();
    private kyk jQA = new kyk();
    private Map jQB = kvs.cgz();
    private boolean aGe = false;
    private int jQC = 0;
    private final int jQD = 25;
    private int jQE = 0;
    private final int jQF = 25;

    private jtq() {
    }

    public static jtq bUz() {
        return jQz;
    }

    public void a(iex iex2) {
        if (iex2 == null) {
            assert (false);
            throw new haf("Module is null!");
        }
        if (iex2.bCs() == null) {
            assert (false);
            throw new haf("ModuleIdentity is null!");
        }
        String string = iex2.bCs().getName();
        if (!this.jQB.containsKey(string)) {
            this.jQB.put(string, iex2);
        }
    }

    public void cleanUp() {
        for (iex iex2 : this.jQB.values()) {
            this.b(iex2);
            iex2.cleanUp();
        }
    }

    public void b(iex iex2) {
        this.jQB.remove(iex2.bCs().getName());
    }

    public boolean bUA() {
        if (!this.aGe) {
            ++this.jQC;
            boolean bl2 = true;
            for (iex iex2 : this.jQB.values()) {
                int n2 = iex2.c(SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION);
                if (n2 == 102) assert (false);
                if (n2 == 103) {
                    bl2 = false;
                }
                if (n2 == 101 && iex2.bCr() != SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION) continue;
            }
            if (!bl2 && this.jQC < 25) {
                return false;
            }
            this.aGe = true;
            return false;
        }
        boolean bl3 = true;
        for (iex iex3 : this.jQB.values()) {
            int n3 = iex3.c(SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION);
            if (n3 == 102) assert (false);
            if (n3 == 103) {
                bl3 = false;
            }
            if (n3 == 101 && iex3.bCr() != SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) continue;
        }
        ++this.jQE;
        if (!bl3 && this.jQE < 25) {
            return false;
        }
        for (iex iex3 : this.jQB.values()) {
            this.b(iex3);
            iex3.cleanUp();
        }
        return true;
    }

    public kot d(String string, String string2, int n2, int n3) {
        iex iex2 = null;
        iex iex3 = null;
        boolean bl2 = false;
        boolean bl3 = false;
        int n4 = string.lastIndexOf(".") + 1;
        int n5 = string2.lastIndexOf(".") + 1;
        kot kot2 = this.jQA.bZ(n2, n3);
        if (kot2 != null) {
            if (!string.equals("")) {
                iex2 = (iex)this.jQB.get(string);
                if (iex2 != null) {
                    kot2.qy(string);
                    if (this.jQA.a(iex2.bCs(), n2)) {
                        bl2 = true;
                    }
                }
            } else {
                bl2 = true;
            }
            if (!string2.equals("")) {
                iex3 = (iex)this.jQB.get(string2);
                if (iex3 != null) {
                    kot2.qz(string2);
                    if (this.jQA.a(iex3.bCs(), n2)) {
                        bl3 = true;
                    }
                }
            } else {
                bl3 = true;
            }
            if (bl2 && bl3) {
                if (iex2 != null) {
                    iex2.a(kot2, iex2.bCs().getLevel());
                }
                if (iex3 != null) {
                    iex3.a(kot2, iex3.bCs().getLevel());
                }
            }
        }
        return kot2;
    }

    public void a(jcb jcb2, kot kot2) {
        if (jcb2.getName().equals(kot2.cdG())) {
            this.jQA.f(kot2);
            String string = kot2.cdH();
            iex iex2 = (iex)this.jQB.get(string);
            iex2.e(kot2);
        }
    }

    public int a(String string, ajo ajo2, ajo ajo3) {
        iex iex2 = null;
        if (!this.jQB.containsKey(string)) {
            return -1;
        }
        iex2 = (iex)this.jQB.get(string);
        iex2.a(ajo2, ajo3);
        return 0;
    }

    public List E(String string, int n2) {
        iex iex2 = null;
        if (!this.jQB.containsKey(string)) {
            return null;
        }
        iex2 = (iex)this.jQB.get(string);
        ArrayList arrayList = kvs.cgy();
        int n3 = iex2.bCs().getLevel();
        if (n3 < n2) {
            try {
                this.a(iex2.bCs(), n2, arrayList);
            }
            catch (cdv cdv2) {
                throw new haf(cdv2);
            }
        }
        return arrayList;
    }

    private int a(jcb jcb2, int n2, List list) {
        Map map2 = jcb2.bOs();
        iex iex2 = null;
        ArrayList arrayList = kvs.cgy();
        if (map2 != null && map2.size() != 0 && jcb2.getLevel() < n2) {
            List list2 = (List)map2.get(new Integer(n2));
            bzy bzy2 = null;
            for (int i2 = 0; i2 < list2.size(); ++i2) {
                bzy2 = (bzy)list2.get(i2);
                int n3 = bzy2.aao();
                String string = bzy2.getModuleName();
                if (!this.jQB.containsKey(string)) {
                    throw new cdv(jcb2.getName() + " not initialized!. Dependent module [" + string + "] has not been registered!");
                }
                iex2 = (iex)this.jQB.get(string);
                if (iex2.bCs().getLevel() < n2) {
                    this.a(iex2.bCs(), bzy2.aao(), list);
                } else {
                    list.add(iex2);
                }
                if (bzy2.aan() == 1) continue;
                kot kot2 = this.jQA.bZ(2, bzy2.getDirection());
                if (kot2 == null) {
                    dkh.c(5, "SFModuleManager", "checkDependencies() INIT PIPE IS NULL!");
                    assert (false);
                    return -1;
                }
                iex2.a(kot2, n3);
                arrayList.add(kot2);
            }
        }
        iex2 = (iex)this.jQB.get(jcb2.getName());
        iex2.a(arrayList, n2);
        list.add(iex2);
        return 0;
    }

    public void d(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        for (iex iex2 : this.jQB.values()) {
            iex2.c(sFModuleBase$ModuleStates);
        }
        if (sFModuleBase$ModuleStates == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) {
            for (iex iex2 : this.jQB.values()) {
                if (iex2.bCr() == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) continue;
                return;
            }
            for (iex iex2 : this.jQB.values()) {
                iex2.cleanUp();
            }
        }
    }

    public boolean e(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        for (iex iex2 : this.jQB.values()) {
            if (iex2.a(sFModuleBase$ModuleStates)) continue;
            return false;
        }
        return true;
    }

    public void a(String string, SFGameTime sFGameTime) {
        iex iex2 = (iex)this.jQB.get(string);
        if (iex2 != null) {
            iex2.n(sFGameTime);
        } else assert (false);
    }
}

