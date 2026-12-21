// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFClientMonitor$MonitorType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bki
extends esw {
    public final String rH;
    public final SFGUID kT;
    public final int ano;
    private int cxy = 0;
    private double cxz = 0.0;
    private int cxA = 0;
    private static final double cxB = 600.0;
    public static final SFGUID cxC = new SFGUID(65533, 1800, 1);

    public bki(String string, SFGUID sFGUID, int n2) {
        this.rH = string;
        this.kT = sFGUID;
        this.ano = n2;
    }

    public static int dW(String string) {
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        int n2 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken().toLowerCase();
            if (string2.equalsIgnoreCase("all")) {
                for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
                    int n3 = 1 << sFClientMonitor$MonitorType.ordinal();
                    n2 |= n3;
                }
                continue;
            }
            SFClientMonitor$MonitorType sFClientMonitor$MonitorType = SFClientMonitor$MonitorType.fromString(string2);
            if (sFClientMonitor$MonitorType == null) {
                return 0;
            }
            n2 |= 1 << sFClientMonitor$MonitorType.ordinal();
        }
        return n2;
    }

    public String Pf() {
        String string = "";
        for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
            int n2 = 1 << sFClientMonitor$MonitorType.ordinal();
            if ((n2 & this.cxy) == 0) continue;
            string = !string.isEmpty() ? string + "," + sFClientMonitor$MonitorType.toString() : sFClientMonitor$MonitorType.toString();
        }
        return string;
    }

    public int Pg() {
        return this.cxy;
    }

    public boolean a(SFClientMonitor$MonitorType sFClientMonitor$MonitorType) {
        if (sFClientMonitor$MonitorType == null) {
            return false;
        }
        int n2 = 1 << sFClientMonitor$MonitorType.ordinal();
        return (n2 & this.cxy) != 0;
    }

    public void ij(int n2) {
        for (SFClientMonitor$MonitorType sFClientMonitor$MonitorType : SFClientMonitor$MonitorType.VALUES) {
            int n3 = 1 << sFClientMonitor$MonitorType.ordinal();
            if ((n3 & n2) != 0) {
                this.a(sFClientMonitor$MonitorType, true);
                continue;
            }
            this.a(sFClientMonitor$MonitorType, false);
        }
    }

    void tick(SFGameTime sFGameTime) {
        if (this.a(SFClientMonitor$MonitorType.MonitorTypeCFUNC) && this.cxz + 600.0 < sFGameTime.TotalTime) {
            this.cxz = sFGameTime.TotalTime;
            switch (this.cxA) {
                case 0: {
                    this.dX("plist");
                    break;
                }
                case 1: {
                    this.dX("mlist");
                    break;
                }
                case 2: {
                    this.dX("wlist");
                }
            }
            ++this.cxA;
            if (this.cxA > 2) {
                this.cxA = 0;
            }
        }
    }

    @Override
    public void initialize() {
    }

    @Override
    public void cleanUp() {
        this.ij(0);
    }

    private void a(SFClientMonitor$MonitorType sFClientMonitor$MonitorType, boolean bl2) {
        int n2 = 1 << sFClientMonitor$MonitorType.ordinal();
        if (bl2) {
            if ((this.cxy & n2) != 0) {
                return;
            }
            this.cxy |= n2;
        } else {
            if ((this.cxy & n2) == 0) {
                return;
            }
            this.cxy &= ~n2;
        }
        switch (sFClientMonitor$MonitorType) {
            case MonitorTypeCFUNC: {
                this.cT(bl2);
                break;
            }
            case MonitorTypePLOG: {
                this.cU(bl2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void dX(String string) {
        dsw dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
        dsw2.ID = "runclientfunc";
        dsw2.bmM = "runclientfunc";
        dsw2.eyn = string + ":" + this.ano;
        dsw2.awP = false;
        this.MessageDelegator.b(dsw2);
    }

    private void cT(boolean bl2) {
    }

    private void cU(boolean bl2) {
    }

    @Override
    public String toString() {
        return this.rH + " [" + this.kT + "] on " + this.ano + " monitoring " + this.Pf();
    }
}

