// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class bvf
extends bte {
    private String gao;
    public static final SFExternalCommandManager$AccessLevel nek = SFExternalCommandManager$AccessLevel.Admin;
    public static final String nel = "fetchbindstoneposition";

    @Override
    public void initialize() {
        super.initialize();
        this.gao = (String)this.naq.get("BindStoneName");
        if (this.gao == null) {
            this.akq("Expected parameter 'BindStoneName'");
            return;
        }
        eoy eoy2 = (eoy)this.MessageDelegator.aap(17426, this.getGUID(), net.bpgq);
        eoy2.gao = this.gao;
        this.MessageDelegator.abc(eoy2);
    }

    private void aaa(eoz eoz2) {
        if (!eoz2.gao.equals(this.gao)) {
            this.akq("Incorrect response from GlobalBindStoneServer");
            return;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("BindStoneName", this.gao);
        if (eoz2.Position != null) {
            treeMap.put("X", "" + eoz2.Position.x);
            treeMap.put("Y", "" + eoz2.Position.y);
            treeMap.put("Z", "" + eoz2.Position.z);
        }
        this.aal(treeMap);
        this.ezk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17427: {
                this.aaa((eoz)sFMessageBase);
                return;
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }
}

