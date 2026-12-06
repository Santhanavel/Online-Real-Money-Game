package p1.d.a;

import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.d;
import com.nimbusds.jose.util.c;
import java.io.Serializable;
import java.text.ParseException;

/* JADX INFO: compiled from: SignedJWT.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends JWSObject implements Serializable {
    public b(c cVar, c cVar2, c cVar3) throws ParseException {
        super(cVar, cVar2, cVar3);
    }

    public static b n(String str) throws ParseException {
        c[] cVarArrE = d.e(str);
        if (cVarArrE.length == 3) {
            return new b(cVarArrE[0], cVarArrE[1], cVarArrE[2]);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }

    public a m() throws ParseException {
        d2.a.b.d dVarB = b().b();
        if (dVarB != null) {
            return a.f(dVarB);
        }
        throw new ParseException("Payload of JWS object is not a valid JSON object", 0);
    }
}
