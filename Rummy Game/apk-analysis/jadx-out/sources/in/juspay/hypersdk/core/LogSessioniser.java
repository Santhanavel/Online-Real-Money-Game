package in.juspay.hypersdk.core;

import android.content.Context;
import in.juspay.square.a.a;
import java.io.EOFException;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class LogSessioniser {
    private static QueueFileHolder tempLogsQueue;
    private static JSONObject logs = new JSONObject();
    private static JSONObject rawLogs = new JSONObject();
    private static String tempLogsFile = "temp-logs-queue.dat";
    private static String logsFile = "juspay-pre-logs-queue.dat";
    private static ArrayList activeRequestIDs = new ArrayList();
    private static int timerModulus = 0;
    private static QueueFileHolder logsQueue = new QueueFileHolder(logsFile);

    private static class QueueFileHolder {
        String fileName;
        Iterable<JSONObject> iterable;
        private a queueFile;

        QueueFileHolder(String str) {
            this.fileName = str;
            Context applicationContext = JuspayCoreLib.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            File file = new File(applicationContext.getCacheDir(), str);
            int i = 0;
            do {
                i++;
                try {
                    a aVarA = new a.C0323a(file).a();
                    this.queueFile = aVarA;
                    this.iterable = new LogPusher.QueueFileIterableJsonWrapper(aVarA);
                } catch (EOFException e2) {
                    SdkTracker.trackBootException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.LOG_SESSIONISER, "Reached end of file while trying to read cached logs for : " + str, e2);
                } catch (Exception e3) {
                    SdkTracker.trackBootException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.LOG_SESSIONISER, "Exception when trying to open cached log file for : " + str, e3);
                    if (file.exists()) {
                        SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.LOG_SESSIONISER, "cache_file_deleted", Boolean.valueOf(file.delete()));
                    }
                }
                if (this.queueFile != null) {
                    return;
                }
            } while (i < 2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addSessionJSONAsQueue(JSONObject jSONObject) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    JSONArray jSONArray = jSONObject.getJSONArray(itKeys.next());
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.queueFile.a(jSONArray.getJSONObject(i).toString().getBytes());
                    }
                }
            } catch (Exception unused) {
            }
        }

        public void clear() {
            try {
                this.queueFile.c();
            } catch (Exception unused) {
            }
        }
    }

    static {
        QueueFileHolder queueFileHolder = new QueueFileHolder(tempLogsFile);
        tempLogsQueue = queueFileHolder;
        Iterable<JSONObject> iterable = queueFileHolder.iterable;
        if (iterable != null) {
            LogPusher.addLogLines(iterable);
        }
        Iterable<JSONObject> iterable2 = logsQueue.iterable;
        if (iterable2 != null) {
            LogPusher.addLogLines(iterable2);
        }
        new Timer().scheduleAtFixedRate(new TimerTask() { // from class: in.juspay.hypersdk.core.LogSessioniser.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Boolean boolValueOf = Boolean.valueOf(LogSessioniser.timerModulus == 1);
                if (boolValueOf.booleanValue()) {
                    LogSessioniser.activeRequestIDs.clear();
                    Iterator<String> itKeys = LogSessioniser.logs.keys();
                    while (itKeys.hasNext()) {
                        try {
                            LogPusher.addLogLines(LogSessioniser.logs.getJSONArray(itKeys.next()));
                        } catch (JSONException unused) {
                        }
                    }
                    LogSessioniser.tempLogsQueue.clear();
                }
                synchronized (LogSessioniser.rawLogs) {
                    if (boolValueOf.booleanValue()) {
                        JSONObject unused2 = LogSessioniser.logs = LogSessioniser.rawLogs;
                        JSONObject unused3 = LogSessioniser.rawLogs = new JSONObject();
                    } else {
                        LogSessioniser.logsQueue.clear();
                        LogSessioniser.logsQueue.addSessionJSONAsQueue(LogSessioniser.rawLogs);
                    }
                }
                if (boolValueOf.booleanValue()) {
                    LogSessioniser.tempLogsQueue.addSessionJSONAsQueue(LogSessioniser.logs);
                }
                LogSessioniser.access$004();
                LogSessioniser.timerModulus %= 5;
            }
        }, 0L, 2000L);
    }

    LogSessioniser() {
    }

    static /* synthetic */ int access$004() {
        int i = timerModulus + 1;
        timerModulus = i;
        return i;
    }

    public static void addLogLine(String str, JSONObject jSONObject) {
        rawLogs.accumulate(str, jSONObject);
    }

    private static String constructErrorMessage(String str, String str2) {
        return "{\"requestId\":\"" + str2 + "\",\"error\":true,\"logs\":{},\"errorMessage\":\"" + str + "\"}";
    }

    public static String getLogsFromSessionId(JSONObject jSONObject) {
        String string;
        String string2;
        String str;
        if (jSONObject == null) {
            return constructErrorMessage("Request Invalid", "");
        }
        try {
            string2 = jSONObject.getString("requestId");
            try {
                string = jSONObject.getString("sessionId");
                try {
                    activeRequestIDs.add(string2);
                    JSONArray jSONArrayOptJSONArray = logs.optJSONArray(string);
                    return jSONArrayOptJSONArray != null ? new JSONObject().put("requestId", string2).put("error", false).put("logs", jSONArrayOptJSONArray).toString() : constructErrorMessage("No logs saved to file", string2);
                } catch (JSONException unused) {
                    if (string2 == "") {
                        str = "RequestId not sent";
                    } else {
                        str = string == "" ? "SessionId not sent" : "Request invalid";
                    }
                    return constructErrorMessage(str, string2);
                }
            } catch (JSONException unused2) {
                string = "";
            }
        } catch (JSONException unused3) {
            string = "";
            string2 = string;
        }
    }

    public static synchronized void sessioniseLogs(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("sessionId");
            String string2 = jSONObject.getString("requestId");
            JSONArray jSONArray = jSONObject.getJSONArray("logs");
            if (activeRequestIDs.indexOf(string2) != -1) {
                logs.put(string, jSONArray);
            }
        } catch (JSONException unused) {
        }
    }
}
