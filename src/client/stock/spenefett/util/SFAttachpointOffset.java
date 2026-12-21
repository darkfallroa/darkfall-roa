// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFVector3;

@XStreamAlias(value="AttachpointOffset")
public class SFAttachpointOffset {
    public SFVector3 Offset;
    public String Filename;

    public String toString() {
        return this.Filename;
    }
}

