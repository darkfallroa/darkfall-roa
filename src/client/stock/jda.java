// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;

class jda
implements ndq {
    final /* synthetic */ jcy atkl;

    jda(jcy jcy2) {
        this.atkl = jcy2;
    }

    public void abc(SFPoint sFPoint) {
        List list = this.atkl.atkf.nsw();
        jcu jcu2 = (jcu)list.get(sFPoint.X);
        list.set(sFPoint.X, (jcu)list.get(sFPoint.Y));
        list.set(sFPoint.Y, jcu2);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.abc((SFPoint)object);
    }
}

