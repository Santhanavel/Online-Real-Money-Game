package live.hms.video.database;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.r0;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: EventsDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EventsDatabase extends RoomDatabase {
    public static final a n = new a(null);
    private static volatile EventsDatabase o;

    /* JADX INFO: compiled from: EventsDatabase.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final EventsDatabase a(Context context) {
            EventsDatabase eventsDatabase;
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            EventsDatabase eventsDatabase2 = EventsDatabase.o;
            if (eventsDatabase2 != null) {
                return eventsDatabase2;
            }
            synchronized (this) {
                EventsDatabase.o = (EventsDatabase) r0.a(context, EventsDatabase.class, "analytics_table").d();
                eventsDatabase = EventsDatabase.o;
                l.c(eventsDatabase);
            }
            return eventsDatabase;
        }
    }

    public abstract live.hms.video.database.c.a C();
}
