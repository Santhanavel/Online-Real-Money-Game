package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
final class p2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.play.core.internal.g f4344b = new com.google.android.play.core.internal.g("VerifySliceTaskHandler");
    private final a0 a;

    p2(a0 a0Var) {
        this.a = a0Var;
    }

    private final void b(o2 o2Var, File file) {
        try {
            File fileC = this.a.C(o2Var.f4331b, o2Var.c, o2Var.d, o2Var.f4339e);
            if (!fileC.exists()) {
                throw new s0(String.format("Cannot find metadata files for slice %s.", o2Var.f4339e), o2Var.a);
            }
            try {
                if (!u1.a(n2.a(file, fileC)).equals(o2Var.f)) {
                    throw new s0(String.format("Verification failed for slice %s.", o2Var.f4339e), o2Var.a);
                }
                f4344b.d("Verification of slice %s of pack %s successful.", o2Var.f4339e, o2Var.f4331b);
            } catch (IOException e2) {
                throw new s0(String.format("Could not digest file during verification for slice %s.", o2Var.f4339e), e2, o2Var.a);
            } catch (NoSuchAlgorithmException e3) {
                throw new s0("SHA256 algorithm not supported.", e3, o2Var.a);
            }
        } catch (IOException e4) {
            throw new s0(String.format("Could not reconstruct slice archive during verification for slice %s.", o2Var.f4339e), e4, o2Var.a);
        }
    }

    public final void a(o2 o2Var) {
        File fileV = this.a.v(o2Var.f4331b, o2Var.c, o2Var.d, o2Var.f4339e);
        if (!fileV.exists()) {
            throw new s0(String.format("Cannot find unverified files for slice %s.", o2Var.f4339e), o2Var.a);
        }
        b(o2Var, fileV);
        File fileW = this.a.w(o2Var.f4331b, o2Var.c, o2Var.d, o2Var.f4339e);
        if (!fileW.exists()) {
            fileW.mkdirs();
        }
        if (!fileV.renameTo(fileW)) {
            throw new s0(String.format("Failed to move slice %s after verification.", o2Var.f4339e), o2Var.a);
        }
    }
}
