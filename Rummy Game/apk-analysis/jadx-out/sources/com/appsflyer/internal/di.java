package com.appsflyer.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class di extends FilterInputStream {
    private byte[] AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;
    private int[] afDebugLog;
    private int afErrorLog;
    private int afInfoLog;
    private int afRDLog;
    private dm valueOf;
    private final int values;

    public di(InputStream inputStream, int[] iArr, byte[] bArr, int i, boolean z, int i2) throws IOException {
        super(inputStream);
        this.afRDLog = Integer.MAX_VALUE;
        this.values = Math.min(Math.max(i, 3), 16);
        this.AFInAppEventParameterName = new byte[8];
        byte[] bArr2 = new byte[8];
        this.AFInAppEventType = bArr2;
        this.AFKeystoreWrapper = new byte[8];
        this.afDebugLog = new int[2];
        this.AFLogger = 8;
        this.afErrorLog = 8;
        this.afInfoLog = i2;
        if (i2 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.valueOf = new dm(iArr, this.values, true, false);
    }

    private int AFInAppEventParameterName() throws IOException {
        if (this.afRDLog == Integer.MAX_VALUE) {
            this.afRDLog = ((FilterInputStream) this).in.read();
        }
        if (this.AFLogger == 8) {
            byte[] bArr = this.AFInAppEventParameterName;
            int i = this.afRDLog;
            bArr[0] = (byte) i;
            if (i < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.AFInAppEventParameterName, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            values();
            int i4 = ((FilterInputStream) this).in.read();
            this.afRDLog = i4;
            this.AFLogger = 0;
            this.afErrorLog = i4 < 0 ? 8 - (this.AFInAppEventParameterName[7] & 255) : 8;
        }
        return this.afErrorLog;
    }

    private void values() {
        if (this.afInfoLog == 2) {
            byte[] bArr = this.AFInAppEventParameterName;
            System.arraycopy(bArr, 0, this.AFKeystoreWrapper, 0, bArr.length);
        }
        byte[] bArr2 = this.AFInAppEventParameterName;
        int i = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = this.values;
        dm dmVar = this.valueOf;
        dh.AFInAppEventParameterName(i, i2, false, i3, dmVar.AFInAppEventParameterName, dmVar.AFInAppEventType, this.afDebugLog);
        int[] iArr = this.afDebugLog;
        int i4 = iArr[0];
        int i5 = iArr[1];
        byte[] bArr3 = this.AFInAppEventParameterName;
        bArr3[0] = (byte) (i4 >> 24);
        bArr3[1] = (byte) (i4 >> 16);
        bArr3[2] = (byte) (i4 >> 8);
        bArr3[3] = (byte) i4;
        bArr3[4] = (byte) (i5 >> 24);
        bArr3[5] = (byte) (i5 >> 16);
        bArr3[6] = (byte) (i5 >> 8);
        bArr3[7] = (byte) i5;
        if (this.afInfoLog == 2) {
            for (int i6 = 0; i6 < 8; i6++) {
                byte[] bArr4 = this.AFInAppEventParameterName;
                bArr4[i6] = (byte) (bArr4[i6] ^ this.AFInAppEventType[i6]);
            }
            byte[] bArr5 = this.AFKeystoreWrapper;
            System.arraycopy(bArr5, 0, this.AFInAppEventType, 0, bArr5.length);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFInAppEventParameterName();
        return this.afErrorLog - this.AFLogger;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFInAppEventParameterName();
        int i = this.AFLogger;
        if (i >= this.afErrorLog) {
            return -1;
        }
        byte[] bArr = this.AFInAppEventParameterName;
        this.AFLogger = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            AFInAppEventParameterName();
            int i5 = this.AFLogger;
            if (i5 >= this.afErrorLog) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.AFInAppEventParameterName;
            this.AFLogger = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }
}
