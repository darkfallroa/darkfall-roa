// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nov {
    public static final nov bved = new nov();
    public final nov bvee;

    private nov() {
        this.bvee = null;
    }

    public nov(nov nov2) {
        this.bvee = nov2;
    }

    public final now sqp() {
        now now2 = this.qhd();
        assert (now2.sqv() == this);
        return now2;
    }

    public final nov sqq() {
        assert (this.bvee != null || this == bved);
        return this.bvee;
    }

    public final boolean aaa(nov nov2) {
        do {
            if (!nov2.aab(this)) continue;
            return true;
        } while ((nov2 = nov2.sqq()) != null);
        return false;
    }

    public final String sqr() {
        return this.mcv();
    }

    public final nov sqs() {
        return this.sqt();
    }

    public boolean equals(Object object) {
        if (object instanceof nov) {
            return this.aab((nov)object);
        }
        assert (false);
        return false;
    }

    public final boolean aab(nov nov2) {
        if (this == nov2) {
            return true;
        }
        return this.sqs() == nov2.sqs();
    }

    public final boolean aag(now now2) {
        if (!this.aab(now2.sqv())) {
            return false;
        }
        now now3 = this.qhd();
        now3.aai(now2);
        return now3.aaj(now2);
    }

    protected now qhd() {
        assert (false);
        return null;
    }

    protected String mcv() {
        return "Document";
    }

    protected nov sqt() {
        return this;
    }
}

