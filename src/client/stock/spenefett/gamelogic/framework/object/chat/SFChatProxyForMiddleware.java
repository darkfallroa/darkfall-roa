// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForMiddleware$CommandTypes;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.jni.SFJNStub;

public class SFChatProxyForMiddleware
extends bja {
    private static List kfc = ner.rzj();

    public SFChatProxyForMiddleware() {
        super(hqs);
        kfc.add("idle");
        kfc.add("lowest");
        kfc.add("low");
        kfc.add("normal");
        kfc.add("high");
        kfc.add("highest");
        kfc.add("timecritical");
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForMiddleware$CommandTypes sFChatProxyForMiddleware$CommandTypes, String string, bka ... bkaArray) {
        SFChatCommandParameter[] sFChatCommandParameterArray;
        String string2 = "mw_" + sFChatProxyForMiddleware$CommandTypes.toString().toLowerCase();
        SFChatCommandParameter[] sFChatCommandParameterArray2 = sFChatCommandParameterArray = bkaArray == null ? null : new SFChatCommandParameter[bkaArray.length];
        if (bkaArray != null) {
            for (int i = 0; i < bkaArray.length; ++i) {
                sFChatCommandParameterArray[i] = new SFChatCommandParameter(bkaArray[i].Name, bkaArray[i].kfe, bkaArray[i].jqs, new nmc(bkaArray[i].kff));
            }
        }
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForMiddleware$CommandTypes.ordinal(), string2, new nmc(string), sFChatCommandParameterArray);
    }

    @Override
    public final void cnd() {
        super.cnd();
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETLOGLEVEL, "sets the minimum log level to process entries for", new bka(this, "level", SFChatCommandParameter$TYPE.STRING, "a log level, numeric or d(ebug), v(erbose), i(nfo), n(otice), w(arning), e(rror)"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETPROXYDEBUGLEVEL, "sets the proxy debug level", new bka(this, "level", SFChatCommandParameter$TYPE.STRING, "a proxy debug level, none/field/class"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETPROXYASSERTS, "toggles proxy assert on error", new bka(this, "enabled", SFChatCommandParameter$TYPE.STRING, "whether to enable assertions on proxy errors"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETLOGINREQUIREMENT, "sets the required access level for game log in", new bka(this, "level", SFChatCommandParameter$TYPE.STRING, "player, gm, gm15 or admin"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.DISCONNECTCLIENTS, "disconnects all non-admin clients", new bka(this, "reason", SFChatCommandParameter$TYPE.STRING, "reason for disconnect, shown to user"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SHOWOPENFILES, "Lists all open files to log", new bka[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.MEMORYSTATS, "Write memory statistics to log", new bka[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETTIMESOURCE, "Set time source", new bka(this, "source", SFChatCommandParameter$TYPE.STRING, "Time source name: mmtimer, perfcounter, systemtime, median"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETTIMEDRIFTRATE, "Set time drift rate", new bka(this, "mspersec", SFChatCommandParameter$TYPE.INTEGER, "Max ms per second to drift clock"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETFILETHREADPRIO, "Set file loader thread priority", new bka(this, "priority", SFChatCommandParameter$TYPE.STRING, "idle, lowest, low, normal, high, highest, timecritical"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.SETMAINTHREADPRIO, "Set main thread priority", new bka(this, "priority", SFChatCommandParameter$TYPE.STRING, "idle, lowest, low, normal, high, highest, timecritical"));
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.STARTUTILS, "Start Utils", new bka[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForMiddleware$CommandTypes.STOPUTILS, "Stop Utils", new bka[0]);
    }

    @Override
    public final void cne() {
        this.dta();
        super.cne();
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        switch (SFChatProxyForMiddleware$CommandTypes.values()[n].ordinal()) {
            case 0: {
                this.aii((String)objectArray[0]);
                return;
            }
            case 1: {
                this.aij((String)objectArray[0]);
                return;
            }
            case 2: {
                this.aac((Boolean)objectArray[0]);
                return;
            }
            case 3: {
                this.aik((String)objectArray[0]);
                return;
            }
            case 4: {
                this.ail((String)objectArray[0]);
                return;
            }
            case 5: {
                this.duv();
                return;
            }
            case 6: {
                this.duw();
                return;
            }
            case 7: {
                this.aim((String)objectArray[0]);
                return;
            }
            case 8: {
                this.aaa((ngj)objectArray[0]);
                return;
            }
            case 9: {
                this.ain((String)objectArray[0]);
                return;
            }
            case 10: {
                this.aio((String)objectArray[0]);
                return;
            }
            case 11: {
                this.dux();
                return;
            }
            case 12: {
                this.duy();
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    void aii(String object) {
        int n = -1;
        try {
            n = Integer.parseInt((String)object);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n < 0 && !((String)object).isEmpty()) {
            switch (((String)object).charAt(0)) {
                case 'd': {
                    n = 0;
                    break;
                }
                case 'v': {
                    n = 1;
                    break;
                }
                case 'i': {
                    n = 2;
                    break;
                }
                case 'n': {
                    n = 3;
                    break;
                }
                case 'w': {
                    n = 4;
                    break;
                }
                case 'e': {
                    n = 5;
                }
            }
        }
        if (n < 0) {
            this.aab(new nmc("Could not parse log level " + (String)object));
        } else {
            SFJNStub.setLogRequiredLevel(n);
            switch (n) {
                case 0: {
                    object = "debug";
                    break;
                }
                case 1: {
                    object = "verbose";
                    break;
                }
                case 2: {
                    object = "info";
                    break;
                }
                case 3: {
                    object = "notice";
                    break;
                }
                case 4: {
                    object = "warning";
                    break;
                }
                case 5: {
                    object = "error";
                    break;
                }
                default: {
                    object = "" + n;
                }
            }
            this.aab(new nmc("Set logging threshold to " + (String)object));
        }
    }

    void aij(String string) {
        if (string.equals("none")) {
            SFJNStub.setProxyDebugLevel(0);
        } else if (string.equals("class")) {
            SFJNStub.setProxyDebugLevel(1);
        } else if (string.equals("field")) {
            SFJNStub.setProxyDebugLevel(2);
        } else {
            this.aab(new nmc("Unrecognized proxy debug level " + string + " - Valid values are none, class or field"));
            return;
        }
        this.aab(new nmc("Set proxy debug level to " + string));
    }

    void aac(Boolean bl) {
        SFJNStub.setProxyAsserts(bl);
        this.aab(new nmc((bl != false ? "En" : "Dis") + "abled proxy asserts"));
    }

    void aik(String string) {
        if (string.equalsIgnoreCase("player")) {
            SFJNStub.setLoginRequirement(0);
        } else if (string.equalsIgnoreCase("gm")) {
            SFJNStub.setLoginRequirement(1);
        } else if (string.equalsIgnoreCase("gm15")) {
            SFJNStub.setLoginRequirement(2);
        } else if (string.equalsIgnoreCase("admin")) {
            SFJNStub.setLoginRequirement(3);
        } else {
            this.aab(new nmc("Invalid access level " + string));
        }
    }

    void ail(String string) {
        SFJNStub.disconnectClients(string);
    }

    void duv() {
        SFJNStub.showOpenFiles();
    }

    void duw() {
        SFJNStub.printMemoryStats();
    }

    void aim(String string) {
        SFJNStub.setTimeSource(string);
    }

    void aaa(ngj ngj2) {
        SFJNStub.setTimeDriftRate(ngj2.sfm());
    }

    void ain(String string) {
        int n = kfc.indexOf(string);
        if (n < 0) {
            this.aac(new nmc("Invalid priority " + string));
            return;
        }
        if (!SFJNStub.setThreadPriority(2, n)) {
            this.aac(new nmc("Could not set priority " + string + " on file loader thread"));
            return;
        }
    }

    void dux() {
        String string = SFJNStub.startUtils();
        if (string != null) {
            this.aab(new nmc(string));
        }
    }

    void duy() {
        String string = SFJNStub.stopUtils();
        if (string != null) {
            this.aab(new nmc(string));
        }
    }

    void aio(String string) {
        int n = kfc.indexOf(string);
        if (n < 0) {
            this.aac(new nmc("Invalid priority " + string));
            return;
        }
        if (!SFJNStub.setThreadPriority(1, n)) {
            this.aac(new nmc("Could not set priority " + string + " on main thread"));
            return;
        }
    }
}

