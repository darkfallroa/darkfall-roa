// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mwd {
    public mwd() {
        this.mkv();
    }

    private void rub() {
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = nnk.soy();
        for (int i = 0; i < stringArray.length; ++i) {
            int n = nnk.btt(stringArray[i]);
            int n2 = nnk.dzi(n);
            if (n2 != 0x5000000) continue;
            stringBuilder.append("<emote>\n<command value=\"");
            stringBuilder.append(stringArray[i]);
            stringBuilder.append("\" />\n<animationstate value=\"");
            stringBuilder.append(stringArray[i]);
            stringBuilder.append("\" />\n</emote>\n");
        }
        System.out.println(stringBuilder.toString());
    }

    private void mkv() {
        try {
            lsm lsm2 = new lsm();
            lsm2.bgp("xml-files/gamelogicinfo/resourcetree.xml");
            lsm2.bgq("xml-files/gamelogicinfo/skilltree.xml");
            String string = "xml-files/gamelogicinfo/TimeStepLists.xml";
            ltg ltg2 = new ltg();
            ltg2.bhi(string);
            string = "xml-files/gamelogicinfo/SkillRelationSets.xml";
            lsx lsx2 = new lsx();
            lsx2.bhb(string);
        }
        catch (acf acf2) {
            nhv.aad("SFCommonTester", acf2);
        }
    }
}

