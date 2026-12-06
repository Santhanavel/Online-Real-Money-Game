package com.xiaomi.push;

import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public class dc {
    private static XmlPullParser a;

    public static cr a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM279a = db.a().m279a("all", "xm:chat");
        if (objM279a == null || !(objM279a instanceof com.xiaomi.push.service.k)) {
            return null;
        }
        return ((com.xiaomi.push.service.k) objM279a).b(xmlPullParser);
    }

    public static cs a(XmlPullParser xmlPullParser, ce ceVar) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        cs.a aVarA = cs.a.a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        cs deVar = null;
        cy cyVarM283a = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    cyVarM283a = m283a(xmlPullParser);
                } else {
                    deVar = new cs();
                    deVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (deVar == null) {
            if (cs.a.a == aVarA || cs.a.f5401b == aVarA) {
                dd ddVar = new dd();
                ddVar.k(attributeValue);
                ddVar.m(attributeValue3);
                ddVar.n(attributeValue2);
                ddVar.a(cs.a.d);
                ddVar.l(attributeValue4);
                ddVar.a(new cy(cy.a.f5414e));
                ceVar.a(ddVar);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
            deVar = new de();
        }
        deVar.k(attributeValue);
        deVar.m(attributeValue2);
        deVar.l(attributeValue4);
        deVar.n(attributeValue3);
        deVar.a(aVarA);
        deVar.a(cyVarM283a);
        deVar.a(map);
        return deVar;
    }

    public static cu a(XmlPullParser xmlPullParser) throws XmlPullParserException, co, IOException {
        String attributeValue;
        boolean z = false;
        String strNextText = null;
        if (BuildConfig.DISABLE_CONSOLE.equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            com.xiaomi.push.service.az.b bVarA = com.xiaomi.push.service.az.a().a(attributeValue2, attributeValue5);
            if (bVarA == null) {
                bVarA = com.xiaomi.push.service.az.a().a(attributeValue2, attributeValue4);
            }
            if (bVarA == null) {
                throw new co("the channel id is wrong while receiving a encrypted message");
            }
            cu cuVarA = null;
            while (!z) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!"s".equals(xmlPullParser.getName())) {
                        throw new co("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new co("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || "6".equals(attributeValue2)) {
                        ct ctVar = new ct();
                        ctVar.l(attributeValue2);
                        ctVar.b(true);
                        ctVar.n(attributeValue4);
                        ctVar.m(attributeValue5);
                        ctVar.k(attributeValue3);
                        ctVar.f(attributeValue6);
                        cr crVar = new cr("s", null, null, null);
                        crVar.m270a(text);
                        ctVar.a(crVar);
                        return ctVar;
                    }
                    a(com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(bVarA.h, attributeValue3), text));
                    a.next();
                    cuVarA = a(a);
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z = true;
                }
            }
            if (cuVarA != null) {
                return cuVarA;
            }
            throw new co("error while receiving a encrypted message with wrong format");
        }
        ct ctVar2 = new ct();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        ctVar2.k(attributeValue7);
        ctVar2.m(xmlPullParser.getAttributeValue("", "to"));
        ctVar2.n(xmlPullParser.getAttributeValue("", "from"));
        ctVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        ctVar2.a(xmlPullParser.getAttributeValue("", AppsFlyerProperties.APP_ID));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                ctVar2.b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                ctVar2.c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                ctVar2.d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                ctVar2.e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        ctVar2.a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase("true"));
        ctVar2.f(xmlPullParser.getAttributeValue("", "type"));
        String strB = b(xmlPullParser);
        if (strB == null || "".equals(strB.trim())) {
            cu.q();
        } else {
            ctVar2.j(strB);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    b(xmlPullParser);
                    ctVar2.g(m284a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM284a = m284a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        ctVar2.h(strM284a);
                    } else {
                        ctVar2.a(strM284a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    ctVar2.a(m283a(xmlPullParser));
                } else {
                    ctVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        ctVar2.i(strNextText);
        return ctVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cw m281a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        cw.b bVarValueOf = cw.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = cw.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        cw cwVar = new cw(bVarValueOf);
        cwVar.m(xmlPullParser.getAttributeValue("", "to"));
        cwVar.n(xmlPullParser.getAttributeValue("", "from"));
        cwVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        cwVar.k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    cwVar.a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        cwVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        cwVar.a(0);
                    }
                } else if (name.equals("show")) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        cwVar.a(cw.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals("error")) {
                    cwVar.a(m283a(xmlPullParser));
                } else {
                    cwVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return cwVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cx m282a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        cx cxVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                cxVar = new cx(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return cxVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cy m283a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String attributeValue = "-1";
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                attributeValue2 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str = null;
        String strNextText = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        return new cy(Integer.parseInt(attributeValue), attributeValue3 == null ? "cancel" : attributeValue3, attributeValue2, str, strNextText, arrayList);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m284a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    private static void a(byte[] bArr) throws XmlPullParserException {
        if (a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e2) {
                e2.printStackTrace();
            }
        }
        a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
