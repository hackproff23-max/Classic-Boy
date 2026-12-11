package d.c.a.l0.m;

import android.annotation.TargetApi;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.auth.AwsChunkedEncodingInputStream;
import com.amazonaws.services.s3.internal.ProgressReportingInputStream;
import com.portableandroid.classicboy.settings.AppData;
import d.c.a.v0.g;

/* JADX INFO: loaded from: classes.dex */
public class b extends d.c.a.l0.m.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2419c = new int[128];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2421e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;

    @TargetApi(12)
    public class a implements View.OnGenericMotionListener {
        public a() {
        }

        public final float a(float f, d.c.a.l0.n.a aVar, InputDevice inputDevice, int i) {
            InputDevice.MotionRange motionRange;
            float range;
            if (aVar == null) {
                return f;
            }
            int i2 = aVar.a.get(i);
            if (i2 == 1) {
                return 0.0f;
            }
            if (inputDevice == null || (motionRange = inputDevice.getMotionRange(i, 16777232)) == null) {
                return f;
            }
            if (i2 == 2) {
                return (((f - motionRange.getMin()) / motionRange.getRange()) * 2.0f) - 1.0f;
            }
            if (i2 == 3) {
                f -= motionRange.getMin();
                range = motionRange.getRange();
            } else {
                if (i2 != 102) {
                    return f;
                }
                range = 0.63f;
            }
            return f / range;
        }

        /* JADX WARN: Code duplicated, block: B:67:0x011f A[PHI: r9
          0x011f: PHI (r9v11 int) = (r9v8 int), (r9v18 int) binds: [B:66:0x011d, B:57:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.view.View.OnGenericMotionListener
        public boolean onGenericMotion(View view, MotionEvent motionEvent) {
            float f;
            float axisValue;
            float axisValue2;
            float axisValue3;
            float axisValue4;
            b bVar;
            int[] iArr;
            int source = motionEvent.getSource();
            if (source == 16777232) {
                InputDevice device = motionEvent.getDevice();
                d.c.a.l0.n.a aVarA = d.c.a.l0.n.a.a(device);
                if (aVarA != null) {
                    int[] iArr2 = aVarA.f2438d;
                    float[] fArr = new float[iArr2.length];
                    for (int i = 0; i < iArr2.length; i++) {
                        int i2 = iArr2[i];
                        int iB = d.c.a.l0.m.a.b(i2);
                        float fA = a(motionEvent.getAxisValue(iB), aVarA, device, iB);
                        if (d.c.a.l0.m.a.c(i2) == (fA > 0.0f)) {
                            fArr[i] = Math.abs(fA);
                        } else {
                            fArr[i] = 0.0f;
                        }
                    }
                    b.this.a(iArr2, fArr, motionEvent.getDeviceId());
                } else {
                    float[] fArr2 = new float[b.this.f2419c.length];
                    int i3 = 0;
                    while (true) {
                        bVar = b.this;
                        iArr = bVar.f2419c;
                        if (i3 >= iArr.length) {
                            break;
                        }
                        int i4 = iArr[i3];
                        int iB2 = d.c.a.l0.m.a.b(i4);
                        float fA2 = a(motionEvent.getAxisValue(iB2), aVarA, device, iB2);
                        if (d.c.a.l0.m.a.c(i4) == (fA2 > 0.0f)) {
                            fArr2[i3] = Math.abs(fA2);
                        } else {
                            fArr2[i3] = 0.0f;
                        }
                        i3++;
                    }
                    bVar.a(iArr, fArr2, motionEvent.getDeviceId());
                }
                return true;
            }
            if (!b.this.i || (source != 8194 && source != 131076)) {
                if (b.this.h) {
                    if (source == 4098) {
                        b.this.a((motionEvent.getAction() & 255) | AwsChunkedEncodingInputStream.DEFAULT_BUFFER_SIZE, motionEvent.getPressure(), (int) motionEvent.getAxisValue(0), (int) motionEvent.getAxisValue(1), 0, 0, 0);
                        return true;
                    }
                    if (source == 16386 || source == 49154) {
                        float axisValue5 = motionEvent.getAxisValue(0);
                        float axisValue6 = motionEvent.getAxisValue(1);
                        if (AppData.N) {
                            axisValue = motionEvent.getAxisValue(27);
                            axisValue2 = motionEvent.getAxisValue(28);
                        } else {
                            b bVar2 = b.this;
                            int i5 = bVar2.f;
                            if (i5 == Integer.MIN_VALUE) {
                                bVar2.f = (int) axisValue5;
                                f = 0.0f;
                            } else {
                                int i6 = (int) axisValue5;
                                f = i6 - i5;
                                bVar2.f = i6;
                            }
                            b bVar3 = b.this;
                            int i7 = bVar3.g;
                            if (i7 == Integer.MIN_VALUE) {
                                bVar3.g = (int) axisValue6;
                                axisValue = f;
                                axisValue2 = 0.0f;
                            } else {
                                int i8 = (int) axisValue6;
                                float f2 = i8 - i7;
                                bVar3.g = i8;
                                axisValue = f;
                                axisValue2 = f2;
                            }
                        }
                        b.this.a((motionEvent.getAction() & 255) | AwsChunkedEncodingInputStream.DEFAULT_CHUNK_SIZE, 0.0f, (int) axisValue5, (int) axisValue6, 0, (int) axisValue, (int) axisValue2);
                        return true;
                    }
                }
                return false;
            }
            float axisValue7 = motionEvent.getAxisValue(0);
            float axisValue8 = motionEvent.getAxisValue(1);
            float axisValue9 = motionEvent.getAxisValue(9);
            float pressure = motionEvent.getPressure();
            if (AppData.N) {
                axisValue3 = motionEvent.getAxisValue(27);
                axisValue4 = motionEvent.getAxisValue(28);
            } else {
                b bVar4 = b.this;
                int i9 = bVar4.f2420d;
                if (i9 == Integer.MIN_VALUE) {
                    bVar4.f2420d = (int) axisValue7;
                    axisValue3 = 0.0f;
                } else {
                    int i10 = (int) axisValue7;
                    axisValue3 = i10 - i9;
                    bVar4.f2420d = i10;
                }
                b bVar5 = b.this;
                int i11 = bVar5.f2421e;
                if (i11 == Integer.MIN_VALUE) {
                    bVar5.f2421e = (int) axisValue8;
                    axisValue4 = 0.0f;
                } else {
                    int i12 = (int) axisValue8;
                    bVar5.f2421e = i12;
                    axisValue4 = i12 - i11;
                }
            }
            int action = motionEvent.getAction() & 255;
            if (AppData.L) {
                if (motionEvent.isButtonPressed(1)) {
                    action |= 256;
                }
                if (motionEvent.isButtonPressed(2)) {
                    action |= 512;
                }
                if (motionEvent.isButtonPressed(4)) {
                    action |= 1024;
                }
            } else {
                int buttonState = motionEvent.getButtonState();
                if ((buttonState & 1) != 0) {
                    action |= 256;
                }
                if ((buttonState & 2) != 0) {
                    action |= 512;
                }
                if ((buttonState & 4) != 0) {
                    action |= 1024;
                }
            }
            if (axisValue9 > 0.0f) {
                action |= 4096;
            } else if (axisValue9 < 0.0f) {
                action |= ProgressReportingInputStream.NOTIFICATION_THRESHOLD;
            }
            b.this.a(action | 65536, pressure, (int) axisValue7, (int) axisValue8, (int) (axisValue9 * 100.0f), (int) axisValue3, (int) axisValue4);
            return true;
        }
    }

    @TargetApi(12)
    public b(View view) {
        int i = 0;
        while (true) {
            int[] iArr = this.f2419c;
            if (i >= iArr.length) {
                this.f2420d = RecyclerView.UNDEFINED_DURATION;
                this.f2421e = RecyclerView.UNDEFINED_DURATION;
                this.f = RecyclerView.UNDEFINED_DURATION;
                this.g = RecyclerView.UNDEFINED_DURATION;
                view.setOnGenericMotionListener(new a());
                view.requestFocus();
                return;
            }
            int i2 = i + 1;
            iArr[i] = -i2;
            i = i2;
        }
    }

    public void a(boolean z) {
        g.b();
        this.i = z;
    }

    public void b(boolean z) {
        g.b();
        this.h = z;
    }
}
