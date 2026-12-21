// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForMiddleware$CommandTypes;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.jni.SFJNStub;

public class qc
extends hwv {
    private static List Lj = kvs.cgy();

    public qc() {
        super(eI);
        Lj.add("idle");
        Lj.add("lowest");
        Lj.add("low");
        Lj.add("normal");
        Lj.add("high");
        Lj.add("highest");
        Lj.add("timecritical");
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForMiddleware$CommandTypes sFChatProxyForMiddleware$CommandTypes, String string, egq ... egqArray) {
        aan[] aanArray;
        String string2 = "mw_" + sFChatProxyForMiddleware$CommandTypes.toString().toLowerCase();
        aan[] aanArray2 = aanArray = egqArray == null ? null : new aan[egqArray.length];
        if (egqArray != null) {
            for (int i2 = 0; i2 < egqArray.length; ++i2) {
                aanArray[i2] = new aan(egqArray[i2].Name, egqArray[i2].acd, egqArray[i2].ace, new fsj(egqArray[i2].flv));
            }
        }
        this.a(sFPlayerAccessLevelType, sFChatProxyForMiddleware$CommandTypes.ordinal(), string2, (hbe)new fsj(string), aanArray);
    }

    @Override
    protected final void A() {
        super.A();
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETLOGLEVEL, "sets the minimum log level to process entries for", new egq(this, "level", SFChatCommandParameter$TYPE.STRING, "a log level, numeric or d(ebug), v(erbose), i(nfo), n(otice), w(arning), e(rror)"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETPROXYDEBUGLEVEL, "sets the proxy debug level", new egq(this, "level", SFChatCommandParameter$TYPE.STRING, "a proxy debug level, none/field/class"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETPROXYASSERTS, "toggles proxy assert on error", new egq(this, "enabled", SFChatCommandParameter$TYPE.STRING, "whether to enable assertions on proxy errors"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETLOGINREQUIREMENT, "sets the required access level for game log in", new egq(this, "level", SFChatCommandParameter$TYPE.STRING, "player, gm, gm15 or admin"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.DISCONNECTCLIENTS, "disconnects all non-admin clients", new egq(this, "reason", SFChatCommandParameter$TYPE.STRING, "reason for disconnect, shown to user"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SHOWOPENFILES, "Lists all open files to log", new egq[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.MEMORYSTATS, "Write memory statistics to log", new egq[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETTIMESOURCE, "Set time source", new egq(this, "source", SFChatCommandParameter$TYPE.STRING, "Time source name: mmtimer, perfcounter, systemtime, median"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETTIMEDRIFTRATE, "Set time drift rate", new egq(this, "mspersec", SFChatCommandParameter$TYPE.INTEGER, "Max ms per second to drift clock"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETFILETHREADPRIO, "Set file loader thread priority", new egq(this, "priority", SFChatCommandParameter$TYPE.STRING, "idle, lowest, low, normal, high, highest, timecritical"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETMAINTHREADPRIO, "Set main thread priority", new egq(this, "priority", SFChatCommandParameter$TYPE.STRING, "idle, lowest, low, normal, high, highest, timecritical"));
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.STARTUTILS, "Start Utils", new egq[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.STOPUTILS, "Stop Utils", new egq[0]);
    }

    @Override
    protected final void B() {
        this.byv();
        super.B();
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (SFChatProxyForMiddleware$CommandTypes.values()[n2]) {
            case SETLOGLEVEL: {
                this.aC((String)objectArray[0]);
                return;
            }
            case SETPROXYDEBUGLEVEL: {
                this.aD((String)objectArray[0]);
                return;
            }
            case SETPROXYASSERTS: {
                this.a((Boolean)objectArray[0]);
                return;
            }
            case SETLOGINREQUIREMENT: {
                this.aE((String)objectArray[0]);
                return;
            }
            case DISCONNECTCLIENTS: {
                this.aF((String)objectArray[0]);
                return;
            }
            case SHOWOPENFILES: {
                this.lX();
                return;
            }
            case MEMORYSTATS: {
                this.lY();
                return;
            }
            case SETTIMESOURCE: {
                this.aG((String)objectArray[0]);
                return;
            }
            case SETTIMEDRIFTRATE: {
                this.a((lth)objectArray[0]);
                return;
            }
            case SETFILETHREADPRIO: {
                this.aH((String)objectArray[0]);
                return;
            }
            case SETMAINTHREADPRIO: {
                this.aI((String)objectArray[0]);
                return;
            }
            case STARTUTILS: {
                this.lZ();
                return;
            }
            case STOPUTILS: {
                this.ma();
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    void aC(String string) {
        int n2 = -1;
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n2 < 0 && !string.isEmpty()) {
            switch (string.charAt(0)) {
                case 'd': {
                    n2 = 0;
                    break;
                }
                case 'v': {
                    n2 = 1;
                    break;
                }
                case 'i': {
                    n2 = 2;
                    break;
                }
                case 'n': {
                    n2 = 3;
                    break;
                }
                case 'w': {
                    n2 = 4;
                    break;
                }
                case 'e': {
                    n2 = 5;
                }
            }
        }
        if (n2 < 0) {
            this.l(new fsj("Could not parse log level " + string));
        } else {
            SFJNStub.setLogRequiredLevel(n2);
            switch (n2) {
                case 0: {
                    string = "debug";
                    break;
                }
                case 1: {
                    string = "verbose";
                    break;
                }
                case 2: {
                    string = "info";
                    break;
                }
                case 3: {
                    string = "notice";
                    break;
                }
                case 4: {
                    string = "warning";
                    break;
                }
                case 5: {
                    string = "error";
                    break;
                }
                default: {
                    string = "" + n2;
                }
            }
            this.l(new fsj("Set logging threshold to " + string));
        }
    }

    void aD(String string) {
        if (string.equals("none")) {
            SFJNStub.setProxyDebugLevel(0);
        } else if (string.equals("class")) {
            SFJNStub.setProxyDebugLevel(1);
        } else if (string.equals("field")) {
            SFJNStub.setProxyDebugLevel(2);
        } else {
            this.l(new fsj("Unrecognized proxy debug level " + string + " - Valid values are none, class or field"));
            return;
        }
        this.l(new fsj("Set proxy debug level to " + string));
    }

    void a(Boolean bl2) {
        SFJNStub.setProxyAsserts(bl2);
        this.l(new fsj((bl2 != false ? "En" : "Dis") + "abled proxy asserts"));
    }

    void aE(String string) {
        if (string.equalsIgnoreCase("player")) {
            SFJNStub.setLoginRequirement(0);
        } else if (string.equalsIgnoreCase("gm")) {
            SFJNStub.setLoginRequirement(1);
        } else if (string.equalsIgnoreCase("gm15")) {
            SFJNStub.setLoginRequirement(2);
        } else if (string.equalsIgnoreCase("admin")) {
            SFJNStub.setLoginRequirement(3);
        } else {
            this.l(new fsj("Invalid access level " + string));
        }
    }

    void aF(String string) {
        SFJNStub.disconnectClients(string);
    }

    void lX() {
        SFJNStub.showOpenFiles();
    }

    void lY() {
        SFJNStub.printMemoryStats();
    }

    void aG(String string) {
        SFJNStub.setTimeSource(string);
    }

    void a(lth lth2) {
        SFJNStub.setTimeDriftRate(lth2.intValue());
    }

    void aH(String string) {
        int n2 = Lj.indexOf(string);
        if (n2 < 0) {
            this.m(new fsj("Invalid priority " + string));
            return;
        }
        if (!SFJNStub.setThreadPriority(2, n2)) {
            this.m(new fsj("Could not set priority " + string + " on file loader thread"));
            return;
        }
    }

    void lZ() {
        String string = SFJNStub.startUtils();
        if (string != null) {
            this.l(new fsj(string));
        }
    }

    void ma() {
        String string = SFJNStub.stopUtils();
        if (string != null) {
            this.l(new fsj(string));
        }
    }

    void aI(String string) {
        int n2 = Lj.indexOf(string);
        if (n2 < 0) {
            this.m(new fsj("Invalid priority " + string));
            return;
        }
        if (!SFJNStub.setThreadPriority(1, n2)) {
            this.m(new fsj("Could not set priority " + string + " on main thread"));
            return;
        }
    }
}

