// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class nep
implements ndu {
    public int X;
    public int Y;
    public int bopy;

    public nep(int n, int n2, int n3) {
        this.X = n;
        this.Y = n2;
        this.bopy = n3;
    }

    public final boolean ajo(int n, int n2) {
        return (n - this.X ^ 2) + (n2 - this.Y ^ 2) < (this.bopy ^ 2);
    }

    public final boolean acp(SFPoint sFPoint) {
        return (sFPoint.X - this.X ^ 2) + (sFPoint.Y - this.Y ^ 2) < (this.bopy ^ 2);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.X = sFPersistence.persist("X", this.X);
        this.Y = sFPersistence.persist("Y", this.Y);
        this.bopy = sFPersistence.persist("Radius", this.bopy);
        return sFPersistence.isReading();
    }
}

