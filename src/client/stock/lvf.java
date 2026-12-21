// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lvf {
    private Document abh = null;
    private String bifu = "";
    private String ajso = "";
    private lqo bifv = new lqo(SFDarkfallConfig.bprh + "xml-files/server/vendor/vendors/");
    private Node abmu = null;
    private lqo bifw = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/complex/");
    private List bifx = null;

    public String qpk() {
        this.bifx = ner.rzj();
        for (int i = 0; i < this.bifw.qlt().length; ++i) {
            this.bifx.add(this.bifw.qlt()[i].getName());
        }
        this.bifu = this.bifu + "\n Parsing Vendor  Files......";
        lqo[] lqoArray = this.bifv.qlt();
        if (lqoArray != null) {
            for (int i = 0; i < lqoArray.length; ++i) {
                String string;
                if (!lqoArray[i].isFile() || !(string = lqoArray[i].getName()).endsWith(".xml")) continue;
                this.abi(lqoArray[i]);
            }
        }
        this.bifu = this.bifu + "\n" + this.ajso + "\n\n Validation Finished";
        return this.bifu;
    }

    private void abi(lqo lqo2) {
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aad("SFInteractionTemplate", this.abh);
            this.abj(lqo2);
        }
        catch (acn acn2) {
            String string = acn2.getMessage();
            this.ajso = this.ajso + "Parse Exception  [" + lqo2.getAbsolutePath() + "] " + string;
        }
        catch (acf acf2) {
            acf2.printStackTrace();
        }
    }

    private void abj(lqo lqo2) {
        Node node = lrq.aaa("SFInteraction", this.abmu);
        Node node2 = lrq.aaa("InteractionQuestList", node);
        List list = lrq.aac("InteractionQuestFile", node2);
        for (int i = 0; i < list.size(); ++i) {
            boolean bl = false;
            String string = lrq.aay((Node)list.get(i));
            if (this.bifx.contains(string)) continue;
            if (!bl) {
                this.ajso = this.ajso + "\n****************************************";
                this.ajso = this.ajso + "\nVendor  [" + lqo2.getName() + "]";
                bl = true;
            }
            this.ajso = this.ajso + "\n Complex Quest [" + string + "] Doesn't Exist";
        }
    }

    public String qpl() {
        return this.bifu;
    }
}

