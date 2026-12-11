package d.c.a.s0;

import com.portableandroid.classicboy.settings.N64Data;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2622e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public g(m mVar) {
        int iA = N64Data.a(mVar, "glide64Frameskip", 0);
        this.f2619b = iA < 0;
        this.a = Math.abs(iA);
        this.f2620c = N64Data.a(mVar, "glide64mk2_filtering", -1);
        this.f2621d = N64Data.a(mVar, "glide64mk2_fog", -1);
        this.f2622e = N64Data.a(mVar, "glide64mk2_buff_clear", -1);
        this.f = N64Data.a(mVar, "glide64mk2_swapmode", -1);
        this.g = N64Data.a(mVar, "glide64mk2_lodmode", -1);
        this.h = N64Data.a(mVar, "glide64mk2_fb_smart", -1);
        this.i = N64Data.a(mVar, "glide64mk2_fb_hires", -1);
        this.j = 0;
        this.k = N64Data.a(mVar, "glide64mk2_fb_render", -1);
        this.l = N64Data.a(mVar, "glide64mk2_fb_crc_mode", -1);
        this.m = N64Data.a(mVar, "glide64mk2_read_back_to_screen", -1);
        this.n = N64Data.a(mVar, "glide64mk2_detect_cpu_write", -1);
        this.o = N64Data.a(mVar, "glide64mk2_alt_tex_size", -1);
        this.p = N64Data.a(mVar, "glide64mk2_use_sts1_only", -1);
        this.q = N64Data.a(mVar, "glide64mk2_fast_crc", -1);
        this.r = N64Data.a(mVar, "glide64mk2_force_microcheck", -1);
        this.s = N64Data.a(mVar, "glide64mk2_force_quad3d", -1);
        this.t = N64Data.a(mVar, "glide64mk2_optimize_texrect", -1);
        this.u = N64Data.a(mVar, "glide64mk2_hires_buf_clear", -1);
        this.v = N64Data.a(mVar, "glide64mk2_fb_read_alpha", -1);
        this.w = N64Data.a(mVar, "glide64mk2_force_calc_sphere", -1);
        this.x = N64Data.a(mVar, "glide64mk2_texture_correction", -1);
        this.y = N64Data.a(mVar, "glide64mk2_increase_texrect_edge", -1);
        this.z = N64Data.a(mVar, "glide64mk2_decrease_fillrect_edge", -1);
        this.A = N64Data.a(mVar, "glide64mk2_stipple_mode", -1);
        this.B = -1;
        this.C = N64Data.a(mVar, "glide64mk2_clip_zmax", -1);
        this.D = N64Data.a(mVar, "glide64mk2_clip_zmin", -1);
        this.E = N64Data.a(mVar, "glide64mk2_adjust_aspect", -1);
        this.F = N64Data.a(mVar, "glide64mk2_correct_viewport", -1);
        this.G = N64Data.a(mVar, "glide64mk2_aspect", -1);
        this.H = N64Data.a(mVar, "glide64mk2_zmode_compare_less", -1);
        this.I = N64Data.a(mVar, "glide64mk2_old_style_adither", -1);
        this.J = N64Data.a(mVar, "glide64mk2_n64_z_scale", -1);
        this.K = N64Data.a(mVar, "glide64mk2_pal230", -1);
        this.L = N64Data.a(mVar, "glide64mk2_ignore_aux_copy", -1);
        this.O = N64Data.a(mVar, "glide64mk2_useless_is_useless", -1);
        this.N = N64Data.a(mVar, "glide64mk2_fb_read_always", 0);
        this.M = N64Data.a(mVar, "glide64mk2_wrpAnisotropic", 0);
    }
}
