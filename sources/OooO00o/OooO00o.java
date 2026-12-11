package OooO00o;

import android.content.Context;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OooO00o {
    public static String OooO00o(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        bufferedReader.close();
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:63:0x010d  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static byte[] OooO0O0(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i = (length * 3) / 4;
        byte[] bArr = new byte[i];
        int[] iArr = OooO0O0.f0OooO00o;
        int i2 = length + 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z = true;
            if (i3 < i2) {
                if (i4 == 0) {
                    while (true) {
                        int i7 = i3 + 4;
                        if (i7 > i2 || (i5 = (iArr[bytes[i3] & 255] << 18) | (iArr[bytes[i3 + 1] & 255] << 12) | (iArr[bytes[i3 + 2] & 255] << 6) | iArr[bytes[i3 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr[i6 + 2] = (byte) i5;
                        bArr[i6 + 1] = (byte) (i5 >> 8);
                        bArr[i6] = (byte) (i5 >> 16);
                        i6 += 3;
                        i3 = i7;
                    }
                    if (i3 >= i2) {
                    }
                    i6 = 0;
                    z = false;
                    if (!z) {
                        throw new IllegalArgumentException("bad base-64");
                    }
                    if (i6 == i) {
                        return bArr;
                    }
                    byte[] bArr2 = new byte[i6];
                    System.arraycopy(bArr, 0, bArr2, 0, i6);
                    return bArr2;
                }
                int i8 = i3 + 1;
                int i9 = iArr[bytes[i3] & 255];
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    if (i4 == 5 && i9 != -1) {
                                        i6 = 0;
                                        z = false;
                                    }
                                } else if (i9 == -2) {
                                    i4++;
                                } else if (i9 != -1) {
                                    i6 = 0;
                                    z = false;
                                }
                            } else if (i9 >= 0) {
                                int i10 = i9 | (i5 << 6);
                                bArr[i6 + 2] = (byte) i10;
                                bArr[i6 + 1] = (byte) (i10 >> 8);
                                bArr[i6] = (byte) (i10 >> 16);
                                i6 += 3;
                                i5 = i10;
                                i4 = 0;
                            } else if (i9 == -2) {
                                bArr[i6 + 1] = (byte) (i5 >> 2);
                                bArr[i6] = (byte) (i5 >> 10);
                                i6 += 2;
                                i4 = 5;
                            } else if (i9 != -1) {
                                i6 = 0;
                                z = false;
                            }
                        } else if (i9 >= 0) {
                            i9 |= i5 << 6;
                            i4++;
                            i5 = i9;
                        } else if (i9 == -2) {
                            bArr[i6] = (byte) (i5 >> 4);
                            i6++;
                            i4 = 4;
                        } else if (i9 != -1) {
                            i6 = 0;
                            z = false;
                        }
                        if (!z) {
                            throw new IllegalArgumentException("bad base-64");
                        }
                        if (i6 == i) {
                            return bArr;
                        }
                        byte[] bArr3 = new byte[i6];
                        System.arraycopy(bArr, 0, bArr3, 0, i6);
                        return bArr3;
                    }
                    if (i9 >= 0) {
                        i9 |= i5 << 6;
                        i4++;
                        i5 = i9;
                    } else if (i9 != -1) {
                        i6 = 0;
                        z = false;
                        if (!z) {
                            throw new IllegalArgumentException("bad base-64");
                        }
                        if (i6 == i) {
                            return bArr;
                        }
                        byte[] bArr4 = new byte[i6];
                        System.arraycopy(bArr, 0, bArr4, 0, i6);
                        return bArr4;
                    }
                    i3 = i8;
                } else {
                    if (i9 >= 0) {
                        i4++;
                        i5 = i9;
                    } else if (i9 != -1) {
                        i6 = 0;
                        z = false;
                        if (!z) {
                            throw new IllegalArgumentException("bad base-64");
                        }
                        if (i6 == i) {
                            return bArr;
                        }
                        byte[] bArr5 = new byte[i6];
                        System.arraycopy(bArr, 0, bArr5, 0, i6);
                        return bArr5;
                    }
                    i3 = i8;
                }
            }
            if (i4 == 1) {
                i6 = 0;
                z = false;
            } else if (i4 == 2) {
                bArr[i6] = (byte) (i5 >> 4);
                i6++;
            } else if (i4 == 3) {
                int i11 = i6 + 1;
                bArr[i6] = (byte) (i5 >> 10);
                i6 = i11 + 1;
                bArr[i11] = (byte) (i5 >> 2);
            } else if (i4 == 4) {
                i6 = 0;
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("bad base-64");
            }
            if (i6 == i) {
                return bArr;
            }
            byte[] bArr6 = new byte[i6];
            System.arraycopy(bArr, 0, bArr6, 0, i6);
            return bArr6;
        }
    }

    public static String OooO0OO(String str, String str2) {
        byte[] bArrOooO0O0 = OooO0O0(str);
        byte[] bArrOooO0O1 = OooO0O0(str2);
        int length = bArrOooO0O0.length;
        int length2 = bArrOooO0O1.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            if (i2 >= length2) {
                i2 = 0;
            }
            bArrOooO0O0[i] = (byte) (bArrOooO0O0[i] ^ bArrOooO0O1[i2]);
            i++;
            i2++;
        }
        return new String(bArrOooO0O0, StandardCharsets.UTF_8);
    }

    public static int OooO0Oo(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
