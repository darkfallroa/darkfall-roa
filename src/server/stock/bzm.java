// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.util.SFGUID;

public class bzm
implements Comparable {
    public static final SFGUID dqQ = new SFGUID(666L);
    private static final double dqR = 0.25;
    private static final double dqS = 0.05;
    private String dqT;
    private double dqU;
    private Object dqV;
    private final SFAIInternalMessage$SFAIInternalMessageTypes dqW;
    private final SFGUID dqX;
    private final SFGUID dqY;

    public bzm(SFGUID sFGUID, SFGUID sFGUID2, SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessageTypes) {
        assert (sFGUID2 != null) : "Cannot send a message to a null receiver";
        this.dqY = sFGUID;
        this.dqX = sFGUID2;
        this.dqW = sFAIInternalMessageTypes;
    }

    public int a(bzm bzm2) {
        assert (bzm2 != null) : "Cannot compare nulls";
        if (this.equals(bzm2)) {
            return 0;
        }
        return (int)Math.signum(this.dqU - bzm2.dqU);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            assert (false) : "Apples and Oranges";
            return false;
        }
        if (Math.abs(this.dqU - ((bzm)object).dqU) >= 0.25) {
            return false;
        }
        if (this.dqW == null ? ((bzm)object).dqW != null : !this.dqW.equals((Object)((bzm)object).dqW)) {
            return false;
        }
        if (this.dqX == null ? ((bzm)object).dqX != null : !this.dqX.equals(((bzm)object).dqX)) {
            return false;
        }
        return !(this.dqY == null ? ((bzm)object).dqY != null : !this.dqY.equals(((bzm)object).dqY));
    }

    public String ZR() {
        return this.dqT == null ? "Future Message" : this.dqT;
    }

    public double ZS() {
        return this.dqU;
    }

    public Object ZT() {
        return this.dqV;
    }

    public SFAIInternalMessage$SFAIInternalMessageTypes ZU() {
        return this.dqW;
    }

    public SFGUID ZV() {
        return this.dqX;
    }

    public SFGUID ZW() {
        return this.dqY;
    }

    public int hashCode() {
        int n2 = 1;
        long l2 = Double.doubleToLongBits(this.dqU);
        n2 = 31 * n2 + (int)(l2 ^ l2 >>> 32);
        n2 = 31 * n2 + (this.dqW == null ? 0 : this.dqW.hashCode());
        n2 = 31 * n2 + (this.dqX == null ? 0 : this.dqX.hashCode());
        n2 = 31 * n2 + (this.dqY == null ? 0 : this.dqY.hashCode());
        return n2;
    }

    public void eU(String string) {
        this.dqT = string;
    }

    public void Q(double d2) {
        this.dqU = d2 + hpf.f(-0.05, 0.05);
    }

    public void D(Object object) {
        this.dqV = object;
    }

    public String toString() {
        return null;
    }
}

