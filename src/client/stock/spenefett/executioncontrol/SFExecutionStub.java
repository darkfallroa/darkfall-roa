// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.executioncontrol;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFExecutionStub {
    public static final int csBoot = 0;
    public static final int csInitialize = 1;
    public static final int csLoadStage1 = 2;
    public static final int csLoadStage1Done = 3;
    public static final int csLoadStage2 = 4;
    public static final int csLoadStage2Done = 5;
    public static final int csRun = 6;
    public static final int csShutdown = 7;
    public static final int csLoad = 4;
    public static final int csReady = 5;
    private aar aew;

    public static int getNativeControllerState() {
        return SFDarkfallConfig.bpjx;
    }

    public boolean initialize(int n, int n2, int n3, String string, SFGameTime sFGameTime, long l, boolean bl, int n4, int n5, int n6, int n7, int n8) {
        SFGUID sFGUID;
        SFDarkfallConfig.aom = sFGUID = new SFGUID(l);
        SFDarkfallConfig.bpkw = bl;
        if (bl) {
            SFDarkfallConfig.bpjb = n5;
            SFDarkfallConfig.bpja = n4;
        } else {
            SFDarkfallConfig.bpjb = n5;
            SFDarkfallConfig.bpja = n4;
        }
        SFDarkfallConfig.abkw = n6;
        SFDarkfallConfig.abkx = n7;
        SFDarkfallConfig.dep = SFPlayerAccessLevelType.values()[n8];
        try {
            if (this.aew == null) {
                switch (n3) {
                    case 1: {
                        this.aew = new aau();
                        break;
                    }
                    case 11: {
                        this.aew = new aas();
                        break;
                    }
                    case 2: {
                        this.aew = new aay();
                        break;
                    }
                    case 3: {
                        this.aew = new aaz();
                        break;
                    }
                    case 9: 
                    case 10: 
                    case 12: 
                    case 13: 
                    case 15: {
                        this.aew = new aax();
                        break;
                    }
                }
            }
            this.aew.aaa(n, n2, n3, string, sFGameTime);
            SFDarkfallConfig.bpkw = bl;
            if (bl) {
                SFDarkfallConfig.bpjb = n5;
                SFDarkfallConfig.bpja = n4;
            } else {
                SFDarkfallConfig.bpjb = n5;
                SFDarkfallConfig.bpja = n4;
            }
        }
        catch (Exception exception) {
            throw new acr("Exception: " + String.valueOf(exception) + ", jeje:\n " + String.valueOf(exception.getStackTrace()), exception);
        }
        return true;
    }

    public boolean canChangeState(int n) {
        SFModuleBase$ModuleStates sFModuleBase$ModuleStates = null;
        switch (n) {
            case 0: {
                return true;
            }
            case 1: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_CONSTRUCTION;
                break;
            }
            case 4: {
                return true;
            }
            case 5: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_READY;
                break;
            }
            case 6: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
                break;
            }
            case 7: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION;
            }
        }
        boolean bl = this.aew.aaa(sFModuleBase$ModuleStates);
        return bl;
    }

    public void changeState(int n) {
        SFDarkfallConfig.bpjx = n;
        SFModuleBase$ModuleStates sFModuleBase$ModuleStates = null;
        switch (n) {
            case 0: {
                return;
            }
            case 1: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_CONSTRUCTION;
                break;
            }
            case 4: {
                return;
            }
            case 5: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_READY;
                break;
            }
            case 6: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
                break;
            }
            case 7: {
                sFModuleBase$ModuleStates = SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION;
            }
        }
        this.aew.aab(sFModuleBase$ModuleStates);
        if (n == 6) {
            fhy fhy2;
            if (net.bowp != null && net.bowp.getNodeID() == ngb.sbn().sbr()) {
                fhy2 = (fhy)this.aew.aaw().aac(8713);
                fhy2.bfa(net.bpgk);
                fhy2.aal(net.bpgk);
                this.aew.aaw().aab(fhy2);
            }
            if (net.bows != null && net.bows.getNodeID() == ngb.sbn().sbr()) {
                fhy2 = (fhy)this.aew.aaw().aac(8713);
                fhy2.bfa(net.bpgn);
                fhy2.aal(net.bpgn);
                this.aew.aaw().aab(fhy2);
            }
        }
    }

    public void shutdown(SFGameTime sFGameTime) {
        int n = 20;
        if (this.aew != null) {
            while (!this.aew.aab(sFGameTime) && --n != 0) {
                sFGameTime = new SFGameTime(1.0, sFGameTime.TotalTime + 1.0, sFGameTime.TickCount + 1, sFGameTime.OSTickCount + 1);
                this.aew.aaa(sFGameTime);
            }
        }
    }

    public void tick(SFGameTime sFGameTime) {
        boolean bl = this.aew.aaa(sFGameTime);
        if (!bl) {
            nsf.sum().shutdown();
        }
    }
}

