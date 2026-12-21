// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFGUID;

public class dmb
extends dly {
    private List xno = ner.rzj();

    public final List iyn() {
        return this.xno;
    }

    public final dog[] iyo() {
        if (this.xno.isEmpty()) {
            return null;
        }
        dog[] dogArray = new dog[this.xno.size()];
        dogArray = this.xno.toArray(dogArray);
        return dogArray;
    }

    @Override
    public final void aae(dog dog2) {
        assert (dog2 != null);
        if (!this.xno.contains(dog2)) {
            this.xno.add(dog2);
        }
    }

    @Override
    public final boolean iym() {
        assert (!this.xno.isEmpty());
        for (dog dog2 : this.xno) {
            if (dog2.xua) continue;
            return false;
        }
        return true;
    }

    public final boolean bbv(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (dog dog2 : this.xno) {
            if (!dog2.dho.equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    @Override
    public final dog bbs(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (dog dog2 : this.xno) {
            if (!dog2.dho.equals(sFGUID)) continue;
            return dog2;
        }
        return null;
    }

    @Override
    public final void bbt(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (dog dog2 : this.xno) {
            if (!dog2.dho.equals(sFGUID)) continue;
            dog2.xua = true;
            return;
        }
    }

    @Override
    public final void bbu(SFGUID sFGUID) {
        assert (sFGUID != null);
        Iterator iterator = this.xno.iterator();
        while (iterator.hasNext()) {
            dog dog2 = (dog)iterator.next();
            if (!dog2.dho.equals(sFGUID)) continue;
            iterator.remove();
            return;
        }
    }
}

