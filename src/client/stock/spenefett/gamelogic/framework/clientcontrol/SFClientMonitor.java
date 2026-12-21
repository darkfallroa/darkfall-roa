// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFClientMonitor$MonitorType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFClientMonitor
extends cgf {
    public final String dfv;
    public final SFGUID dfw;
    public final int dfx;
    private int dfy = 0;
    private double dfz = 0.0;
    private int dga = 0;
    private static final double dgb = 600.0;
    public static final SFGUID dgc = new SFGUID(65533, 1800, 1);

    public SFClientMonitor(String string, SFGUID sFGUID, int n) {
        this.dfv = string;
        this.dfw = sFGUID;
        this.dfx = n;
    }

    public static int acn(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        int n = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken().toLowerCase();
            if (string2.equalsIgnoreCase("all")) {
                for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
                    int n2 = 1 << sFClientMonitor$MonitorType.ordinal();
                    n |= n2;
                }
                continue;
            }
            SFClientMonitor$MonitorType sFClientMonitor$MonitorType = SFClientMonitor$MonitorType.fromString(string2);
            if (sFClientMonitor$MonitorType == null) {
                return 0;
            }
            n |= 1 << sFClientMonitor$MonitorType.ordinal();
        }
        return n;
    }

    public String ase() {
        Object object = "";
        for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
            int n = 1 << sFClientMonitor$MonitorType.ordinal();
            if ((n & this.dfy) == 0) continue;
            object = !((String)object).isEmpty() ? (String)object + "," + sFClientMonitor$MonitorType.toString() : sFClientMonitor$MonitorType.toString();
        }
        return object;
    }

    public int asf() {
        return this.dfy;
    }

    public boolean aaa(SFClientMonitor$MonitorType sFClientMonitor$MonitorType) {
        if (sFClientMonitor$MonitorType == null) {
            return false;
        }
        int n = 1 << sFClientMonitor$MonitorType.ordinal();
        return (n & this.dfy) != 0;
    }

    public void afi(int n) {
        for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
            int n2 = 1 << sFClientMonitor$MonitorType.ordinal();
            if ((n2 & n) != 0) {
                this.aaa(sFClientMonitor$MonitorType, true);
                continue;
            }
            this.aaa(sFClientMonitor$MonitorType, false);
        }
    }

    public void tick(SFGameTime sFGameTime) {
        if (this.aaa(SFClientMonitor$MonitorType.MonitorTypeCFUNC) && this.dfz + 600.0 < sFGameTime.TotalTime) {
            this.dfz = sFGameTime.TotalTime;
            switch (this.dga) {
                case 0: {
                    this.aco("plist");
                    break;
                }
                case 1: {
                    this.aco("mlist");
                    break;
                }
                case 2: {
                    this.aco("wlist");
                }
            }
            ++this.dga;
            if (this.dga > 2) {
                this.dga = 0;
            }
        }
    }

    @Override
    public void initialize() {
    }

    @Override
    public void cleanUp() {
        this.afi(0);
    }

    private void aaa(SFClientMonitor$MonitorType sFClientMonitor$MonitorType, boolean bl) {
        int n = 1 << sFClientMonitor$MonitorType.ordinal();
        if (bl) {
            if ((this.dfy & n) != 0) {
                return;
            }
            this.dfy |= n;
        } else {
            if ((this.dfy & n) == 0) {
                return;
            }
            this.dfy &= ~n;
        }
        switch (sFClientMonitor$MonitorType.ordinal()) {
            case 0: {
                this.acs(bl);
                break;
            }
            case 1: {
                this.act(bl);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aco(String string) {
        lzn lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), dgc);
        lzn2.acme = "runclientfunc";
        lzn2.jqk = "runclientfunc";
        lzn2.bitu = string + ":" + this.dfx;
        lzn2.ajnu = false;
        this.MessageDelegator.aab(lzn2);
    }

    private void acs(boolean bl) {
    }

    private void act(boolean bl) {
    }

    @Override
    public String toString() {
        return this.dfv + " [" + String.valueOf(this.dfw) + "] on " + this.dfx + " monitoring " + this.ase();
    }
}

