package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.react.bridge.ReadableMap;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public class IntBufferBatchMountItem {
    static final String f = "IntBufferBatchMountItem";
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f3022b;
    private final Object[] c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3023e;

    private static ReadableMap a(Object obj) {
        if (obj != null) {
            return (ReadableMap) obj;
        }
        return null;
    }

    public String toString() {
        int i;
        int i2;
        int i3;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("IntBufferBatchMountItem [surface:%d]:\n", Integer.valueOf(this.a)));
            int i4 = 0;
            int i5 = 0;
            while (i4 < this.d) {
                int i6 = i4 + 1;
                int i7 = this.f3022b[i4];
                int i8 = i7 & (-2);
                if ((i7 & 1) != 0) {
                    i = this.f3022b[i6];
                    i6++;
                } else {
                    i = 1;
                }
                for (int i9 = 0; i9 < i; i9++) {
                    if (i8 == 2) {
                        int i10 = i6 + 1;
                        i3 = i10 + 1;
                        sb.append(String.format("CREATE [%d] - layoutable:%d - %s\n", Integer.valueOf(this.f3022b[i6]), Integer.valueOf(this.f3022b[i10]), com.facebook.react.fabric.a.a((String) this.c[i5])));
                        i5 = i5 + 1 + 2;
                    } else {
                        if (i8 == 4) {
                            i2 = i6 + 1;
                            sb.append(String.format("DELETE [%d]\n", Integer.valueOf(this.f3022b[i6])));
                        } else if (i8 == 8) {
                            int i11 = i6 + 1;
                            int i12 = i11 + 1;
                            i3 = i12 + 1;
                            sb.append(String.format("INSERT [%d]->[%d] @%d\n", Integer.valueOf(this.f3022b[i6]), Integer.valueOf(this.f3022b[i11]), Integer.valueOf(this.f3022b[i12])));
                        } else if (i8 == 16) {
                            int i13 = i6 + 1;
                            int i14 = i13 + 1;
                            i3 = i14 + 1;
                            sb.append(String.format("REMOVE [%d]->[%d] @%d\n", Integer.valueOf(this.f3022b[i6]), Integer.valueOf(this.f3022b[i13]), Integer.valueOf(this.f3022b[i14])));
                        } else {
                            if (i8 == 32) {
                                a(this.c[i5]);
                                i3 = i6 + 1;
                                sb.append(String.format("UPDATE PROPS [%d]: %s\n", Integer.valueOf(this.f3022b[i6]), "<hidden>"));
                                i5++;
                            } else if (i8 == 64) {
                                i5++;
                                i2 = i6 + 1;
                                sb.append(String.format("UPDATE STATE [%d]\n", Integer.valueOf(this.f3022b[i6])));
                            } else if (i8 == 128) {
                                int i15 = i6 + 1;
                                int i16 = i15 + 1;
                                int i17 = i16 + 1;
                                int i18 = i17 + 1;
                                int i19 = i18 + 1;
                                sb.append(String.format("UPDATE LAYOUT [%d]: x:%d y:%d w:%d h:%d displayType:%d\n", Integer.valueOf(this.f3022b[i6]), Integer.valueOf(this.f3022b[i15]), Integer.valueOf(this.f3022b[i16]), Integer.valueOf(this.f3022b[i17]), Integer.valueOf(this.f3022b[i18]), Integer.valueOf(this.f3022b[i19])));
                                i6 = i19 + 1;
                            } else if (i8 == 512) {
                                int i20 = i6 + 1;
                                int i21 = i20 + 1;
                                int i22 = i21 + 1;
                                int i23 = i22 + 1;
                                sb.append(String.format("UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Integer.valueOf(this.f3022b[i6]), Integer.valueOf(this.f3022b[i20]), Integer.valueOf(this.f3022b[i21]), Integer.valueOf(this.f3022b[i22]), Integer.valueOf(this.f3022b[i23])));
                                i6 = i23 + 1;
                            } else {
                                if (i8 != 256) {
                                    p1.b.d.d.a.i(f, "String so far: " + sb.toString());
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i8 + " at index: " + i6);
                                }
                                i5++;
                                i2 = i6 + 1;
                                sb.append(String.format("UPDATE EVENTEMITTER [%d]\n", Integer.valueOf(this.f3022b[i6])));
                            }
                        }
                        i6 = i2;
                    }
                    i6 = i3;
                }
                i4 = i6;
            }
            return sb.toString();
        } catch (Exception e2) {
            p1.b.d.d.a.j(f, "Caught exception trying to print", e2);
            StringBuilder sb2 = new StringBuilder();
            for (int i24 = 0; i24 < this.d; i24++) {
                sb2.append(this.f3022b[i24]);
                sb2.append(", ");
            }
            p1.b.d.d.a.i(f, sb2.toString());
            for (int i25 = 0; i25 < this.f3023e; i25++) {
                String str = f;
                Object[] objArr = this.c;
                p1.b.d.d.a.i(str, objArr[i25] != null ? objArr[i25].toString() : "null");
            }
            return "";
        }
    }
}
