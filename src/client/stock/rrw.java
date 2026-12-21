// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction$Types;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class rrw
extends cgf
implements cgj {
    public static final String cqlm = "SFTriggerVolumeManagerServer";
    private final List cqln = ner.rzj();
    private static volatile List cqlo = Collections.emptyList();
    private static volatile List cqlp = Collections.emptyList();
    private static final float cqlq = 50.0f;
    private static final float cqlr = 5.0f;

    public static List xqq() {
        return cqlp;
    }

    public static List xqr() {
        return cqlo;
    }

    @Override
    public void initialize() {
        super.initialize();
        List list = rrx.xqs();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        List list2 = null;
        for (SFTriggerVolumeDefinition sFTriggerVolumeDefinition : list) {
            if (!sFTriggerVolumeDefinition.Enabled) {
                nhv.aav(3, cqlm, "initialize() Volume [" + sFTriggerVolumeDefinition.Name + "] is disabled, skipping");
                continue;
            }
            rrv rrv2 = new rrv(sFTriggerVolumeDefinition);
            rrv2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(rrv2);
            this.cqln.add(rrv2);
            if (sFTriggerVolumeDefinition.cqlg != null && sFTriggerVolumeDefinition.cqli != null) {
                arrayList.add(sFTriggerVolumeDefinition);
            }
            boolean bl = false;
            for (SFTriggerVolumeAction sFTriggerVolumeAction : sFTriggerVolumeDefinition.cqlk) {
                if (sFTriggerVolumeAction.cqkn != SFTriggerVolumeAction$Types.MOVE_OBJECT) continue;
                if (list2 == null) {
                    list2 = rik.wtx();
                }
                bl |= rrw.aaa(sFTriggerVolumeDefinition, sFTriggerVolumeAction, list2);
            }
            if (!bl) continue;
            arrayList2.add(sFTriggerVolumeDefinition);
        }
        cqlo = Collections.unmodifiableList(arrayList);
        cqlp = Collections.unmodifiableList(arrayList2);
        nhv.aav(3, cqlm, "initialize() " + this.cqln.size() + " trigger volume(s) armed, " + arrayList.size() + " with a beacon, " + arrayList2.size() + " moving a client-only prop");
    }

    private static boolean aaa(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction, List list) {
        float f;
        SFVector3 sFVector3 = sFTriggerVolumeAction.cqkr != null ? sFTriggerVolumeAction.cqkr : sFTriggerVolumeDefinition.Position;
        SFVector3 sFVector32 = rik.aaa(list, sFVector3, f = sFTriggerVolumeAction.cqkr != null ? 5.0f : 50.0f);
        if (sFVector32 == null) {
            nhv.aav(5, cqlm, "resolveMoveObjectAnchor() Volume [" + sFTriggerVolumeDefinition.Name + "] MOVE_OBJECT finds no client-only prop within " + f + " m of " + String.valueOf(sFVector3) + " - is the collection placed and its tile baked?");
            sFTriggerVolumeAction.cqkr = null;
            return false;
        }
        sFTriggerVolumeAction.cqkr = new SFVector3(sFVector32);
        nhv.aav(3, cqlm, "resolveMoveObjectAnchor() Volume [" + sFTriggerVolumeDefinition.Name + "] moves the placement at " + String.valueOf(sFVector32));
        return true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        for (rrv rrv2 : this.cqln) {
            if (rrv2.getGUID() == null) continue;
            this.MessageDelegator.aoi(rrv2.getGUID());
        }
        this.cqln.clear();
        cqlo = Collections.emptyList();
        cqlp = Collections.emptyList();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        for (int i = 0; i < this.cqln.size(); ++i) {
            ((rrv)this.cqln.get(i)).doTick(sFGameTime);
        }
    }
}

