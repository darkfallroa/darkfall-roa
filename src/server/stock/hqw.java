// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hqw {
    public jax Ak(int n2) {
        jax jax2 = null;
        switch (n2) {
            case 16385: {
                jax2 = new ive();
                break;
            }
            case 16386: {
                jax2 = new cyp();
                break;
            }
            default: {
                dkh.c(5, "SFListenerMessageFactory", "createListenerMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return jax2;
    }
}

