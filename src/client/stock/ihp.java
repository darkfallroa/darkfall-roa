// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihp
implements ndk {
    final /* synthetic */ ihl aqhn;

    ihp(ihl ihl2) {
        this.aqhn = ihl2;
    }

    @Override
    public void observeEvent() {
        if (!ihl.bax(this.aqhn.aqhf.barz.mvl())) {
            this.aqhn.bay("You forgot to enter a message!");
            return;
        }
        if (this.aqhn.aqhf.barz.mvl().trim().matches(".*\\w.*")) {
            this.aqhn.aqet = this.aqhn.aqhf.barz.mvl().trim().length() < 20 ? this.aqhn.amkp.aaa("Confirm GM Help Request?", "Your message is a bit short, do you really want to send it?", new kuw[]{ihl.aqgx, ihl.aqgy}, null, ihl.aqgx, ihl.aqgy, this.aqhn.aqhi) : this.aqhn.amkp.aaa("Confirm GM Help Request?", "Once you accept, your message will be sent to the GM Team.", new kuw[]{ihl.aqgx, ihl.aqgy}, null, ihl.aqgx, ihl.aqgy, this.aqhn.aqhi);
        } else {
            this.aqhn.bay("Please write a proper message!");
            return;
        }
    }
}

