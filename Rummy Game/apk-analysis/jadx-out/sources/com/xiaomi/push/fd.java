package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class fd {
    private static int a = Integer.MAX_VALUE;

    public static void a(fa faVar, byte b2) throws eu {
        a(faVar, b2, a);
    }

    public static void a(fa faVar, byte b2, int i) throws eu {
        if (i <= 0) {
            throw new eu("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b2) {
            case 2:
                faVar.mo422a();
                return;
            case 3:
                faVar.a();
                return;
            case 4:
                faVar.mo409a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                faVar.mo419a();
                return;
            case 8:
                faVar.mo410a();
                return;
            case 10:
                faVar.mo411a();
                return;
            case 11:
                faVar.mo418a();
                return;
            case 12:
                faVar.mo416a();
                while (true) {
                    byte b3 = faVar.mo412a().a;
                    if (b3 == 0) {
                        faVar.f();
                        return;
                    } else {
                        a(faVar, b3, i - 1);
                        faVar.g();
                    }
                }
                break;
            case 13:
                ez ezVarMo414a = faVar.mo414a();
                while (i2 < ezVarMo414a.f620a) {
                    int i3 = i - 1;
                    a(faVar, ezVarMo414a.a, i3);
                    a(faVar, ezVarMo414a.f5485b, i3);
                    i2++;
                }
                faVar.h();
                return;
            case 14:
                fe feVarMo415a = faVar.mo415a();
                while (i2 < feVarMo415a.f621a) {
                    a(faVar, feVarMo415a.a, i - 1);
                    i2++;
                }
                faVar.j();
                return;
            case 15:
                ey eyVarMo413a = faVar.mo413a();
                while (i2 < eyVarMo413a.f619a) {
                    a(faVar, eyVarMo413a.a, i - 1);
                    i2++;
                }
                faVar.i();
                return;
        }
    }
}
