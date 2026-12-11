package d.c.a.v0;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public class y implements FileFilter {
    public /* synthetic */ y(q qVar) {
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return (file == null || !file.isFile() || file.isHidden() || file.getName().startsWith(InstructionFileId.DOT)) ? false : true;
    }
}
