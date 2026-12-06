package org.webrtc;

import android.graphics.ImageFormat;
import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: CameraEnumerationAndroid.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {
    static final ArrayList<q1> a = new ArrayList<>(Arrays.asList(new q1(160, 120), new q1(240, 160), new q1(320, 240), new q1(LogSeverity.WARNING_VALUE, 240), new q1(480, 320), new q1(640, 360), new q1(640, 480), new q1(768, 480), new q1(854, 480), new q1(LogSeverity.EMERGENCY_VALUE, LogSeverity.CRITICAL_VALUE), new q1(960, 540), new q1(960, 640), new q1(1024, 576), new q1(1024, LogSeverity.CRITICAL_VALUE), new q1(1280, 720), new q1(1280, 1024), new q1(1920, 1080), new q1(1920, 1440), new q1(2560, 1440), new q1(3840, 2160)));

    /* JADX INFO: compiled from: CameraEnumerationAndroid.java */
    class a extends d<c.a> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i) {
            super(null);
            this.a = i;
        }

        private int c(int i, int i2, int i3, int i4) {
            if (i < i2) {
                return i * i3;
            }
            return ((i - i2) * i4) + (i3 * i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.webrtc.d0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(c.a aVar) {
            return c(aVar.a, 8000, 1, 4) + c(Math.abs((this.a * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA) - aVar.f6856b), 5000, 1, 3);
        }
    }

    /* JADX INFO: compiled from: CameraEnumerationAndroid.java */
    class b extends d<q1> {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6854b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, int i2) {
            super(null);
            this.a = i;
            this.f6854b = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.webrtc.d0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(q1 q1Var) {
            return Math.abs(this.a - q1Var.a) + Math.abs(this.f6854b - q1Var.f6887b);
        }
    }

    /* JADX INFO: compiled from: CameraEnumerationAndroid.java */
    private static abstract class d<T> implements Comparator<T> {
        private d() {
        }

        abstract int a(T t2);

        @Override // java.util.Comparator
        public int compare(T t2, T t3) {
            return a(t2) - a(t3);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static c.a a(List<c.a> list, int i) {
        return (c.a) Collections.min(list, new a(i));
    }

    public static q1 b(List<q1> list, int i, int i2) {
        return (q1) Collections.min(list, new b(i, i2));
    }

    static void c(Histogram histogram, q1 q1Var) {
        histogram.a(a.indexOf(q1Var) + 1);
    }

    /* JADX INFO: compiled from: CameraEnumerationAndroid.java */
    public static class c {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6855b;
        public final a c;

        /* JADX INFO: compiled from: CameraEnumerationAndroid.java */
        public static class a {
            public int a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f6856b;

            public a(int i, int i2) {
                this.a = i;
                this.f6856b = i2;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.a == aVar.a && this.f6856b == aVar.f6856b;
            }

            public int hashCode() {
                return (this.a * 65537) + 1 + this.f6856b;
            }

            public String toString() {
                return "[" + (this.a / 1000.0f) + Constants.COLON_SEPARATOR + (this.f6856b / 1000.0f) + "]";
            }
        }

        public c(int i, int i2, int i3, int i4) {
            this.a = i;
            this.f6855b = i2;
            this.c = new a(i3, i4);
        }

        public static int b(int i, int i2, int i3) {
            if (i3 == 17) {
                return ((i * i2) * ImageFormat.getBitsPerPixel(i3)) / 8;
            }
            throw new UnsupportedOperationException("Don't know how to calculate the frame size of non-NV21 image formats.");
        }

        public int a() {
            return b(this.a, this.f6855b, 17);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && this.f6855b == cVar.f6855b && this.c.equals(cVar.c);
        }

        public int hashCode() {
            return (((this.a * 65497) + this.f6855b) * 251) + 1 + this.c.hashCode();
        }

        public String toString() {
            return this.a + "x" + this.f6855b + "@" + this.c;
        }

        public c(int i, int i2, a aVar) {
            this.a = i;
            this.f6855b = i2;
            this.c = aVar;
        }
    }
}
