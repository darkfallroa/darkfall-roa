// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import java.util.Properties;

public final class LocalActionBarLayout {
    public static final int LIMIT = 10;
    public static final int MIN_SIZE = 28;
    public static final int MAX_SIZE = 80;
    public final Row[] rows = new Row[10];
    public boolean locked = false;
    public boolean timers = true;
    public boolean bindings = true;
    public boolean nativeWeapon = false;
    public Boolean legacy;
    public int weaponX = -1;
    public int weaponY = -1;

    public LocalActionBarLayout() {
        for (int i = 0; i < 10; ++i) {
            this.rows[i] = new Row(i);
        }
    }

    public static int clamp(int n, int n2, int n3) {
        return Math.max(n2, Math.min(n3, n));
    }

    static boolean captureEvent(long l, long l2, boolean bl, boolean bl2) {
        return l >= l2 && (bl || bl2);
    }

    static int dragCoordinate(int n, int n2, int n3, int n4) {
        return LocalActionBarLayout.clamp(n + n2, 0, Math.max(0, n3 - n4));
    }

    static boolean headerHit(int n, int n2, int n3, boolean bl, boolean bl2) {
        return bl && !bl2 && n >= 0 && n < n3 && n2 >= 0 && n2 < 24;
    }

    static int labelSize(int n, int n2, boolean bl) {
        int n3;
        int n4 = bl ? 24 : Math.round((float)n * 0.9f);
        for (n3 = Math.min(n4, n - 6); n3 > 1 && n3 + Math.max(0, n2 - 1) * Math.max(1, n3 / 2) > n - 6; --n3) {
        }
        return n3;
    }

    static int sweepFrame(double d, double d2, double d3) {
        if (!Double.isFinite(d) || !Double.isFinite(d2) || !Double.isFinite(d3) || d2 <= d || d3 >= d2) {
            return -1;
        }
        return LocalActionBarLayout.clamp((int)Math.floor((d3 - d) / (d2 - d) * 255.0), 0, 254);
    }

    public static Box[] boxes(Row row) {
        row.normalize();
        Box[] boxArray = new Box[row.count];
        int n = 24;
        for (int i = 0; i < row.count; i += row.columns) {
            int n2 = 4;
            int n3 = 0;
            for (int j = i; j < Math.min(row.count, i + row.columns); ++j) {
                int n4 = row.size(j);
                boxArray[j] = new Box(n2 + row.dx[j], n + row.dy[j], n4);
                n2 += n4 + row.gap;
                n3 = Math.max(n3, n4 + row.dy[j]);
            }
            n += n3 + row.gap;
        }
        return boxArray;
    }

    static int integer(Properties properties, String string, int n) {
        try {
            return Integer.parseInt(properties.getProperty(string));
        }
        catch (RuntimeException runtimeException) {
            return n;
        }
    }

    public static LocalActionBarLayout read(Properties properties) {
        LocalActionBarLayout localActionBarLayout = new LocalActionBarLayout();
        localActionBarLayout.locked = Boolean.parseBoolean(properties.getProperty("locked", "false"));
        localActionBarLayout.timers = Boolean.parseBoolean(properties.getProperty("timers", "true"));
        localActionBarLayout.bindings = Boolean.parseBoolean(properties.getProperty("bindings", "true"));
        localActionBarLayout.weaponX = LocalActionBarLayout.clamp(LocalActionBarLayout.integer(properties, "weapon.x", -1), -1, 20000);
        localActionBarLayout.weaponY = LocalActionBarLayout.clamp(LocalActionBarLayout.integer(properties, "weapon.y", -1), -1, 20000);
        localActionBarLayout.nativeWeapon = Boolean.parseBoolean(properties.getProperty("weapon.native", "false"));
        String string = properties.getProperty("legacy");
        if ("true".equals(string) || "false".equals(string)) {
            localActionBarLayout.legacy = Boolean.valueOf(string);
        }
        for (Row row : localActionBarLayout.rows) {
            String string2 = "bar." + row.bank + ".";
            row.enabled = Boolean.parseBoolean(properties.getProperty(string2 + "enabled", Boolean.toString(row.enabled)));
            row.count = LocalActionBarLayout.integer(properties, string2 + "count", 10);
            row.columns = LocalActionBarLayout.integer(properties, string2 + "columns", 10);
            row.size = LocalActionBarLayout.integer(properties, string2 + "size", 44);
            row.gap = LocalActionBarLayout.integer(properties, string2 + "gap", 4);
            row.x = LocalActionBarLayout.integer(properties, string2 + "x", -1);
            row.y = LocalActionBarLayout.integer(properties, string2 + "y", -1);
            row.horizontal = Boolean.parseBoolean(properties.getProperty(string2 + "horizontal", Boolean.toString(row.columns > 1 && row.columns >= row.count - 1)));
            for (int i = 0; i < 10; ++i) {
                row.sizes[i] = LocalActionBarLayout.integer(properties, string2 + i + ".size", 0);
                row.dx[i] = LocalActionBarLayout.integer(properties, string2 + i + ".x", 0);
                row.dy[i] = LocalActionBarLayout.integer(properties, string2 + i + ".y", 0);
            }
            row.normalize();
        }
        return localActionBarLayout;
    }

