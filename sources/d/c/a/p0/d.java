package d.c.a.p0;

import com.amazonaws.services.s3.AmazonS3Client;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        AmazonS3Client amazonS3Client = f.a;
        if (amazonS3Client != null) {
            amazonS3Client.shutdown();
            d.c.a.v0.g.b();
        }
        f.a = null;
    }
}
