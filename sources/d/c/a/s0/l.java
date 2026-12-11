package d.c.a.s0;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGL10 f2632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EGLDisplay f2633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EGLConfig[] f2634e;
    public EGLConfig f;
    public EGLContext g;
    public EGLSurface h;
    public GL10 i;

    public l(int i, int i2) {
        this.a = i;
        this.f2631b = i2;
        int[] iArr = {12375, i, 12374, i2, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f2632c = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f2633d = eGLDisplayEglGetDisplay;
        this.f2632c.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = {12352, 4, 12344};
        int[] iArr3 = new int[1];
        this.f2632c.eglChooseConfig(this.f2633d, iArr2, null, 0, iArr3);
        int i3 = iArr3[0];
        EGLConfig[] eGLConfigArr = new EGLConfig[i3];
        this.f2634e = eGLConfigArr;
        this.f2632c.eglChooseConfig(this.f2633d, iArr2, eGLConfigArr, i3, iArr3);
        EGLConfig eGLConfig = this.f2634e[0];
        this.f = eGLConfig;
        this.g = this.f2632c.eglCreateContext(this.f2633d, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreatePbufferSurface = this.f2632c.eglCreatePbufferSurface(this.f2633d, this.f, iArr);
        this.h = eGLSurfaceEglCreatePbufferSurface;
        this.f2632c.eglMakeCurrent(this.f2633d, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, this.g);
        this.i = (GL10) this.g.getGL();
        Thread.currentThread().getName();
    }

    public void a() {
        EGL10 egl10 = this.f2632c;
        EGLDisplay eGLDisplay = this.f2633d;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f2632c.eglDestroySurface(this.f2633d, this.h);
        this.f2632c.eglDestroyContext(this.f2633d, this.g);
    }

    public String b() {
        return this.i.glGetString(7938);
    }
}
