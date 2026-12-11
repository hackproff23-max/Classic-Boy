package d.c.a.v0;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2743c;

    public enum a {
        FILE_UNWRITABLE,
        FILE_UNCLOSABLE,
        FILE_UNDELETABLE,
        ASSET_UNCLOSABLE,
        ASSET_IO_EXCEPTION,
        FILE_IO_EXCEPTION
    }

    public o(String str, String str2, a aVar) {
        this.a = str;
        this.f2742b = str2;
        this.f2743c = aVar;
    }

    public String toString() {
        StringBuilder sb;
        String str;
        String str2;
        String str3;
        int iOrdinal = this.f2743c.ordinal();
        if (iOrdinal == 0) {
            sb = new StringBuilder();
            str = "Failed to open file ";
        } else if (iOrdinal == 1) {
            sb = new StringBuilder();
            str = "Failed to close file ";
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        sb = new StringBuilder();
                        str3 = "Failed to extract asset ";
                    } else if (iOrdinal != 5) {
                        sb = d.a.a.a.a.a("Failed using source ");
                        sb.append(this.a);
                        str = " and destination ";
                    } else {
                        sb = new StringBuilder();
                        str3 = "Failed to add file ";
                    }
                    sb.append(str3);
                    sb.append(this.a);
                    sb.append(" to file ");
                    str2 = this.f2742b;
                } else {
                    sb = d.a.a.a.a.a("Failed to close asset ");
                    str2 = this.a;
                }
                sb.append(str2);
                return sb.toString();
            }
            sb = new StringBuilder();
            str = "Failed to delete file";
        }
        sb.append(str);
        str2 = this.f2742b;
        sb.append(str2);
        return sb.toString();
    }
}
