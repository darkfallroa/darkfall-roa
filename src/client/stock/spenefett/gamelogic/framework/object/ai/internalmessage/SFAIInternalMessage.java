// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.internalmessage;

import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFGUID;

public class SFAIInternalMessage
implements Comparable {
    public static final SFGUID iec = new SFGUID(666L);
    private static final double ied = 0.25;
    private static final double iee = 0.05;
    private String ief;
    private double ieg;
    private Object ieh;
    private final SFAIInternalMessage$SFAIInternalMessageTypes iei;
    private final SFGUID iej;
    private final SFGUID iek;

    public SFAIInternalMessage(SFGUID sFGUID, SFGUID sFGUID2, SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes) {
        assert (sFGUID2 != null) : "Cannot send a message to a null receiver";
        this.iek = sFGUID;
        this.iej = sFGUID2;
        this.iei = sFAIInternalMessage$SFAIInternalMessageTypes;
    }

    public int aaa(SFAIInternalMessage sFAIInternalMessage) {
        assert (sFAIInternalMessage != null) : "Cannot compare nulls";
        if (this.equals(sFAIInternalMessage)) {
            return 0;
        }
        return (int)Math.signum(this.ieg - sFAIInternalMessage.ieg);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            assert (false) : "Apples and Oranges";
            return false;
        }
        if (Math.abs(this.ieg - ((SFAIInternalMessage)object).ieg) >= 0.25) {
            return false;
        }
        if (this.iei == null ? ((SFAIInternalMessage)object).iei != null : !this.iei.equals((Object)((SFAIInternalMessage)object).iei)) {
            return false;
        }
        if (this.iej == null ? ((SFAIInternalMessage)object).iej != null : !this.iej.equals(((SFAIInternalMessage)object).iej)) {
            return false;
        }
        return !(this.iek == null ? ((SFAIInternalMessage)object).iek != null : !this.iek.equals(((SFAIInternalMessage)object).iek));
    }

    public String crg() {
        return this.ief == null ? "Future Message" : this.ief;
    }

    public double crh() {
        return this.ieg;
    }

    public Object cri() {
        return this.ieh;
    }

    public SFAIInternalMessage$SFAIInternalMessageTypes crj() {
        return this.iei;
    }

    public SFGUID crk() {
        return this.iej;
    }

    public SFGUID crl() {
        return this.iek;
    }

    public int hashCode() {
        int n = 1;
        long l = Double.doubleToLongBits(this.ieg);
        n = 31 * n + (int)(l ^ l >>> 32);
        n = 31 * n + (this.iei == null ? 0 : this.iei.hashCode());
        n = 31 * n + (this.iej == null ? 0 : this.iej.hashCode());
        n = 31 * n + (this.iek == null ? 0 : this.iek.hashCode());
        return n;
    }

    public void ahe(String string) {
        this.ief = string;
    }

    public void abf(double d) {
        this.ieg = d + SFAIConstants.aaf(-0.05, 0.05);
    }

    public void aag(Object object) {
        this.ieh = object;
    }

    public String toString() {
        return null;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((SFAIInternalMessage)object);
    }
}

