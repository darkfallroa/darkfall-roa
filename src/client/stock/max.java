// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class max {
    public static String bize = "spenefett.gamelogic.SFObjectLogicModuleManager";
    public static String bizf = "spenefett.io.SFIOManager";
    public static String bizg = "spenefett.gui.SFGuiModuleManager";
    public static String bizh = "spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager";
    public static String bizi = "spenefett.audio.SFAudioModuleManager";
    public static String bizj = "spenefett.input.SFInputModuleManager";
    public static final String bizk = "spenefett.worldbuilder.SFWorldbuilderModuleManager";
    public static final max bizl = new max();
    private mda bizm = new mda();
    private Map bizn = ner.rzk();
    private boolean aaii = false;
    private int bizo = 0;
    private final int bizp = 25;
    private int bizq = 0;
    private final int bizr = 25;

    private max() {
    }

    public static max qrt() {
        return bizl;
    }

    public void aaa(SFModuleBase sFModuleBase) {
        if (sFModuleBase == null) {
            assert (false);
            throw new acr("Module is null!");
        }
        if (sFModuleBase.qrf() == null) {
            assert (false);
            throw new acr("ModuleIdentity is null!");
        }
        String string = sFModuleBase.qrf().getName();
        if (!this.bizn.containsKey(string)) {
            this.bizn.put(string, sFModuleBase);
        }
    }

    public void cleanUp() {
        for (SFModuleBase sFModuleBase : this.bizn.values()) {
            this.aab(sFModuleBase);
            sFModuleBase.cleanUp();
        }
    }

    public void aab(SFModuleBase sFModuleBase) {
        this.bizn.remove(sFModuleBase.qrf().getName());
    }

    public boolean qru() {
        if (!this.aaii) {
            ++this.bizo;
            boolean bl = true;
            for (SFModuleBase sFModuleBase : this.bizn.values()) {
                int n = sFModuleBase.aac(SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION);
                if (n == 102) assert (false);
                if (n == 103) {
                    bl = false;
                }
                if (n == 101 && sFModuleBase.qre() != SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION) continue;
            }
            if (!bl && this.bizo < 25) {
                return false;
            }
            this.aaii = true;
            return false;
        }
        boolean bl = true;
        for (SFModuleBase sFModuleBase : this.bizn.values()) {
            int n = sFModuleBase.aac(SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION);
            if (n == 102) assert (false);
            if (n == 103) {
                bl = false;
            }
            if (n == 101 && sFModuleBase.qre() != SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) continue;
        }
        ++this.bizq;
        if (!bl && this.bizq < 25) {
            return false;
        }
        for (SFModuleBase sFModuleBase : this.bizn.values()) {
            this.aab(sFModuleBase);
            sFModuleBase.cleanUp();
        }
        return true;
    }

    public mcz aad(String string, String string2, int n, int n2) {
        SFModuleBase sFModuleBase = null;
        SFModuleBase sFModuleBase2 = null;
        boolean bl = false;
        boolean bl2 = false;
        int n3 = string.lastIndexOf(".") + 1;
        int n4 = string2.lastIndexOf(".") + 1;
        mcz mcz2 = this.bizm.ajk(n, n2);
        if (mcz2 != null) {
            if (!string.equals("")) {
                sFModuleBase = (SFModuleBase)this.bizn.get(string);
                if (sFModuleBase != null) {
                    mcz2.blo(string);
                    if (this.bizm.aaa(sFModuleBase.qrf(), n)) {
                        bl = true;
                    }
                }
            } else {
                bl = true;
            }
            if (!string2.equals("")) {
                sFModuleBase2 = (SFModuleBase)this.bizn.get(string2);
                if (sFModuleBase2 != null) {
                    mcz2.blp(string2);
                    if (this.bizm.aaa(sFModuleBase2.qrf(), n)) {
                        bl2 = true;
                    }
                }
            } else {
                bl2 = true;
            }
            if (bl && bl2) {
                if (sFModuleBase != null) {
                    sFModuleBase.aaa(mcz2, sFModuleBase.qrf().kec());
                }
                if (sFModuleBase2 != null) {
                    sFModuleBase2.aaa(mcz2, sFModuleBase2.qrf().kec());
                }
            }
        }
        return mcz2;
    }

    public void aaa(maw maw2, mcz mcz2) {
        if (maw2.getName().equals(mcz2.qtf())) {
            this.bizm.aae(mcz2);
            String string = mcz2.qtg();
            SFModuleBase sFModuleBase = (SFModuleBase)this.bizn.get(string);
            sFModuleBase.aad(mcz2);
        }
    }

    public int aaa(String string, ngg ngg2, ngg ngg3) {
        SFModuleBase sFModuleBase = null;
        if (!this.bizn.containsKey(string)) {
            return -1;
        }
        sFModuleBase = (SFModuleBase)this.bizn.get(string);
        sFModuleBase.aaa(ngg2, ngg3);
        return 0;
    }

    public List abh(String string, int n) {
        SFModuleBase sFModuleBase = null;
        if (!this.bizn.containsKey(string)) {
            return null;
        }
        sFModuleBase = (SFModuleBase)this.bizn.get(string);
        ArrayList arrayList = ner.rzj();
        int n2 = sFModuleBase.qrf().kec();
        if (n2 < n) {
            try {
                this.aaa(sFModuleBase.qrf(), n, arrayList);
            }
            catch (acl acl2) {
                throw new acr(acl2);
            }
        }
        return arrayList;
    }

    private int aaa(maw maw2, int n, List list) {
        Map map2 = maw2.qrr();
        SFModuleBase sFModuleBase = null;
        ArrayList arrayList = ner.rzj();
        if (map2 != null && map2.size() != 0 && maw2.kec() < n) {
            List list2 = (List)map2.get(new Integer(n));
            mau mau2 = null;
            for (int i = 0; i < list2.size(); ++i) {
                mau2 = (mau)list2.get(i);
                int n2 = mau2.qrm();
                String string = mau2.qrj();
                if (!this.bizn.containsKey(string)) {
                    throw new acl(maw2.getName() + " not initialized!. Dependent module [" + string + "] has not been registered!");
                }
                sFModuleBase = (SFModuleBase)this.bizn.get(string);
                if (sFModuleBase.qrf().kec() < n) {
                    this.aaa(sFModuleBase.qrf(), mau2.qrm(), list);
                } else {
                    list.add(sFModuleBase);
                }
                if (mau2.qrl() == 1) continue;
                mcz mcz2 = this.bizm.ajk(2, mau2.qrn());
                if (mcz2 == null) {
                    nhv.aav(5, "SFModuleManager", "checkDependencies() INIT PIPE IS NULL!");
                    assert (false);
                    return -1;
                }
                sFModuleBase.aaa(mcz2, n2);
                arrayList.add(mcz2);
            }
        }
        sFModuleBase = (SFModuleBase)this.bizn.get(maw2.getName());
        sFModuleBase.aaa(arrayList, n);
        list.add(sFModuleBase);
        return 0;
    }

    public void aad(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        for (SFModuleBase sFModuleBase : this.bizn.values()) {
            sFModuleBase.aac(sFModuleBase$ModuleStates);
        }
        if (sFModuleBase$ModuleStates == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) {
            for (SFModuleBase sFModuleBase : this.bizn.values()) {
                if (sFModuleBase.qre() == SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION) continue;
                return;
            }
            for (SFModuleBase sFModuleBase : this.bizn.values()) {
                sFModuleBase.cleanUp();
            }
        }
    }

    public boolean aae(SFModuleBase$ModuleStates sFModuleBase$ModuleStates) {
        for (SFModuleBase sFModuleBase : this.bizn.values()) {
            if (sFModuleBase.aaa(sFModuleBase$ModuleStates)) continue;
            return false;
        }
        return true;
    }

    public void aaa(String string, SFGameTime sFGameTime) {
        SFModuleBase sFModuleBase = (SFModuleBase)this.bizn.get(string);
        if (sFModuleBase != null) {
            sFModuleBase.aae(sFGameTime);
        } else assert (false);
    }
}

