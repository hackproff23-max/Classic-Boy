package d.c.a.v0;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class u implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file != null && file.isFile() && !file.isHidden()) {
            ArrayList<String> arrayList = d.c.a.o0.c.s().b().b().i;
            if (arrayList.isEmpty()) {
                return true;
            }
            arrayList.addAll(n.w);
            String name = file.getName();
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                if (name.toLowerCase(Locale.US).endsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
