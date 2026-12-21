// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ebq {
    private Document pf = null;
    private String fdE = "";
    private String rX = "";
    private jtz fdF = new jtz(hip.igT + "xml-files/server/vendor/" + "vendors/");
    private Node VF = null;
    private jtz fdG = new jtz(hip.igT + "xml-files/server/quests/complex/");
    private List fdH = null;

    public String azU() {
        this.fdH = kvs.cgy();
        for (int i2 = 0; i2 < this.fdG.bUB().length; ++i2) {
            this.fdH.add(this.fdG.bUB()[i2].getName());
        }
        this.fdE = this.fdE + "\n Parsing Vendor  Files......";
        jtz[] jtzArray = this.fdF.bUB();
        if (jtzArray != null) {
            for (int i3 = 0; i3 < jtzArray.length; ++i3) {
                String string;
                if (!jtzArray[i3].isFile() || !(string = jtzArray[i3].getName()).endsWith(".xml")) continue;
                this.J(jtzArray[i3]);
            }
        }
        this.fdE = this.fdE + "\n" + this.rX + "\n\n Validation Finished";
        return this.fdE;
    }

    private void J(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.i("SFInteractionTemplate", this.pf);
            this.K(jtz2);
        }
        catch (kfc kfc2) {
            String string = kfc2.getMessage();
            this.rX = this.rX + "Parse Exception  [" + jtz2.getAbsolutePath() + "] " + string;
        }
        catch (iyg iyg2) {
            iyg2.printStackTrace();
        }
    }

    private void K(jtz jtz2) {
        Node node = jqv.f("SFInteraction", this.VF);
        Node node2 = jqv.f("InteractionQuestList", node);
        List list = jqv.h("InteractionQuestFile", node2);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            boolean bl2 = false;
            String string = jqv.dJ((Node)list.get(i2));
            if (this.fdH.contains(string)) continue;
            if (!bl2) {
                this.rX = this.rX + "\n****************************************";
                this.rX = this.rX + "\nVendor  [" + jtz2.getName() + "]";
                bl2 = true;
            }
            this.rX = this.rX + "\n Complex Quest [" + string + "] Doesn't Exist";
        }
    }

    public String azV() {
        return this.fdE;
    }
}

