package c.q;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public class c implements FileFilter {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return !file.getName().equals("MultiDex.lock");
    }
}
