// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.input.SFInputDeviceObject;
import spenefett.util.SFGUID;

public class ljw
extends fsu {
    private final Map llT = new HashMap();
    public final Map llU = Collections.unmodifiableMap(this.llT);

    public ljw(asp asp2, SFGUID sFGUID, aps aps2, String string, String string2, String string3, short s2, short s3, int n2, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(asp2, sFGUID, aps2, string, string2, string3, s2, s3, n2, sFInputDeviceObjectArray);
        assert (string != null);
        Collection collection = eoq.a(this.gRm, ox.class);
        for (ox ox2 : collection) {
            this.llT.put(new Integer(ox2.lb), ox2);
        }
    }
}

