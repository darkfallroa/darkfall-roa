// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

class emr
implements ImageObserver {
    final /* synthetic */ dxs fsi;

    emr(dxs dxs2) {
        this.fsi = dxs2;
    }

    @Override
    public boolean imageUpdate(Image image, int n2, int n3, int n4, int n5, int n6) {
        BufferedImage bufferedImage = (BufferedImage)dxs.a(this.fsi).get(image);
        if (bufferedImage != null) {
            bufferedImage.getGraphics().drawImage(image, 0, 0, null);
        }
        return true;
    }
}

