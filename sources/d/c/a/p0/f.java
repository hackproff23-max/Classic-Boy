package d.c.a.p0;

import android.os.AsyncTask;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.auth.BasicSessionCredentials;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import com.portableandroid.classicboy.EmuFunctionJni;
import com.portableandroid.classicboy.settings.AppData;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static AmazonS3Client a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static AsyncTask<Integer, String, Integer> f2563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f2564c;

    public static AmazonS3Client a(boolean z) {
        StringBuilder sb;
        String message;
        AsyncTask<Integer, String, Integer> asyncTask = f2563b;
        if (asyncTask != null && asyncTask.isCancelled()) {
            d.c.a.v0.g.b();
            return null;
        }
        if (a != null && System.currentTimeMillis() - f2564c >= 7140000) {
            d.c.a.v0.g.b();
            a.shutdown();
            a = null;
        }
        if (a == null) {
            try {
                d.c.a.v0.g.b();
                String[] strArrB = b(z);
                AWSSecurityTokenServiceClient aWSSecurityTokenServiceClient = new AWSSecurityTokenServiceClient(new BasicAWSCredentials(strArrB[0], strArrB[1]));
                GetSessionTokenRequest getSessionTokenRequest = new GetSessionTokenRequest();
                f2564c = System.currentTimeMillis();
                getSessionTokenRequest.setDurationSeconds(7200);
                Credentials credentials = aWSSecurityTokenServiceClient.getSessionToken(getSessionTokenRequest).getCredentials();
                a = new AmazonS3Client(new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretAccessKey(), credentials.getSessionToken()), Region.getRegion(Regions.US_EAST_1));
            } catch (AmazonServiceException e2) {
                d.c.a.v0.g.a("CBLOG_ERROR", "AmazonServiceException!");
                d.c.a.v0.g.a("CBLOG_ERROR", "Caught Exception: " + e2.getMessage());
                d.c.a.v0.g.a("CBLOG_ERROR", "Response Status Code: " + e2.getStatusCode());
                d.c.a.v0.g.a("CBLOG_ERROR", "Error Code: " + e2.getErrorCode());
                sb = new StringBuilder();
                sb.append("Request ID: ");
                message = e2.getRequestId();
                sb.append(message);
                d.c.a.v0.g.a("CBLOG_ERROR", sb.toString());
                a = null;
            } catch (AmazonClientException e3) {
                d.c.a.v0.g.a("CBLOG_ERROR", "AmazonClientException!");
                d.c.a.v0.g.a("CBLOG_ERROR", "Caught an AmazonClientException, which means the client encountered an internal error while trying to communicate with S3, such as not being able to access the network.");
                sb = new StringBuilder();
                sb.append("Error Message: ");
                message = e3.getMessage();
                sb.append(message);
                d.c.a.v0.g.a("CBLOG_ERROR", sb.toString());
                a = null;
            } catch (Exception e4) {
                d.c.a.v0.g.a("CBLOG_ERROR", "AWS IOException!");
                e4.printStackTrace();
                a = null;
            }
        }
        return a;
    }

    public static String[] b(boolean z) {
        String[] strArr = new String[2];
        if (z) {
            strArr[0] = AppData.a(AppData.V[0], EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
            strArr[1] = AppData.a(AppData.X[0], EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
        } else {
            strArr[0] = AppData.a(AppData.U[0], EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
            strArr[1] = AppData.a(AppData.W[0], EmuFunctionJni.CBF8A9DCA34A88BE784E47EAF388DE2C1B());
        }
        return strArr;
    }
}
