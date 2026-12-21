// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage;

class bjl
implements ndf {
    final /* synthetic */ bjk jxo;

    bjl(bjk bjk2) {
        this.jxo = bjk2;
    }

    public void aaa(SFIOTextFileLoadResponseMessage sFIOTextFileLoadResponseMessage) {
        String string = sFIOTextFileLoadResponseMessage.lfj();
        String[] stringArray = sFIOTextFileLoadResponseMessage.ainb;
        switch (sFIOTextFileLoadResponseMessage.ainc) {
            case OK: {
                break;
            }
            case FILE_NOT_FOUND: {
                nlg nlg2 = nfb.bqhy.aad(new nly(njy.aab(string, '\"')));
                this.jxo.aac(nlg2);
                return;
            }
            case ERROR_READING: {
                nlg nlg3 = nfb.bqhz.aad(new nly(njy.aab(string, '\"')));
                this.jxo.aac(nlg3);
                return;
            }
        }
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i].trim();
            if (string2.length() == 0 || string2.charAt(0) == '#') continue;
            String string3 = string + "(" + (i + 1) + ")";
            this.jxo.aas(string2, string3);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((SFIOTextFileLoadResponseMessage)object);
    }
}

