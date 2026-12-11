package d.c.a.j0;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.Constants;
import com.portableandroid.classicboy.R;
import d.c.a.v0.g;

/* JADX INFO: loaded from: classes.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2392e;
    public String f;
    public long g;
    public long h;
    public int i;
    public int j;
    public char k;
    public String l;
    public String m;
    public int n;
    public int o;

    public static class a implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        public e createFromParcel(Parcel parcel) {
            return new e(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public e[] newArray(int i) {
            return new e[i];
        }
    }

    public e(int i, int i2, String str, String str2, String str3, String str4) {
        this.k = ' ';
        this.f2389b = 1073741824;
        this.n = i;
        this.o = i2;
        this.f2392e = str;
        this.m = str2;
        this.l = str3;
        this.f = str4;
        this.f2390c = true;
    }

    public e(int i, String str, String str2, boolean z) {
        this.k = ' ';
        this.f2389b = i;
        this.f = str;
        this.f2392e = str2;
        this.f2390c = z;
        this.l = null;
        this.m = null;
        this.o = 0;
        this.n = 0;
    }

    public e(long j, long j2, String str, int i, int i2, boolean z) {
        this.k = ' ';
        this.f2389b = RecyclerView.UNDEFINED_DURATION;
        this.g = j;
        this.h = j2;
        this.i = i;
        this.f2392e = str;
        this.j = i2;
        this.f2390c = z;
        this.l = null;
        this.m = null;
        this.o = 0;
        this.n = 0;
    }

    public /* synthetic */ e(Parcel parcel, a aVar) {
        this.k = ' ';
        this.f2389b = parcel.readInt();
        this.f2390c = parcel.readByte() != 0;
        this.f2391d = parcel.readByte() != 0;
        this.f2392e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readLong();
        this.h = parcel.readLong();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = (char) parcel.readInt();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.o = parcel.readInt();
    }

    public static String a(int i) {
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 4:
                        break;
                    case 16:
                        return " XXXXXX:YYYY";
                    case 64:
                        return " XXXXXXXXYYYYYYYY";
                    case 128:
                        return " XXXXXXXX YYYYYYYY";
                    case 65536:
                    case Constants.MB /* 1048576 */:
                        return " XXXXXXXX";
                    case AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE /* 131072 */:
                        return " XXX-XXX-XXX";
                    case AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE /* 262144 */:
                    case 2097152:
                        return " XXXX-YYYY";
                    case 524288:
                        return " XXXXXX/XXXXXXXX";
                    case 4194304:
                        return " XXXXXXXXXXXXXX";
                }
            }
            return "";
        }
        return " XXXXXXXX YYYY";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    public static String a(Context context, int i) {
        Resources resources;
        int i2;
        if (i == 1) {
            resources = context.getResources();
            i2 = R.string.cheatType_GameShark;
        } else if (i != 2) {
            switch (i) {
                case 4:
                    resources = context.getResources();
                    i2 = R.string.cheatType_CodeBreaker;
                    break;
                case 8:
                    resources = context.getResources();
                    i2 = R.string.cheatType_Xploader;
                    break;
                case 16:
                    resources = context.getResources();
                    i2 = R.string.cheatType_ActionReplay;
                    break;
                case 32:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GS_PAR;
                    break;
                case 64:
                case 65536:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GameShark;
                    break;
                case 128:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GameSharkV3;
                    break;
                case AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE /* 131072 */:
                case 524288:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GameGenie8bit;
                    break;
                case AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE /* 262144 */:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GameGenie16bit;
                    break;
                case Constants.MB /* 1048576 */:
                    resources = context.getResources();
                    i2 = R.string.cheatType_ProActionReplay;
                    break;
                case 2097152:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GameGenie;
                    break;
                case 4194304:
                    resources = context.getResources();
                    i2 = R.string.cheatType_GoldFinger;
                    break;
                default:
                    return null;
            }
        } else {
            resources = context.getResources();
            i2 = R.string.cheatType_GameGenie;
        }
        return resources.getString(i2);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x012d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static String a(String str, int i) {
        char c2;
        boolean z;
        boolean z2;
        StringBuilder sb;
        boolean z3;
        String strA = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        int i2 = 16;
        int i3 = AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE;
        if (i == 131072 || i == 262144 || i == 2097152 || i == 2) {
            c2 = '-';
        } else {
            c2 = i == 16 ? ':' : ' ';
        }
        String str2 = "" + c2 + c2;
        String str3 = "" + c2;
        while (strTrim.contains(str2)) {
            strTrim = strTrim.replace(str2, str3);
        }
        String strReplace = strTrim.replace('+', '\n').replace(AwsChunkedEncodingInputStream.CLRF, ",").replace('\n', ',').replace('\r', ',');
        while (true) {
            z = false;
            if (!strReplace.endsWith(",")) {
                break;
            }
            strReplace = strReplace.substring(0, strReplace.length() - 1);
        }
        String[] strArrSplit = strReplace.split(",");
        int length = strArrSplit.length;
        int i4 = 0;
        while (i4 < length) {
            String strTrim2 = strArrSplit[i4].trim();
            if (strTrim2 != null) {
                if (i != i3) {
                    if (i == 524288) {
                        char[] charArray = strTrim2.toUpperCase().toCharArray();
                        char[] cArr = new char[i2];
                        // fill-array-data instruction
                        cArr[0] = 'A';
                        cArr[1] = 'P';
                        cArr[2] = 'Z';
                        cArr[3] = 'L';
                        cArr[4] = 'G';
                        cArr[5] = 'I';
                        cArr[6] = 'T';
                        cArr[7] = 'Y';
                        cArr[8] = 'E';
                        cArr[9] = 'O';
                        cArr[10] = 'X';
                        cArr[11] = 'U';
                        cArr[12] = 'K';
                        cArr[13] = 'S';
                        cArr[14] = 'V';
                        cArr[15] = 'N';
                        int length2 = charArray.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length2) {
                                char c3 = charArray[i5];
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= i2) {
                                        z3 = false;
                                        break;
                                    }
                                    if (c3 == cArr[i6]) {
                                        z3 = true;
                                        break;
                                    }
                                    i6++;
                                    i2 = 16;
                                }
                                if (z3) {
                                    i5++;
                                    i2 = 16;
                                } else {
                                    sb = new StringBuilder();
                                    sb.append("Cheat code[");
                                    sb.append(strTrim2);
                                    sb.append("]symbol checked failed!");
                                    g.a("CBLOG_ERROR", sb.toString());
                                    z2 = false;
                                }
                            }
                        }
                    } else {
                        char[] charArray2 = strTrim2.toLowerCase().toCharArray();
                        int length3 = charArray2.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 < length3) {
                                char c4 = charArray2[i7];
                                if ((c4 < '0' || c4 > '9') && ((c4 < 'a' || c4 > 'f') && c4 != c2)) {
                                    sb = new StringBuilder();
                                    sb.append("Cheat code[");
                                    sb.append(strTrim2);
                                    sb.append("]symbol checked failed!");
                                    g.a("CBLOG_ERROR", sb.toString());
                                    z2 = false;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    if (z) {
                        return strA;
                    }
                    return null;
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (z) {
                    return strA;
                }
                return null;
            }
            if (!TextUtils.isEmpty(strTrim2)) {
                strA = strA == null ? strTrim2 : d.a.a.a.a.a(strA, "\n", strTrim2);
            }
            i4++;
            i2 = 16;
            i3 = AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE;
        }
        z = true;
        if (z) {
            return strA;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2389b);
        parcel.writeByte(this.f2390c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2391d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f2392e);
        parcel.writeString(this.f);
        parcel.writeLong(this.g);
        parcel.writeLong(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeInt(this.o);
    }
}
