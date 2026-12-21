// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.regex.Pattern;

public class ate
extends lce {
    @Override
    public boolean a(Object object, String string) {
        if (object == null) {
            return false;
        }
        return Pattern.compile(string.toLowerCase()).matcher(object.toString().toLowerCase()).matches();
    }
}

