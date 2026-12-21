// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class cln {
    Map dJm = new HashMap();
    exv MessageDelegator = null;
    SFGUID Lq;

    public cln(exv exv2, SFGUID sFGUID) {
        this.MessageDelegator = exv2;
        this.Lq = sFGUID;
    }

    public boolean d(SFResponseBase sFResponseBase) {
        jod jod2 = (jod)this.dJm.get(sFResponseBase.gJ());
        if (jod2 == null) {
            return false;
        }
        jod2.jML.a(sFResponseBase, jod2.gng);
        return true;
    }

    public void a(jad jad2) {
        this.a(jad2, null, null);
    }

    public void a(jad jad2, zs zs2, Object object) {
        if (zs2 != null) {
            this.dJm.put(jad2.getGUID(), new jod(this, zs2, object));
        }
        jad2.i(this.Lq);
        this.MessageDelegator.a(jad2);
    }

    public void a(egv egv2) {
        egv2.i(this.Lq);
        this.MessageDelegator.a(egv2);
    }
}

