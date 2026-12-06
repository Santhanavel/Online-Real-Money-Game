package com.nimbusds.jose;

import java.text.ParseException;

/* JADX INFO: loaded from: classes2.dex */
public class JWSObject extends d {
    private final h c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.nimbusds.jose.util.c f5071e;
    private State f;

    public enum State {
        UNSIGNED,
        SIGNED,
        VERIFIED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static State[] valuesCustom() {
            State[] stateArrValuesCustom = values();
            int length = stateArrValuesCustom.length;
            State[] stateArr = new State[length];
            System.arraycopy(stateArrValuesCustom, 0, stateArr, 0, length);
            return stateArr;
        }
    }

    public JWSObject(com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, com.nimbusds.jose.util.c cVar3) throws ParseException {
        if (cVar == null) {
            throw new IllegalArgumentException("The first part must not be null");
        }
        try {
            this.c = h.g(cVar);
            if (cVar2 == null) {
                throw new IllegalArgumentException("The second part must not be null");
            }
            d(new Payload(cVar2));
            this.d = f(cVar, cVar2);
            if (cVar3 == null) {
                throw new IllegalArgumentException("The third part must not be null");
            }
            this.f5071e = cVar3;
            this.f = State.SIGNED;
            c(cVar, cVar2, cVar3);
        } catch (ParseException e2) {
            throw new ParseException("Invalid JWS header: " + e2.getMessage(), 0);
        }
    }

    private static String f(com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2) {
        return String.valueOf(cVar.toString()) + '.' + cVar2.toString();
    }

    private void g() {
        State state = this.f;
        if (state != State.SIGNED && state != State.VERIFIED) {
            throw new IllegalStateException("The JWS object must be in a signed or verified state");
        }
    }

    public h h() {
        return this.c;
    }

    public com.nimbusds.jose.util.c i() {
        return this.f5071e;
    }

    public byte[] j() {
        return this.d.getBytes(com.nimbusds.jose.util.f.a);
    }

    public String k() {
        g();
        return String.valueOf(this.d) + '.' + this.f5071e.toString();
    }

    public synchronized boolean l(i iVar) throws JOSEException {
        boolean zA;
        g();
        try {
            zA = iVar.a(h(), j(), i());
            if (zA) {
                this.f = State.VERIFIED;
            }
        } catch (JOSEException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JOSEException(e3.getMessage(), e3);
        }
        return zA;
    }
}
