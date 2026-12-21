// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class qxu
implements ndu {
    private static final String cjyd = "pinned_containers.xml";
    private static final String cjye = "PinnedContainers";
    private static final String cjyf = ",";
    public static final qxu cjyg = new qxu();
    private final Set cjyh = new HashSet();
    private boolean jcl = false;

    private qxu() {
    }

    public final boolean abv(hsc hsc2) {
        String string = qxu.abx(hsc2);
        if (string == null) {
            return false;
        }
        this.vwl();
        return this.cjyh.contains(string);
    }

    public final boolean abw(hsc hsc2) {
        return qxu.abx(hsc2) != null && hsc2.mjw() != null && hsc2.mjw().mjd();
    }

    public final void aae(hsc hsc2, boolean bl) {
        boolean bl2;
        String string = qxu.abx(hsc2);
        if (string == null) {
            return;
        }
        this.vwl();
        boolean bl3 = bl2 = bl ? this.cjyh.add(string) : this.cjyh.remove(string);
        if (bl2) {
            this.hkh();
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        String string = sFPersistence.persist(cjye, sFPersistence.isReading() ? "" : this.vws());
        if (sFPersistence.isReading()) {
            this.cjyh.clear();
            if (string != null && string.length() > 0) {
                String[] stringArray = string.split(cjyf);
                for (int i = 0; i < stringArray.length; ++i) {
                    String string2 = stringArray[i].trim();
                    if (string2.length() <= 0) continue;
                    this.cjyh.add(string2);
                }
            }
        }
        return sFPersistence.isReading();
    }

    private static String abx(hsc hsc2) {
        if (hsc2 == null) {
            return null;
        }
        huf huf2 = hsc2.mib();
        if (huf2 == null || huf2.moj()) {
            return null;
        }
        return huf2.moi();
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cjyd, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cjyd, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private String vws() {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : this.cjyh) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(cjyf);
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }
}

