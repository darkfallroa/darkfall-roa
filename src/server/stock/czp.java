// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class czp
extends Thread {
    final /* synthetic */ jnt eiM;

    czp(jnt jnt2) {
        this.eiM = jnt2;
    }

    @Override
    public void run() {
        while (jnt.a(this.eiM)) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (jnt.b(this.eiM) == null) continue;
            jnt.d(this.eiM).ad(jnt.c(this.eiM).kD());
            jnt.e(this.eiM).ad(jnt.c(this.eiM).getRotation());
        }
    }
}

