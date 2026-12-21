// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ioe {
    private final hhc ly = new hhc(0, 1, 0);

    public void oc(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFGamelogicFunctionRule", node);
            if (list.isEmpty()) {
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    eeo eeo2 = this.dl((Node)list.get(i2));
                    if (gdt.vH(eeo2.fgG)) {
                        throw new iyg("Gamelogicfunctionrule has already been added: " + eeo2);
                    }
                    gdt.a(eeo2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of gamelogicfunctionrule node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void od(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFSkillFunctionRule", node);
            if (list.isEmpty()) {
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    cxt cxt2 = this.dm((Node)list.get(i2));
                    if (lji.ck(cxt2.SkillType, cxt2.egi)) {
                        throw new iyg("Skillfunctionrule has already been added: " + cxt2);
                    }
                    lji.a(cxt2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of skillfunctionrule node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private eeo dl(Node node) {
        Node node2 = jqv.i("SFGamelogicFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("GamelogicFunctionName is invalid.");
        }
        int n2 = kjo.qn(string);
        if (n2 <= 0) {
            throw new fwd("GamelogicFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFShowDebug", node);
        boolean bl2 = jqv.dQ(node2);
        eeo eeo2 = new eeo();
        eeo2.fgG = n2;
        eeo2.egj = bl2;
        return eeo2;
    }

    private cxt dm(Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 < 0) {
            throw new fwd("SkillType is invalid.");
        }
        node2 = jqv.i("SFSkillFunctionName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("SkillFunctionName is invalid.");
        }
        int n3 = dzg.hG(string);
        if (n3 <= 0) {
            throw new fwd("SkillFunctionName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFShowDebug", node);
        boolean bl2 = jqv.dQ(node2);
        cxt cxt2 = new cxt();
        cxt2.SkillType = n2;
        cxt2.egi = n3;
        cxt2.egj = bl2;
        return cxt2;
    }
}

