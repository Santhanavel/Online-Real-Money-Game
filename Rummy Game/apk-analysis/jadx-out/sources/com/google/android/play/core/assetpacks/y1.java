package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.play.core.internal.g f4376b = new com.google.android.play.core.internal.g("MergeSliceTaskHandler");
    private final a0 a;

    y1(a0 a0Var) {
        this.a = a0Var;
    }

    private static void b(File file, File file2) {
        if (!file.isDirectory()) {
            if (file2.exists()) {
                String strValueOf = String.valueOf(file2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 51);
                sb.append("File clashing with existing file from other slice: ");
                sb.append(strValueOf);
                throw new s0(sb.toString());
            }
            if (file.renameTo(file2)) {
                return;
            }
            String strValueOf2 = String.valueOf(file);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 21);
            sb2.append("Unable to move file: ");
            sb2.append(strValueOf2);
            throw new s0(sb2.toString());
        }
        file2.mkdirs();
        for (File file3 : file.listFiles()) {
            b(file3, new File(file2, file3.getName()));
        }
        if (file.delete()) {
            return;
        }
        String strValueOf3 = String.valueOf(file);
        StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 28);
        sb3.append("Unable to delete directory: ");
        sb3.append(strValueOf3);
        throw new s0(sb3.toString());
    }

    public final void a(x1 x1Var) {
        File fileW = this.a.w(x1Var.f4331b, x1Var.c, x1Var.d, x1Var.f4374e);
        if (!fileW.exists()) {
            throw new s0(String.format("Cannot find verified files for slice %s.", x1Var.f4374e), x1Var.a);
        }
        File fileX = this.a.x(x1Var.f4331b, x1Var.c, x1Var.d);
        if (!fileX.exists()) {
            fileX.mkdirs();
        }
        b(fileW, fileX);
        try {
            this.a.z(x1Var.f4331b, x1Var.c, x1Var.d, this.a.y(x1Var.f4331b, x1Var.c, x1Var.d) + 1);
        } catch (IOException e2) {
            f4376b.b("Writing merge checkpoint failed with %s.", e2.getMessage());
            throw new s0("Writing merge checkpoint failed.", e2, x1Var.a);
        }
    }
}
