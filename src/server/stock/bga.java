// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class bga
extends esw {
    protected biq cpp = null;
    protected Map cpq = new EnumMap(SFObjectStateConstants$EventTypes.class);
    protected boolean[] aYJ = new boolean[6];
    protected int cpr = 0;
    private SFMovementSpeedInfo cps = null;
    protected iod cpt = null;
    public static boolean cpu = false;

    public bga() {
        this.cpp = new biq();
        this.cpp.c(this);
    }

    public final biq LC() {
        return this.cpp;
    }

    public final Map LD() {
        return this.cpq;
    }

    public final boolean[] LE() {
        return this.aYJ;
    }

    public void b(boolean[] blArray) {
        assert (this.aYJ != null);
        assert (blArray != null);
        if (this.isServerObject()) {
            // empty if block
        }
        int n2 = this.aYJ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.aYJ[i2] = blArray[i2];
        }
        if (this.isServerObject()) {
            // empty if block
        }
        if (this.pW() != null) {
            this.pW().bOy();
        }
    }

    public final int LF() {
        return this.cpr;
    }

    public void ph() {
    }

    public final float LG() {
        assert (!this.isServerObject());
        assert (this.pY() != null);
        assert (this.cps != null);
        float f2 = this.LL();
        if (f2 <= 0.0f) {
            dkh.c(5, "SFObjectStateManager", "computeMaxContactVelocity() MaxContactVelocity is invalid.");
            return 0.0f;
        }
        drx drx2 = (drx)this.pY();
        if (drx2.atx()) {
            f2 = 1.5f;
            if (drx2.bbg()) {
                f2 = lgv.b((dll)drx2, f2);
            }
        }
        return f2;
    }

    public void b(bga bga2) {
        for (List list : this.cpq.values()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                evq evq2 = (evq)list.get(i2);
                bga2.a(evq2.aIW());
            }
        }
        this.cpp.a(bga2.LC());
    }

    public abstract jcn pW();

    public final float LH() {
        assert (!this.isServerObject());
        assert (this.cpt != null);
        return this.cpt.LH();
    }

    public final keb LI() {
        return this.cpp.LI();
    }

    public abstract gcu pY();

    public azt pg() {
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cpr = 0;
        int n2 = this.pY().br();
        if (hsj.bvJ().isDescendant(n2, lft.kYe)) {
            return;
        }
        if (!this.isServerObject()) {
            this.cps = lji.KU(n2);
            if (this.cps == null) {
                dkh.c(5, "SFObjectStateManager", "initialize() No movementspeedinfo defined for resource '" + this.pY().getResourceName() + "'");
                this.cps = this.LK();
            }
        }
    }

    public final boolean pU() {
        assert (!this.isServerObject());
        assert (this.cpt != null);
        return this.cpt.pU();
    }

    public boolean LJ() {
        if (this.cpt != null) {
            assert (!this.isServerObject());
            return this.cpt.LJ();
        }
        return false;
    }

    public abstract boolean isServerObject();

    public void jg() {
        if (!this.isServerObject()) {
            assert (this.cpt != null);
            this.cpt.jg();
        }
    }

    public abstract void a(keb var1, boolean var2);

    public final void a(keb keb2) {
        if (keb2 == null) {
            return;
        }
        this.cpp.a(keb2, this.isServerObject(), false);
    }

    public void c(azt azt2) {
        assert (!this.isServerObject());
    }

    public void pi() {
        this.cpp.LI().setDefaultValues();
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + ": ServerObject=" + this.isServerObject();
    }

    private SFMovementSpeedInfo LK() {
        SFMovementSpeedInfo sFMovementSpeedInfo = new SFMovementSpeedInfo();
        sFMovementSpeedInfo.ContactVelocityClimbing = 2.0f;
        sFMovementSpeedInfo.ContactVelocityCrouchWalk = 1.5f;
        sFMovementSpeedInfo.ContactVelocityWalk = 1.75f;
        sFMovementSpeedInfo.ContactVelocityRun = 3.5f;
        sFMovementSpeedInfo.ContactVelocityRunStrafe = 2.6f;
        sFMovementSpeedInfo.ContactVelocitySprint = 6.0f;
        sFMovementSpeedInfo.ContactVelocitySwim = 2.0f;
        sFMovementSpeedInfo.ContactVelocitySwimFast = 4.0f;
        return sFMovementSpeedInfo;
    }

    private float LL() {
        assert (!this.isServerObject());
        assert (this.cps != null);
        keb keb2 = this.LI();
        switch (keb2.aYH()) {
            case 1: {
                return 10.0f;
            }
            case 2: {
                return this.cps.ContactVelocityClimbing;
            }
            case 3: {
                float f2 = this.cps.ContactVelocityCrouchWalk;
                if (this.pY() instanceof dll) {
                    f2 = lgv.a((dll)this.pY(), f2);
                }
                return f2;
            }
            case 4: {
                if (this.pY() instanceof ber && this.pY() != null) {
                    return arc.fs(((ber)this.pY()).br());
                }
                return 7.5f;
            }
            case 5: {
                return 1.75f;
            }
            case 6: {
                switch (keb2.aYG()) {
                    case 1: {
                        return this.cps.ContactVelocityRun;
                    }
                    case 2: {
                        return this.cps.ContactVelocityWalk;
                    }
                    case 3: {
                        float f3 = 0.0f;
                        f3 = this.aYJ[2] || this.aYJ[3] ? this.cps.ContactVelocityRunStrafe : this.cps.ContactVelocityRun;
                        if (this.pY() instanceof dll) {
                            f3 = lgv.a((knc)((dll)this.pY()), f3);
                        }
                        return f3;
                    }
                    case 4: {
                        if (cpu) {
                            return 25.0f;
                        }
                        return this.cps.ContactVelocitySprint;
                    }
                }
                dkh.c(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled movementmode found: '" + keb2.bXP() + "'");
                return 0.0f;
            }
            case 7: {
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return this.cps.ContactVelocitySwim;
                    }
                    case 4: {
                        if (cpu) {
                            return 60.0f;
                        }
                        return this.cps.ContactVelocitySwimFast;
                    }
                }
                dkh.c(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled movementmode while swimming found: '" + keb2.bXP() + "'");
                return 0.0f;
            }
        }
        dkh.c(5, "SFObjectStateManager", "getMaxContactVelocity() Unhandled posturemode provided: '" + keb2.bXQ() + "'");
        assert (false);
        return 0.0f;
    }

    public final void c(boolean[] blArray) {
        if (this.aYJ == null) {
            return;
        }
        boolean bl2 = false;
        int n2 = blArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!blArray[i2]) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        assert (this.aYJ.length == blArray.length);
        this.b(blArray);
    }

    public final void a(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        if (sFObjectStateConstants$EventTypes == null) {
            return;
        }
        this.b(sFObjectStateConstants$EventTypes);
    }

    public void b(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
    }

    public final void a(evq evq2) {
        if (evq2 == null) {
            return;
        }
        List list = (List)this.cpq.get((Object)evq2.aIT());
        if (list == null) {
            list = kvs.Il(5);
            this.cpq.put(evq2.aIT(), list);
        }
        if (list.contains(evq2)) {
            return;
        }
        list.add(evq2);
    }

    protected final void b(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        if (sFObjectStateConstants$EventTypes == null) {
            dkh.c(5, "SFObjectStateManager", "handleEventOccured() EventType is null.");
            return;
        }
        List list = (List)this.cpq.get((Object)sFObjectStateConstants$EventTypes);
        if (list == null) {
            return;
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            evq evq2 = (evq)list.get(i2);
            if (!evq2.a(this)) continue;
            oh[] ohArray = evq2.aIV();
            int n3 = ohArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                this.cpp.M(ohArray[i3].ll(), ohArray[i3].lm());
            }
        }
    }

    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            default: 
        }
    }

    protected abstract void c(int var1, String var2, String var3);

    protected final String d(boolean[] blArray) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        int n2 = this.aYJ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(blArray[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected final void hx(int n2) {
        SFGUID sFGUID = ((drx)this.pY()).atT().cjD();
        kog kog2 = (kog)this.MessageDelegator.a(6403, this.GUID, sFGUID);
        kog2.brT = n2;
        this.MessageDelegator.w(kog2);
    }

    public void hy(int n2) {
    }

    public void hz(int n2) {
    }

    public void a(int n2, boolean[] blArray) {
    }

    public void bz(int n2) {
    }

    public void a(cyu cyu2, float f2) {
        assert (!this.isServerObject());
    }

    public void b(cyu cyu2) {
        assert (!this.isServerObject());
    }

    protected void LM() {
    }
}

