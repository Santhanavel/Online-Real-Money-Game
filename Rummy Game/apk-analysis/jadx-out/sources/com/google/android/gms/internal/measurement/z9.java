package com.google.android.gms.internal.measurement;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class z9 {
    static String a(x9 x9Var, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(x9Var, sb, 0);
        return sb.toString();
    }

    static final void b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(ya.a(w7.r((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof w7) {
            sb.append(": \"");
            sb.append(ya.a((w7) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof v8) {
            sb.append(" {");
            d((v8) obj, sb, i + 2);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        b(sb, i4, "key", entry.getKey());
        b(sb, i4, "value", entry.getValue());
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    private static final String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    private static void d(x9 x9Var, StringBuilder sb, int i) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : x9Var.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strConcat = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 4)));
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    b(sb, i, c(strConcat), v8.s(method2, x9Var, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strConcat2 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 3)));
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    b(sb, i, c(strConcat2), v8.s(method3, x9Var, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(String.valueOf(strSubstring)))) != null && (!strSubstring.endsWith("Bytes") || !map.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                String strConcat3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1)));
                Method method4 = (Method) map.get("get".concat(String.valueOf(strSubstring)));
                Method method5 = (Method) map.get("has".concat(String.valueOf(strSubstring)));
                if (method4 != null) {
                    Object objS = v8.s(method4, x9Var, new Object[0]);
                    if (method5 == null) {
                        if (objS instanceof Boolean) {
                            if (((Boolean) objS).booleanValue()) {
                                b(sb, i, c(strConcat3), objS);
                            }
                        } else if (objS instanceof Integer) {
                            if (((Integer) objS).intValue() != 0) {
                                b(sb, i, c(strConcat3), objS);
                            }
                        } else if (objS instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objS).floatValue()) != 0) {
                                b(sb, i, c(strConcat3), objS);
                            }
                        } else if (!(objS instanceof Double)) {
                            if (objS instanceof String) {
                                zEquals = objS.equals("");
                            } else if (objS instanceof w7) {
                                zEquals = objS.equals(w7.f3795b);
                            } else if (objS instanceof x9) {
                                if (objS != ((x9) objS).a()) {
                                    b(sb, i, c(strConcat3), objS);
                                }
                            } else if (!(objS instanceof Enum) || ((Enum) objS).ordinal() != 0) {
                                b(sb, i, c(strConcat3), objS);
                            }
                            if (!zEquals) {
                                b(sb, i, c(strConcat3), objS);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objS).doubleValue()) != 0) {
                            b(sb, i, c(strConcat3), objS);
                        }
                    } else if (((Boolean) v8.s(method5, x9Var, new Object[0])).booleanValue()) {
                        b(sb, i, c(strConcat3), objS);
                    }
                }
            }
        }
        if (x9Var instanceof s8) {
            n8 n8Var = ((s8) x9Var).zza;
            throw null;
        }
        ab abVar = ((v8) x9Var).zzc;
        if (abVar != null) {
            abVar.g(sb, i);
        }
    }
}
