// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

public class gzg
extends gxv {
    public int ipk;
    public int akdz;
    public niq akea;

    public asq lpm() {
        asp asp2 = new asp();
        asp2.dhv = 5;
        asp2.gls = new nip(this.ipk, this.akea.btml, this.akea.btmm, this.akea.btmn, this.akea.btmo, this.akea.btmp, this.akea.btmq, this.akea.btmr, this.akea.bnfw);
        asp2.gls.cjwu = gzg.acz(this.akdz, SFDarkfallConfig.saf());
        return asp2;
    }

    public static boolean acz(int n, boolean bl) {
        if (bl) {
            return n >= 0 && (n & 0x100) != 0;
        }
        return n == 1;
    }

    @Override
    public String toString() {
        return "SFSystemSubscriptionPositionUpdateMessage [ResourceType=" + this.akdz + ", PhysicsStepNumber=" + this.ipk + " Update=" + String.valueOf(this.akea) + "]";
    }

    gzg() {
        super(11079);
    }
}

