package org.webrtc;

import android.graphics.Matrix;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class VideoFrame {
    private final Buffer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6837b;
    private final long c;

    public interface Buffer {
        int a();

        int b();

        a c();

        Buffer i(int i, int i2, int i3, int i4, int i5, int i6);

        void l();

        void release();
    }

    public interface TextureBuffer extends Buffer {

        public enum Type {
            OES(36197),
            RGB(3553);

            private final int glTarget;

            Type(int i) {
                this.glTarget = i;
            }

            public int getGlTarget() {
                return this.glTarget;
            }
        }

        int d();

        Matrix f();

        Type getType();
    }

    public interface a extends Buffer {
        ByteBuffer e();

        int g();

        int h();

        ByteBuffer j();

        int k();

        ByteBuffer m();
    }

    public VideoFrame(Buffer buffer, int i, long j) {
        if (buffer == null) {
            throw new IllegalArgumentException("buffer not allowed to be null");
        }
        if (i % 90 != 0) {
            throw new IllegalArgumentException("rotation must be a multiple of 90");
        }
        this.a = buffer;
        this.f6837b = i;
        this.c = j;
    }

    public Buffer a() {
        return this.a;
    }

    public int b() {
        return this.f6837b % 180 == 0 ? this.a.a() : this.a.b();
    }

    public int c() {
        return this.f6837b % 180 == 0 ? this.a.b() : this.a.a();
    }

    public int d() {
        return this.f6837b;
    }

    public long e() {
        return this.c;
    }

    public void f() {
        this.a.release();
    }

    public void g() {
        this.a.l();
    }
}
