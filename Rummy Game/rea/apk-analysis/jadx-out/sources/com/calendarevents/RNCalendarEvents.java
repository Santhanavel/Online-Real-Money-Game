package com.calendarevents;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.util.Log;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.logging.type.LogSeverity;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class RNCalendarEvents extends ReactContextBaseJavaModule implements com.facebook.react.modules.core.f {
    private static int PERMISSION_REQUEST_CODE = 37;
    private static final String RNC_PREFS = "REACT_NATIVE_CALENDAR_PREFERENCES";
    private static final HashMap<Integer, Promise> permissionsPromises = new HashMap<>();
    private final ReactContext reactContext;

    class a implements Runnable {
        final /* synthetic */ Promise a;

        a(Promise promise) {
            this.a = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.resolve(RNCalendarEvents.this.findEventCalendars());
        }
    }

    class b implements Runnable {
        final /* synthetic */ ReadableMap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f2428b;

        b(ReadableMap readableMap, Promise promise) {
            this.a = readableMap;
            this.f2428b = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f2428b.resolve(Integer.valueOf(RNCalendarEvents.this.addCalendar(this.a)).toString());
            } catch (Exception e2) {
                this.f2428b.reject("save calendar error", e2.getMessage());
            }
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f2429b;

        c(String str, Promise promise) {
            this.a = str;
            this.f2429b = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2429b.resolve(Boolean.valueOf(RNCalendarEvents.this.removeCalendar(this.a)));
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableMap f2430b;
        final /* synthetic */ ReadableMap c;
        final /* synthetic */ Promise d;

        d(String str, ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
            this.a = str;
            this.f2430b = readableMap;
            this.c = readableMap2;
            this.d = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int iAddEvent = RNCalendarEvents.this.addEvent(this.a, this.f2430b, this.c);
                if (iAddEvent > -1) {
                    this.d.resolve(Integer.toString(iAddEvent));
                } else {
                    this.d.reject("add event error", "Unable to save event");
                }
            } catch (ParseException e2) {
                this.d.reject("add event error", e2.getMessage());
            }
        }
    }

    class e implements Runnable {
        final /* synthetic */ Dynamic a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Dynamic f2432b;
        final /* synthetic */ ReadableArray c;
        final /* synthetic */ Promise d;

        e(Dynamic dynamic, Dynamic dynamic2, ReadableArray readableArray, Promise promise) {
            this.a = dynamic;
            this.f2432b = dynamic2;
            this.c = readableArray;
            this.d = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.resolve(RNCalendarEvents.this.findEvents(this.a, this.f2432b, this.c));
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f2434b;

        f(String str, Promise promise) {
            this.a = str;
            this.f2434b = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2434b.resolve(RNCalendarEvents.this.findEventById(this.a));
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableMap f2435b;
        final /* synthetic */ Promise c;

        g(String str, ReadableMap readableMap, Promise promise) {
            this.a = str;
            this.f2435b = readableMap;
            this.c = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.resolve(Boolean.valueOf(RNCalendarEvents.this.removeEvent(this.a, this.f2435b)));
        }
    }

    public RNCalendarEvents(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    private String ReadableArrayToString(ReadableArray readableArray) {
        ArrayList<Object> arrayList = readableArray.toArrayList();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(arrayList.get(i).toString() + ',');
        }
        String string = sb.toString();
        return string.substring(0, string.length() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int addCalendar(ReadableMap readableMap) throws Exception {
        ContentResolver contentResolver = this.reactContext.getContentResolver();
        ContentValues contentValues = new ContentValues();
        if (!readableMap.hasKey("source")) {
            throw new Exception("new calendars require `source` object");
        }
        if (!readableMap.hasKey("name")) {
            throw new Exception("new calendars require `name`");
        }
        if (!readableMap.hasKey("title")) {
            throw new Exception("new calendars require `title`");
        }
        if (!readableMap.hasKey("color")) {
            throw new Exception("new calendars require `color`");
        }
        if (!readableMap.hasKey("accessLevel")) {
            throw new Exception("new calendars require `accessLevel`");
        }
        if (!readableMap.hasKey("ownerAccount")) {
            throw new Exception("new calendars require `ownerAccount`");
        }
        ReadableMap map = readableMap.getMap("source");
        if (!map.hasKey("name")) {
            throw new Exception("new calendars require a `source` object with a `name`");
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (map.hasKey("isLocalAccount")) {
            boolValueOf = Boolean.valueOf(map.getBoolean("isLocalAccount"));
        }
        if (!map.hasKey("type") && !boolValueOf.booleanValue()) {
            throw new Exception("new calendars require a `source` object with a `type`, or `isLocalAccount`: true");
        }
        contentValues.put("account_name", map.getString("name"));
        contentValues.put("account_type", boolValueOf.booleanValue() ? "LOCAL" : map.getString("type"));
        contentValues.put("calendar_color", Integer.valueOf(readableMap.getInt("color")));
        contentValues.put("calendar_access_level", calAccessConstantMatchingString(readableMap.getString("accessLevel")));
        contentValues.put("ownerAccount", readableMap.getString("ownerAccount"));
        contentValues.put("name", readableMap.getString("name"));
        contentValues.put("calendar_displayName", readableMap.getString("title"));
        Uri.Builder builderBuildUpon = CalendarContract.Calendars.CONTENT_URI.buildUpon();
        builderBuildUpon.appendQueryParameter("caller_is_syncadapter", "true");
        builderBuildUpon.appendQueryParameter("account_name", map.getString("name"));
        builderBuildUpon.appendQueryParameter("account_type", boolValueOf.booleanValue() ? "LOCAL" : map.getString("type"));
        return Integer.parseInt(contentResolver.insert(builderBuildUpon.build(), contentValues).getLastPathSegment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:90:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f6  */
    public int addEvent(String str, ReadableMap readableMap, ReadableMap readableMap2) throws ParseException {
        SimpleDateFormat simpleDateFormat;
        Integer num;
        WritableNativeMap writableNativeMapFindCalendarById;
        String lastPathSegment;
        String str2;
        String str3;
        RNCalendarEvents rNCalendarEvents;
        RNCalendarEvents rNCalendarEvents2;
        String str4;
        String str5;
        ReadableArray array;
        String string;
        Integer numValueOf;
        String str6;
        String strCreateRecurrenceRule;
        String strCreateRecurrenceRule2;
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (!(readableMap.hasKey("skipAndroidTimezone") && readableMap.getBoolean("skipAndroidTimezone"))) {
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT"));
        }
        ContentResolver contentResolver = this.reactContext.getContentResolver();
        ContentValues contentValues = new ContentValues();
        if (str != null) {
            contentValues.put("title", str);
        }
        if (readableMap.hasKey("description")) {
            contentValues.put("description", readableMap.getString("description"));
        }
        if (readableMap.hasKey("location")) {
            contentValues.put("eventLocation", readableMap.getString("location"));
        }
        if (readableMap.hasKey("startDate")) {
            Calendar calendar = Calendar.getInstance();
            ReadableType type = readableMap.getType("startDate");
            try {
                if (type == ReadableType.String) {
                    calendar.setTime(simpleDateFormat2.parse(readableMap.getString("startDate")));
                    contentValues.put("dtstart", Long.valueOf(calendar.getTimeInMillis()));
                } else if (type == ReadableType.Number) {
                    contentValues.put("dtstart", Long.valueOf((long) readableMap.getDouble("startDate")));
                }
            } catch (ParseException e2) {
                e2.printStackTrace();
                throw e2;
            }
        }
        if (readableMap.hasKey("endDate")) {
            Calendar calendar2 = Calendar.getInstance();
            ReadableType type2 = readableMap.getType("endDate");
            try {
                if (type2 == ReadableType.String) {
                    calendar2.setTime(simpleDateFormat2.parse(readableMap.getString("endDate")));
                    contentValues.put("dtend", Long.valueOf(calendar2.getTimeInMillis()));
                } else if (type2 == ReadableType.Number) {
                    contentValues.put("dtend", Long.valueOf((long) readableMap.getDouble("endDate")));
                }
            } catch (ParseException e3) {
                e3.printStackTrace();
                throw e3;
            }
        }
        if (readableMap.hasKey("recurrence") && (strCreateRecurrenceRule2 = createRecurrenceRule(readableMap.getString("recurrence"), null, null, null, null, null, null)) != null) {
            contentValues.put("rrule", strCreateRecurrenceRule2);
        }
        if (readableMap.hasKey("recurrenceRule")) {
            ReadableMap map = readableMap.getMap("recurrenceRule");
            if (map.hasKey("frequency")) {
                String string2 = map.getString("frequency");
                Integer numValueOf2 = map.hasKey("interval") ? Integer.valueOf(map.getInt("interval")) : null;
                String string3 = map.hasKey("duration") ? map.getString("duration") : "PT1H";
                Integer numValueOf3 = map.hasKey("occurrence") ? Integer.valueOf(map.getInt("occurrence")) : null;
                if (map.hasKey("endDate")) {
                    ReadableType type3 = map.getType("endDate");
                    str4 = string3;
                    SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
                    if (type3 == ReadableType.String) {
                        str5 = simpleDateFormat3.format(simpleDateFormat2.parse(map.getString("endDate")));
                    } else if (type3 == ReadableType.Number) {
                        Calendar calendar3 = Calendar.getInstance();
                        calendar3.setTimeInMillis((long) map.getDouble("endDate"));
                        str5 = simpleDateFormat3.format(calendar3.getTime());
                    }
                    if (map.hasKey("daysOfWeek")) {
                        array = map.getArray("daysOfWeek");
                    } else {
                        array = null;
                    }
                    if (map.hasKey("weekStart")) {
                        string = map.getString("weekStart");
                    } else {
                        string = null;
                    }
                    if (map.hasKey("weekPositionInMonth")) {
                        numValueOf = Integer.valueOf(map.getInt("weekPositionInMonth"));
                    } else {
                        numValueOf = null;
                    }
                    str6 = str4;
                    num = 1;
                    simpleDateFormat = simpleDateFormat2;
                    strCreateRecurrenceRule = createRecurrenceRule(string2, numValueOf2, str5, numValueOf3, array, string, numValueOf);
                    if (str6 != null) {
                        contentValues.put("duration", str6);
                    }
                    if (strCreateRecurrenceRule != null) {
                        contentValues.put("rrule", strCreateRecurrenceRule);
                    }
                } else {
                    str4 = string3;
                }
                str5 = null;
                if (map.hasKey("daysOfWeek")) {
                    array = map.getArray("daysOfWeek");
                } else {
                    array = null;
                }
                if (map.hasKey("weekStart")) {
                    string = map.getString("weekStart");
                } else {
                    string = null;
                }
                if (map.hasKey("weekPositionInMonth")) {
                    numValueOf = Integer.valueOf(map.getInt("weekPositionInMonth"));
                } else {
                    numValueOf = null;
                }
                str6 = str4;
                num = 1;
                simpleDateFormat = simpleDateFormat2;
                strCreateRecurrenceRule = createRecurrenceRule(string2, numValueOf2, str5, numValueOf3, array, string, numValueOf);
                if (str6 != null) {
                    contentValues.put("duration", str6);
                }
                if (strCreateRecurrenceRule != null) {
                    contentValues.put("rrule", strCreateRecurrenceRule);
                }
            } else {
                simpleDateFormat = simpleDateFormat2;
                num = 1;
            }
        } else {
            simpleDateFormat = simpleDateFormat2;
            num = 1;
        }
        if (readableMap.hasKey("allDay")) {
            contentValues.put("allDay", Integer.valueOf(readableMap.getBoolean("allDay") ? 1 : 0));
        }
        if (readableMap.hasKey("timeZone")) {
            contentValues.put("eventTimezone", readableMap.getString("timeZone"));
        } else {
            contentValues.put("eventTimezone", TimeZone.getDefault().getID());
        }
        if (readableMap.hasKey("endTimeZone")) {
            contentValues.put("eventEndTimezone", readableMap.getString("endTimeZone"));
        } else {
            contentValues.put("eventEndTimezone", TimeZone.getDefault().getID());
        }
        if (readableMap.hasKey("alarms")) {
            contentValues.put("hasAlarm", Boolean.TRUE);
        }
        if (readableMap.hasKey("availability")) {
            contentValues.put("availability", availabilityConstantMatchingString(readableMap.getString("availability")));
        }
        if (!readableMap.hasKey("id")) {
            int i = -1;
            if (readableMap.hasKey("calendarId")) {
                writableNativeMapFindCalendarById = findCalendarById(readableMap.getString("calendarId"));
                if (writableNativeMapFindCalendarById != null) {
                    contentValues.put("calendar_id", Integer.valueOf(Integer.parseInt(writableNativeMapFindCalendarById.getString("id"))));
                } else {
                    contentValues.put("calendar_id", num);
                }
            } else {
                writableNativeMapFindCalendarById = findCalendarById(com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
                contentValues.put("calendar_id", num);
            }
            Uri uriEventUriAsSyncAdapter = CalendarContract.Events.CONTENT_URI;
            if (readableMap2.hasKey(BaseJavaModule.METHOD_TYPE_SYNC) && readableMap2.getBoolean(BaseJavaModule.METHOD_TYPE_SYNC)) {
                syncCalendar(contentResolver, writableNativeMapFindCalendarById.getString("id"));
                uriEventUriAsSyncAdapter = eventUriAsSyncAdapter(CalendarContract.Events.CONTENT_URI, writableNativeMapFindCalendarById.getString("source"), writableNativeMapFindCalendarById.getString("type"));
            }
            Uri uriInsert = contentResolver.insert(uriEventUriAsSyncAdapter, contentValues);
            if (uriInsert != null && (lastPathSegment = uriInsert.getLastPathSegment()) != null) {
                i = Integer.parseInt(lastPathSegment);
                if (readableMap.hasKey("alarms")) {
                    createRemindersForEvent(contentResolver, i, readableMap.getArray("alarms"));
                }
                if (readableMap.hasKey("attendees")) {
                    createAttendeesForEvent(contentResolver, i, readableMap.getArray("attendees"));
                }
            }
            return i;
        }
        int i2 = Integer.parseInt(readableMap.getString("id"));
        WritableNativeMap writableNativeMapFindEventById = findEventById(readableMap.getString("id"));
        if (writableNativeMapFindEventById != null) {
            ReadableMap map2 = writableNativeMapFindEventById.getMap("calendar");
            if (readableMap2.hasKey("exceptionDate")) {
                Calendar calendar4 = Calendar.getInstance();
                str3 = "attendees";
                ReadableType type4 = readableMap2.getType("exceptionDate");
                str2 = "alarms";
                try {
                    if (type4 == ReadableType.String) {
                        calendar4.setTime(simpleDateFormat.parse(readableMap2.getString("exceptionDate")));
                        contentValues.put("originalInstanceTime", Long.valueOf(calendar4.getTimeInMillis()));
                    } else if (type4 == ReadableType.Number) {
                        try {
                            contentValues.put("originalInstanceTime", Long.valueOf((long) readableMap2.getDouble("exceptionDate")));
                        } catch (ParseException e4) {
                            e = e4;
                            e.printStackTrace();
                            throw e;
                        }
                    }
                    Uri uriWithAppendedPath = Uri.withAppendedPath(CalendarContract.Events.CONTENT_EXCEPTION_URI, Integer.toString(i2));
                    if (readableMap2.hasKey(BaseJavaModule.METHOD_TYPE_SYNC) && readableMap2.getBoolean(BaseJavaModule.METHOD_TYPE_SYNC)) {
                        syncCalendar(contentResolver, writableNativeMapFindEventById.getMap("calendar").getString("id"));
                        rNCalendarEvents = this;
                        rNCalendarEvents.eventUriAsSyncAdapter(uriWithAppendedPath, map2.getString("source"), map2.getString("type"));
                    } else {
                        rNCalendarEvents = this;
                    }
                    try {
                        Uri uriInsert2 = contentResolver.insert(uriWithAppendedPath, contentValues);
                        if (uriInsert2 != null) {
                            i2 = Integer.parseInt(uriInsert2.getLastPathSegment());
                        }
                    } catch (Exception e5) {
                        Log.d(getName(), "Event exception error", e5);
                    }
                } catch (ParseException e6) {
                    e = e6;
                }
            } else {
                Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, i2);
                if (readableMap2.hasKey(BaseJavaModule.METHOD_TYPE_SYNC) && readableMap2.getBoolean(BaseJavaModule.METHOD_TYPE_SYNC)) {
                    syncCalendar(contentResolver, writableNativeMapFindEventById.getMap("calendar").getString("id"));
                    rNCalendarEvents2 = this;
                    uriWithAppendedId = rNCalendarEvents2.eventUriAsSyncAdapter(uriWithAppendedId, map2.getString("source"), map2.getString("type"));
                } else {
                    rNCalendarEvents2 = this;
                }
                contentResolver.update(uriWithAppendedId, contentValues, null, null);
                str2 = "alarms";
                str3 = "attendees";
                rNCalendarEvents = rNCalendarEvents2;
            }
        } else {
            str2 = "alarms";
            str3 = "attendees";
            rNCalendarEvents = this;
        }
        String str7 = str2;
        if (readableMap.hasKey(str7)) {
            rNCalendarEvents.createRemindersForEvent(contentResolver, Integer.parseInt(readableMap.getString("id")), readableMap.getArray(str7));
        }
        String str8 = str3;
        if (readableMap.hasKey(str8)) {
            rNCalendarEvents.createAttendeesForEvent(contentResolver, Integer.parseInt(readableMap.getString("id")), readableMap.getArray(str8));
        }
        return i2;
    }

    private Integer availabilityConstantMatchingString(String str) throws IllegalArgumentException {
        if (str.equals("free")) {
            return 1;
        }
        return str.equals("tentative") ? 2 : 0;
    }

    private String availabilityStringMatchingConstant(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            return iIntValue != 2 ? "busy" : "tentative";
        }
        return "free";
    }

    private Integer calAccessConstantMatchingString(String str) {
        if (str.equals("contributor")) {
            return Integer.valueOf(LogSeverity.ERROR_VALUE);
        }
        if (str.equals("editor")) {
            return Integer.valueOf(LogSeverity.CRITICAL_VALUE);
        }
        if (str.equals("freebusy")) {
            return 100;
        }
        if (str.equals("override")) {
            return Integer.valueOf(LogSeverity.WARNING_VALUE);
        }
        if (str.equals("owner")) {
            return Integer.valueOf(LogSeverity.ALERT_VALUE);
        }
        if (str.equals("read")) {
            return Integer.valueOf(LogSeverity.INFO_VALUE);
        }
        if (str.equals("respond")) {
            return 300;
        }
        if (str.equals("root")) {
            return Integer.valueOf(LogSeverity.EMERGENCY_VALUE);
        }
        return 0;
    }

    private WritableNativeArray calendarAllowedAvailabilitiesFromDBString(String str) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            int i = -1;
            try {
                i = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                if (str2.equals("AVAILABILITY_BUSY")) {
                    i = 0;
                } else if (str2.equals("AVAILABILITY_FREE")) {
                    i = 1;
                } else if (str2.equals("AVAILABILITY_TENTATIVE")) {
                    i = 2;
                }
            }
            if (i == 0) {
                writableNativeArray.pushString("busy");
            } else if (i == 1) {
                writableNativeArray.pushString("free");
            } else if (i == 2) {
                writableNativeArray.pushString("tentative");
            }
        }
        return writableNativeArray;
    }

    private void createAttendeesForEvent(ContentResolver contentResolver, int i, ReadableArray readableArray) {
        int i2;
        Cursor cursorQuery = CalendarContract.Attendees.query(contentResolver, i, new String[]{"_id"});
        while (true) {
            if (!cursorQuery.moveToNext()) {
                break;
            }
            contentResolver.delete(ContentUris.withAppendedId(CalendarContract.Attendees.CONTENT_URI, cursorQuery.getLong(0)), null, null);
        }
        cursorQuery.close();
        for (i2 = 0; i2 < readableArray.size(); i2++) {
            ReadableMap map = readableArray.getMap(i2);
            ReadableType type = map.getType(PaymentConstants.URL);
            ReadableType type2 = map.getType("firstName");
            if (type == ReadableType.String) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_id", Integer.valueOf(i));
                contentValues.put("attendeeEmail", map.getString(PaymentConstants.URL));
                contentValues.put("attendeeRelationship", (Integer) 1);
                if (type2 == ReadableType.String) {
                    contentValues.put("attendeeName", map.getString("firstName"));
                }
                contentResolver.insert(CalendarContract.Attendees.CONTENT_URI, contentValues);
            }
        }
    }

    private String createRecurrenceRule(String str, Integer num, String str2, Integer num2, ReadableArray readableArray, String str3, Integer num3) {
        String str4;
        if (str.equals("daily")) {
            str4 = "FREQ=DAILY";
        } else if (str.equals("weekly")) {
            str4 = "FREQ=WEEKLY";
        } else if (str.equals("monthly")) {
            str4 = "FREQ=MONTHLY";
        } else {
            if (!str.equals("yearly")) {
                return null;
            }
            str4 = "FREQ=YEARLY";
        }
        if (readableArray != null && str.equals("weekly")) {
            str4 = str4 + ";BYDAY=" + ReadableArrayToString(readableArray);
        }
        if (str.equals("monthly") && readableArray != null && num3 != null) {
            str4 = (str4 + ";BYSETPOS=" + num3) + ";BYDAY=" + ReadableArrayToString(readableArray);
        }
        if (str3 != null) {
            str4 = str4 + ";WKST=" + str3;
        }
        if (num != null) {
            str4 = str4 + ";INTERVAL=" + num;
        }
        if (str2 != null) {
            return str4 + ";UNTIL=" + str2;
        }
        if (num2 == null) {
            return str4;
        }
        return str4 + ";COUNT=" + num2;
    }

    private void createRemindersForEvent(ContentResolver contentResolver, int i, ReadableArray readableArray) {
        int i2;
        Cursor cursorQuery = contentResolver != null ? CalendarContract.Reminders.query(contentResolver, i, new String[]{"_id"}) : null;
        while (true) {
            if (cursorQuery == null || !cursorQuery.moveToNext()) {
                break;
            }
            long j = cursorQuery.getLong(0);
            Uri uriWithAppendedId = j > 0 ? ContentUris.withAppendedId(CalendarContract.Reminders.CONTENT_URI, j) : null;
            if (uriWithAppendedId != null) {
                contentResolver.delete(uriWithAppendedId, null, null);
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        for (i2 = 0; i2 < readableArray.size(); i2++) {
            ReadableMap map = readableArray.getMap(i2);
            if (map.getType("date") == ReadableType.Number) {
                int i3 = map.getInt("date");
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_id", Integer.valueOf(i));
                contentValues.put("minutes", Integer.valueOf(i3));
                contentValues.put("method", (Integer) 1);
                contentResolver.insert(CalendarContract.Reminders.CONTENT_URI, contentValues);
            }
        }
    }

    private Uri eventUriAsSyncAdapter(Uri uri, String str, String str2) {
        return uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", str).appendQueryParameter("account_type", str2).build();
    }

    private WritableNativeArray findAttendeesByEventId(String str) {
        Cursor cursorQuery = this.reactContext.getContentResolver().query(CalendarContract.Attendees.CONTENT_URI, new String[]{"_id", "event_id", "attendeeName", "attendeeEmail", "attendeeType", "attendeeRelationship", "attendeeStatus", "attendeeIdentity", "attendeeIdNamespace"}, "(event_id = ?)", new String[]{str}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return new WritableNativeArray();
        }
        WritableNativeArray writableNativeArraySerializeAttendeeCalendar = serializeAttendeeCalendar(cursorQuery);
        cursorQuery.close();
        return writableNativeArraySerializeAttendeeCalendar;
    }

    private WritableNativeMap findCalendarById(String str) {
        Cursor cursorQuery = this.reactContext.getContentResolver().query(ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, Integer.parseInt(str)), new String[]{"_id", "calendar_displayName", "account_name", "isPrimary", "calendar_access_level", "allowedAvailability", "account_type", "calendar_color"}, null, null, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        WritableNativeMap writableNativeMapSerializeEventCalendar = serializeEventCalendar(cursorQuery);
        cursorQuery.close();
        return writableNativeMapSerializeEventCalendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableNativeMap findEventById(String str) {
        WritableNativeMap writableNativeMapSerializeEvent;
        Cursor cursorQuery = this.reactContext.getContentResolver().query(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, Integer.parseInt(str)), new String[]{"_id", "title", "description", "dtstart", "dtend", "allDay", "eventLocation", "rrule", "calendar_id", "availability", "hasAlarm", "duration"}, "((deleted != 1))", null, null);
        if (cursorQuery.getCount() > 0) {
            cursorQuery.moveToFirst();
            writableNativeMapSerializeEvent = serializeEvent(cursorQuery);
        } else {
            writableNativeMapSerializeEvent = null;
        }
        cursorQuery.close();
        return writableNativeMapSerializeEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableNativeArray findEventCalendars() {
        return serializeEventCalendars(this.reactContext.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "calendar_displayName", "account_name", "isPrimary", "calendar_access_level", "allowedAvailability", "account_type", "calendar_color"}, null, null, null));
    }

    private WritableNativeMap findEventInstanceById(String str) {
        ContentResolver contentResolver = this.reactContext.getContentResolver();
        Uri.Builder builderBuildUpon = CalendarContract.Instances.CONTENT_URI.buildUpon();
        ContentUris.appendId(builderBuildUpon, Long.MIN_VALUE);
        ContentUris.appendId(builderBuildUpon, Long.MAX_VALUE);
        Cursor cursorQuery = contentResolver.query(builderBuildUpon.build(), new String[]{"_id", "title", "description", "begin", "end", "allDay", "eventLocation", "rrule", "calendar_id", "availability", "hasAlarm", "original_id", "event_id", "duration"}, "(Instances._ID = " + str + ")", null, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        WritableNativeMap writableNativeMapSerializeEvent = serializeEvent(cursorQuery);
        cursorQuery.close();
        return writableNativeMapSerializeEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableNativeArray findEvents(Dynamic dynamic, Dynamic dynamic2, ReadableArray readableArray) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        try {
            if (dynamic.getType() == ReadableType.String) {
                calendar.setTime(simpleDateFormat.parse(dynamic.asString()));
            } else if (dynamic.getType() == ReadableType.Number) {
                calendar.setTimeInMillis((long) dynamic.asDouble());
            }
            if (dynamic2.getType() == ReadableType.String) {
                calendar2.setTime(simpleDateFormat.parse(dynamic2.asString()));
            } else if (dynamic2.getType() == ReadableType.Number) {
                calendar2.setTimeInMillis((long) dynamic2.asDouble());
            }
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        ContentResolver contentResolver = this.reactContext.getContentResolver();
        Uri.Builder builderBuildUpon = CalendarContract.Instances.CONTENT_URI.buildUpon();
        ContentUris.appendId(builderBuildUpon, calendar.getTimeInMillis());
        ContentUris.appendId(builderBuildUpon, calendar2.getTimeInMillis());
        Uri uriBuild = builderBuildUpon.build();
        String str = "((begin < " + calendar2.getTimeInMillis() + ") AND (end >= " + calendar.getTimeInMillis() + ") AND (visible = 1) AND (eventStatus IS NOT 2) ";
        if (readableArray.size() > 0) {
            String str2 = "AND (";
            for (int i = 0; i < readableArray.size(); i++) {
                str2 = str2 + "calendar_id = " + readableArray.getString(i);
                if (i != readableArray.size() - 1) {
                    str2 = str2 + " OR ";
                }
            }
            str = str + (str2 + ")");
        }
        return serializeEvents(contentResolver.query(uriBuild, new String[]{"event_id", "title", "description", "begin", "end", "allDay", "eventLocation", "rrule", "calendar_id", "availability", "hasAlarm", "original_id", "event_id", "duration", "original_sync_id"}, str + ")", null, null));
    }

    private WritableNativeArray findReminderByEventId(String str, long j) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        Cursor cursorQuery = this.reactContext.getContentResolver().query(CalendarContract.Reminders.CONTENT_URI, new String[]{"minutes"}, "(event_id = ?)", new String[]{str}, null);
        while (cursorQuery != null && cursorQuery.moveToNext()) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            calendar.setTimeInMillis(j);
            try {
                calendar.add(12, cursorQuery.getInt(0));
                writableNativeMap.putString("date", simpleDateFormat.format(calendar.getTime()));
                writableNativeArray.pushMap(writableNativeMap);
            } catch (Exception e2) {
                Log.d(getName(), "Error parsing event minutes", e2);
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return writableNativeArray;
    }

    private String getPermissionKey(boolean z) {
        return z ? "permissionRequestedRead" : "permissionRequested";
    }

    private boolean haveCalendarPermissions(boolean z) {
        int iA = androidx.core.content.b.a(this.reactContext, "android.permission.WRITE_CALENDAR");
        int iA2 = androidx.core.content.b.a(this.reactContext, "android.permission.READ_CALENDAR");
        if (z) {
            return iA2 == 0;
        }
        return iA == 0 && iA2 == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeCalendar(String str) {
        int iDelete;
        try {
            iDelete = this.reactContext.getContentResolver().delete(ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, Integer.parseInt(str)), null, null);
        } catch (Exception e2) {
            e2.printStackTrace();
            iDelete = 0;
        }
        return iDelete > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeEvent(String str, ReadableMap readableMap) {
        int iDelete;
        try {
            ContentResolver contentResolver = this.reactContext.getContentResolver();
            ReadableMap map = findEventById(str).getMap("calendar");
            if (readableMap.hasKey("exceptionDate")) {
                ContentValues contentValues = new ContentValues();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                Calendar calendar = Calendar.getInstance();
                ReadableType type = readableMap.getType("exceptionDate");
                try {
                    if (type == ReadableType.String) {
                        calendar.setTime(simpleDateFormat.parse(readableMap.getString("exceptionDate")));
                        contentValues.put("originalInstanceTime", Long.valueOf(calendar.getTimeInMillis()));
                    } else if (type == ReadableType.Number) {
                        contentValues.put("originalInstanceTime", Long.valueOf((long) readableMap.getDouble("exceptionDate")));
                    }
                    contentValues.put("eventStatus", (Integer) 2);
                    Uri uriWithAppendedPath = Uri.withAppendedPath(CalendarContract.Events.CONTENT_EXCEPTION_URI, str);
                    if (readableMap.hasKey(BaseJavaModule.METHOD_TYPE_SYNC) && readableMap.getBoolean(BaseJavaModule.METHOD_TYPE_SYNC)) {
                        uriWithAppendedPath = eventUriAsSyncAdapter(uriWithAppendedPath, map.getString("source"), map.getString("type"));
                    }
                    iDelete = contentResolver.insert(uriWithAppendedPath, contentValues) != null ? 1 : 0;
                } catch (ParseException e2) {
                    e2.printStackTrace();
                    throw e2;
                }
            } else {
                Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, Integer.parseInt(str));
                if (readableMap.hasKey(BaseJavaModule.METHOD_TYPE_SYNC) && readableMap.getBoolean(BaseJavaModule.METHOD_TYPE_SYNC)) {
                    syncCalendar(contentResolver, map.getString("id"));
                    uriWithAppendedId = eventUriAsSyncAdapter(uriWithAppendedId, map.getString("source"), map.getString("type"));
                }
                iDelete = contentResolver.delete(uriWithAppendedId, null, null);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return iDelete > 0;
    }

    private void requestCalendarPermission(boolean z, Promise promise) {
        ComponentCallbacks2 currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.reject("E_ACTIVITY_DOES_NOT_EXIST", "Activity doesn't exist");
            return;
        }
        if (!(currentActivity instanceof com.facebook.react.modules.core.e)) {
            promise.reject("E_ACTIVITY_NOT_PERMISSION_AWARE", "Activity does not implement the PermissionAwareActivity interface");
            return;
        }
        com.facebook.react.modules.core.e eVar = (com.facebook.react.modules.core.e) currentActivity;
        int i = PERMISSION_REQUEST_CODE + 1;
        PERMISSION_REQUEST_CODE = i;
        permissionsPromises.put(Integer.valueOf(i), promise);
        String[] strArr = {"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"};
        if (z) {
            strArr = new String[]{"android.permission.READ_CALENDAR"};
        }
        eVar.requestPermissions(strArr, PERMISSION_REQUEST_CODE, this);
    }

    private WritableNativeArray serializeAttendeeCalendar(Cursor cursor) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putString("name", cursor.getString(2));
            writableNativeMap.putString("email", cursor.getString(3));
            writableNativeMap.putString("type", cursor.getString(4));
            writableNativeMap.putString("relationship", cursor.getString(5));
            writableNativeMap.putString("status", cursor.getString(6));
            writableNativeMap.putString("identity", cursor.getString(7));
            writableNativeMap.putString("id_namespace", cursor.getString(8));
            writableNativeArray.pushMap(writableNativeMap);
            cursor.moveToNext();
        }
        return writableNativeArray;
    }

    private WritableNativeMap serializeEvent(Cursor cursor) {
        String str;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        String str2 = "";
        if (cursor.getString(3) != null) {
            calendar.setTimeInMillis(Long.parseLong(cursor.getString(3)));
            str = simpleDateFormat.format(calendar.getTime());
        } else {
            str = "";
        }
        if (cursor.getString(4) != null) {
            calendar2.setTimeInMillis(Long.parseLong(cursor.getString(4)));
            str2 = simpleDateFormat.format(calendar2.getTime());
        }
        boolean z = (cursor.getString(5) == null || cursor.getInt(5) == 0) ? false : true;
        if (cursor.getString(7) != null) {
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            String[] strArrSplit = cursor.getString(7).split(";");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
            if (strArrSplit.length > 0 && strArrSplit[0].split("=").length > 1) {
                writableNativeMap.putString("recurrence", strArrSplit[0].split("=")[1].toLowerCase());
                writableNativeMap2.putString("frequency", strArrSplit[0].split("=")[1].toLowerCase());
            }
            if (cursor.getColumnIndex("duration") != -1 && cursor.getString(cursor.getColumnIndex("duration")) != null) {
                writableNativeMap2.putString("duration", cursor.getString(cursor.getColumnIndex("duration")));
            }
            if (strArrSplit.length >= 2 && strArrSplit[1].split("=")[0].equals("INTERVAL")) {
                writableNativeMap2.putInt("interval", Integer.parseInt(strArrSplit[1].split("=")[1]));
            }
            if (strArrSplit.length >= 3) {
                if (strArrSplit[2].split("=")[0].equals("UNTIL")) {
                    try {
                        writableNativeMap2.putString("endDate", simpleDateFormat.format(simpleDateFormat2.parse(strArrSplit[2].split("=")[1])));
                    } catch (ParseException e2) {
                        e2.printStackTrace();
                    }
                } else if (strArrSplit[2].split("=")[0].equals("COUNT")) {
                    writableNativeMap2.putInt("occurrence", Integer.parseInt(strArrSplit[2].split("=")[1]));
                }
            }
            writableNativeMap.putMap("recurrenceRule", writableNativeMap2);
        }
        writableNativeMap.putString("id", cursor.getString(0));
        writableNativeMap.putMap("calendar", findCalendarById(cursor.getString(cursor.getColumnIndex("calendar_id"))));
        writableNativeMap.putString("title", cursor.getString(cursor.getColumnIndex("title")));
        writableNativeMap.putString("description", cursor.getString(2));
        writableNativeMap.putString("startDate", str);
        writableNativeMap.putString("endDate", str2);
        writableNativeMap.putBoolean("allDay", z);
        writableNativeMap.putString("location", cursor.getString(6));
        writableNativeMap.putString("availability", availabilityStringMatchingConstant(Integer.valueOf(cursor.getInt(9))));
        writableNativeMap.putArray("attendees", findAttendeesByEventId(cursor.getString(0)));
        if (cursor.getInt(10) > 0) {
            writableNativeMap.putArray("alarms", findReminderByEventId(cursor.getString(0), Long.parseLong(cursor.getString(3))));
        } else {
            writableNativeMap.putArray("alarms", new WritableNativeArray());
        }
        if (cursor.getColumnIndex("original_id") != -1 && cursor.getString(cursor.getColumnIndex("original_id")) != null) {
            writableNativeMap.putString("originalId", cursor.getString(cursor.getColumnIndex("original_id")));
        }
        if (cursor.getColumnIndex("original_sync_id") != -1 && cursor.getString(cursor.getColumnIndex("original_sync_id")) != null) {
            writableNativeMap.putString("syncId", cursor.getString(cursor.getColumnIndex("original_sync_id")));
        }
        return writableNativeMap;
    }

    private WritableNativeMap serializeEventCalendar(Cursor cursor) {
        String str;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("id", cursor.getString(0));
        writableNativeMap.putString("title", cursor.getString(1));
        writableNativeMap.putString("source", cursor.getString(2));
        writableNativeMap.putArray("allowedAvailabilities", calendarAllowedAvailabilitiesFromDBString(cursor.getString(5)));
        writableNativeMap.putString("type", cursor.getString(6));
        try {
            str = String.format("#%06X", Integer.valueOf(16777215 & cursor.getInt(7)));
        } catch (Exception e2) {
            Log.d(getName(), "Error parsing calendar color", e2);
            str = "#FFFFFF";
        }
        writableNativeMap.putString("color", str);
        if (cursor.getString(3) != null) {
            writableNativeMap.putBoolean("isPrimary", cursor.getString(3).equals(com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE));
        }
        int i = cursor.getInt(4);
        if (i == 800 || i == 700 || i == 600 || i == 500) {
            writableNativeMap.putBoolean("allowsModifications", true);
        } else {
            writableNativeMap.putBoolean("allowsModifications", false);
        }
        return writableNativeMap;
    }

    private WritableNativeArray serializeEventCalendars(Cursor cursor) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                writableNativeArray.pushMap(serializeEventCalendar(cursor));
            }
            cursor.close();
        }
        return writableNativeArray;
    }

    private WritableNativeArray serializeEvents(Cursor cursor) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                writableNativeArray.pushMap(serializeEvent(cursor));
            }
            cursor.close();
        }
        return writableNativeArray;
    }

    private boolean shouldShowRequestPermissionRationale(boolean z) {
        ComponentCallbacks2 currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            Log.w(getName(), "Activity doesn't exist");
            return false;
        }
        if (currentActivity instanceof com.facebook.react.modules.core.e) {
            com.facebook.react.modules.core.e eVar = (com.facebook.react.modules.core.e) currentActivity;
            return z ? eVar.shouldShowRequestPermissionRationale("android.permission.READ_CALENDAR") : eVar.shouldShowRequestPermissionRationale("android.permission.WRITE_CALENDAR");
        }
        Log.w(getName(), "Activity does not implement the PermissionAwareActivity interface");
        return false;
    }

    public static void syncCalendar(ContentResolver contentResolver, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("visible", (Integer) 1);
        contentResolver.update(ContentUris.withAppendedId(CalendarContract.Calendars.CONTENT_URI, Long.parseLong(str)), contentValues, null, null);
    }

    @ReactMethod
    public void checkPermissions(boolean z, Promise promise) {
        boolean z2 = this.reactContext.getSharedPreferences(RNC_PREFS, 0).getBoolean(getPermissionKey(z), false);
        if (haveCalendarPermissions(z)) {
            promise.resolve("authorized");
            return;
        }
        if (!z2) {
            promise.resolve("undetermined");
        } else if (shouldShowRequestPermissionRationale(z)) {
            promise.resolve("denied");
        } else {
            promise.resolve("restricted");
        }
    }

    @ReactMethod
    public void findAllEvents(Dynamic dynamic, Dynamic dynamic2, ReadableArray readableArray, Promise promise) {
        if (!haveCalendarPermissions(true)) {
            promise.reject("find event error", "you don't have permissions to read an event from the users calendar");
            return;
        }
        try {
            new Thread(new e(dynamic, dynamic2, readableArray, promise)).start();
        } catch (Exception e2) {
            promise.reject("find event error", e2.getMessage());
        }
    }

    @ReactMethod
    public void findById(String str, Promise promise) {
        if (!haveCalendarPermissions(true)) {
            promise.reject("find event error", "you don't have permissions to read an event from the users calendar");
            return;
        }
        try {
            new Thread(new f(str, promise)).start();
        } catch (Exception e2) {
            promise.reject("find event error", e2.getMessage());
        }
    }

    @ReactMethod
    public void findCalendars(Promise promise) {
        if (!haveCalendarPermissions(true)) {
            promise.reject("add event error", "you don't have permissions to retrieve an event to the users calendar");
            return;
        }
        try {
            new Thread(new a(promise)).start();
        } catch (Exception e2) {
            promise.reject("calendar request error", e2.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCalendarEvents";
    }

    @Override // com.facebook.react.modules.core.f
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (permissionsPromises.containsKey(Integer.valueOf(i))) {
            Promise promise = permissionsPromises.get(Integer.valueOf(i));
            if (iArr.length > 0 && iArr[0] == 0) {
                promise.resolve("authorized");
            } else if (iArr.length > 0 && iArr[0] == -1) {
                promise.resolve("denied");
            } else if (permissionsPromises.size() == 1) {
                promise.reject("permissions - unknown error", iArr.length > 0 ? String.valueOf(iArr[0]) : "Request was cancelled");
            }
            permissionsPromises.remove(Integer.valueOf(i));
        }
        return permissionsPromises.size() == 0;
    }

    @ReactMethod
    public void openEventInCalendar(int i) {
        Intent data = new Intent("android.intent.action.VIEW").addFlags(268435456).setData(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, i));
        if (data.resolveActivity(this.reactContext.getPackageManager()) != null) {
            this.reactContext.startActivity(data);
        }
    }

    @ReactMethod
    public void requestPermissions(boolean z, Promise promise) {
        SharedPreferences.Editor editorEdit = this.reactContext.getSharedPreferences(RNC_PREFS, 0).edit();
        editorEdit.putBoolean(getPermissionKey(z), true);
        editorEdit.apply();
        if (haveCalendarPermissions(z)) {
            promise.resolve("authorized");
        } else {
            requestCalendarPermission(z, promise);
        }
    }

    @ReactMethod
    public void saveCalendar(ReadableMap readableMap, Promise promise) {
        if (!haveCalendarPermissions(false)) {
            promise.reject("save calendar error", "unauthorized to access calendar");
            return;
        }
        try {
            new Thread(new b(readableMap, promise)).start();
        } catch (Exception e2) {
            promise.reject("save calendar error", "Calendar could not be saved", e2);
        }
    }

    @ReactMethod
    public void saveEvent(String str, ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        if (!haveCalendarPermissions(false)) {
            promise.reject("add event error", "you don't have permissions to add an event to the users calendar");
            return;
        }
        try {
            new Thread(new d(str, readableMap, readableMap2, promise)).start();
        } catch (Exception e2) {
            promise.reject("add event error", e2.getMessage());
        }
    }

    @ReactMethod
    public void uriForCalendar(Promise promise) {
        promise.resolve(CalendarContract.Events.CONTENT_URI.toString());
    }

    @ReactMethod
    public void removeCalendar(String str, Promise promise) {
        if (haveCalendarPermissions(false)) {
            try {
                new Thread(new c(str, promise)).start();
                return;
            } catch (Exception e2) {
                promise.reject("error removing calendar", e2.getMessage());
                return;
            }
        }
        promise.reject("remove calendar error", "you don't have permissions to remove a calendar");
    }

    @ReactMethod
    public void removeEvent(String str, ReadableMap readableMap, Promise promise) {
        if (haveCalendarPermissions(false)) {
            try {
                new Thread(new g(str, readableMap, promise)).start();
                return;
            } catch (Exception e2) {
                promise.reject("error removing event", e2.getMessage());
                return;
            }
        }
        promise.reject("remove event error", "you don't have permissions to remove an event from the users calendar");
    }
}
