package androidx.room.b1;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* JADX INFO: compiled from: DBUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static CancellationSignal a() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new CancellationSignal();
        }
        return null;
    }

    public static void b(u.g.a.b bVar) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor cursorB0 = bVar.b0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorB0.moveToNext()) {
            try {
                arrayList.add(cursorB0.getString(0));
            } catch (Throwable th) {
                cursorB0.close();
                throw th;
            }
        }
        cursorB0.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                bVar.execSQL("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static Cursor c(RoomDatabase roomDatabase, u.g.a.e eVar, boolean z, CancellationSignal cancellationSignal) {
        Cursor cursorX = roomDatabase.x(eVar, cancellationSignal);
        if (!z || !(cursorX instanceof AbstractWindowedCursor)) {
            return cursorX;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorX;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? b.a(abstractWindowedCursor) : cursorX;
    }

    public static int d(File file) throws IOException {
        FileChannel fileChannel = null;
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            FileChannel channel = new FileInputStream(file).getChannel();
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i = byteBufferAllocate.getInt();
            if (channel != null) {
                channel.close();
            }
            return i;
        } catch (Throwable th) {
            if (0 != 0) {
                fileChannel.close();
            }
            throw th;
        }
    }
}
