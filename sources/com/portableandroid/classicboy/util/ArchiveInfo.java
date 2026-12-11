package com.portableandroid.classicboy.util;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ArchiveInfo {
    public static final int ITEM_TYPE_FILE = 1;
    public static final int ITEM_TYPE_FOLDER = 2;
    public static final int ITEM_TYPE_ROM = 4;
    public String archiveName;
    public long archiveSize;
    public long createTime;
    public int fileNumber;
    public String firstTarget;
    public int folderNumber;
    public boolean isSolid;
    public ArrayList<a> itemList;
    public int itemNumber;
    public int result;
    public String resultMessage;
    public int selectedNumber;
    public int targetNumber;
    public String topDir;
    public long totalSize;
    public String typeName;

    public static class a {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f1859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1860d = false;

        public a(String str, int i, long j, long j2, long j3) {
            this.a = str;
            this.f1858b = i;
            this.f1859c = j2;
        }
    }

    public ArchiveInfo(String str) {
        this.archiveName = str;
        ArrayList<a> arrayList = new ArrayList<>();
        this.itemList = arrayList;
        arrayList.clear();
    }

    public void addItem(String str, int i, long j, long j2, long j3) {
        this.itemList.add(new a(str, i, j, j2, j3));
    }

    public String getArchiveName() {
        return this.archiveName;
    }

    public long getArchiveSize() {
        return this.archiveSize;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getFileNumber() {
        return this.fileNumber;
    }

    public String getFirstTarget() {
        return this.firstTarget;
    }

    public int getFolderNumber() {
        return this.folderNumber;
    }

    public ArrayList<a> getItemList() {
        return this.itemList;
    }

    public int getItemNumber() {
        return this.fileNumber + this.folderNumber;
    }

    public long getItemSize(String str) {
        for (int i = 0; i < this.itemList.size(); i++) {
            a aVar = this.itemList.get(i);
            if (aVar.a.equals(str)) {
                return aVar.f1859c;
            }
        }
        return -1L;
    }

    public int getResult() {
        return this.result;
    }

    public String getResultMessage() {
        return this.resultMessage;
    }

    public int getSelectedNumber() {
        return this.selectedNumber;
    }

    public int getTargetNumber() {
        return this.targetNumber;
    }

    public String getTopDir() {
        return this.topDir;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public String guessFirstTarget(ArrayList<String> arrayList) {
        int iLastIndexOf;
        if (this.fileNumber == 0) {
            return null;
        }
        int i = -1;
        boolean z = false;
        for (int i2 = 0; i2 < this.itemList.size(); i2++) {
            a aVar = this.itemList.get(i2);
            if ((aVar.f1858b & 2) == 0) {
                if (!z) {
                    i = i2;
                    z = true;
                }
                if (arrayList != null && (iLastIndexOf = aVar.a.lastIndexOf(InstructionFileId.DOT) + 1) != 0 && iLastIndexOf != aVar.a.length() && arrayList.contains(aVar.a.substring(iLastIndexOf).toLowerCase(Locale.US))) {
                    return aVar.a;
                }
            }
        }
        if (!TextUtils.isEmpty(this.firstTarget)) {
            return this.firstTarget;
        }
        if (z) {
            return this.itemList.get(i).a;
        }
        return null;
    }

    public boolean ifHasTopDir() {
        if (TextUtils.isEmpty(this.topDir)) {
            return false;
        }
        Iterator<a> it = this.itemList.iterator();
        while (it.hasNext()) {
            if (!it.next().a.startsWith(this.topDir)) {
                this.topDir = "";
                return false;
            }
        }
        return true;
    }

    public boolean isSolid() {
        return this.isSolid;
    }

    public int searchItem(String str) {
        for (int i = 0; i < this.itemList.size(); i++) {
            if (this.itemList.get(i).a.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public int selectItem(int i, boolean z) {
        try {
            this.itemList.get(i).f1860d = z;
            return i;
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public int selectItem(String str, boolean z) {
        for (int i = 0; i < this.itemList.size(); i++) {
            a aVar = this.itemList.get(i);
            if (aVar.a.equals(str)) {
                aVar.f1860d = z;
                return i;
            }
        }
        return -1;
    }

    public void setResult(int i) {
        this.result = i;
    }

    public void setResultMessage(String str) {
        this.resultMessage = str;
    }
}
