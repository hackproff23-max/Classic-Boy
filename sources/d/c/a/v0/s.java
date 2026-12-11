package d.c.a.v0;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class s implements Comparator<File> {
    public /* synthetic */ s(q qVar) {
    }

    @Override // java.util.Comparator
    public int compare(File file, File file2) {
        File file3 = file;
        File file4 = file2;
        if (file3.isDirectory() && file4.isFile()) {
            return -1;
        }
        if (file3.isFile() && file4.isDirectory()) {
            return 1;
        }
        return file3.getName().compareToIgnoreCase(file4.getName());
    }
}
