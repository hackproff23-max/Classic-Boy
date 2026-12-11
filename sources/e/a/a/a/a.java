package e.a.a.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final BigInteger a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f2794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f2795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f2796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f2797e;
    public static final BigInteger f;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        a = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f2794b = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = a.multiply(bigIntegerMultiply);
        f2795c = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = a.multiply(bigIntegerMultiply2);
        f2796d = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = a.multiply(bigIntegerMultiply3);
        f2797e = bigIntegerMultiply4;
        a.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f = bigIntegerMultiply5;
        a.multiply(bigIntegerMultiply5);
    }

    public static void a(File file, File file2) throws IOException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (file2.exists() && !file2.canWrite()) {
            throw new IOException("Destination '" + file2 + "' exists but is read-only");
        }
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j = 0;
                        while (j < size) {
                            long j2 = size - j;
                            long jTransferFrom = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280L : j2);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j += jTransferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        channel.close();
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            file2.setLastModified(file.lastModified());
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            if (channel2 == null) {
                                throw th2;
                            }
                            try {
                                channel2.close();
                                throw th2;
                            } catch (Throwable unused) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                            throw th4;
                        } catch (Throwable unused2) {
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    if (channel == null) {
                        throw th6;
                    }
                    try {
                        channel.close();
                        throw th6;
                    } catch (Throwable unused3) {
                        throw th6;
                    }
                }
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    fileInputStream.close();
                    throw th8;
                } catch (Throwable unused4) {
                    throw th8;
                }
            }
        }
    }
}
