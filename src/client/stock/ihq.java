// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihq
implements ndk {
    final /* synthetic */ ihl aqho;

    ihq(ihl ihl2) {
        this.aqho = ihl2;
    }

    @Override
    public void observeEvent() {
        if (!ihl.bax(this.aqho.aqhf.barz.mvl())) {
            this.aqho.bay("You forgot to enter a message!");
            return;
        }
        if (this.aqho.aqhf.barz.mvl().trim().matches(".*\\w.*")) {
            this.aqho.aqet = this.aqho.aqhf.barz.mvl().trim().length() < 20 ? this.aqho.amkp.aaa("Confirm GM Help Request?", "Your message is a bit short, do you really want to send it?", new kuw[]{ihl.aqgx, ihl.aqgy}, null, ihl.aqgx, ihl.aqgy, this.aqho.aqhj) : this.aqho.amkp.aaa("Confirm GM Help Request?", "Once you accept, your message will be sent to the GM Team.", new kuw[]{ihl.aqgx, ihl.aqgy}, null, ihl.aqgx, ihl.aqgy, this.aqho.aqhj);
        } else {
            this.aqho.bay("Please write a proper message!");
            return;
        }
    }
}

