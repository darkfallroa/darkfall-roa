// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public final class rba
implements ndu {
    public static final rba cksl = new rba();
    private static final String cksm = "voice_mutes.xml";
    private static final int cksn = 200;
    private String ckso = "";
    private boolean jcl = false;

    private rba() {
    }

    public synchronized List slf() {
        this.vwl();
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        if (this.ckso == null || this.ckso.length() == 0) {
            return arrayList;
        }
        String[] stringArray = this.ckso.split("\n");
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].length() == 0) continue;
            String[] stringArray2 = stringArray[i].split("\t", -1);
            arrayList.add(new String[]{stringArray2.length > 0 ? stringArray2[0] : stringArray[i], stringArray2.length > 1 && stringArray2[1].length() > 0 ? stringArray2[1] : null, stringArray2.length > 2 && stringArray2[2].length() > 0 ? stringArray2[2] : null});
        }
        return arrayList;
    }

    public synchronized void aaa(String string, String string2, long l) {
        if (string == null || string.length() == 0) {
            return;
        }
        this.vwl();
        this.cgk(string);
        List list = this.slf();
        while (list.size() >= 200) {
            list.remove(0);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            rba.aaa(stringBuilder, ((String[])list.get(i))[0], ((String[])list.get(i))[1], ((String[])list.get(i))[2]);
        }
        rba.aaa(stringBuilder, string, string2, Long.toString(l));
        this.ckso = stringBuilder.toString();
        this.hkh();
    }

    public synchronized void cgk(String string) {
        if (string == null) {
            return;
        }
        this.vwl();
        StringBuilder stringBuilder = new StringBuilder();
        List list = this.slf();
        boolean bl = false;
        for (int i = 0; i < list.size(); ++i) {
            if (string.equals(((String[])list.get(i))[0])) {
                bl = true;
                continue;
            }
            rba.aaa(stringBuilder, ((String[])list.get(i))[0], ((String[])list.get(i))[1], ((String[])list.get(i))[2]);
        }
        if (!bl) {
            return;
        }
        this.ckso = stringBuilder.toString();
        this.hkh();
    }

    private static void aaa(StringBuilder stringBuilder, String string, String string2, String string3) {
        if (stringBuilder.length() > 0) {
            stringBuilder.append('\n');
        }
        stringBuilder.append(string);
        stringBuilder.append('\t').append(string2 == null ? "" : string2);
        stringBuilder.append('\t').append(string3 == null ? "" : string3);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.ckso = sFPersistence.persist("MutedSpeakers", this.ckso);
        return true;
    }

    private void vwl() {
        if (this.jcl) {
            return;
        }
        this.jcl = true;
        nie.aaa(this, SFPersistentStore$Direction.INPUT, cksm, "GuiPersistence", SFDarkfallConfig.bpim);
    }

    private void hkh() {
        nie.aaa(this, SFPersistentStore$Direction.OUTPUT, cksm, "GuiPersistence", SFDarkfallConfig.bpim);
    }
}

