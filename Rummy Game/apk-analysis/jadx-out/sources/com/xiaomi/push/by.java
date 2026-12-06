package com.xiaomi.push;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public class by {
    private XmlPullParser a;

    by() {
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.a = xmlPullParserNewPullParser;
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    cu a(byte[] bArr, ce ceVar) throws XmlPullParserException, co, IOException {
        this.a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.a.next();
        int eventType = this.a.getEventType();
        String name = this.a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals("message")) {
            return dc.a(this.a);
        }
        if (name.equals("iq")) {
            return dc.a(this.a, ceVar);
        }
        if (name.equals("presence")) {
            return dc.m281a(this.a);
        }
        if (this.a.getName().equals("stream")) {
            return null;
        }
        if (this.a.getName().equals("error")) {
            throw new co(dc.m282a(this.a));
        }
        if (!this.a.getName().equals(PaymentConstants.LogLevel.WARNING)) {
            this.a.getName().equals("bind");
            return null;
        }
        this.a.next();
        this.a.getName().equals("multi-login");
        return null;
    }
}
