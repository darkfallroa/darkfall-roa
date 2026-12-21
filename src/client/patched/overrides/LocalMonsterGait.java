// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public final class LocalMonsterGait {
    private static final asd[] NO_CHANGE = new asd[0];
    private static final WeakHashMap<SFAnimatedMeshObjectClient, LocalMonsterGait> poses = new WeakHashMap();
    private static int observedTransitions;
    private static int observedSamples;
    private static final boolean TRACE;
    private static final WeakHashMap<SFAnimatedMeshObjectClient, Double> nextSample;
    private int step;
    private int x;
    private int z;
    private int animation = -1;
    private int idle = -1;
    private double lastMotion;
    private double lastReceipt;
    private boolean stopped;

    LocalMonsterGait(nip nip2, double d) {
        this.step = nip2.btmc;
        this.x = nip2.btme;
        this.z = nip2.btmg;
        this.lastReceipt = d;
        this.stopped = nip2.btmd;
        this.lastMotion = this.stopped ? Double.NEGATIVE_INFINITY : d;
    }

    public static void pose(cji cji2, nip nip2) {
        if (nip2.cjwu || cji2.wxd() != null || cji2.MessageDelegator == null) {
            return;
        }
        LocalMonsterGait localMonsterGait = poses.get(cji2);
        if (localMonsterGait == null && !LocalMonsterGait.tracks(cji2.gat(), cji2.gba())) {
            return;
        }
        double d = cji2.MessageDelegator.fcs().TotalTime;
        if (localMonsterGait == null) {
            poses.put((SFAnimatedMeshObjectClient)cji2, new LocalMonsterGait(nip2, d));
        } else {
            localMonsterGait.accept(nip2, d);
        }
    }

    static boolean tracks(SFMeshObjectConstants.MeshTypes meshTypes, int n) {
        if (meshTypes == SFMeshObjectConstants.MeshTypes.MESH_FOR_GROUNDED_MONSTER) {
            return true;
        }
        if (meshTypes == SFMeshObjectConstants.MeshTypes.MESH_FOR_MOUNT) {
            return n == 879900;
        }
        return meshTypes == SFMeshObjectConstants.MeshTypes.MESH_FOR_PLAYER && n > 0 && "GroundedMonsterStateManager.xml".equalsIgnoreCase(SFResourceConstants.bsh((int)n));
    }

    void accept(nip nip2, double d) {
        if (nip2.btmc - this.step <= 0) {
            return;
        }
        boolean bl = this.stopped;
        this.step = nip2.btmc;
        this.stopped = nip2.btmd;
        this.lastReceipt = d;
        if (this.stopped) {
            this.lastMotion = Double.NEGATIVE_INFINITY;
        }
        if (Math.abs((long)nip2.btme - (long)this.x) >= 655L || Math.abs((long)nip2.btmg - (long)this.z) >= 655L) {
            this.x = nip2.btme;
            this.z = nip2.btmg;
            if (!this.stopped) {
                this.lastMotion = d;
            }
        }
        if (bl && !this.stopped) {
            this.lastMotion = d;
        }
    }

    public static asd[] animation(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, neg neg2, nni nni2, int n, double d) {
        nnh nnh2;
        if (neg2 == null || nni2 == null) {
            return NO_CHANGE;
        }
        LocalMonsterGait localMonsterGait = poses.get(sFAnimatedMeshObjectClient);
        if (TRACE && observedSamples < 360 && sFAnimatedMeshObjectClient instanceof cji && sFAnimatedMeshObjectClient.getGUID() != null && sFAnimatedMeshObjectClient.getGUID().getObjectSpaceGUID() >= 1100000 && sFAnimatedMeshObjectClient.getGUID().getObjectSpaceGUID() < 1200000 && d >= nextSample.getOrDefault(sFAnimatedMeshObjectClient, 0.0)) {
            nextSample.put(sFAnimatedMeshObjectClient, d + 0.4);
            ++observedSamples;
            nnh2 = neg2.booy;
            System.out.println("Ground gait trace " + String.valueOf(sFAnimatedMeshObjectClient.getGUID()) + " resource=" + sFAnimatedMeshObjectClient.gba() + " mesh=" + String.valueOf(sFAnimatedMeshObjectClient.gat()) + " at=" + d + " fallback=" + (n & 0xFFFF) + (String)(localMonsterGait == null ? " untracked" : " step=" + localMonsterGait.step + " stop=" + localMonsterGait.stopped + " receiptAge=" + (d - localMonsterGait.lastReceipt) + " motionAge=" + (d - localMonsterGait.lastMotion) + " XZ=" + localMonsterGait.x + "," + localMonsterGait.z) + " state=" + (String)(nnh2 == null ? "-" : nnh2.soi() + ":" + nnh2.getSetName() + ":" + nnh2.isLooping() + ":" + nnh2.soj()));
        }
        if (localMonsterGait == null) {
            return NO_CHANGE;
        }
        nnh2 = localMonsterGait.resolve(neg2.booy, nni2, n, d);
        if (((asd[])nnh2).length > 0 && observedTransitions++ < 12) {
            System.out.println("Ground monster gait " + String.valueOf(sFAnimatedMeshObjectClient.getGUID()) + ": " + neg2.booy.soi() + " -> " + nnh2[0].glg);
        }
        return nnh2;
    }

    asd[] resolve(nnh nnh2, nni nni2, int n, double d) {
        if (nnh2 == null || d < this.lastReceipt) {
            return NO_CHANGE;
        }
        int n2 = nnh2.soi() & 0xFFFF;
        if (this.stopped || d - this.lastMotion >= 0.3) {
            if (!LocalMonsterGait.locomotion(nnh2)) {
                if (n2 != this.idle) {
                    this.clear();
                }
                return NO_CHANGE;
            }
            nnh nnh3 = nni2.dzd(n & 0xFFFF);
            if (!LocalMonsterGait.idle(nnh3)) {
                nnh3 = nni2.dzd(3);
            }
            if (!LocalMonsterGait.idle(nnh3)) {
                return NO_CHANGE;
            }
            this.animation = n2;
            this.idle = nnh3.soi() & 0xFFFF;
            return LocalMonsterGait.start(this.idle);
        }
        if (this.animation < 0) {
            return NO_CHANGE;
        }
        int n3 = this.animation;
        boolean bl = n2 == this.idle;
        this.clear();
        return bl ? LocalMonsterGait.start(n3) : NO_CHANGE;
    }

    private void clear() {
        this.idle = -1;
        this.animation = -1;
    }

    static boolean locomotion(nnh nnh2) {
        if (!nnh2.isLooping() || nnh2.soj()) {
            return false;
        }
        String string = nnh2.getSetName();
        String string2 = nnk.dzk(nnh2.soi());
        return LocalMonsterGait.gaitName(string) || LocalMonsterGait.gaitName(string2);
    }

    private static boolean gaitName(String string) {
        if (string == null) {
            return false;
        }
        return LocalMonsterGait.gaitWord(string = string.toLowerCase(Locale.ROOT), "walk") || LocalMonsterGait.gaitWord(string, "run") || LocalMonsterGait.gaitWord(string, "strafe");
    }

    private static boolean gaitWord(String string, String string2) {
        return string.equals(string2) || string.endsWith("_" + string2) || string.startsWith(string2 + "_") || string.contains("_" + string2 + "_");
    }

    private static boolean idle(nnh nnh2) {
        return nnh2 != null && nnh2.isLooping() && !nnh2.soj() && !nnh2.som() && nnh2.getSetName() != null && (nnh2.getSetName().equals("idle") || nnh2.getSetName().endsWith("_idle"));
    }

    private static asd[] start(int n) {
        asd asd2 = new asd();
        asd2.glg = n;
        return new asd[]{asd2};
    }

    static {
        TRACE = "1".equals(System.getenv("ROA_TEST_MOB_GAIT_TRACE"));
        nextSample = new WeakHashMap();
    }
}

