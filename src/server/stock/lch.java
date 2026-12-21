// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lch
implements Runnable {
    final /* synthetic */ jhk lFV;

    lch(jhk jhk2) {
        this.lFV = jhk2;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1500L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        while (!jhk.b(this.lFV).LI().bYe()) {
        }
        jhk.a(this.lFV, arc.aQT);
        hng hng2 = (hng)jhk.e(this.lFV).a(12809, jhk.c(this.lFV), jhk.d(this.lFV));
        hng2.SkillType = arc.aQT;
        hng2.iqZ = 3;
        jhk.f(this.lFV).w(hng2);
        jhk.a(this.lFV, null);
    }
}

