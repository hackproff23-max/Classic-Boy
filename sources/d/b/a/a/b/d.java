package d.b.a.a.b;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f1880b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f1881c = new d();

    @SuppressLint({"HandlerLeak"})
    public class a extends d.b.a.a.d.a.b {
        public final Context a;

        public a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.a = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int iA = d.this.a(this.a);
            if (d.this == null) {
                throw null;
            }
            if (g.b(iA)) {
                d dVar = d.this;
                Context context = this.a;
                Intent intentA = dVar.a(context, iA, "n");
                dVar.a(context, iA, intentA != null ? PendingIntent.getActivity(context, 0, intentA, 134217728) : null);
            }
        }
    }

    public int a(Context context) {
        return a(context, e.a);
    }

    @Override // d.b.a.a.b.e
    public int a(Context context, int i) {
        return super.a(context, i);
    }

    @Override // d.b.a.a.b.e
    public Intent a(Context context, int i, String str) {
        return super.a(context, i, str);
    }

    public final String a() {
        synchronized (f1880b) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:236:0x04d7 A[PHI: r0
      0x04d7: PHI (r0v9 android.app.Notification) = (r0v7 android.app.Notification), (r0v8 android.app.Notification), (r0v10 android.app.Notification) binds: [B:235:0x04d5, B:217:0x049a, B:199:0x045e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43, types: [android.app.Notification, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.app.Notification$BubbleMetadata, java.lang.CharSequence] */
    @TargetApi(20)
    public final void a(Context context, int i, PendingIntent pendingIntent) {
        ?? r6;
        int i2;
        ?? r7;
        Notification notificationBuild;
        int i3;
        ArrayList<String> arrayList;
        if (i == 18) {
            new a(context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strA = i == 6 ? d.b.a.a.b.l.d.a(context, "common_google_play_services_resolution_required_title") : d.b.a.a.b.l.d.b(context, i);
        if (strA == null) {
            strA = context.getResources().getString(d.b.a.a.a.b.common_google_play_services_notification_ticker);
        }
        String strA2 = (i == 6 || i == 19) ? d.b.a.a.b.l.d.a(context, "common_google_play_services_resolution_required_text", d.b.a.a.b.l.d.a(context)) : d.b.a.a.b.l.d.a(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        c.h.d.g gVar = new c.h.d.g(context);
        gVar.j = true;
        gVar.r.flags |= 16;
        gVar.f969d = c.h.d.g.a(strA);
        c.h.d.f fVar = new c.h.d.f();
        fVar.f966c = c.h.d.g.a(strA2);
        if (gVar.i != fVar) {
            gVar.i = fVar;
            if (fVar.a != gVar) {
                fVar.a = gVar;
                gVar.a(fVar);
            }
        }
        int i4 = 20;
        if (d.b.a.a.b.l.o.a(context)) {
            if (!(Build.VERSION.SDK_INT >= 20)) {
                throw new IllegalStateException();
            }
            gVar.r.icon = context.getApplicationInfo().icon;
            gVar.g = 2;
            if (d.b.a.a.b.l.o.b(context)) {
                gVar.f967b.add(new c.h.d.e(d.b.a.a.a.a.common_full_open_on_phone, resources.getString(d.b.a.a.a.b.common_open_on_phone), pendingIntent));
            } else {
                gVar.f = pendingIntent;
            }
        } else {
            gVar.r.icon = R.drawable.stat_sys_warning;
            gVar.r.tickerText = c.h.d.g.a(resources.getString(d.b.a.a.a.b.common_google_play_services_notification_ticker));
            gVar.r.when = System.currentTimeMillis();
            gVar.f = pendingIntent;
            gVar.f970e = c.h.d.g.a(strA2);
        }
        if (d.b.a.a.b.l.o.g()) {
            if (!d.b.a.a.b.l.o.g()) {
                throw new IllegalStateException();
            }
            a();
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String strB = d.b.a.a.b.l.d.b(context);
            if (notificationChannel == null) {
                notificationChannel = new NotificationChannel("com.google.android.gms.availability", strB, 4);
            } else {
                if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                }
                gVar.n = "com.google.android.gms.availability";
            }
            notificationManager.createNotificationChannel(notificationChannel);
            gVar.n = "com.google.android.gms.availability";
        }
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = new Bundle();
        Notification.Builder builder = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(gVar.a, gVar.n) : new Notification.Builder(gVar.a);
        Notification notification = gVar.r;
        Icon icon = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(gVar.f969d).setContentText(gVar.f970e).setContentInfo(null).setContentIntent(gVar.f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        if (Build.VERSION.SDK_INT < 21) {
            builder.setSound(notification.sound, notification.audioStreamType);
        }
        builder.setSubText(null).setUsesChronometer(false).setPriority(gVar.g);
        for (c.h.d.e eVar : gVar.f967b) {
            if (Build.VERSION.SDK_INT >= i4) {
                IconCompat iconCompatA = eVar.a();
                Notification.Action.Builder builder2 = Build.VERSION.SDK_INT >= 23 ? new Notification.Action.Builder(iconCompatA != null ? iconCompatA.d() : icon, eVar.j, eVar.k) : new Notification.Action.Builder(iconCompatA != null ? iconCompatA.a() : 0, eVar.j, eVar.k);
                c.h.d.j[] jVarArr = eVar.f963c;
                if (jVarArr != null) {
                    int length = jVarArr.length;
                    RemoteInput[] remoteInputArr = new RemoteInput[length];
                    if (jVarArr.length > 0) {
                        c.h.d.j jVar = jVarArr[0];
                        throw null;
                    }
                    for (int i5 = 0; i5 < length; i5++) {
                        builder2.addRemoteInput(remoteInputArr[i5]);
                    }
                }
                Bundle bundle2 = eVar.a != null ? new Bundle(eVar.a) : new Bundle();
                bundle2.putBoolean("android.support.allowGeneratedReplies", eVar.f965e);
                if (Build.VERSION.SDK_INT >= 24) {
                    builder2.setAllowGeneratedReplies(eVar.f965e);
                }
                bundle2.putInt("android.support.action.semanticAction", eVar.g);
                if (Build.VERSION.SDK_INT >= 28) {
                    builder2.setSemanticAction(eVar.g);
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    builder2.setContextual(eVar.h);
                }
                bundle2.putBoolean("android.support.action.showsUserInterface", eVar.f);
                builder2.addExtras(bundle2);
                builder.addAction(builder2.build());
            } else {
                arrayList2.add(c.h.d.i.a(builder, eVar));
            }
            i4 = 20;
            icon = null;
        }
        Bundle bundle3 = gVar.k;
        if (bundle3 != null) {
            bundle.putAll(bundle3);
        }
        if (Build.VERSION.SDK_INT < 20 && gVar.j) {
            bundle.putBoolean("android.support.localOnly", true);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            builder.setShowWhen(gVar.h);
            if (Build.VERSION.SDK_INT < 21 && (arrayList = gVar.s) != null && !arrayList.isEmpty()) {
                ArrayList<String> arrayList3 = gVar.s;
                bundle.putStringArray("android.people", (String[]) arrayList3.toArray(new String[arrayList3.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            r6 = 0;
            builder.setLocalOnly(gVar.j).setGroup(null).setGroupSummary(false).setSortKey(null);
            i2 = gVar.p;
        } else {
            r6 = 0;
            i2 = 0;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            builder.setCategory(r6).setColor(gVar.l).setVisibility(gVar.m).setPublicVersion(r6).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it = gVar.s.iterator();
            while (it.hasNext()) {
                builder.addPerson(it.next());
            }
            if (gVar.f968c.size() > 0) {
                if (gVar.k == null) {
                    gVar.k = new Bundle();
                }
                Bundle bundle4 = gVar.k.getBundle("android.car.EXTENSIONS");
                if (bundle4 == null) {
                    bundle4 = new Bundle();
                }
                Bundle bundle5 = new Bundle();
                for (int i6 = 0; i6 < gVar.f968c.size(); i6++) {
                    bundle5.putBundle(Integer.toString(i6), c.h.d.i.a(gVar.f968c.get(i6)));
                }
                bundle4.putBundle("invisible_actions", bundle5);
                if (gVar.k == null) {
                    gVar.k = new Bundle();
                }
                gVar.k.putBundle("android.car.EXTENSIONS", bundle4);
                bundle.putBundle("android.car.EXTENSIONS", bundle4);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            builder.setExtras(gVar.k).setRemoteInputHistory(null);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            r7 = 0;
            r7 = 0;
            builder.setBadgeIconType(gVar.o).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(gVar.p);
            if (!TextUtils.isEmpty(gVar.n)) {
                builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        } else {
            r7 = 0;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            builder.setAllowSystemGeneratedContextualActions(gVar.q);
            builder.setBubbleMetadata(r7);
        }
        c.h.d.h hVar = gVar.i;
        if (hVar != null) {
            c.h.d.f fVar2 = (c.h.d.f) hVar;
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(builder).setBigContentTitle(r7).bigText(fVar2.f966c);
            if (fVar2.f971b) {
                bigTextStyleBigText.setSummaryText(r7);
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            notificationBuild = builder.build();
        } else if (i7 >= 24) {
            notificationBuild = builder.build();
            if (i2 != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && i2 == 2) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i8 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i8;
                    notificationBuild.defaults = i8 & (-3);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && i2 == 1) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i9 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i9;
                    notificationBuild.defaults = i9 & (-3);
                }
            }
        } else if (i7 >= 21) {
            builder.setExtras(bundle);
            notificationBuild = builder.build();
            if (i2 != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && i2 == 2) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i10 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i10;
                    notificationBuild.defaults = i10 & (-3);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && i2 == 1) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i11 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i11;
                    notificationBuild.defaults = i11 & (-3);
                }
            }
        } else if (i7 >= 20) {
            builder.setExtras(bundle);
            notificationBuild = builder.build();
            if (i2 != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && i2 == 2) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i12 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i12;
                    notificationBuild.defaults = i12 & (-3);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && i2 == 1) {
                    notificationBuild.sound = null;
                    notificationBuild.vibrate = null;
                    int i13 = notificationBuild.defaults & (-2);
                    notificationBuild.defaults = i13;
                    notificationBuild.defaults = i13 & (-3);
                }
            }
        } else if (i7 >= 19) {
            SparseArray<Bundle> sparseArrayA = c.h.d.i.a(arrayList2);
            if (sparseArrayA != null) {
                bundle.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
            }
            builder.setExtras(bundle);
            notificationBuild = builder.build();
        } else {
            Notification notificationBuild2 = builder.build();
            Bundle bundleA = b.a.a.a.a.a(notificationBuild2);
            Bundle bundle6 = new Bundle(bundle);
            for (String str : bundle.keySet()) {
                if (bundleA.containsKey(str)) {
                    bundle6.remove(str);
                }
            }
            bundleA.putAll(bundle6);
            SparseArray<Bundle> sparseArrayA2 = c.h.d.i.a(arrayList2);
            if (sparseArrayA2 != null) {
                b.a.a.a.a.a(notificationBuild2).putSparseParcelableArray("android.support.actionExtras", sparseArrayA2);
            }
            notificationBuild = notificationBuild2;
        }
        if (Build.VERSION.SDK_INT >= 21 && hVar != null && gVar.i == null) {
            throw null;
        }
        if (hVar != null) {
            b.a.a.a.a.a(notificationBuild);
        }
        if (i == 1 || i == 2 || i == 3) {
            i3 = 10436;
            g.f1883b.set(false);
        } else {
            i3 = 39789;
        }
        notificationManager.notify(i3, notificationBuild);
    }

    public boolean a(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        int i3;
        AlertDialog alertDialogCreate;
        d.b.a.a.b.l.q qVar = new d.b.a.a.b.l.q(super.a(activity, i, "d"), activity, i2);
        if (i == 0) {
            alertDialogCreate = null;
        } else {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
            AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
            if (builder == null) {
                builder = new AlertDialog.Builder(activity);
            }
            builder.setMessage(d.b.a.a.b.l.d.a(activity, i));
            if (onCancelListener != null) {
                builder.setOnCancelListener(onCancelListener);
            }
            Resources resources = activity.getResources();
            if (i == 1) {
                i3 = d.b.a.a.a.b.common_google_play_services_install_button;
            } else if (i != 2) {
                i3 = i != 3 ? R.string.ok : d.b.a.a.a.b.common_google_play_services_enable_button;
            } else {
                i3 = d.b.a.a.a.b.common_google_play_services_update_button;
            }
            String string = resources.getString(i3);
            if (string != null) {
                builder.setPositiveButton(string, qVar);
            }
            String strB = d.b.a.a.b.l.d.b(activity, i);
            if (strB != null) {
                builder.setTitle(strB);
            }
            alertDialogCreate = builder.create();
        }
        if (alertDialogCreate == null) {
            return false;
        }
        if (activity instanceof c.k.d.e) {
            c.k.d.r rVarF = ((c.k.d.e) activity).f();
            j jVar = new j();
            d.b.a.a.b.l.o.a(alertDialogCreate, "Cannot display null dialog");
            alertDialogCreate.setOnCancelListener(null);
            alertDialogCreate.setOnDismissListener(null);
            jVar.k0 = alertDialogCreate;
            if (onCancelListener != null) {
                jVar.l0 = onCancelListener;
            }
            jVar.a(rVarF, "GooglePlayServicesErrorDialog");
        } else {
            FragmentManager fragmentManager = activity.getFragmentManager();
            b bVar = new b();
            d.b.a.a.b.l.o.a(alertDialogCreate, "Cannot display null dialog");
            alertDialogCreate.setOnCancelListener(null);
            alertDialogCreate.setOnDismissListener(null);
            bVar.f1875b = alertDialogCreate;
            if (onCancelListener != null) {
                bVar.f1876c = onCancelListener;
            }
            bVar.show(fragmentManager, "GooglePlayServicesErrorDialog");
        }
        return true;
    }
}
