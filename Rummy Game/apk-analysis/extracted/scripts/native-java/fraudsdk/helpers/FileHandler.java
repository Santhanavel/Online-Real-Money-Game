package com.gameskraft.fraudsdk.helpers;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: FileHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class FileHandler {
    public final byte[] getFile(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            return bArr;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
