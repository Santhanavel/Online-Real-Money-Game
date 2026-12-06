package com.nimbusds.jose.util;

import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: X509CertChainUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static List<a> a(d2.a.b.a aVar) throws ParseException {
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < aVar.size(); i++) {
            Object obj = aVar.get(i);
            if (obj == null) {
                throw new ParseException("The X.509 certificate at position " + i + " must not be null", 0);
            }
            if (!(obj instanceof String)) {
                throw new ParseException("The X.509 certificate at position " + i + " must be encoded as a Base64 string", 0);
            }
            linkedList.add(new a((String) obj));
        }
        return linkedList;
    }
}
