// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskStage;

@XStreamAlias(value="SFResourceAndQuantity")
public class SFTaskStage$SFResourceAndQuantity {
    public String ResourceName;
    public int Amount;

    public SFTaskStage$SFResourceAndQuantity(SFTaskStage sFTaskStage) {
    }

    public SFTaskStage$SFResourceAndQuantity(SFTaskStage sFTaskStage, String string, int n) {
        this.ResourceName = string;
        this.Amount = n;
    }
}

