// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;

class jam
implements aps {
    final /* synthetic */ grc jtA;

    jam(grc grc2) {
        this.jtA = grc2;
    }

    public final void a(ami ami2) {
        grc.a(this.jtA, ami2);
        switch (ami2.aIJ) {
            case 256: 
            case 260: {
                int n2 = ami2.WParam;
                int n3 = ami2.LParam & 0xFFFF;
                boolean bl2 = (ami2.LParam & 0x40000000) != 0;
                grc.a(this.jtA, n2, true);
                Set set = EnumSet.copyOf(grc.d(this.jtA));
                set.removeAll(SFKeyModifier.SetOfLeftAndRightOnes);
                set = Collections.unmodifiableSet(set);
                for (int i2 = 0; i2 < n3; ++i2) {
                    this.jtA.c(n2, bl2, set);
                    bl2 = true;
                }
                break;
            }
            case 257: 
            case 261: {
                int n4 = ami2.WParam;
                grc.a(this.jtA, n4, false);
                this.jtA.zS(n4);
                break;
            }
            case 258: {
                char c2 = (char)ami2.WParam;
                int n5 = ami2.LParam & 0xFFFF;
                for (int i3 = 0; i3 < n5; ++i3) {
                    this.jtA.f(c2);
                }
                break;
            }
            case 512: {
                this.EH(ami2.LParam);
                break;
            }
            case 513: {
                this.EH(ami2.LParam);
                this.jtA.lr(false);
                break;
            }
            case 514: {
                this.EH(ami2.LParam);
                this.jtA.aGl();
                break;
            }
            case 515: {
                this.EH(ami2.LParam);
                this.jtA.lr(true);
                break;
            }
            case 522: {
                this.EH(ami2.LParam);
                int n6 = ami2.WParam >> 16;
                if ((n6 /= 120) == 0) break;
                this.jtA.zR(n6);
                break;
            }
        }
        grc.a(this.jtA, null);
    }

    private void EH(int n2) {
        short s2 = (short)(n2 & 0xFFFF);
        int n3 = n2 >> 16;
        if (s2 == grc.e(this.jtA) && n3 == grc.f(this.jtA)) {
            return;
        }
        grc.a(this.jtA, s2);
        grc.b(this.jtA, n3);
        this.jtA.C(new SFPoint(s2, n3));
    }
}

