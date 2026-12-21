// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;

public class hwz
implements djv {
    private static final xr bK = xr.Xf;
    private final bcs Ud;
    private final Map iDI = new HashMap();
    private final hcz iDJ = new koa(this);
    private boolean bO;

    public hwz(bcs bcs2) {
        this.Ud = bcs2;
        this.bO = true;
        this.d(true);
    }

    public void dispose() {
        assert (this.bO);
        for (hsc hsc2 : this.iDI.values()) {
            hsc2.dispose();
        }
        this.iDI.clear();
        this.d(false);
        this.bO = false;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        assert (kax.bz(sFPersistence));
        return false;
    }

    private void d(boolean bl2) {
        this.Ud.cN().aHS.bU().a(bl2, this.iDJ);
    }

    private void byw() {
        Object object;
        lni[] lniArray = this.Ud.cN().aHS.bV();
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < lniArray.length; ++i2) {
            Iterator<Object> iterator = lniArray[i2];
            SFGUID sFGUID = ((lni)((Object)iterator)).abu;
            if (sFGUID == null) continue;
            hashMap.put(sFGUID, iterator);
        }
        LinkedList<SFGUID> linkedList = new LinkedList<SFGUID>();
        for (SFGUID sFGUID : this.iDI.keySet()) {
            if (hashMap.containsKey(sFGUID)) continue;
            linkedList.add(sFGUID);
        }
        for (SFGUID sFGUID : linkedList) {
            object = (hsc)this.iDI.get(sFGUID);
            ((hsc)object).dispose();
            this.iDI.remove(sFGUID);
        }
        for (SFGUID sFGUID : hashMap.keySet()) {
            if (this.iDI.containsKey(sFGUID)) continue;
            object = (lni)hashMap.get(sFGUID);
            assert (((lni)object).abu == sFGUID);
            hsc hsc2 = this.a((lni)object);
            if (hsc2 == null) continue;
            this.iDI.put(sFGUID, hsc2);
        }
    }

    private hsc a(lni lni2) {
        if (lni2 instanceof aws) {
            return this.a((aws)lni2);
        }
        assert (false) : "unknown confirmation request: " + lni2;
        return null;
    }

    private hsc a(aws aws2) {
        int n2 = 0;
        if (aws2.bng.length == 0) {
            return null;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= aws2.bng.length) {
            n2 = aws2.bng.length - 1;
        }
        hbe[] hbeArray = new hbe[aws2.bng.length];
        for (int i2 = 0; i2 < hbeArray.length; ++i2) {
            hbeArray[i2] = new lns(aws2.bng[i2]);
        }
        return new vq(this.Ud, aws2.abu, n2, hbeArray, aws2.bni, aws2.Title == null ? new lns("Confirmation") : new lns(aws2.Title), aws2.Caption == null ? lns.loC : new lns(aws2.Caption));
    }

    static /* synthetic */ void a(hwz hwz2) {
        hwz2.byw();
    }
}

