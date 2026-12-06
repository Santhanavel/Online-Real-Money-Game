package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {
    int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HashMap<Integer, String> f1559b = new HashMap<>();
    final RemoteCallbackList<h0> c = new a();
    private final i0.a d = new b();

    class a extends RemoteCallbackList<h0> {
        a() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(h0 h0Var, Object obj) {
            MultiInstanceInvalidationService.this.f1559b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    class b extends i0.a {
        b() {
        }

        @Override // androidx.room.i0
        public void D1(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.c) {
                try {
                    String str = MultiInstanceInvalidationService.this.f1559b.get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.c.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            int iIntValue = ((Integer) MultiInstanceInvalidationService.this.c.getBroadcastCookie(i2)).intValue();
                            String str2 = MultiInstanceInvalidationService.this.f1559b.get(Integer.valueOf(iIntValue));
                            if (i != iIntValue && str.equals(str2)) {
                                try {
                                    ((h0) MultiInstanceInvalidationService.this.c.getBroadcastItem(i2)).O(strArr);
                                } catch (RemoteException e2) {
                                    Log.w("ROOM", "Error invoking a remote callback", e2);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.c.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.c.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.i0
        public void M1(h0 h0Var, int i) {
            synchronized (MultiInstanceInvalidationService.this.c) {
                MultiInstanceInvalidationService.this.c.unregister(h0Var);
                MultiInstanceInvalidationService.this.f1559b.remove(Integer.valueOf(i));
            }
        }

        @Override // androidx.room.i0
        public int c0(h0 h0Var, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.c) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.a + 1;
                multiInstanceInvalidationService.a = i;
                if (MultiInstanceInvalidationService.this.c.register(h0Var, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.f1559b.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService.this.a--;
                return 0;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.d;
    }
}
