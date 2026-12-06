package com.facebook.react.modules.network;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: compiled from: ProgressiveStringDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private final CharsetDecoder a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f3091b = null;

    public k(Charset charset) {
        this.a = charset.newDecoder();
    }

    public String a(byte[] bArr, int i) {
        byte[] bArr2 = this.f3091b;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, this.f3091b.length, i);
            i += this.f3091b.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i);
        CharBuffer charBufferDecode = null;
        boolean z = false;
        int i2 = 0;
        while (!z && i2 < 4) {
            try {
                charBufferDecode = this.a.decode(byteBufferWrap);
                z = true;
            } catch (CharacterCodingException unused) {
                i2++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i - i2);
            }
        }
        if (z && i2 > 0) {
            byte[] bArr4 = new byte[i2];
            this.f3091b = bArr4;
            System.arraycopy(bArr, i - i2, bArr4, 0, i2);
        } else {
            this.f3091b = null;
        }
        if (z) {
            return new String(charBufferDecode.array(), 0, charBufferDecode.length());
        }
        p1.b.d.d.a.F("ReactNative", "failed to decode string from byte array");
        return "";
    }
}
