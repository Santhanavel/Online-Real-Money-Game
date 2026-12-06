package io.invertase.firebase.app;

import androidx.annotation.Keep;
import com.google.firebase.components.n;
import com.google.firebase.components.r;
import com.google.firebase.o.h;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class ReactNativeFirebaseAppRegistrar implements r {
    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        return Collections.singletonList(h.a("react-native-firebase", ReactNativeFirebaseVersion.VERSION));
    }
}
