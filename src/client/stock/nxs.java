// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

class nxs
implements ImageObserver {
    final /* synthetic */ nxr bwff;

    nxs(nxr nxr2) {
        this.bwff = nxr2;
    }

    @Override
    public boolean imageUpdate(Image image, int n, int n2, int n3, int n4, int n5) {
        BufferedImage bufferedImage = (BufferedImage)this.bwff.bwfd.get(image);
        if (bufferedImage != null) {
            bufferedImage.getGraphics().drawImage(image, 0, 0, null);
        }
        return true;
    }
}

