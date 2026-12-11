package d.c.a.v0;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public class x implements FileFilter {
    public /* synthetic */ x(q qVar) {
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return (file == null || !file.isDirectory() || file.isHidden() || file.getName().startsWith(InstructionFileId.DOT)) ? false : true;
    }
}
