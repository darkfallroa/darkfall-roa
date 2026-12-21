// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class cfc {
    private SFGUID ili = null;
    private List osl = ner.dwb(2);

    public cfc(cem cem2) {
        assert (cem2 != null);
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        this.ili = cem2.frw().getGUID();
        this.aan(cem2);
    }

    public SFGUID fto() {
        return this.ili;
    }

    public List ftp() {
        return this.osl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTreePath: [");
        int n = this.osl.size();
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            cem cem2 = (cem)this.osl.get(i);
            stringBuilder.append(cem2.frw().getGUID());
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private void aan(cem cem2) {
        do {
            this.osl.add(cem2);
        } while ((cem2 = cem2.fru()) != null);
    }
}

