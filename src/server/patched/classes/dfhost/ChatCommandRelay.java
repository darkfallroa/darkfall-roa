// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost;

import dfhost.HostBridge;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public final class ChatCommandRelay {
    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.chatcmd", "true"));
    private static final List<Object> requests = new ArrayList<Object>();
    private static Method handle;
    private static Method forward;
    private static Method isCommand;
    private static Method tick;
    private static Method report;
    private static boolean broken;
    private static int taken;
    private static Class<?> pirates;
    private static Class<?> world;
    private static Method worldTick;
    private static Method piratesTick;
    private static Method ubelenfauTick;
    private static boolean ubelenfauResolved;
    private static Class<?> ext;
    private static Class<?> ocean;
    private static volatile Method oceanShips;
    private static Method extTick;
    private static Method oceanTick;
    private static Method oceanTickFast;

    private ChatCommandRelay() {
    }

    private static void resolve() throws Exception {
        if (handle != null) {
            return;
        }
        Class<?> clazz = Class.forName("DfChatCommands");
        handle = clazz.getMethod("handle", Object.class);
        forward = clazz.getMethod("forward", Object.class);
        isCommand = clazz.getMethod("isCommand", String.class);
        tick = clazz.getMethod("tick", new Class[0]);
        report = clazz.getMethod("report", new Class[0]);
        if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            world = Class.forName("DfWorldEditor");
            world.getMethod("register", new Class[0]).invoke(null, new Object[0]);
            worldTick = world.getMethod("tick", new Class[0]);
        }
        try {
            ext = Class.forName("DfSkillExt");
            ext.getMethod("register", new Class[0]).invoke(null, new Object[0]);
            extTick = ext.getMethod("tick", new Class[0]);
            HostBridge.hostLog("chatcmd: DfSkillExt registered (!ext)");
        }
        catch (Throwable throwable) {
            ext = null;
        }
        try {
            ocean = Class.forName("DfOcean");
            ocean.getMethod("register", new Class[0]).invoke(null, new Object[0]);
            oceanTick = ocean.getMethod("tick", new Class[0]);
            try {
                oceanTickFast = ocean.getMethod("tickFast", new Class[0]);
            }
            catch (Throwable throwable) {
                oceanTickFast = null;
            }
            try {
                oceanShips = Class.forName("DfOceanShips").getMethod("offer", Object.class, Integer.TYPE);
            }
            catch (Throwable throwable) {
                oceanShips = null;
            }
            HostBridge.hostLog("chatcmd: DfOcean registered (!ocean)" + (oceanShips != null ? " + DfOceanShips (ship pose check)" : ""));
        }
        catch (Throwable throwable) {
            ocean = null;
        }
        try {
            pirates = Class.forName("DfPirateShips");
            pirates.getMethod("register", new Class[0]).invoke(null, new Object[0]);
            piratesTick = pirates.getMethod("tick", new Class[0]);
            HostBridge.hostLog("chatcmd: DfPirateShips registered (!pirates)");
        }
        catch (Throwable throwable) {
            pirates = null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean offer(Object object, int n) {
        if (oceanShips != null && n == 9) {
            try {
                oceanShips.invoke(null, object, n);
            }
            catch (Throwable throwable) {
                oceanShips = null;
            }
        }
        if (!ENABLED || broken || n != 9 && n != 10 || !(object instanceof SFMessageBase)) {
            return false;
        }
        if (!object.getClass().getName().equals("cmt")) {
            return false;
        }
        SFGUID sFGUID = ((SFMessageBase)object).cC();
        if (sFGUID == null || sFGUID.getNodeID() < 1024) {
            return false;
        }
        try {
            Field field = object.getClass().getDeclaredField("dNk");
            field.setAccessible(true);
            Object object2 = field.get(object);
            if (!(object2 instanceof String) || !((String)object2).trim().startsWith("!")) {
                return false;
            }
            ChatCommandRelay.resolve();
            if (!Boolean.TRUE.equals(isCommand.invoke(null, object2))) {
                return false;
            }
            List<Object> list = requests;
            synchronized (list) {
                requests.add(object);
                ++taken;
            }
            return true;
        }
        catch (Throwable throwable) {
            broken = true;
            HostBridge.hostLog("chatcmd: relay disabled after " + throwable);
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void drain(int n) {
        if (!ENABLED || broken || n != 9 && n != 10) {
            return;
        }
        Object[] objectArray = requests;
        synchronized (requests) {
            Object[] objectArray2 = requests.isEmpty() ? null : requests.toArray();
            requests.clear();
            // ** MonitorExit[var2_1] (shouldn't be in output)
            if (objectArray2 != null) {
                for (Object object : objectArray2) {
                    try {
                        ChatCommandRelay.resolve();
                        String string = String.valueOf((n == 10 ? forward : handle).invoke(null, object));
                        if (string.startsWith("chatcmd: FAILED '!pokerui ")) {
                            HostBridge.hostLog("chatcmd: Hold'em transport failed");
                            continue;
                        }
                        if (string.startsWith("chatcmd: chat '!pokerui ") || string.startsWith("chatcmd: ran '!pokerui ")) continue;
                        HostBridge.hostLog(string);
                    }
                    catch (Throwable throwable) {
                        Throwable throwable2 = throwable instanceof InvocationTargetException && throwable.getCause() != null ? throwable.getCause() : throwable;
                        HostBridge.hostLog("chatcmd: request failed: " + throwable2);
                    }
                }
            }
            if (n == 9) {
                block30: {
                    if (!ubelenfauResolved) {
                        ubelenfauResolved = true;
                        try {
                            ubelenfauTick = Class.forName("DfUbelenfau").getMethod("tick", new Class[0]);
                        }
                        catch (ClassNotFoundException classNotFoundException) {
                        }
                        catch (Exception exception) {
                            HostBridge.hostLog("ubelenfau: hook unavailable: " + exception);
                        }
                    }
                    if (ubelenfauTick != null) {
                        try {
                            ubelenfauTick.invoke(null, new Object[0]);
                        }
                        catch (Throwable throwable) {
                            ubelenfauTick = null;
                            HostBridge.hostLog("ubelenfau: tick stopped: " + throwable);
                        }
                    }
                    try {
                        ChatCommandRelay.resolve();
                        tick.invoke(null, new Object[0]);
                        if (worldTick != null) {
                            worldTick.invoke(null, new Object[0]);
                        }
                    }
                    catch (Throwable throwable) {
                        HostBridge.hostLog("chatcmd: tick failed: " + throwable);
                        if (handle != null) break block30;
                        broken = true;
                    }
                }
                if (extTick != null) {
                    try {
                        extTick.invoke(null, new Object[0]);
                    }
                    catch (Throwable throwable) {
                        extTick = null;
                        HostBridge.hostLog("chatcmd: DfSkillExt tick failed, stopped: " + throwable);
                    }
                }
                if (piratesTick != null) {
                    try {
                        piratesTick.invoke(null, new Object[0]);
                    }
                    catch (Throwable throwable) {
                        piratesTick = null;
                        HostBridge.hostLog("chatcmd: DfPirateShips tick failed, stopped: " + throwable);
                    }
                }
                if (oceanTick != null) {
                    try {
                        oceanTick.invoke(null, new Object[0]);
                        if (oceanTickFast != null) {
                            oceanTickFast.invoke(null, new Object[0]);
                        }
                    }
                    catch (Throwable throwable) {
                        oceanTick = null;
                        HostBridge.hostLog("chatcmd: DfOcean tick failed, stopped: " + throwable);
                    }
                }
            }
            return;
        }
    }

    public static String report() {
        try {
            if (handle == null) {
                return "chatcmd: taken=" + taken + (broken ? " BROKEN" : "");
            }
            String string = "";
            try {
                if (ext != null) {
                    string = " | " + ext.getMethod("report", new Class[0]).invoke(null, new Object[0]);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (ocean != null) {
                    string = string + " | " + ocean.getMethod("report", new Class[0]).invoke(null, new Object[0]);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                if (pirates != null) {
                    string = string + " | " + pirates.getMethod("report", new Class[0]).invoke(null, new Object[0]);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return "chatcmd: taken=" + taken + (broken ? " BROKEN" : "") + " | " + report.invoke(null, new Object[0]) + string;
        }
        catch (Throwable throwable) {
            return "chatcmd: " + throwable;
        }
    }

    static {
        broken = false;
        taken = 0;
    }
}

