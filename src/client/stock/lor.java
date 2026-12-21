// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.input.SFInputDeviceObject;
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.util.SFGUID;

public class lor
extends SFDeviceDirectInput {
    private final Map bedr = new HashMap();
    public final Map beds = Collections.unmodifiableMap(this.bedr);

    public lor(lpe lpe2, SFGUID sFGUID, ndf ndf2, String string, String string2, String string3, short s, short s2, int n, SFInputDeviceObject[] sFInputDeviceObjectArray) {
        super(lpe2, sFGUID, ndf2, string, string2, string3, s, s2, n, sFInputDeviceObjectArray);
        assert (string != null);
        Collection collection = nle.aaa(this.bedh, lpa.class);
        for (lpa lpa2 : collection) {
            this.bedr.put(new Integer(lpa2.befd), lpa2);
        }
    }
}

