// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.CallSite;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

public final class ProgressionRequirements {
    public static boolean met(String string, ToDoubleFunction<String> toDoubleFunction, ToDoubleFunction<String> toDoubleFunction2) {
        if (string.isEmpty()) {
            return true;
        }
        ArrayDeque<Boolean> arrayDeque = new ArrayDeque<Boolean>();
        for (String string2 : string.split(";")) {
            boolean bl;
            String[] stringArray = string2.split(",", -1);
            if (stringArray[0].equals("S") || stringArray[0].equals("T")) {
                String string3 = ProgressionRequirements.decode(stringArray[1]);
                double d = Double.parseDouble(stringArray[2]);
                arrayDeque.push((stringArray[0].equals("S") ? toDoubleFunction : toDoubleFunction2).applyAsDouble(string3) + 1.0E-4 >= d);
                continue;
            }
            boolean bl2 = bl = stringArray[0].equals("A");
            int n = Integer.parseInt(stringArray[1]);
            if (!bl && !stringArray[0].equals("O") || n < 1 || arrayDeque.size() < n) {
                throw new IllegalArgumentException("Invalid training rule");
            }
            for (int i = 0; i < n; ++i) {
                boolean bl3 = (Boolean)arrayDeque.pop();
                bl2 = bl ? bl2 && bl3 : bl2 || bl3;
            }
            arrayDeque.push(bl2);
        }
        if (arrayDeque.size() != 1) {
            throw new IllegalArgumentException("Invalid training rule");
        }
        return (Boolean)arrayDeque.pop();
    }

    public static String describe(String string2) {
        return ProgressionRequirements.describe(string2, string -> string.replaceFirst("^s_", ""));
    }

    public static String describe(String string, Function<String, String> function) {
        if (string.isEmpty()) {
            return "No school or weapon prerequisites";
        }
        ArrayDeque<CallSite> arrayDeque = new ArrayDeque<CallSite>();
        for (String string2 : string.split(";")) {
            String[] stringArray = string2.split(",", -1);
            if (stringArray[0].equals("S") || stringArray[0].equals("T")) {
                arrayDeque.push((CallSite)((Object)(function.apply(ProgressionRequirements.decode(stringArray[1])) + " " + ProgressionRequirements.format(Double.parseDouble(stringArray[2])))));
                continue;
            }
            int n = Integer.parseInt(stringArray[1]);
            CharSequence[] charSequenceArray = new String[n];
            for (int i = n - 1; i >= 0; --i) {
                charSequenceArray[i] = (String)arrayDeque.pop();
            }
            arrayDeque.push((CallSite)((Object)("(" + String.join((CharSequence)(stringArray[0].equals("A") ? " and " : " or "), charSequenceArray) + ")")));
        }
        return (String)arrayDeque.pop();
    }

    private static String format(double d) {
        return d == (double)((long)d) ? Long.toString((long)d) : Double.toString(d);
    }

    private static String decode(String string) {
        return new String(Base64.getUrlDecoder().decode(string), StandardCharsets.UTF_8);
    }

    private ProgressionRequirements() {
    }
}

