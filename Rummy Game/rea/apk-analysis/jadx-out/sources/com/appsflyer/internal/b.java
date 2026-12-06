package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static byte[] AppsFlyer2dXConversionCallback = null;
    public static byte[] getLevel = null;
    private static Object onAppOpenAttributionNative = null;
    private static Object onAttributionFailureNative = null;
    public static final byte[] onConversionDataFail = null;
    public static final int onDeepLinkingNative = 0;
    private static int onInstallConversionDataLoadedNative = 0;
    private static long onInstallConversionFailureNative = 0;
    private static int onResponseErrorNative = 0;
    private static int onResponseNative = 1;

    private static String $$c(int i, int i2, int i3) {
        int i4;
        int i5 = onResponseNative;
        int i6 = (i5 & 5) + (i5 | 5);
        onResponseErrorNative = i6 % 128;
        int i7 = i6 % 2;
        int i8 = (i2 ^ (-52)) + ((i2 & (-52)) << 1);
        int i9 = ((i8 | 56) << 1) - (i8 ^ 56);
        int i10 = (i3 ^ 104) + ((i3 & 104) << 1);
        int i11 = ((i10 | (-63)) << 1) - (i10 ^ (-63));
        int i12 = i + 1;
        byte[] bArr = onConversionDataFail;
        byte[] bArr2 = new byte[i12];
        int i13 = (i12 + 106) - 1;
        int i14 = (i13 ^ (-106)) + ((i13 & (-106)) << 1);
        if ((bArr == null ? ' ' : '<') != ' ') {
            i4 = 0;
        } else {
            int i15 = onResponseErrorNative;
            int i16 = ((i15 | 59) << 1) - (i15 ^ 59);
            onResponseNative = i16 % 128;
            if ((i16 % 2 == 0 ? 'R' : (char) 26) != 26) {
                Object obj = null;
                super.hashCode();
            }
            int i17 = onResponseErrorNative;
            int i18 = (i17 & 119) + (i17 | 119);
            onResponseNative = i18 % 128;
            int i19 = i18 % 2;
            i4 = 0;
            int i20 = (i11 - (~i9)) - 1;
            i11 = ((i20 | (-3)) << 1) - (i20 ^ (-3));
            i9 = i9;
        }
        while (true) {
            bArr2[i4] = (byte) i11;
            int i21 = (i4 + 2) - 1;
            int i22 = ((((i9 | (-18)) << 1) - (i9 ^ (-18))) + 20) - 1;
            if (i4 == i14) {
                break;
            }
            i4 = i21;
            int i23 = (i11 - (~bArr[i22])) - 1;
            i11 = ((i23 | (-3)) << 1) - (i23 ^ (-3));
            i9 = i22;
        }
        String str = new String(bArr2, 0);
        int i24 = onResponseErrorNative;
        int i25 = (i24 ^ 9) + ((i24 & 9) << 1);
        onResponseNative = i25 % 128;
        if (i25 % 2 != 0) {
            return str;
        }
        int i26 = 41 / 0;
        return str;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 70751. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    static {
        /*
            Method dump skipped, instruction units count: 7075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.b.<clinit>():void");
    }

    private b() {
    }

    public static Object AFInAppEventParameterName(char c, int i, int i2) throws Throwable {
        int i3 = onResponseNative;
        int i4 = (i3 ^ 39) + ((i3 & 39) << 1);
        onResponseErrorNative = i4 % 128;
        int i5 = i4 % 2;
        Object obj = onAttributionFailureNative;
        int i6 = onResponseErrorNative + 113;
        onResponseNative = i6 % 128;
        int i7 = i6 % 2;
        try {
            Object[] objArr = {Character.valueOf(c), Integer.valueOf(i), Integer.valueOf(i2)};
            byte b2 = onConversionDataFail[238];
            Object objInvoke = Class.forName($$c(b2, (short) ((b2 ^ 450) | (b2 & 450)), onConversionDataFail[71]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c(onConversionDataFail[16], (short) 584, onConversionDataFail[5]), Character.TYPE, Integer.TYPE, Integer.TYPE).invoke(obj, objArr);
            int i8 = onResponseNative;
            int i9 = ((i8 | 77) << 1) - (i8 ^ 77);
            onResponseErrorNative = i9 % 128;
            if (i9 % 2 == 0) {
                return objInvoke;
            }
            Object obj2 = null;
            super.hashCode();
            return objInvoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i = onResponseNative;
        int i2 = (i & 61) + (i | 61);
        onResponseErrorNative = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = new byte[989];
        System.arraycopy("\r#®zú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ6ÅPöÿ\u0006å2ú\u0003\u0010\u0001\u0012Õ&\u0006ü\u0011Ô(\fþú\u000eô\u0001\u0012Ò!\u0005\b\u0000â(\föÿ\u0006\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\tøøî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸î\tí\u000bî\u0007ï\u000bî\u000bë\u000b\b\u0006(Ö2\u0003Ø4ò\f\tß\u0014\u0014ò\u000fû\u0012ô\u0010ß\u0016\u000fûú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ô6ÿô\u0010ÿö\u000eê$þ\u0006ò\t\u0001â(\fö\u0001\u0014þ\u0006\n7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ6Îú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000f\u0006õ\u0006ã$\u0016\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ9Ã\u0003ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0010ù\u0011\u0000ýþÍD\u0007¾\u001a,\u000bö\f\u0000\u0002\u0002û\f\tû\u0001\n\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u00108\u0000\u0016ðÑ8\u0000\u0016ðÑ\u0004\nü\u0012ô\u0001\u0012Õ\u0001\b\b\u001d\u0017ý\u0004þ\u0006öõ\u001eò\u0012\u0003ø\u0010ô\n\u0017í\b\t\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ8Ã\u0003ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\f\u0006\u0007õ7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ5Ïú\u0018îÐ>\tÂIü\u0006÷\b\f\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006î\u000e\fóí\u001aú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0001\u0010ì\u001eú\u000eôú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0010ù\u0011\u0000ýþÍIô\u0016ÿ½)\u0014\u0016ÿä\"ø\u0006\nô\u0016÷ç \r\u0004\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002ú\u0018îÐ>\tÂ\u001b&\u0006üø\u0015\u0004Ø(ù\u0004\u0016Ú\u001aî\u0006ð\u000b\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006þÖ:þôß4\u0003ò\u001b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010þò\u0012ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000f".getBytes("ISO-8859-1"), 0, bArr, 0, 989);
        onConversionDataFail = bArr;
        onDeepLinkingNative = 149;
        int i4 = onResponseErrorNative + 23;
        onResponseNative = i4 % 128;
        if ((i4 % 2 == 0 ? '5' : '\b') != '5') {
            return;
        }
        int i5 = 87 / 0;
    }

    public static int valueOf(Object obj) throws Throwable {
        Object obj2;
        int i = onResponseErrorNative;
        int i2 = (i ^ 21) + ((i & 21) << 1);
        onResponseNative = i2 % 128;
        if (i2 % 2 == 0) {
            obj2 = onAttributionFailureNative;
            Object[] objArr = null;
            int length = objArr.length;
        } else {
            obj2 = onAttributionFailureNative;
        }
        int i3 = onResponseErrorNative;
        int i4 = ((i3 | 61) << 1) - (i3 ^ 61);
        onResponseNative = i4 % 128;
        int i5 = i4 % 2;
        try {
            Object[] objArr2 = {obj};
            byte b2 = onConversionDataFail[238];
            return ((Integer) Class.forName($$c(b2, (short) ((b2 ^ 450) | (b2 & 450)), onConversionDataFail[71]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c(onConversionDataFail[16], (short) 584, onConversionDataFail[5]), Object.class).invoke(obj2, objArr2)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int values(int i) throws Throwable {
        int i2 = onResponseErrorNative;
        int i3 = (i2 ^ 81) + ((i2 & 81) << 1);
        onResponseNative = i3 % 128;
        int i4 = i3 % 2;
        Object obj = onAttributionFailureNative;
        int i5 = onResponseErrorNative;
        int i6 = ((i5 | 7) << 1) - (i5 ^ 7);
        onResponseNative = i6 % 128;
        int i7 = i6 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i)};
            byte b2 = onConversionDataFail[238];
            int iIntValue = ((Integer) Class.forName($$c(b2, (short) ((b2 ^ 450) | (b2 & 450)), onConversionDataFail[71]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c(onConversionDataFail[93], (short) 746, (byte) 77), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i8 = onResponseNative;
            int i9 = (i8 ^ 83) + ((i8 & 83) << 1);
            onResponseErrorNative = i9 % 128;
            int i10 = i9 % 2;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
