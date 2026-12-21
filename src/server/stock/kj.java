// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager$AccessLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class kj
extends awl {
    private String qo;
    public static final SFExternalCommandManager$AccessLevel qp = SFExternalCommandManager$AccessLevel.Admin;
    public static final String qq = "fetchbindstoneposition";

    @Override
    public void initialize() {
        super.initialize();
        this.qo = (String)this.bmO.get("BindStoneName");
        if (this.qo == null) {
            this.cU("Expected parameter 'BindStoneName'");
            return;
        }
        eor eor2 = (eor)this.MessageDelegator.a(17426, this.getGUID(), bvd.cZr);
        eor2.qo = this.qo;
        this.MessageDelegator.d(eor2);
    }

    private void a(kvx kvx2) {
        if (!kvx2.qo.equals(this.qo)) {
            this.cU("Incorrect response from GlobalBindStoneServer");
            return;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("BindStoneName", this.qo);
        if (kvx2.Position != null) {
            treeMap.put("X", "" + kvx2.Position.x);
            treeMap.put("Y", "" + kvx2.Position.y);
            treeMap.put("Z", "" + kvx2.Position.z);
        }
        this.c(treeMap);
        this.FS();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17427: {
                this.a((kvx)sFMessageBase);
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

