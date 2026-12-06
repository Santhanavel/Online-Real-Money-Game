package f2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r {
    private static final Logger a = Logger.getLogger("okio.Okio");

    public static final a0 b(File file) throws FileNotFoundException {
        kotlin.u.d.l.e(file, "$this$appendingSink");
        return q.g(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        kotlin.u.d.l.e(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? kotlin.text.q.G(message, "getsockname failed", false, 2, null) : false;
    }

    public static final a0 d(File file, boolean z) throws FileNotFoundException {
        kotlin.u.d.l.e(file, "$this$sink");
        return q.g(new FileOutputStream(file, z));
    }

    public static final a0 e(OutputStream outputStream) {
        kotlin.u.d.l.e(outputStream, "$this$sink");
        return new u(outputStream, new d0());
    }

    public static final a0 f(Socket socket) throws IOException {
        kotlin.u.d.l.e(socket, "$this$sink");
        b0 b0Var = new b0(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.u.d.l.d(outputStream, "getOutputStream()");
        return b0Var.v(new u(outputStream, b0Var));
    }

    public static /* synthetic */ a0 g(File file, boolean z, int i, Object obj) throws FileNotFoundException {
        if ((i & 1) != 0) {
            z = false;
        }
        return q.f(file, z);
    }

    public static final c0 h(File file) throws FileNotFoundException {
        kotlin.u.d.l.e(file, "$this$source");
        return q.k(new FileInputStream(file));
    }

    public static final c0 i(InputStream inputStream) {
        kotlin.u.d.l.e(inputStream, "$this$source");
        return new p(inputStream, new d0());
    }

    public static final c0 j(Socket socket) throws IOException {
        kotlin.u.d.l.e(socket, "$this$source");
        b0 b0Var = new b0(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.u.d.l.d(inputStream, "getInputStream()");
        return b0Var.w(new p(inputStream, b0Var));
    }
}
