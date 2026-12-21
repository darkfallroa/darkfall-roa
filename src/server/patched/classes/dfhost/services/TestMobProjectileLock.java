// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.services;

import dfhost.services.NativeServices;
import dfhost.services.SensorService;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class TestMobProjectileLock {
    private static final String DIRECTORY = System.getProperty("dfhost.testMobProjectileLock", "");
    private static final int MOB = Integer.getInteger("dfhost.testPromptProjectileCaster", 0);
    private static final boolean ALL_CASTERS = Boolean.getBoolean("dfhost.ai.casterRelease");
    private static final Map<SFGUID, Lock> incoming = new HashMap<SFGUID, Lock>();
    private static int traces;
    private static int leadTraces;

    private static Path path(SFGUID sFGUID) {
        return Paths.get(DIRECTORY, sFGUID.getObjectSpaceGUID() + "-" + sFGUID.getObjectGUID() + ".cast");
    }

    public static boolean allCasters() {
        return ALL_CASTERS;
    }

    public static boolean casterEnabled(int n) {
        return n > 0 && (ALL_CASTERS || n == MOB);
    }

    public static boolean enabledFor(int n) {
        return !DIRECTORY.isEmpty() && TestMobProjectileLock.casterEnabled(n);
    }

    public static void note(SFGUID sFGUID, int n, int n2, SFGUID sFGUID2, float f) {
        if (sFGUID == null || n2 <= 0 || sFGUID2 == null || !(f > 0.0f) || !(f < 10.0f)) {
            return;
        }
        Path path = TestMobProjectileLock.path(sFGUID);
        Path path2 = path.resolveSibling(path.getFileName() + ".tmp");
        try {
            Files.write(path2, (n + " " + n2 + " " + sFGUID2.getGUID() + " " + f * 0.55f + " " + System.currentTimeMillis()).getBytes(StandardCharsets.US_ASCII), new OpenOption[0]);
            Files.move(path2, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        }
        catch (IOException iOException) {
            TestMobProjectileLock.trace("could not hand off target: " + iOException.getClass().getSimpleName());
        }
    }

    public static synchronized boolean bind(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        if (DIRECTORY.isEmpty() || sFGUID == null || sFGUID2 == null || n2 <= 0) {
            return false;
        }
        Path path = TestMobProjectileLock.path(sFGUID2);
        try {
            String[] stringArray = new String(Files.readAllBytes(path), StandardCharsets.US_ASCII).split(" ");
            if (stringArray.length != 5 || Integer.parseInt(stringArray[0]) != n || Integer.parseInt(stringArray[1]) != n2) {
                TestMobProjectileLock.trace("cast did not match: " + sFGUID2 + " skill " + n + " session " + n2);
                return false;
            }
            long l = Long.parseLong(stringArray[4]);
            long l2 = System.currentTimeMillis() - l;
            float f = Float.parseFloat(stringArray[3]);
            if (l2 < 0L || l2 > 1500L || !(f > 0.0f) || !(f < 5.5f)) {
                TestMobProjectileLock.trace("stale or invalid cast " + sFGUID2 + " session " + n2 + " age " + l2 + " ms");
                return false;
            }
            incoming.values().removeIf(lock -> lock.time < l - 1500L);
            if (incoming.size() >= 128) {
                return false;
            }
            incoming.put(sFGUID, new Lock(new SFGUID(Long.parseLong(stringArray[2])), f, l));
            TestMobProjectileLock.trace("bound " + sFGUID + " session " + n2 + " after " + l2 + " ms");
            return true;
        }
        catch (NoSuchFileException noSuchFileException) {
            return false;
        }
        catch (IOException | IllegalArgumentException exception) {
            TestMobProjectileLock.trace("invalid target handoff: " + exception.getClass().getSimpleName());
            return false;
        }
    }

    private static SensorService.Obj target(SensorService sensorService, SFGUID sFGUID) {
        SensorService.Obj obj = sensorService.objectByEngineOrOwner(sFGUID);
        if (obj == null || obj.remoteReplica) {
            obj = sensorService.objectByEngineOrOwner(new SFGUID(NativeServices.OWN_NODE, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()));
        }
        return obj == null || obj.remoteReplica ? null : obj;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static SFVector3 launchDirection(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        SFVector3 sFVector32;
        SFVector3 sFVector33;
        SFVector3 sFVector34;
        Lock lock = TestMobProjectileLock.take(sFGUID);
        NativeServices nativeServices = NativeServices.instance();
        if (lock == null || nativeServices == null || sFVector3 == null) {
            return null;
        }
        long l = System.nanoTime();
        SensorService sensorService = nativeServices.sensors;
        synchronized (sensorService) {
            SensorService.Obj obj = TestMobProjectileLock.target(nativeServices.sensors, lock.target);
            if (obj == null) {
                return null;
            }
            sFVector34 = TestMobProjectileLock.forwardVelocity(obj, l);
            sFVector33 = new SFVector3(obj.x, obj.y + lock.center, obj.z);
            sFVector32 = TestMobProjectileLock.launchDirection(sFVector3, sFVector33, sFVector34.x, sFVector34.z, f);
        }
        TestMobProjectileLock.traceLead(sFGUID, sFVector33, sFVector34, sFVector32);
        return sFVector32;
    }

    static SFVector3 forwardVelocity(SensorService.Obj obj, long l) {
        long l2 = obj.motionEndNs - obj.motionStartNs;
        long l3 = l - obj.motionEndNs;
        if (l2 <= 0L || l2 > 150000000L || l3 < 0L || l3 > 100000000L) {
            return new SFVector3();
        }
        float f = -1.0E9f / (float)l2;
        return new SFVector3(obj.motionX * f, 0.0f, obj.motionZ * f);
    }

    static SFVector3 launchDirection(SFVector3 sFVector3, SFVector3 sFVector32, float f, float f2, float f3) {
        SFVector3 sFVector33 = SFVector3.subtract((SFVector3)sFVector32, (SFVector3)sFVector3);
        float f4 = sFVector33.length();
        if (!(f4 > 0.01f) || !(f4 <= 300.0f)) {
            return null;
        }
        float f5 = f * f + f2 * f2;
        if (f3 > 0.0f && f5 <= 144.0f && f3 * f3 > f5) {
            float f6 = f3 * f3 - f5;
            float f7 = sFVector33.x * f + sFVector33.z * f2;
            float f8 = (f7 + (float)Math.sqrt(f7 * f7 + f6 * f4 * f4)) / f6;
            float f9 = Math.min(5.0f, f8 + 0.025f);
            sFVector33.x += f * f9;
            sFVector33.z += f2 * f9;
        }
        sFVector33.normalize();
        return sFVector33;
    }

    static synchronized Lock take(SFGUID sFGUID) {
        return DIRECTORY.isEmpty() ? null : incoming.remove(sFGUID);
    }

    static synchronized void trace(String string) {
        if (traces++ < 36) {
            NativeServices.log("test mob projectile aim: " + string);
        }
    }

    private static synchronized void traceLead(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector33 != null && leadTraces++ < 24) {
            NativeServices.log("test mob projectile lead: " + sFGUID + " target=" + sFVector3 + " forwardVelocity=" + sFVector32 + " launch=" + sFVector33);
        }
    }

    private TestMobProjectileLock() {
    }

    static final class Lock {
        final SFGUID target;
        final float center;
        final long time;

        Lock(SFGUID sFGUID, float f, long l) {
            this.target = sFGUID;
            this.center = f;
            this.time = l;
        }
    }
}