    public Properties write() {
        Properties properties = new Properties();
        properties.setProperty("schema", "2");
        properties.setProperty("locked", "" + this.locked);
        properties.setProperty("timers", "" + this.timers);
        properties.setProperty("bindings", "" + this.bindings);
        properties.setProperty("weapon.x", "" + LocalActionBarLayout.clamp(this.weaponX, -1, 20000));
        properties.setProperty("weapon.y", "" + LocalActionBarLayout.clamp(this.weaponY, -1, 20000));
        properties.setProperty("weapon.native", "" + this.nativeWeapon);
        if (this.legacy != null) {
            properties.setProperty("legacy", this.legacy.toString());
        }
        for (Row row : this.rows) {
            row.normalize();
            String string = "bar." + row.bank + ".";
            properties.setProperty(string + "enabled", "" + row.enabled);
            properties.setProperty(string + "horizontal", "" + row.horizontal);
            properties.setProperty(string + "count", "" + row.count);
            properties.setProperty(string + "columns", "" + row.columns);
            properties.setProperty(string + "size", "" + row.size);
            properties.setProperty(string + "gap", "" + row.gap);
            properties.setProperty(string + "x", "" + row.x);
            properties.setProperty(string + "y", "" + row.y);
            for (int i = 0; i < 10; ++i) {
                properties.setProperty(string + i + ".size", "" + row.sizes[i]);
                properties.setProperty(string + i + ".x", "" + row.dx[i]);
                properties.setProperty(string + i + ".y", "" + row.dy[i]);
            }
        }
        return properties;
    }

    public static String countdown(double d) {
        if (!Double.isFinite(d) || d <= 0.05) {
            return "";
        }
        if (d >= 3600.0) {
            return (int)Math.ceil(d / 3600.0) + "h";
        }
        if (d >= 60.0) {
            return (int)Math.ceil(d / 60.0) + "m";
        }
        if (d < 3.0) {
            return String.format(Locale.ROOT, "%.1f", Math.ceil(d * 10.0) / 10.0);
        }
        return "" + (int)Math.ceil(d);
    }

    public static String keyLabel(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.toUpperCase(Locale.ROOT).replace(" ", "");
        string2 = string2.replace("LEFTSHIFT", "S").replace("RIGHTSHIFT", "S").replace("SHIFT", "S").replace("LEFTCONTROL", "C").replace("RIGHTCONTROL", "C").replace("CONTROL", "C").replace("CTRL", "C").replace("LEFTALT", "A").replace("RIGHTALT", "A").replace("ALT", "A").replace("MOUSEBUTTON", "M").replace("MOUSE_BUTTON_", "M").replace("BUTTON_", "M").replace("NUMPAD", "N").replace("SPACE", "SPC").replace("MOUSEWHEELUP", "WU").replace("MOUSEWHEELDOWN", "WD");
        return string2.replace('+', '-');
    }

    public static final class Row {
        public final int bank;
        public boolean enabled;
        public boolean horizontal = true;
        public int count = 10;
        public int columns = 10;
        public int size = 44;
        public int gap = 4;
        public int x = -1;
        public int y = -1;
        public final int[] sizes = new int[10];
        public final int[] dx = new int[10];
        public final int[] dy = new int[10];

        Row(int n) {
            this.bank = n;
            this.enabled = n < 3;
        }

        public int size(int n) {
            return LocalActionBarLayout.clamp(this.sizes[n] == 0 ? this.size : this.sizes[n], 28, 80);
        }

        public void normalize() {
            this.count = LocalActionBarLayout.clamp(this.count, 1, 10);
            this.columns = this.horizontal ? 10 : LocalActionBarLayout.clamp(this.columns, 1, 10);
            this.size = LocalActionBarLayout.clamp(this.size, 28, 80);
            this.gap = LocalActionBarLayout.clamp(this.gap, 0, 16);
            this.x = LocalActionBarLayout.clamp(this.x, -1, 20000);
            this.y = LocalActionBarLayout.clamp(this.y, -1, 20000);
            for (int i = 0; i < 10; ++i) {
                if (this.sizes[i] != 0) {
                    this.sizes[i] = LocalActionBarLayout.clamp(this.sizes[i], 28, 80);
                }
                this.dx[i] = LocalActionBarLayout.clamp(this.dx[i], 0, 1200);
                this.dy[i] = LocalActionBarLayout.clamp(this.dy[i], 0, 1200);
            }
        }
    }

    public record Box(int x, int y, int size) {
    }
}

