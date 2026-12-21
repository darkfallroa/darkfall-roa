// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.executioncontrol;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.module.SFModuleBase$ModuleStates;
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
    private ag hIC;

    public static int getNativeControllerState() {
        return hip.idE;
    }

    public boolean initialize(int n2, int n3, int n4, String string, SFGameTime sFGameTime, long l2, boolean bl2, int n5, int n6, int n7, int n8, int n9) {
        SFGUID sFGUID;
        hip.gQ = sFGUID = new SFGUID(l2);
        hip.ied = bl2;
        if (bl2) {
            hip.idl = n6;
            hip.idk = n5;
        } else {
            hip.idl = n6;
            hip.idk = n5;
        }
        hip.bba = n7;
        hip.bbb = n8;
        hip.acL = SFPlayerAccessLevelType.values()[n9];
        try {
            if (this.hIC == null) {
                switch (n4) {
                    case 1: {
                        this.hIC = new fcd();
                        break;
                    }
                    case 11: {
                        this.hIC = new jru();
                        break;
                    }
                    case 2: {
                        this.hIC = new esn();
                        break;
                    }
                    case 3: {
                        this.hIC = new khl();
                        break;
                    }
                    case 9: 
                    case 10: 
                    case 12: 
                    case 15: {
                        this.hIC = new jxo();
                        break;
                    }
                }
            }
            this.hIC.a(n2, n3, n4, string, sFGameTime);
            hip.ied = bl2;
            if (bl2) {
                hip.idl = n6;
                hip.idk = n5;
            } else {
                hip.idl = n6;
                hip.idk = n5;
            }
        }
        catch (Exception exception) {
            throw new haf("Exception: " + exception + ", jeje:\n " + exception.getStackTrace(), exception);
        }
        return true;
    }

    public boolean canChangeState(int n2) {
        SFModuleBase$ModuleStates sFModuleBase$ModuleStates = null;
        switch (n2) {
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
        boolean bl2 = this.hIC.a(sFModuleBase$ModuleStates);
        return bl2;
    }

    public void changeState(int n2) {
        hip.idE = n2;
        SFModuleBase$ModuleStates sFModuleBase$ModuleStates = null;
        switch (n2) {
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
        this.hIC.b(sFModuleBase$ModuleStates);
        if (n2 == 6) {
            lgf lgf2;
            if (bvd.cUY != null && bvd.cUY.getNodeID() == lp.hR().getNodeID()) {
                lgf2 = (lgf)this.hIC.v().g(8713);
                lgf2.hD(bvd.cZm);
                lgf2.l(bvd.cZm);
                this.hIC.v().M(lgf2);
            }
            if (bvd.cVb != null && bvd.cVb.getNodeID() == lp.hR().getNodeID()) {
                lgf2 = (lgf)this.hIC.v().g(8713);
                lgf2.hD(bvd.cZp);
                lgf2.l(bvd.cZp);
                this.hIC.v().M(lgf2);
            }
        }
    }

    public void shutdown(SFGameTime sFGameTime) {
        int n2 = 20;
        if (this.hIC != null) {
            while (!this.hIC.b(sFGameTime) && --n2 != 0) {
                sFGameTime = new SFGameTime(1.0, sFGameTime.TotalTime + 1.0, sFGameTime.TickCount + 1, sFGameTime.OSTickCount + 1);
                this.hIC.a(sFGameTime);
            }
        }
    }

    public void tick(SFGameTime sFGameTime) {
        boolean bl2 = this.hIC.a(sFGameTime);
        if (!bl2) {
            cze.ams().shutdown();
        }
    }
}

