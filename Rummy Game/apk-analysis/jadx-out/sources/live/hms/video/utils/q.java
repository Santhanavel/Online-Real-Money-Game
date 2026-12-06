package live.hms.video.utils;

import android.content.Context;
import android.media.MediaRecorder;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.File;

/* JADX INFO: compiled from: MicrophoneUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: MicrophoneUtils.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final boolean a(Context context) {
            kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
            MediaRecorder mediaRecorder = new MediaRecorder();
            boolean z = true;
            try {
                mediaRecorder.setAudioSource(1);
                mediaRecorder.setOutputFormat(0);
                mediaRecorder.setAudioEncoder(0);
                mediaRecorder.setOutputFile(new File(context.getCacheDir(), "MediaUtil#micAvailTestFile").getAbsolutePath());
                mediaRecorder.prepare();
                mediaRecorder.start();
            } catch (Exception unused) {
                z = false;
            }
            mediaRecorder.release();
            return z;
        }
    }
}
