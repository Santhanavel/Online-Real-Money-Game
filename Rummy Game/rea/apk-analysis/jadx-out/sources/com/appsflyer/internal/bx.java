package com.appsflyer.internal;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes.dex */
public final class bx {
    private static char AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 1;
    private static long AFKeystoreWrapper = 7667680024374376713L;
    private static int valueOf;
    private static int values;

    private static am AFKeystoreWrapper(ae aeVar, String str, String str2, String str3) {
        if (str == null) {
            return new am(aeVar.values == cy.DEFAULT, da.NA);
        }
        String string = "";
        String strIntern = values((char) TextUtils.indexOf("", "", 0, 0), "辴렞谬\u0e71잘滒뙫\ue4de戌네緬嶼\ue7f6柇⯷뒞淚㐗닚\ue6f3ɤ搪웢珧혆\udaea輞蓲껃䚽렖칆켸欯\udd8a퓌ꑀ\uf8c7鿴蜿남런\uda77脕ﱳ⢽頰爴䆉쟏ｈ臕悬搕쒈⡧⅑ꟊꮛ밐孯ଷ㟕뼍", "礉栱ቛ橩", ViewConfiguration.getKeyRepeatDelay() >> 16, "\uebdf䟻⺏墙").intern();
        if (aeVar.values == cy.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            str3 = strIntern;
        }
        boolean zEquals = AFInAppEventType(new StringBuilder(str3).reverse().toString(), aeVar.AFInAppEventParameterName, PaymentConstants.SubCategory.LifeCycle.ANDROID, "v1", string).equals(str);
        return new am(zEquals, zEquals ? da.SUCCESS : da.FAILURE);
    }

    private static String values(char c, String str, String str2, int i, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (dn.AFInAppEventType) {
            char[] cArr4 = (char[]) cArr.clone();
            char[] cArr5 = (char[]) cArr2.clone();
            cArr4[0] = (char) (c ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr3.length;
            char[] cArr6 = new char[length];
            dn.valueOf = 0;
            while (dn.valueOf < length) {
                int i2 = (dn.valueOf + 2) % 4;
                int i3 = (dn.valueOf + 3) % 4;
                char c2 = (char) (((cArr4[dn.valueOf % 4] * 32718) + cArr5[i2]) % 65535);
                dn.AFInAppEventParameterName = c2;
                cArr5[i3] = (char) (((cArr4[i3] * 32718) + cArr5[i2]) / 65535);
                cArr4[i3] = c2;
                cArr6[dn.valueOf] = (char) (((((long) (cArr4[i3] ^ cArr3[dn.valueOf])) ^ AFKeystoreWrapper) ^ ((long) values)) ^ ((long) AFInAppEventParameterName));
                dn.valueOf++;
            }
            str4 = new String(cArr6);
        }
        return str4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0034  */
    /* JADX WARN: Code duplicated, block: B:31:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final am AFInAppEventType(ae aeVar, String str, String str2, String str3) {
        char c;
        int i;
        int i2 = valueOf + 119;
        AFInAppEventType = i2 % 128;
        Object obj = null;
        boolean z = true;
        if (i2 % 2 != 0) {
            if (aeVar != null) {
                if (str2 != null) {
                    c = 'X';
                } else {
                    c = '0';
                }
                if (c != 'X') {
                    i = valueOf + 11;
                    AFInAppEventType = i % 128;
                    if (i % 2 == 0) {
                        super.hashCode();
                        if (str3 == null) {
                        }
                    } else if (str3 == null) {
                    }
                }
            }
            if (!z) {
            }
        }
        super.hashCode();
        if ((aeVar != null ? '.' : 'O') != 'O') {
            if (str2 != null) {
                c = 'X';
            } else {
                c = '0';
            }
            if (c != 'X') {
                i = valueOf + 11;
                AFInAppEventType = i % 128;
                if (i % 2 == 0) {
                    super.hashCode();
                    if (str3 == null) {
                    }
                } else if (str3 == null) {
                }
            }
        }
        return !z ? new am(false, da.INTERNAL_ERROR) : AFKeystoreWrapper(aeVar, str, str2, str3);
        int i3 = AFInAppEventType + 23;
        valueOf = i3 % 128;
        int i4 = i3 % 2;
        z = false;
        if (!z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
        if ((r8.length() < 12 ? 2 : '[') != '[') goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        r9 = com.appsflyer.internal.bx.valueOf + 101;
        com.appsflyer.internal.bx.AFInAppEventType = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if ((r9 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        r9 = '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        r9 = 'L';
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r9 == '0') goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        r9 = r9.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        return r8.substring(0, 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002e, code lost:
    
        if (r8.length() < 41) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String AFInAppEventType(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            int r0 = com.appsflyer.internal.bx.AFInAppEventType
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.appsflyer.internal.bx.valueOf = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 12
            java.lang.String r3 = ""
            r4 = 3
            r5 = 1
            r6 = 5
            r7 = 0
            if (r0 == 0) goto L31
            java.lang.String[] r0 = new java.lang.String[r1]
            r0[r7] = r9
            r0[r5] = r10
            r0[r6] = r11
            r0[r1] = r12
            r0[r4] = r3
            java.lang.String r9 = com.appsflyer.internal.ai.valueOf(r0)
            java.lang.String r8 = com.appsflyer.internal.ai.values(r9, r8)
            int r9 = r8.length()
            r10 = 41
            if (r9 >= r10) goto L6e
            goto L54
        L31:
            java.lang.String[] r0 = new java.lang.String[r6]
            r0[r7] = r9
            r0[r5] = r10
            r0[r1] = r11
            r0[r4] = r12
            r9 = 4
            r0[r9] = r3
            java.lang.String r9 = com.appsflyer.internal.ai.valueOf(r0)
            java.lang.String r8 = com.appsflyer.internal.ai.values(r9, r8)
            int r9 = r8.length()
            r10 = 91
            if (r9 >= r2) goto L50
            r9 = 2
            goto L52
        L50:
            r9 = 91
        L52:
            if (r9 == r10) goto L6e
        L54:
            int r9 = com.appsflyer.internal.bx.valueOf
            int r9 = r9 + 101
            int r10 = r9 % 128
            com.appsflyer.internal.bx.AFInAppEventType = r10
            int r9 = r9 % r1
            r10 = 48
            if (r9 != 0) goto L64
            r9 = 48
            goto L66
        L64:
            r9 = 76
        L66:
            if (r9 == r10) goto L69
            goto L6b
        L69:
            r9 = 0
            int r9 = r9.length     // Catch: java.lang.Throwable -> L6c
        L6b:
            return r8
        L6c:
            r8 = move-exception
            throw r8
        L6e:
            java.lang.String r8 = r8.substring(r7, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.bx.AFInAppEventType(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
