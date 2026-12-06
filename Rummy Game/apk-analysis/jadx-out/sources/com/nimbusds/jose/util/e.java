package com.nimbusds.jose.util;

import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: JSONObjectUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static <T> T a(d2.a.b.d dVar, String str, Class<T> cls) throws ParseException {
        if (!dVar.containsKey(str)) {
            throw new ParseException("Missing JSON object member with key \"" + str + "\"", 0);
        }
        if (dVar.get(str) == null) {
            throw new ParseException("JSON object member with key \"" + str + "\" has null value", 0);
        }
        T t2 = (T) dVar.get(str);
        if (cls.isAssignableFrom(t2.getClass())) {
            return t2;
        }
        throw new ParseException("Unexpected type of JSON object member with key \"" + str + "\"", 0);
    }

    public static d2.a.b.a b(d2.a.b.d dVar, String str) throws ParseException {
        return (d2.a.b.a) a(dVar, str, d2.a.b.a.class);
    }

    public static d2.a.b.d c(d2.a.b.d dVar, String str) throws ParseException {
        return (d2.a.b.d) a(dVar, str, d2.a.b.d.class);
    }

    public static long d(d2.a.b.d dVar, String str) throws ParseException {
        return ((Number) a(dVar, str, Number.class)).longValue();
    }

    public static String e(d2.a.b.d dVar, String str) throws ParseException {
        return (String) a(dVar, str, String.class);
    }

    public static String[] f(d2.a.b.d dVar, String str) throws ParseException {
        try {
            return (String[]) b(dVar, str).toArray(new String[0]);
        } catch (ArrayStoreException unused) {
            throw new ParseException("JSON object member with key \"" + str + "\" is not an array of strings", 0);
        }
    }

    public static List<String> g(d2.a.b.d dVar, String str) throws ParseException {
        return Arrays.asList(f(dVar, str));
    }

    public static URI h(d2.a.b.d dVar, String str) throws ParseException {
        try {
            return new URI((String) a(dVar, str, String.class));
        } catch (URISyntaxException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    public static d2.a.b.d i(String str) throws ParseException {
        try {
            Object objB = new net.minidev.json.parser.a(640).b(str);
            if (objB instanceof d2.a.b.d) {
                return (d2.a.b.d) objB;
            }
            throw new ParseException("JSON entity is not an object", 0);
        } catch (net.minidev.json.parser.ParseException e2) {
            throw new ParseException("Invalid JSON: " + e2.getMessage(), 0);
        }
    }
}
