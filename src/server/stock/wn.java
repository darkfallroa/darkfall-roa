// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class wn
implements aps {
    final /* synthetic */ iwg Vr;

    wn(iwg iwg2) {
        this.Vr = iwg2;
    }

    public void a(fkz fkz2) {
        String string = fkz2.ms();
        String[] stringArray = fkz2.ggv;
        switch (fkz2.ggw) {
            case OK: {
                break;
            }
            case FILE_NOT_FOUND: {
                hbe hbe2 = eab.ePN.a(new lns(ivk.b(string, '\"')));
                this.Vr.m(hbe2);
                return;
            }
            case ERROR_READING: {
                hbe hbe3 = eab.ePO.a(new lns(ivk.b(string, '\"')));
                this.Vr.m(hbe3);
                return;
            }
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2].trim();
            if (string2.length() == 0 || string2.charAt(0) == '#') continue;
            String string3 = string + "(" + (i2 + 1) + ")";
            this.Vr.V(string2, string3);
        }
    }
}

