package com.gameskraft.fraudsdk.features.AppCloning;

import android.content.Context;
import com.gameskraft.fraudsdk.R;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: StringDecoder.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class StringDecoder {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: StringDecoder.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String BuildString1(Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            String strGetString1Part2 = GetString1Part2(l.l("", GetString1Part1("", context)), context);
            return GetString1Part4(l.l(strGetString1Part2, GetString1Part3(strGetString1Part2, context)), context);
        }

        public final String BuildString2(Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            String strGetString1Part2 = GetString1Part2(l.l("", GetString1Part1("", context)), context);
            String strGetString2Part4 = GetString2Part4(l.l(strGetString1Part2, GetString1Part3(strGetString1Part2, context)), context);
            return l.l(strGetString2Part4, GetString2Part5(strGetString2Part4, context));
        }

        public final String BuildString3(Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            String strGetString1Part2 = GetString1Part2(l.l("", GetString1Part1("", context)), context);
            return l.l(strGetString1Part2, GetString3Part3(strGetString1Part2, context));
        }

        public final String GetString1Part1(String str, Context context) {
            return "4@>]2AA=";
        }

        public final String GetString1Part2(String str, Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            return l.l(str, context.getString(R.string.s1part2));
        }

        public final String GetString1Part3(String str, Context context) {
            return "A4=@?6C]4=2DD6";
        }

        public final String GetString1Part4(String str, Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            return l.l(str, context.getString(R.string.s1part4));
        }

        public final String GetString2Part4(String str, Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            return l.l(str, context.getString(R.string.s2part4));
        }

        public final String GetString2Part5(String str, Context context) {
            return "<286|2?286Cw@@<";
        }

        public final String GetString3Part3(String str, Context context) {
            return "A4=@?6C]@C:8:?2=!24<286}2>6";
        }

        public final String decodePassword(String str, String str2) {
            return rotate(str);
        }

        public final String encodePassword(String str, String str2) {
            return rotate(str);
        }

        public final String rotate(String str) {
            if (str == null) {
                return null;
            }
            int length = str.length();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt != ' ') {
                    cCharAt = (char) (cCharAt + '/');
                    if (l.g(cCharAt, 126) > 0) {
                        cCharAt = (char) (cCharAt - '^');
                    }
                }
                sb.append(cCharAt);
                i = i2;
            }
            return sb.toString();
        }
    }
}
