package com.gameskraft.fraudsdk.features;

import android.os.Build;
import kotlin.text.p;
import kotlin.text.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: EmulatorDetection.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class EmulatorDetection {
    private Boolean sIsProbablyRunningOnEmulator;

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0080 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x009a A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[Catch: Exception -> 0x00f5, TryCatch #0 {Exception -> 0x00f5, blocks: (B:3:0x0008, B:5:0x000c, B:7:0x0011, B:10:0x0024, B:12:0x0031, B:14:0x003b, B:16:0x0048, B:18:0x0052, B:45:0x00ea, B:20:0x005d, B:22:0x0068, B:24:0x0075, B:26:0x0080, B:28:0x008d, B:30:0x009a, B:32:0x00a4, B:34:0x00ae, B:36:0x00bd, B:38:0x00c7, B:40:0x00d4, B:42:0x00e1), top: B:50:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    public final boolean isProbablyRunningOnEmulator() throws Exception {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        try {
            Boolean bool = this.sIsProbablyRunningOnEmulator;
            if (bool != null) {
                return bool.booleanValue();
            }
            String str6 = Build.FINGERPRINT;
            l.d(str6, "FINGERPRINT");
            if (p.B(str6, "google/sdk_gphone_", false, 2, null)) {
                String str7 = Build.FINGERPRINT;
                l.d(str7, "FINGERPRINT");
                if (p.n(str7, ":user/release-keys", false, 2, null) && l.a(Build.MANUFACTURER, "Google")) {
                    String str8 = Build.PRODUCT;
                    l.d(str8, "PRODUCT");
                    if (p.B(str8, "sdk_gphone_", false, 2, null) && l.a(Build.BRAND, "google")) {
                        String str9 = Build.MODEL;
                        l.d(str9, "MODEL");
                        if (!p.B(str9, "sdk_gphone_", false, 2, null)) {
                            str = Build.FINGERPRINT;
                            l.d(str, "FINGERPRINT");
                            if (!p.B(str, "generic", false, 2, null)) {
                                str2 = Build.FINGERPRINT;
                                l.d(str2, "FINGERPRINT");
                                if (!p.B(str2, "unknown", false, 2, null)) {
                                    str3 = Build.MODEL;
                                    l.d(str3, "MODEL");
                                    if (!q.G(str3, "google_sdk", false, 2, null)) {
                                        str4 = Build.MODEL;
                                        l.d(str4, "MODEL");
                                        if (!q.G(str4, "Emulator", false, 2, null)) {
                                            str5 = Build.MODEL;
                                            l.d(str5, "MODEL");
                                            if (q.G(str5, "Android SDK built for x86", false, 2, null)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str = Build.FINGERPRINT;
                        l.d(str, "FINGERPRINT");
                        if (!p.B(str, "generic", false, 2, null)) {
                            str2 = Build.FINGERPRINT;
                            l.d(str2, "FINGERPRINT");
                            if (!p.B(str2, "unknown", false, 2, null)) {
                                str3 = Build.MODEL;
                                l.d(str3, "MODEL");
                                if (!q.G(str3, "google_sdk", false, 2, null)) {
                                    str4 = Build.MODEL;
                                    l.d(str4, "MODEL");
                                    if (!q.G(str4, "Emulator", false, 2, null)) {
                                        str5 = Build.MODEL;
                                        l.d(str5, "MODEL");
                                        if (q.G(str5, "Android SDK built for x86", false, 2, null)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    str = Build.FINGERPRINT;
                    l.d(str, "FINGERPRINT");
                    if (!p.B(str, "generic", false, 2, null)) {
                        str2 = Build.FINGERPRINT;
                        l.d(str2, "FINGERPRINT");
                        if (!p.B(str2, "unknown", false, 2, null)) {
                            str3 = Build.MODEL;
                            l.d(str3, "MODEL");
                            if (!q.G(str3, "google_sdk", false, 2, null)) {
                                str4 = Build.MODEL;
                                l.d(str4, "MODEL");
                                if (!q.G(str4, "Emulator", false, 2, null)) {
                                    str5 = Build.MODEL;
                                    l.d(str5, "MODEL");
                                    if (q.G(str5, "Android SDK built for x86", false, 2, null) && (!l.a("QC_Reference_Phone", Build.BOARD) || p.o("Xiaomi", Build.MANUFACTURER, true))) {
                                        String str10 = Build.MANUFACTURER;
                                        l.d(str10, "MANUFACTURER");
                                        if (!q.G(str10, "Genymotion", false, 2, null) && !l.a(Build.HOST, "Build2")) {
                                            String str11 = Build.BRAND;
                                            l.d(str11, "BRAND");
                                            if (p.B(str11, "generic", false, 2, null)) {
                                                String str12 = Build.DEVICE;
                                                l.d(str12, "DEVICE");
                                                if (!p.B(str12, "generic", false, 2, null)) {
                                                    z = l.a(Build.PRODUCT, "google_sdk");
                                                }
                                            } else if (l.a(Build.PRODUCT, "google_sdk")) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                str = Build.FINGERPRINT;
                l.d(str, "FINGERPRINT");
                if (!p.B(str, "generic", false, 2, null)) {
                    str2 = Build.FINGERPRINT;
                    l.d(str2, "FINGERPRINT");
                    if (!p.B(str2, "unknown", false, 2, null)) {
                        str3 = Build.MODEL;
                        l.d(str3, "MODEL");
                        if (!q.G(str3, "google_sdk", false, 2, null)) {
                            str4 = Build.MODEL;
                            l.d(str4, "MODEL");
                            if (!q.G(str4, "Emulator", false, 2, null)) {
                                str5 = Build.MODEL;
                                l.d(str5, "MODEL");
                                if (q.G(str5, "Android SDK built for x86", false, 2, null)) {
                                }
                            }
                        }
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.sIsProbablyRunningOnEmulator = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }
}
