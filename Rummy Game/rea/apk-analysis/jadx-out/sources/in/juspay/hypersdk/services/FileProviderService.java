package in.juspay.hypersdk.services;

import android.content.Context;
import android.util.Base64;
import com.reactnativecommunity.webview.RNCWebViewManager;
import in.juspay.hypersdk.R;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.data.SdkInfo;
import in.juspay.hypersdk.security.EncryptionHelper;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FileProviderService {
    private static final String LOG_TAG = "FileProviderService";
    private static int maxSecondsToLoad = 60;
    private final JuspayServices juspayServices;
    private final Map<String, String> fileCache = new HashMap();
    private final List<String> fileCacheWhiteList = new ArrayList();
    private boolean shouldCheckInternalAssets = true;

    public FileProviderService(JuspayServices juspayServices) {
        this.juspayServices = juspayServices;
    }

    private void cacheFile(String str, String str2) {
        this.fileCache.put(str, str2);
        this.juspayServices.sdkDebug(LOG_TAG, "Caching file: " + str);
    }

    private void copyFile(Context context, String str, String str2) {
        Exception exc;
        SdkTracker sdkTracker;
        StringBuilder sb;
        String str3;
        try {
            createJuspayDir(context);
            createRequiredDir(context, str2);
            this.juspayServices.sdkDebug(LOG_TAG, "copyFile: " + str + "   " + str2);
            FileInputStream fileInputStream = new FileInputStream(getFileFromInternalStorage(context, str));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(getFileFromInternalStorage(context, str2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th3.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (FileNotFoundException e2) {
            exc = e2;
            sdkTracker = this.juspayServices.getSdkTracker();
            sb = new StringBuilder();
            str3 = "File not found: ";
            sb.append(str3);
            sb.append(str);
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, sb.toString(), exc);
        } catch (Exception e3) {
            exc = e3;
            sdkTracker = this.juspayServices.getSdkTracker();
            sb = new StringBuilder();
            str3 = "Exception: ";
            sb.append(str3);
            sb.append(str);
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, sb.toString(), exc);
        }
    }

    private void createCertDir(Context context) {
        File file = new File(context.getDir("juspay", 0), "certificates_v1");
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    private void createJuspayDir(Context context) {
        File file = new File(context.getCacheDir(), "juspay");
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    private void createRequiredDir(Context context, String str) {
        if (str.contains("/")) {
            File file = new File(context.getDir("juspay", 0), str.substring(0, str.lastIndexOf("/")));
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    private void deleteFileFromCache(String str) {
        if (isFileCached(str)) {
            this.fileCache.remove(str);
        }
    }

    private File getFileFromInternalStorage(Context context, String str) {
        this.juspayServices.sdkDebug(LOG_TAG, "Context while reading Internal Storage :" + context);
        this.juspayServices.sdkDebug(LOG_TAG, "Getting file from internal storage. Filename: " + str);
        return new File(context.getDir("juspay", 0), str);
    }

    private void initialiseHashAndStatus(String str, final String str2, String str3, final int i) {
        JSONObject jSONObject;
        this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: starting the initialise");
        try {
            JSONObject jSONObject2 = new JSONObject(KeyValueStore.read(this.juspayServices, PaymentConstants.JP_HASH_AND_STATUS, "{}"));
            if (jSONObject2.has(str2)) {
                this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: found the file name" + str2);
                jSONObject = jSONObject2.getJSONObject(str2);
            } else {
                this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: not found the file name" + str2);
                jSONObject = new JSONObject();
            }
            jSONObject.put("status", "in_progress");
            jSONObject.put("hashLoaded", str);
            jSONObject.put("used", str3);
            if (!str3.equalsIgnoreCase("asset")) {
                new Thread(new Runnable() { // from class: in.juspay.hypersdk.services.FileProviderService.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(i * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                            JSONObject jSONObject3 = new JSONObject(KeyValueStore.read(FileProviderService.this.juspayServices, PaymentConstants.JP_HASH_AND_STATUS, "{}"));
                            JSONObject jSONObject4 = jSONObject3.getJSONObject(str2);
                            if (jSONObject4.getString("status").equals("in_progress")) {
                                FileProviderService.this.juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.CRITICAL, Labels.HyperSdk.AUTO_FALLBACK, "blocked_filename", str2);
                                FileProviderService.this.juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.CRITICAL, Labels.HyperSdk.AUTO_FALLBACK, "blocked_hash", jSONObject4.get("hashLoaded"));
                                if (KeyValueStore.read(FileProviderService.this.juspayServices, PaymentConstants.ASSET_MANAGE, "false").equals("true")) {
                                    jSONObject4.put("status", "not_loaded");
                                    jSONObject3.put(str2, jSONObject4);
                                    KeyValueStore.write(FileProviderService.this.juspayServices, PaymentConstants.JP_HASH_AND_STATUS, jSONObject3.toString());
                                    JSONObject jSONObject5 = new JSONObject(KeyValueStore.read(FileProviderService.this.juspayServices, PaymentConstants.JP_BLOCKED_HASH, "{}"));
                                    if (jSONObject4.getString("status").equalsIgnoreCase("not_loaded")) {
                                        JSONObject jSONObject6 = jSONObject5.has(str2) ? jSONObject5.getJSONObject(str2) : new JSONObject();
                                        jSONObject6.put(jSONObject4.get("used") + "_hash", jSONObject4.get("hashLoaded"));
                                        jSONObject5.put(str2, jSONObject6);
                                    }
                                    KeyValueStore.write(FileProviderService.this.juspayServices, PaymentConstants.JP_BLOCKED_HASH, jSONObject5.toString());
                                    String str4 = String.format("window.onMerchantEvent('%s',atob('%s'));", "respawn", Base64.encodeToString(str2.getBytes(), 2));
                                    if (FileProviderService.this.juspayServices.getDynamicUI() != null) {
                                        FileProviderService.this.juspayServices.getDynamicUI().addJsToWebView(str4);
                                    }
                                }
                            }
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                    }
                }).start();
            }
            jSONObject2.put(str2, jSONObject);
            this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: initialised");
            KeyValueStore.write(this.juspayServices, PaymentConstants.JP_HASH_AND_STATUS, jSONObject2.toString());
            this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: done");
        } catch (Exception e2) {
            this.juspayServices.sdkDebug(LOG_TAG, "initialiseHashAndStatus: Exception");
            JuspayLogger.e(LOG_TAG, "initialiseHashAndStatus: Exception", e2);
        }
    }

    private Boolean isExternallyBlockedHash(String str) {
        if (KeyValueStore.read(this.juspayServices, PaymentConstants.ASSET_MANAGE, "false").equals("true")) {
            try {
                JSONObject jSONObject = new JSONObject(KeyValueStore.read(this.juspayServices, "jp_external_blocked_hashes", "{}"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    JSONArray jSONArray = jSONObject.getJSONArray(itKeys.next());
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (jSONArray.getString(i).equals(str)) {
                            return Boolean.TRUE;
                        }
                    }
                }
            } catch (Exception e2) {
                this.juspayServices.getSdkTracker().trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception: while checking isExternallyBlockedHash", e2);
            }
        }
        return Boolean.FALSE;
    }

    private boolean isFileCached(String str) {
        return this.fileCache.containsKey(str);
    }

    private boolean isHashPresent(String str, JSONObject jSONObject, String str2) {
        try {
            if (!jSONObject.has(str2)) {
                return false;
            }
            String string = jSONObject.getString(str2);
            this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: blocked hash has " + str2 + " in it");
            if (!string.equals(str) && !isExternallyBlockedHash(str).booleanValue()) {
                return false;
            }
            this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: " + str2 + " blocked hash matched with the current hash- " + str);
            this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: before finding ");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String readFromAssets(Context context, String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            byte[] assetFileAsByte = getAssetFileAsByte(context, str);
            if (!str.endsWith("jsa")) {
                this.juspayServices.sdkDebug(LOG_TAG, "Done reading " + str + " from assets");
                return new String(assetFileAsByte);
            }
            this.juspayServices.sdkDebug(LOG_TAG, "Read JSA Asset file " + str + " with encrypted hash - " + EncryptionHelper.md5(assetFileAsByte));
            return new String(EncryptionHelper.decryptThenGunzip(assetFileAsByte, context.getResources().getString(R.string.juspay_encryption_version)));
        } catch (Exception e2) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception trying to read from file: " + str, e2);
            return null;
        }
    }

    private void readFromInputStream(ByteArrayOutputStream byteArrayOutputStream, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                byteArrayOutputStream.write(bArr, 0, i);
            }
        }
    }

    private String readFromInternalStorage(Context context, String str, int i) {
        StringBuilder sb;
        String str2;
        String strAppendSdkNameAndVersion = appendSdkNameAndVersion(str);
        if (this.juspayServices.getSdkInfo().usesLocalAssets()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            if (strAppendSdkNameAndVersion.endsWith("jsa")) {
                byte[] bArrDecryptGunzipInternalStorage = decryptGunzipInternalStorage(context, strAppendSdkNameAndVersion);
                this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: started");
                this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: asset manage is on");
                String str3 = "latest";
                try {
                    String strMd5 = EncryptionHelper.md5(bArrDecryptGunzipInternalStorage);
                    this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: found the hash" + strMd5);
                    JSONObject jSONObject = new JSONObject(KeyValueStore.read(this.juspayServices, PaymentConstants.JP_BLOCKED_HASH, "{}"));
                    if (jSONObject.has(str)) {
                        this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: blocked hash has file name - " + str);
                        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                        if (isHashPresent(strMd5, jSONObject2, "latest_hash")) {
                            File file = new File(this.juspayServices.getContext().getDir("juspay", 0), "fb/" + strAppendSdkNameAndVersion);
                            this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: after finding " + file.exists());
                            if (!file.exists()) {
                                this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: There is no fallback present- " + strMd5);
                                this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: using asset");
                                initialiseHashAndStatus(strMd5, str, "asset", i);
                                return null;
                            }
                            byte[] bArrDecryptGunzipInternalStorage2 = decryptGunzipInternalStorage(context, "fb/" + strAppendSdkNameAndVersion);
                            strMd5 = EncryptionHelper.md5(bArrDecryptGunzipInternalStorage2);
                            if (KeyValueStore.read(this.juspayServices, PaymentConstants.ASSET_MANAGE, "false").equals("true")) {
                                bArrDecryptGunzipInternalStorage = bArrDecryptGunzipInternalStorage2;
                            }
                            if (isHashPresent(strMd5, jSONObject2, "fallback_hash")) {
                                initialiseHashAndStatus(strMd5, str, "asset", i);
                                return null;
                            }
                            str3 = PaymentConstants.Event.FALLBACK;
                        }
                    }
                    this.juspayServices.sdkDebug(LOG_TAG, "readFromInternalStorage: the final status is - " + strMd5 + "   " + str + "   " + str3);
                    initialiseHashAndStatus(strMd5, str, str3, i);
                } catch (Exception e2) {
                    JuspayLogger.e(LOG_TAG, "Problem while smart fallback" + strAppendSdkNameAndVersion, e2);
                }
                if (bArrDecryptGunzipInternalStorage != null) {
                    this.juspayServices.sdkDebug(LOG_TAG, "Reading complete. From InternalStorage - " + strAppendSdkNameAndVersion);
                    return new String(bArrDecryptGunzipInternalStorage);
                }
            }
            FileInputStream fileInputStream = new FileInputStream(getFileFromInternalStorage(context, strAppendSdkNameAndVersion));
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            int i2 = bufferedReader.read();
                            if (i2 == -1) {
                                bufferedReader.close();
                                inputStreamReader.close();
                                String string = sb2.toString();
                                fileInputStream.close();
                                return string;
                            }
                            sb2.append((char) i2);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            try {
                                inputStreamReader.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    try {
                        fileInputStream.close();
                        throw th8;
                    } catch (Throwable th9) {
                        th7.addSuppressed(th9);
                        throw th8;
                    }
                }
            }
        } catch (FileNotFoundException unused) {
            this.juspayServices.sdkDebug(LOG_TAG, "File not found " + strAppendSdkNameAndVersion);
            return null;
        } catch (IOException e3) {
            e = e3;
            sb = new StringBuilder();
            str2 = "IOException. Could not read ";
            sb.append(str2);
            sb.append(strAppendSdkNameAndVersion);
            JuspayLogger.e(LOG_TAG, sb.toString(), e);
            return null;
        } catch (Exception e4) {
            e = e4;
            sb = new StringBuilder();
            str2 = "Could not read ";
            sb.append(str2);
            sb.append(strAppendSdkNameAndVersion);
            JuspayLogger.e(LOG_TAG, sb.toString(), e);
            return null;
        }
    }

    private void updateFallback(Context context, String str, String str2) {
        Exception exc;
        SdkTracker sdkTracker;
        StringBuilder sb;
        String str3;
        JuspayServices juspayServices;
        if (str2.endsWith("jsa") && isFilePresent(context, str2)) {
            this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: starting" + str2 + "  " + str);
            try {
                String strMd5 = EncryptionHelper.md5(decryptGunzipInternalStorage(context, str2));
                JSONObject jSONObject = new JSONObject(KeyValueStore.read(this.juspayServices, PaymentConstants.JP_BLOCKED_HASH, "{}"));
                this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: got the blocked hash");
                if (jSONObject.has(str)) {
                    this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: got the file name " + str);
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                    if (jSONObject2.has("latest_hash") && jSONObject2.getString("latest_hash").equals(strMd5)) {
                        return;
                    }
                    this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: wonderful.. copying to the fallback");
                    copyFile(context, str2, "fb/" + str2);
                    jSONObject2.remove("latest_hash");
                    jSONObject.put(str, jSONObject2);
                    KeyValueStore.write(this.juspayServices, PaymentConstants.JP_BLOCKED_HASH, jSONObject.toString());
                    juspayServices = this.juspayServices;
                } else {
                    copyFile(context, str2, "fb/" + str2);
                    this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: we didn;t get the file name from blocked hash " + str2);
                    this.juspayServices.sdkDebug(LOG_TAG, "updateFallback: wonderful.. copying to the fallback");
                    juspayServices = this.juspayServices;
                }
                juspayServices.sdkDebug(LOG_TAG, "updateFallback: file copied");
            } catch (FileNotFoundException e2) {
                exc = e2;
                sdkTracker = this.juspayServices.getSdkTracker();
                sb = new StringBuilder();
                str3 = "File not found: ";
                sb.append(str3);
                sb.append(str2);
                sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.HyperSdk.AUTO_FALLBACK, sb.toString(), exc);
            } catch (Exception e3) {
                exc = e3;
                sdkTracker = this.juspayServices.getSdkTracker();
                sb = new StringBuilder();
                str3 = "Exception: ";
                sb.append(str3);
                sb.append(str2);
                sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.HyperSdk.AUTO_FALLBACK, sb.toString(), exc);
            }
        }
    }

    private boolean writeToFile(Context context, String str, byte[] bArr, boolean z) {
        Exception exc;
        StringBuilder sb;
        String str2;
        String strAppendSdkNameAndVersion = appendSdkNameAndVersion(str);
        updateFallback(context, str, strAppendSdkNameAndVersion);
        deleteFileFromCache(strAppendSdkNameAndVersion);
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            this.juspayServices.sdkDebug(LOG_TAG, "Updating file in internal storage: " + strAppendSdkNameAndVersion);
            createJuspayDir(context);
            createRequiredDir(context, strAppendSdkNameAndVersion);
            if (z) {
                createCertDir(context);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(getFileFromInternalStorage(context, strAppendSdkNameAndVersion));
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (FileNotFoundException e2) {
            exc = e2;
            sb = new StringBuilder();
            str2 = "File not found: ";
            sb.append(str2);
            sb.append(strAppendSdkNameAndVersion);
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, sb.toString(), exc);
            return false;
        } catch (IOException e3) {
            exc = e3;
            sb = new StringBuilder();
            str2 = "IOException: ";
            sb.append(str2);
            sb.append(strAppendSdkNameAndVersion);
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, sb.toString(), exc);
            return false;
        } catch (Exception e4) {
            exc = e4;
            sb = new StringBuilder();
            str2 = "Exception: ";
            sb.append(str2);
            sb.append(strAppendSdkNameAndVersion);
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, sb.toString(), exc);
            return false;
        }
    }

    public void addToFileCacheWhiteList(String str) {
        this.fileCacheWhiteList.add(str);
    }

    public String appendSdkNameAndVersion(String str) {
        StringBuilder sb;
        String sdkVersion;
        SdkInfo sdkInfo = this.juspayServices.getSdkInfo();
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf <= 0 || iLastIndexOf >= str.length() - 1) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            sb.append(sdkInfo.getSdkName());
            sb.append("_");
            sdkVersion = sdkInfo.getSdkVersion();
        } else {
            String strSubstring = str.substring(0, iLastIndexOf);
            sdkVersion = str.substring(iLastIndexOf);
            sb = new StringBuilder();
            sb.append(strSubstring);
            sb.append("_");
            sb.append(sdkInfo.getSdkName());
            sb.append("_");
            sb.append(sdkInfo.getSdkVersion());
        }
        sb.append(sdkVersion);
        return sb.toString();
    }

    public void clearCache() {
        this.fileCache.clear();
        this.fileCacheWhiteList.clear();
    }

    public byte[] decryptGunzipAssetFile(Context context, String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        byte[] assetFileAsByte = new byte[0];
        try {
            assetFileAsByte = getAssetFileAsByte(context, str);
        } catch (Exception e2) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception in reading " + str + " from assets", e2);
        }
        return EncryptionHelper.decryptThenGunzip(assetFileAsByte, context.getResources().getString(R.string.juspay_encryption_version));
    }

    public byte[] decryptGunzipInternalStorage(Context context, String str) throws FileNotFoundException {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            byte[] internalStorageFileAsByte = getInternalStorageFileAsByte(context, str);
            this.juspayServices.sdkDebug(LOG_TAG, "Read Encrypted file from internalStorage - " + str + " with encrypted hash - " + EncryptionHelper.md5(internalStorageFileAsByte));
            return EncryptionHelper.decryptThenGunzip(internalStorageFileAsByte, context.getResources().getString(R.string.juspay_encryption_version));
        } catch (FileNotFoundException e2) {
            this.juspayServices.sdkDebug(LOG_TAG, "No File to decrypt in internal storage: " + str);
            throw e2;
        } catch (Exception e3) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception in reading " + str + " from internal storage", e3);
            return null;
        }
    }

    public boolean deleteFileFromInternalStorage(Context context, String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        RemoteAssetService remoteAssetService = this.juspayServices.getRemoteAssetService();
        File fileFromInternalStorage = getFileFromInternalStorage(context, str);
        if (!fileFromInternalStorage.exists()) {
            JuspayLogger.e(LOG_TAG, str + " not found");
            return false;
        }
        this.juspayServices.sdkDebug(LOG_TAG, "Deleting " + str + " from internal storage");
        JuspayLogger.e(LOG_TAG, "FILE CORRUPTED. DISABLING SDK");
        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.WARNING, Labels.System.FILE_PROVIDER_SERVICE, "file_corrupted", str);
        try {
            remoteAssetService.resetMetadata(str.replace(".zip", ".jsa"));
        } catch (Exception e2) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Error while resetting etag", e2);
        }
        return fileFromInternalStorage.delete();
    }

    public byte[] getAssetFileAsByte(Context context, String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                InputStream inputStreamOpen = context.getResources().getAssets().open("juspay/" + str);
                try {
                    readFromInputStream(byteArrayOutputStream, inputStreamOpen);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } catch (FileNotFoundException e2) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Could not read " + str, e2);
            throw new RuntimeException(e2);
        } catch (IOException e3) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Could not read " + str, e3);
            deleteFileFromInternalStorage(context, str);
            throw new RuntimeException(e3);
        } catch (Exception e4) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception: Could not read " + str, e4);
            deleteFileFromInternalStorage(context, str);
            return new byte[0];
        }
    }

    public byte[] getInternalStorageFileAsByte(Context context, String str) throws FileNotFoundException {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        RemoteAssetService remoteAssetService = this.juspayServices.getRemoteAssetService();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                FileInputStream fileInputStream = new FileInputStream(getFileFromInternalStorage(context, str));
                try {
                    readFromInputStream(byteArrayOutputStream, fileInputStream);
                    fileInputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } catch (FileNotFoundException e2) {
            this.juspayServices.sdkDebug(LOG_TAG, "File not found " + str);
            try {
                remoteAssetService.resetMetadata(str.replace(".zip", ".jsa"));
            } catch (JSONException unused) {
                sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Couldn't reset " + str, e2);
            }
            throw e2;
        } catch (IOException e3) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Could not read " + str, e3);
            deleteFileFromInternalStorage(context, str);
            throw new RuntimeException(e3);
        } catch (Exception e4) {
            sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.FILE_PROVIDER_SERVICE, "Exception: Could not read " + str, e4);
            deleteFileFromInternalStorage(context, str);
            throw new RuntimeException(e4);
        }
    }

    public boolean isFilePresent(Context context, String str) {
        boolean z = true;
        if (this.shouldCheckInternalAssets && new File(context.getDir("juspay", 0), appendSdkNameAndVersion(str)).exists()) {
            return true;
        }
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open("juspay/" + str);
            if (inputStreamOpen == null) {
                z = false;
            }
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return z;
        } catch (IOException unused) {
            return false;
        }
    }

    public boolean isShouldCheckInternalAssets() {
        return this.shouldCheckInternalAssets;
    }

    public String readFromCache(String str) {
        if (!isFileCached(str)) {
            return null;
        }
        String str2 = this.fileCache.get(str);
        this.juspayServices.sdkDebug(LOG_TAG, "Returning cached value of the file: " + str);
        this.juspayServices.sdkDebug(LOG_TAG, "Cached: " + str2);
        return str2;
    }

    public String readFromFile(Context context, String str) {
        return readFromFile(context, str, true, maxSecondsToLoad);
    }

    public String readFromFile(Context context, String str, int i) {
        return readFromFile(context, str, true, i);
    }

    public String readFromFile(Context context, String str, boolean z) {
        return readFromFile(context, str, z, maxSecondsToLoad);
    }

    public String readFromFile(Context context, String str, boolean z, int i) {
        String fromCache = z ? readFromCache(str) : null;
        if (fromCache == null && this.shouldCheckInternalAssets) {
            fromCache = readFromInternalStorage(context, str, i);
        }
        if (fromCache == null) {
            fromCache = readFromAssets(context, str);
        }
        if (this.fileCacheWhiteList.contains(str) && fromCache != null) {
            cacheFile(str, fromCache);
        }
        return fromCache == null ? "" : fromCache;
    }

    public void setShouldCheckInternalAssets(boolean z) {
        this.shouldCheckInternalAssets = z;
    }

    public boolean updateCertificate(Context context, String str, byte[] bArr) {
        return writeToFile(context, str, bArr, true);
    }

    public boolean updateFile(Context context, String str, byte[] bArr) {
        return writeToFile(context, str, bArr, false);
    }
}
