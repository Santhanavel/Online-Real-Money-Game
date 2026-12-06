package kotlinx.coroutines.internal;

import java.util.List;
import kotlinx.coroutines.k2;

/* JADX INFO: compiled from: MainDispatcherFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface v {
    k2 createDispatcher(List<? extends v> list);

    int getLoadPriority();

    String hintOnError();
}
