package d.c.a.s0;

import android.content.Context;
import android.util.Log;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.portableandroid.classicboy.settings.AppData;
import com.portableandroid.classicboy.settings.N64Data;
import com.portableandroid.classicboy.settings.UserPrefs;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f2626e;

    public static String a(boolean z) {
        return z ? "1" : "0";
    }

    public static void a(b bVar, b bVar2, N64Data n64Data, String str, String str2) {
        StringBuilder sb;
        String upperCase = n64Data.n;
        try {
            upperCase = URLEncoder.encode(upperCase, "UTF-8").replace("+", "%20").toUpperCase();
        } catch (UnsupportedEncodingException | NullPointerException e2) {
            StringBuilder sbA = d.a.a.a.a.a("Error on loading gameHeaderNameUrl: e=");
            sbA.append(e2.toString());
            Log.e("NativeConfigFile", sbA.toString());
        }
        String strA = bVar2.a(upperCase, str);
        if (strA == null || (!f2626e && str.equals("EnableCopyColorToRDRAM"))) {
            bVar.a("Video-GLideN64", str, str2);
            sb = new StringBuilder();
            sb.append("param=");
            sb.append(str);
            sb.append(" value=");
            sb.append(str2);
        } else {
            bVar.a("Video-GLideN64", str, strA);
            sb = new StringBuilder();
            sb.append("param(override)=");
            sb.append(str);
            sb.append(" value=");
            sb.append(strA);
        }
        Log.i("NativeConfigFile", sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0856  */
    /* JADX WARN: Code duplicated, block: B:71:0x0915  */
    /* JADX WARN: Code duplicated, block: B:72:0x091d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0942  */
    public static boolean a(Context context, boolean z, N64Data n64Data, UserPrefs userPrefs) {
        StringBuilder sb;
        String str;
        b bVar;
        GZIPInputStream gZIPInputStream;
        f2626e = AppData.c();
        b bVar2 = new b(n64Data.g0);
        bVar2.a("[<sectionless!>]", "window width", String.valueOf(n64Data.s));
        bVar2.a("[<sectionless!>]", "window height", String.valueOf(n64Data.t));
        bVar2.a("[<sectionless!>]", "auto frameskip", a(n64Data.H));
        bVar2.a("[<sectionless!>]", "max frameskip", String.valueOf(n64Data.G));
        bVar2.a("[<sectionless!>]", "polygon offset hack", a(userPrefs.b0));
        bVar2.a("[<sectionless!>]", "polygon offset factor", String.valueOf(userPrefs.c0));
        bVar2.a("[<sectionless!>]", "polygon offset units", String.valueOf(userPrefs.c0));
        bVar2.a("[<sectionless!>]", "enable fog", a(n64Data.I));
        bVar2.a("[<sectionless!>]", "texture 2xSAI", a(n64Data.J));
        bVar2.a("[<sectionless!>]", "enable alpha test", a(n64Data.L));
        bVar2.a("[<sectionless!>]", "force screen clear", a(n64Data.K));
        bVar2.a("[<sectionless!>]", "hack z", a(n64Data.M));
        b bVar3 = new b(n64Data.i0);
        bVar3.a("DEFAULT", "aspect", "2");
        b bVar4 = new b(n64Data.h);
        bVar4.a("Audio-OpenSLES", JsonDocumentFields.VERSION, "1.000000");
        bVar4.a("Audio-OpenSLES", "SWAP_CHANNELS", b(n64Data.X));
        bVar4.a("Audio-OpenSLES", "SECONDARY_BUFFER_SIZE", String.valueOf(n64Data.Z));
        bVar4.a("Audio-OpenSLES", "SECONDARY_BUFFER_NBR", String.valueOf(n64Data.a0));
        bVar4.a("Audio-OpenSLES", "SAMPLING_RATE", String.valueOf(n64Data.b0));
        bVar4.a("Audio-OpenSLES", "SAMPLING_TYPE", String.valueOf(n64Data.c0));
        bVar4.a("Audio-OpenSLES", "TIME_STRETCH_ENABLED", b(n64Data.Y));
        bVar4.a("Core", JsonDocumentFields.VERSION, "1.010000");
        bVar4.a("Core", "OnScreenDisplay", "False");
        bVar4.a("Core", "R4300Emulator", n64Data.v);
        bVar4.a("Core", "DisableExtraMem", b(n64Data.w));
        bVar4.a("Core", "AutoStateSlotIncrement", "False");
        bVar4.a("Core", "ScreenshotPath", '\"' + n64Data.r + '\"');
        bVar4.a("Core", "SaveStatePath", '\"' + n64Data.q + '\"');
        bVar4.a("Core", "SaveSRAMPath", '\"' + n64Data.p + '\"');
        bVar4.a("Core", "SharedDataPath", '\"' + n64Data.f1847e + '\"');
        bVar4.a("Core", "CountPerOp", String.valueOf(n64Data.W));
        bVar4.a("CoreEvents", JsonDocumentFields.VERSION, "1.000000");
        bVar4.a("CoreEvents", "Kbd Mapping Stop", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Fullscreen", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Save State", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Load State", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Increment Slot", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Reset", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Speed Down", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Speed Up", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Screenshot", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Pause", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Mute", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Increase Volume", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Decrease Volume", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Fast Forward", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Frame Advance", "\"\"");
        bVar4.a("CoreEvents", "Kbd Mapping Gameshark", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Stop", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Fullscreen", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Save State", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Load State", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Increment Slot", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Screenshot", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Pause", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Mute", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Increase Volume", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Decrease Volume", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Fast Forward", "\"\"");
        bVar4.a("CoreEvents", "Joy Mapping Gameshark", "\"\"");
        bVar4.a("UI-Console", JsonDocumentFields.VERSION, "1.000000");
        bVar4.a("UI-Console", "PluginDir", '\"' + n64Data.i + '\"');
        boolean z2 = true;
        bVar4.a("Transferpak", "GB-rom-1", n64Data.b(1));
        bVar4.a("Transferpak", "GB-ram-1", n64Data.a(1));
        bVar4.a("Transferpak", "GB-rom-2", n64Data.b(2));
        bVar4.a("Transferpak", "GB-ram-2", n64Data.a(2));
        bVar4.a("Transferpak", "GB-rom-3", n64Data.b(3));
        bVar4.a("Transferpak", "GB-ram-3", n64Data.a(3));
        bVar4.a("Transferpak", "GB-rom-4", n64Data.b(4));
        bVar4.a("Transferpak", "GB-ram-4", n64Data.a(4));
        String strReplaceAll = n64Data.z.f1856b;
        if (n64Data.E) {
            strReplaceAll = strReplaceAll.replaceAll("libmupen64plus-video-gliden64.*so", "libmupen64plus-video-gliden64.so");
        }
        if (n64Data.C && f2626e) {
            strReplaceAll = strReplaceAll.replace("libmupen64plus-video-glide64mk2.so", "libmupen64plus-video-glide64mk2-egl.so");
        }
        if (n64Data.F) {
            strReplaceAll = strReplaceAll.replaceAll("libmupen64plus-video-angrylion.so", "libmupen64plus-video-angrylion-rdp-plus.so");
        }
        bVar4.a("UI-Console", "VideoPlugin", '\"' + strReplaceAll + '\"');
        String strReplace = n64Data.A.f1856b;
        if (strReplace.endsWith("libmupen64plus-audio-sles.so") && AppData.L && n64Data.d0) {
            strReplace = strReplace.replace("libmupen64plus-audio-sles.so", "libmupen64plus-audio-sles-fp.so");
        }
        bVar4.a("UI-Console", "AudioPlugin", '\"' + strReplace + '\"');
        if (z) {
            sb = new StringBuilder();
            sb.append('\"');
            str = n64Data.l;
        } else {
            sb = new StringBuilder();
            sb.append('\"');
            str = n64Data.k;
        }
        sb.append(str);
        sb.append('\"');
        bVar4.a("UI-Console", "InputPlugin", sb.toString());
        bVar4.a("UI-Console", "RspPlugin", '\"' + n64Data.x + '\"');
        bVar4.a("rsp-cxd4", JsonDocumentFields.VERSION, "1");
        bVar4.a("rsp-cxd4", "DisplayListToGraphicsPlugin", a(n64Data.y));
        bVar4.a("rsp-cxd4", "AudioListToAudioPlugin", "0");
        bVar4.a("rsp-cxd4", "WaitForCPUHost", "0");
        bVar4.a("rsp-cxd4", "SupportCPUSemaphoreLock", "0");
        bVar4.a("Rsp-HLE", JsonDocumentFields.VERSION, "1");
        bVar4.a("Rsp-HLE", "RspFallback", d.a.a.a.a.a(new StringBuilder(), n64Data.i, "/libmupen64plus-rsp-cxd4.so"));
        bVar4.a("Rsp-HLE", "DisplayListToGraphicsPlugin", "1");
        bVar4.a("Rsp-HLE", "AudioListToAudioPlugin", "0");
        bVar4.a("Video-General", "Fullscreen", "False");
        bVar4.a("Video-General", "ScreenWidth", String.valueOf(n64Data.s));
        bVar4.a("Video-General", "ScreenHeight", String.valueOf(n64Data.t));
        bVar4.a("Video-General", "VerticalSync", "False");
        bVar4.a("Video-Glide64mk2", "vsync", "False");
        bVar4.a("Video-Glide64mk2", "force_polygon_offset", a(userPrefs.b0));
        bVar4.a("Video-Glide64mk2", "polygon_offset_factor", String.valueOf(userPrefs.c0));
        bVar4.a("Video-Glide64mk2", "polygon_offset_units", String.valueOf(userPrefs.c0));
        bVar4.a("Video-Glide64mk2", "autoframeskip", a(n64Data.D.f2619b));
        bVar4.a("Video-Glide64mk2", "maxframeskip", String.valueOf(n64Data.D.a));
        bVar4.a("Video-Glide64mk2", "filtering", String.valueOf(n64Data.D.f2620c));
        bVar4.a("Video-Glide64mk2", "fog", String.valueOf(n64Data.D.f2621d));
        bVar4.a("Video-Glide64mk2", "buff_clear", String.valueOf(n64Data.D.f2622e));
        bVar4.a("Video-Glide64mk2", "swapmode", String.valueOf(n64Data.D.f));
        bVar4.a("Video-Glide64mk2", "lodmode", String.valueOf(n64Data.D.g));
        bVar4.a("Video-Glide64mk2", "fb_smart", String.valueOf(n64Data.D.h));
        bVar4.a("Video-Glide64mk2", "fb_hires", String.valueOf(n64Data.D.i));
        bVar4.a("Video-Glide64mk2", "fb_get_info", String.valueOf(n64Data.D.j));
        bVar4.a("Video-Glide64mk2", "fb_render", String.valueOf(n64Data.D.k));
        bVar4.a("Video-Glide64mk2", "fb_crc_mode", String.valueOf(n64Data.D.l));
        bVar4.a("Video-Glide64mk2", "read_back_to_screen", String.valueOf(n64Data.D.m));
        bVar4.a("Video-Glide64mk2", "detect_cpu_write", String.valueOf(n64Data.D.n));
        bVar4.a("Video-Glide64mk2", "alt_tex_size", String.valueOf(n64Data.D.o));
        bVar4.a("Video-Glide64mk2", "use_sts1_only", String.valueOf(n64Data.D.p));
        bVar4.a("Video-Glide64mk2", "fast_crc", String.valueOf(n64Data.D.q));
        bVar4.a("Video-Glide64mk2", "force_microcheck", String.valueOf(n64Data.D.r));
        bVar4.a("Video-Glide64mk2", "force_quad3d", String.valueOf(n64Data.D.s));
        bVar4.a("Video-Glide64mk2", "optimize_texrect", String.valueOf(n64Data.D.t));
        bVar4.a("Video-Glide64mk2", "hires_buf_clear", String.valueOf(n64Data.D.u));
        bVar4.a("Video-Glide64mk2", "fb_read_alpha", String.valueOf(n64Data.D.v));
        bVar4.a("Video-Glide64mk2", "force_calc_sphere", String.valueOf(n64Data.D.w));
        bVar4.a("Video-Glide64mk2", "texture_correction", String.valueOf(n64Data.D.x));
        bVar4.a("Video-Glide64mk2", "increase_texrect_edge", String.valueOf(n64Data.D.y));
        bVar4.a("Video-Glide64mk2", "decrease_fillrect_edge", String.valueOf(n64Data.D.z));
        bVar4.a("Video-Glide64mk2", "stipple_mode", String.valueOf(n64Data.D.A));
        bVar4.a("Video-Glide64mk2", "stipple_pattern", String.valueOf(n64Data.D.B));
        bVar4.a("Video-Glide64mk2", "clip_zmax", String.valueOf(n64Data.D.C));
        bVar4.a("Video-Glide64mk2", "clip_zmin", String.valueOf(n64Data.D.D));
        bVar4.a("Video-Glide64mk2", "adjust_aspect", String.valueOf(n64Data.D.E));
        bVar4.a("Video-Glide64mk2", "correct_viewport", String.valueOf(n64Data.D.F));
        bVar4.a("Video-Glide64mk2", "aspect", String.valueOf(n64Data.D.G));
        bVar4.a("Video-Glide64mk2", "zmode_compare_less", String.valueOf(n64Data.D.H));
        bVar4.a("Video-Glide64mk2", "old_style_adither", String.valueOf(n64Data.D.I));
        bVar4.a("Video-Glide64mk2", "n64_z_scale", String.valueOf(n64Data.D.J));
        bVar4.a("Video-Glide64mk2", "pal230", String.valueOf(n64Data.D.K));
        bVar4.a("Video-Glide64mk2", "ignore_aux_copy", String.valueOf(n64Data.D.L));
        bVar4.a("Video-Glide64mk2", "useless_is_useless", String.valueOf(n64Data.D.O));
        bVar4.a("Video-Glide64mk2", "fb_read_always", String.valueOf(n64Data.D.N));
        bVar4.a("Video-Glide64mk2", "wrpAnisotropic", String.valueOf(n64Data.D.M));
        String str2 = n64Data.u.a("WidescreenHack", "False").equals("True") ? "3" : "0";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n64Data.f);
        sb2.append("/");
        File file = new File(d.a.a.a.a.a(sb2, n64Data.n, "_HIRESTEXTURES.htc"));
        boolean zExists = file.exists();
        a = zExists;
        if (zExists) {
            GZIPInputStream gZIPInputStream2 = null;
            try {
                try {
                    try {
                        gZIPInputStream = new GZIPInputStream(new FileInputStream(file));
                        try {
                            byte[] bArr = new byte[4];
                            gZIPInputStream.read(bArr);
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                            int i = byteBufferWrap.getInt();
                            f2623b = (i & 8388608) == 8388608;
                            f2624c = (i & 268435456) == 268435456;
                            f2625d = (i & 1073741824) == 1073741824;
                            gZIPInputStream.close();
                        } catch (IOException unused) {
                            gZIPInputStream2 = gZIPInputStream;
                            a = false;
                            if (gZIPInputStream2 != null) {
                                gZIPInputStream2.close();
                            }
                            bVar = new b(n64Data.h0);
                            bVar4.a("Video-GLideN64", "configVersion", String.valueOf(26));
                            a(bVar4, bVar, n64Data, "AspectRatio", str2);
                            a(bVar4, bVar, n64Data, "ForcePolygonOffset", b(userPrefs.b0));
                            a(bVar4, bVar, n64Data, "PolygonOffsetFactor", String.valueOf(userPrefs.c0));
                            a(bVar4, bVar, n64Data, "PolygonOffsetUnits", String.valueOf(userPrefs.c0));
                            a(bVar4, bVar, n64Data, "FXAA", b(n64Data.U.a));
                            a(bVar4, bVar, n64Data, "bilinearMode", b(n64Data.U.f2615b));
                            a(bVar4, bVar, n64Data, "enableHalosRemoval", b(n64Data.U.f2616c));
                            a(bVar4, bVar, n64Data, "MaxAnisotropy", String.valueOf(n64Data.U.f2617d));
                            a(bVar4, bVar, n64Data, "EnableNoise", b(n64Data.U.f2618e));
                            a(bVar4, bVar, n64Data, "EnableLOD", b(n64Data.U.f));
                            a(bVar4, bVar, n64Data, "EnableHWLighting", b(n64Data.U.g));
                            a(bVar4, bVar, n64Data, "EnableLegacyBlending", b(n64Data.U.h));
                            a(bVar4, bVar, n64Data, "EnableFragmentDepthWrite", b(n64Data.U.i));
                            a(bVar4, bVar, n64Data, "CorrectTexrectCoords", String.valueOf(n64Data.U.j));
                            a(bVar4, bVar, n64Data, "EnableNativeResTexrects", b(n64Data.U.k));
                            a(bVar4, bVar, n64Data, "BackgroundsMode", String.valueOf(n64Data.U.l));
                            a(bVar4, bVar, n64Data, "EnableBlitScreenWorkaround", b(userPrefs.d0));
                            a(bVar4, bVar, n64Data, "EnableFBEmulation", b(n64Data.U.m));
                            a(bVar4, bVar, n64Data, "BufferSwapMode", String.valueOf(n64Data.U.n));
                            a(bVar4, bVar, n64Data, "EnableCopyColorToRDRAM", String.valueOf(n64Data.U.o));
                            a(bVar4, bVar, n64Data, "EnableCopyAuxiliaryToRDRAM", b(n64Data.U.p));
                            a(bVar4, bVar, n64Data, "EnableCopyDepthToRDRAM", String.valueOf(n64Data.U.q));
                            a(bVar4, bVar, n64Data, "EnableCopyColorFromRDRAM", b(n64Data.U.r));
                            a(bVar4, bVar, n64Data, "EnableN64DepthCompare", b(n64Data.U.s));
                            a(bVar4, bVar, n64Data, "ForceDepthBufferClear", b(n64Data.U.t));
                            a(bVar4, bVar, n64Data, "UseNativeResolutionFactor", String.valueOf(n64Data.U.u));
                            a(bVar4, bVar, n64Data, "txFilterMode", String.valueOf(n64Data.U.v));
                            a(bVar4, bVar, n64Data, "txEnhancementMode", String.valueOf(n64Data.U.w));
                            a(bVar4, bVar, n64Data, "txDeposterize", b(n64Data.U.x));
                            a(bVar4, bVar, n64Data, "txFilterIgnoreBG", b(n64Data.U.y));
                            a(bVar4, bVar, n64Data, "txCacheSize", String.valueOf(n64Data.U.z));
                            a(bVar4, bVar, n64Data, "txHiresEnable", b(n64Data.U.A));
                            a(bVar4, bVar, n64Data, "txPath", n64Data.f);
                            if (a) {
                                a(bVar4, bVar, n64Data, "txHiresFullAlphaChannel", b(n64Data.U.B));
                                a(bVar4, bVar, n64Data, "txCacheCompression", b(n64Data.U.D));
                                a(bVar4, bVar, n64Data, "txForce16bpp", b(n64Data.U.E));
                                z2 = n64Data.U.F;
                            } else {
                                a(bVar4, bVar, n64Data, "txHiresFullAlphaChannel", b(n64Data.U.B));
                                a(bVar4, bVar, n64Data, "txCacheCompression", b(n64Data.U.D));
                                a(bVar4, bVar, n64Data, "txForce16bpp", b(n64Data.U.E));
                                z2 = n64Data.U.F;
                            }
                            a(bVar4, bVar, n64Data, "txSaveCache", b(z2));
                            a(bVar4, bVar, n64Data, "txHresAltCRC", b(n64Data.U.C));
                            a(bVar4, bVar, n64Data, "fontName", "DroidSans.ttf");
                            a(bVar4, bVar, n64Data, "fontSize", "18");
                            a(bVar4, bVar, n64Data, "fontColor", "B5E61D");
                            a(bVar4, bVar, n64Data, "ForceGammaCorrection", b(n64Data.U.G));
                            a(bVar4, bVar, n64Data, "GammaCorrectionLevel", String.valueOf(n64Data.U.H));
                            bVar4.a("Video-Rice", "ForcePolygonOffset", b(userPrefs.b0));
                            bVar4.a("Video-Rice", "PolygonOffsetFactor", String.valueOf(userPrefs.c0));
                            bVar4.a("Video-Rice", "PolygonOffsetUnits", String.valueOf(userPrefs.c0));
                            bVar4.a("Video-Rice", "ScreenUpdateSetting", n64Data.Q);
                            bVar4.a("Video-Rice", "FastTextureLoading", b(n64Data.O));
                            bVar4.a("Video-Rice", "SkipFrame", b(n64Data.N));
                            bVar4.a("Video-Rice", "LoadHiResTextures", b(n64Data.S));
                            if (n64Data.P) {
                                bVar4.a("Video-Rice", "ForceTextureFilter", "2");
                            } else {
                                bVar4.a("Video-Rice", "ForceTextureFilter", "0");
                            }
                            bVar4.a("Video-Rice", "TextureEnhancement", n64Data.R);
                            bVar4.a("Video-Rice", "TextureEnhancementControl", "1");
                            bVar4.a("Video-Rice", "Mipmapping", "0");
                            bVar4.a("Video-Rice", "FogMethod", a(n64Data.T));
                            if (AppData.J) {
                                bVar4.a("Video-Angrylion-Plus", "Parallel", b(n64Data.V.a));
                                bVar4.a("Video-Angrylion-Plus", "NumWorkers", String.valueOf(n64Data.V.f2611b));
                                bVar4.a("Video-Angrylion-Plus", "ViMode", String.valueOf(n64Data.V.f2612c));
                                bVar4.a("Video-Angrylion-Plus", "ViInterpolation", String.valueOf(n64Data.V.f2613d));
                                bVar4.a("Video-Angrylion-Plus", "ViWidescreen", b(n64Data.V.f2614e));
                                bVar4.a("Video-Angrylion-Plus", "ViHideOverscan", b(n64Data.V.f));
                            }
                            bVar2.b();
                            bVar3.b();
                            return bVar4.b();
                        } catch (Throwable th) {
                            th = th;
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (IOException unused2) {
                                    Log.e("NativeConfigFiles", "Unable to close gzip file");
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused3) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream = gZIPInputStream2;
                }
            } catch (IOException unused4) {
                Log.e("NativeConfigFiles", "Unable to close gzip file");
            }
        }
        bVar = new b(n64Data.h0);
        bVar4.a("Video-GLideN64", "configVersion", String.valueOf(26));
        a(bVar4, bVar, n64Data, "AspectRatio", str2);
        a(bVar4, bVar, n64Data, "ForcePolygonOffset", b(userPrefs.b0));
        a(bVar4, bVar, n64Data, "PolygonOffsetFactor", String.valueOf(userPrefs.c0));
        a(bVar4, bVar, n64Data, "PolygonOffsetUnits", String.valueOf(userPrefs.c0));
        a(bVar4, bVar, n64Data, "FXAA", b(n64Data.U.a));
        a(bVar4, bVar, n64Data, "bilinearMode", b(n64Data.U.f2615b));
        a(bVar4, bVar, n64Data, "enableHalosRemoval", b(n64Data.U.f2616c));
        a(bVar4, bVar, n64Data, "MaxAnisotropy", String.valueOf(n64Data.U.f2617d));
        a(bVar4, bVar, n64Data, "EnableNoise", b(n64Data.U.f2618e));
        a(bVar4, bVar, n64Data, "EnableLOD", b(n64Data.U.f));
        a(bVar4, bVar, n64Data, "EnableHWLighting", b(n64Data.U.g));
        a(bVar4, bVar, n64Data, "EnableLegacyBlending", b(n64Data.U.h));
        a(bVar4, bVar, n64Data, "EnableFragmentDepthWrite", b(n64Data.U.i));
        a(bVar4, bVar, n64Data, "CorrectTexrectCoords", String.valueOf(n64Data.U.j));
        a(bVar4, bVar, n64Data, "EnableNativeResTexrects", b(n64Data.U.k));
        a(bVar4, bVar, n64Data, "BackgroundsMode", String.valueOf(n64Data.U.l));
        a(bVar4, bVar, n64Data, "EnableBlitScreenWorkaround", b(userPrefs.d0));
        a(bVar4, bVar, n64Data, "EnableFBEmulation", b(n64Data.U.m));
        a(bVar4, bVar, n64Data, "BufferSwapMode", String.valueOf(n64Data.U.n));
        a(bVar4, bVar, n64Data, "EnableCopyColorToRDRAM", String.valueOf(n64Data.U.o));
        a(bVar4, bVar, n64Data, "EnableCopyAuxiliaryToRDRAM", b(n64Data.U.p));
        a(bVar4, bVar, n64Data, "EnableCopyDepthToRDRAM", String.valueOf(n64Data.U.q));
        a(bVar4, bVar, n64Data, "EnableCopyColorFromRDRAM", b(n64Data.U.r));
        a(bVar4, bVar, n64Data, "EnableN64DepthCompare", b(n64Data.U.s));
        a(bVar4, bVar, n64Data, "ForceDepthBufferClear", b(n64Data.U.t));
        a(bVar4, bVar, n64Data, "UseNativeResolutionFactor", String.valueOf(n64Data.U.u));
        a(bVar4, bVar, n64Data, "txFilterMode", String.valueOf(n64Data.U.v));
        a(bVar4, bVar, n64Data, "txEnhancementMode", String.valueOf(n64Data.U.w));
        a(bVar4, bVar, n64Data, "txDeposterize", b(n64Data.U.x));
        a(bVar4, bVar, n64Data, "txFilterIgnoreBG", b(n64Data.U.y));
        a(bVar4, bVar, n64Data, "txCacheSize", String.valueOf(n64Data.U.z));
        a(bVar4, bVar, n64Data, "txHiresEnable", b(n64Data.U.A));
        a(bVar4, bVar, n64Data, "txPath", n64Data.f);
        if (a || !n64Data.U.A) {
            a(bVar4, bVar, n64Data, "txHiresFullAlphaChannel", b(n64Data.U.B));
            a(bVar4, bVar, n64Data, "txCacheCompression", b(n64Data.U.D));
            a(bVar4, bVar, n64Data, "txForce16bpp", b(n64Data.U.E));
            z2 = n64Data.U.F;
        } else {
            a(bVar4, bVar, n64Data, "txHiresFullAlphaChannel", b(f2625d));
            a(bVar4, bVar, n64Data, "txCacheCompression", b(f2623b));
            a(bVar4, bVar, n64Data, "txForce16bpp", b(f2624c));
        }
        a(bVar4, bVar, n64Data, "txSaveCache", b(z2));
        a(bVar4, bVar, n64Data, "txHresAltCRC", b(n64Data.U.C));
        a(bVar4, bVar, n64Data, "fontName", "DroidSans.ttf");
        a(bVar4, bVar, n64Data, "fontSize", "18");
        a(bVar4, bVar, n64Data, "fontColor", "B5E61D");
        a(bVar4, bVar, n64Data, "ForceGammaCorrection", b(n64Data.U.G));
        a(bVar4, bVar, n64Data, "GammaCorrectionLevel", String.valueOf(n64Data.U.H));
        bVar4.a("Video-Rice", "ForcePolygonOffset", b(userPrefs.b0));
        bVar4.a("Video-Rice", "PolygonOffsetFactor", String.valueOf(userPrefs.c0));
        bVar4.a("Video-Rice", "PolygonOffsetUnits", String.valueOf(userPrefs.c0));
        bVar4.a("Video-Rice", "ScreenUpdateSetting", n64Data.Q);
        bVar4.a("Video-Rice", "FastTextureLoading", b(n64Data.O));
        bVar4.a("Video-Rice", "SkipFrame", b(n64Data.N));
        bVar4.a("Video-Rice", "LoadHiResTextures", b(n64Data.S));
        if (n64Data.P) {
            bVar4.a("Video-Rice", "ForceTextureFilter", "2");
        } else {
            bVar4.a("Video-Rice", "ForceTextureFilter", "0");
        }
        bVar4.a("Video-Rice", "TextureEnhancement", n64Data.R);
        bVar4.a("Video-Rice", "TextureEnhancementControl", "1");
        bVar4.a("Video-Rice", "Mipmapping", "0");
        bVar4.a("Video-Rice", "FogMethod", a(n64Data.T));
        if (AppData.J) {
            bVar4.a("Video-Angrylion-Plus", "Parallel", b(n64Data.V.a));
            bVar4.a("Video-Angrylion-Plus", "NumWorkers", String.valueOf(n64Data.V.f2611b));
            bVar4.a("Video-Angrylion-Plus", "ViMode", String.valueOf(n64Data.V.f2612c));
            bVar4.a("Video-Angrylion-Plus", "ViInterpolation", String.valueOf(n64Data.V.f2613d));
            bVar4.a("Video-Angrylion-Plus", "ViWidescreen", b(n64Data.V.f2614e));
            bVar4.a("Video-Angrylion-Plus", "ViHideOverscan", b(n64Data.V.f));
        }
        bVar2.b();
        bVar3.b();
        return bVar4.b();
    }

    public static String b(boolean z) {
        return z ? "True" : "False";
    }
}
