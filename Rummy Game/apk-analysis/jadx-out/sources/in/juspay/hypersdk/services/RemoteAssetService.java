package in.juspay.hypersdk.services;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Base64;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.data.SessionInfo;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.utils.network.NetUtils;
import in.juspay.mystique.DynamicUI;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteAssetService {
    private static final String LOG_TAG = "RemoteAssetService";
    private Object assetMetaDataLock = new Object();
    private JSONObject assetMetadata;
    private JuspayServices juspayServices;
    private final String sdkName;

    private static class AssetDownloadTask extends AsyncTask<Void, Void, Boolean> {
        private String callback;
        private Context context;
        private String fileName;
        private String location;
        private RemoteAssetService remoteAssetService;
        private long ttlInMilliSeconds;

        AssetDownloadTask(Context context, String str, String str2, String str3, long j, RemoteAssetService remoteAssetService) {
            this.location = str;
            this.fileName = str2;
            this.callback = str3;
            this.ttlInMilliSeconds = j;
            this.remoteAssetService = remoteAssetService;
            this.context = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Void... voidArr) {
            if (this.context != null) {
                try {
                    if (!this.location.contains("certificates")) {
                        return Boolean.valueOf(this.remoteAssetService.getContent(this.context, this.location, this.fileName, this.ttlInMilliSeconds));
                    }
                    this.remoteAssetService.updateCertificates(this.context, this.location, this.ttlInMilliSeconds);
                } catch (Exception e2) {
                    this.remoteAssetService.juspayServices.getSdkTracker().trackAndLogException(RemoteAssetService.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.REMOTE_ASSET_SERVICE, "Could not renew file " + this.location + ": " + e2.getMessage(), e2);
                }
            }
            return Boolean.FALSE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            String str = this.callback;
            if (str != null) {
                String str2 = String.format("window.callUICallback('%s', '%b', '%s', '%s');", str, bool, this.location, this.remoteAssetService.juspayServices.getFileProviderService().appendSdkNameAndVersion(this.fileName));
                this.remoteAssetService.juspayServices.sdkDebug(RemoteAssetService.LOG_TAG, str2);
                DynamicUI dynamicUI = this.remoteAssetService.juspayServices.getDynamicUI();
                if (dynamicUI != null) {
                    dynamicUI.addJsToWebView(str2);
                }
            }
        }
    }

    public RemoteAssetService(JuspayServices juspayServices) {
        this.juspayServices = juspayServices;
        this.sdkName = juspayServices.getSdkInfo().getSdkName();
    }

    private String decideAndUpdateInternalStorage(Context context, byte[] bArr, String str, String str2) {
        boolean zUpdateFile;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        String strMd5 = EncryptionHelper.md5(bArr);
        if (strMd5 == null) {
            strMd5 = "";
        }
        String str3 = strMd5;
        this.juspayServices.sdkDebug(LOG_TAG, "hashInDisk: " + str);
        this.juspayServices.sdkDebug(LOG_TAG, "newHash: " + str3);
        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_update_hash", "Hash of used file '" + str2 + "' is now " + str3);
        if (str == null || !str.equals(str3)) {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_compare_hash", "Remote hash differs from disk hash. Updating asset '" + str2 + "'");
            zUpdateFile = fileProviderService.updateFile(context, str2, bArr);
        } else {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_compare_hash", "Remote hash is same as disk hash. Not updating asset '" + str2 + "'");
            zUpdateFile = false;
        }
        if (zUpdateFile) {
            return str3;
        }
        return null;
    }

    private byte[] download(String str, String str2) {
        HashMap map = new HashMap();
        map.put("ts", String.valueOf(System.currentTimeMillis()));
        map.put("If-None-Match", str);
        map.put("Accept-Encoding", "gzip");
        this.juspayServices.sdkDebug(LOG_TAG, "START fetching content from: " + str2);
        try {
            return new NetUtils(0, 0, false).fetchIfModified(str2, map);
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.REMOTE_ASSET_SERVICE, "Error While Downloading File", e2);
            return null;
        }
    }

    private long getAssetTtl() {
        return Long.parseLong(KeyValueStore.read(this.juspayServices.getContext(), this.sdkName, "REMOTE_ASSET_TTL_MILLISECONDS", String.valueOf(3600000L)));
    }

    private boolean getContent(Context context, String str, long j) {
        return getContent(context, str, null, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getContent(Context context, String str, String str2, long j) throws JSONException, IOException {
        String strMd5;
        boolean z;
        SessionInfo sessionInfo = this.juspayServices.getSessionInfo();
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        String strReplace = !sessionInfo.isVerifyAssetsEnabled() ? str.replace(".zip", ".jsa") : str;
        String strSubstring = str2 == null ? strReplace.substring(strReplace.lastIndexOf("/") + 1) : str2;
        String strReplace2 = strSubstring.replace(".zip", ".jsa");
        JSONObject metadata = getMetadata(strReplace2);
        String strMd6 = "";
        if (metadata.getString("lastChecked") != null) {
            strMd5 = metadata.getString(PaymentConstants.ATTR_HASH_IN_DISK);
            strMd6 = metadata.getString("zipHashInDisk");
        } else if (strSubstring.contains(".zip")) {
            strMd5 = "";
        } else {
            FileInputStream fileInputStream = new FileInputStream(fileProviderService.readFromFile(context, strSubstring, false));
            try {
                strMd5 = EncryptionHelper.md5(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        }
        byte[] bArrDownload = download(strMd6, strReplace);
        if (bArrDownload != null) {
            strMd6 = EncryptionHelper.md5(bArrDownload);
            z = true;
        } else {
            z = false;
        }
        byte[] bArrUnZipAndVerify = unZipAndVerify(context, bArrDownload, strSubstring);
        if (bArrUnZipAndVerify == null) {
            if (!z) {
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_etag_match", "ETAG matches for '" + strSubstring + "'. Not downloading from " + strReplace);
                return false;
            }
            bArrUnZipAndVerify = EncryptionHelper.v1Encrypt(fileProviderService.readFromFile(context, strReplace2, false).getBytes());
        }
        if (bArrUnZipAndVerify != null) {
            this.juspayServices.sdkDebug(LOG_TAG, "DONE fetching content from: " + strReplace);
            this.juspayServices.sdkDebug(LOG_TAG, "Text: " + new String(bArrUnZipAndVerify));
        }
        String strDecideAndUpdateInternalStorage = decideAndUpdateInternalStorage(context, bArrUnZipAndVerify, strMd5, strReplace2);
        if (strDecideAndUpdateInternalStorage != null) {
            metadata.put("lastChecked", System.currentTimeMillis());
            metadata.put(PaymentConstants.ATTR_HASH_IN_DISK, strDecideAndUpdateInternalStorage);
            metadata.put("zipHashInDisk", strMd6);
            setMetadata(strReplace2, metadata);
        }
        return true;
    }

    private synchronized void setMetadata(String str, JSONObject jSONObject) {
        if (this.assetMetadata == null) {
            getMetadata(str);
        }
        this.assetMetadata.put(str, jSONObject);
        KeyValueStore.write(this.juspayServices.getContext(), this.sdkName, "asset_metadata.json", this.assetMetadata.toString());
    }

    private byte[] unZipAndVerify(Context context, byte[] bArr, String str) {
        Throwable th;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        if (bArr == null || !str.contains(".zip")) {
            return bArr;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(byteArrayInputStream);
                byte[] bArrDecode = null;
                byte[] byteArray = null;
                while (true) {
                    try {
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                try {
                                    break;
                                } catch (ClassNotFoundException e2) {
                                    th = e2;
                                    str2 = LOG_TAG;
                                    str3 = PaymentConstants.LogCategory.ACTION;
                                    str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                                    str5 = Labels.System.REMOTE_ASSET_SERVICE;
                                    str6 = "Exception while Reading Public Key";
                                    sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (InvalidKeyException e3) {
                                    th = e3;
                                    str2 = LOG_TAG;
                                    str3 = PaymentConstants.LogCategory.ACTION;
                                    str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                                    str5 = Labels.System.REMOTE_ASSET_SERVICE;
                                    str6 = "Key Used was Invalid";
                                    sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (NoSuchAlgorithmException e4) {
                                    th = e4;
                                    str2 = LOG_TAG;
                                    str3 = PaymentConstants.LogCategory.ACTION;
                                    str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                                    str5 = Labels.System.REMOTE_ASSET_SERVICE;
                                    str6 = "DSA Algorithm not found";
                                    sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                } catch (SignatureException e5) {
                                    th = e5;
                                    str2 = LOG_TAG;
                                    str3 = PaymentConstants.LogCategory.ACTION;
                                    str4 = PaymentConstants.SubCategory.Action.SYSTEM;
                                    str5 = Labels.System.REMOTE_ASSET_SERVICE;
                                    str6 = "Exception while matching Signature for file";
                                    sdkTracker.trackAndLogException(str2, str3, str4, str5, str6, th);
                                    zipInputStream.close();
                                    byteArrayInputStream.close();
                                    return null;
                                }
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int i = zipInputStream.read(bArr2);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i);
                            }
                            zipInputStream.closeEntry();
                            byteArrayOutputStream.close();
                            if (nextEntry.getName().contains(PaymentConstants.SIGNATURE)) {
                                bArrDecode = Base64.decode(byteArrayOutputStream.toByteArray(), 2);
                            } else if (nextEntry.getName().contains(".jsa") || (str.contains("certificate") && nextEntry.getName().contains(".zip"))) {
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Exception e6) {
                            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.REMOTE_ASSET_SERVICE, "Exception while verifying Signature", e6);
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            try {
                                zipInputStream.close();
                            } catch (Throwable th4) {
                                th2.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(fileProviderService.getAssetFileAsByte(context, "remoteAssetPublicKey")));
                try {
                    PublicKey publicKey = (PublicKey) objectInputStream.readObject();
                    Signature signature = Signature.getInstance("DSA");
                    signature.initVerify(publicKey);
                    signature.update(byteArray);
                    if (signature.verify(bArrDecode)) {
                        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "signature_verified", str);
                        objectInputStream.close();
                        zipInputStream.close();
                        byteArrayInputStream.close();
                        return byteArray;
                    }
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "signature_not_verified", str);
                    objectInputStream.close();
                    zipInputStream.close();
                    byteArrayInputStream.close();
                    return null;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        try {
                            objectInputStream.close();
                        } catch (Throwable th7) {
                            th5.addSuppressed(th7);
                        }
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th10) {
                        th8.addSuppressed(th10);
                    }
                    throw th9;
                }
            }
        } catch (IOException e7) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.REMOTE_ASSET_SERVICE, "IOException while verifying Signature", e7);
            return null;
        }
    }

    private String unzipAndUpdateInternalStorage(Context context, byte[] bArr) throws IOException {
        FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
        String strMd5 = EncryptionHelper.md5(bArr);
        if (strMd5 == null) {
            strMd5 = "";
        }
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return strMd5;
                }
                String name = nextEntry.getName();
                if (!nextEntry.isDirectory()) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i = zipInputStream.read();
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(i);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    }
                    fileProviderService.updateCertificate(context, name, byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        zipInputStream.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCertificates(Context context, String str, long j) throws JSONException, IOException {
        String string;
        String string2;
        String strMd5;
        boolean z;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        JSONObject metadata = getMetadata(str);
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        if (metadata.getString("lastChecked") != null) {
            string = metadata.getString(PaymentConstants.ATTR_HASH_IN_DISK);
            string2 = metadata.getString("zipHashInDisk");
        } else {
            string = "";
            string2 = string;
        }
        byte[] bArrDownload = download(string2, str);
        if (bArrDownload != null) {
            strMd5 = EncryptionHelper.md5(bArrDownload);
            z = true;
        } else {
            strMd5 = string2;
            z = false;
        }
        byte[] bArrUnZipAndVerify = unZipAndVerify(context, bArrDownload, strSubstring);
        this.juspayServices.sdkDebug(LOG_TAG, "DONE fetching content from: " + str);
        JuspayServices juspayServices = this.juspayServices;
        StringBuilder sb = new StringBuilder();
        String str2 = strMd5;
        sb.append("hashInDisk: ");
        sb.append(string);
        juspayServices.sdkDebug(LOG_TAG, sb.toString());
        this.juspayServices.sdkDebug(LOG_TAG, "newHash: ");
        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_update_hash", "Hash of used file '" + strSubstring + "' is now ");
        if (bArrUnZipAndVerify != null) {
            String strUnzipAndUpdateInternalStorage = unzipAndUpdateInternalStorage(context, bArrUnZipAndVerify);
            metadata.put("lastChecked", System.currentTimeMillis());
            metadata.put(PaymentConstants.ATTR_HASH_IN_DISK, strUnzipAndUpdateInternalStorage);
            metadata.put("zipHashInDisk", str2);
            setMetadata(str, metadata);
            return;
        }
        if (z) {
            return;
        }
        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.REMOTE_ASSET_SERVICE, "remote_asset_service_etag_match", "ETAG matches for '" + strSubstring + "'. Not downloading from " + str);
    }

    public boolean getContent(Context context, String str) {
        return getContent(context, str, getAssetTtl());
    }

    public synchronized JSONObject getMetadata(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            this.assetMetadata = new JSONObject(KeyValueStore.read(this.juspayServices.getContext(), this.sdkName, "asset_metadata.json", "{}"));
            this.juspayServices.sdkDebug(LOG_TAG, "assetMetadata: " + this.assetMetadata);
            if (!this.assetMetadata.has(str)) {
                this.assetMetadata.put(str, new JSONObject());
                ((JSONObject) this.assetMetadata.get(str)).put("lastChecked", 0);
                ((JSONObject) this.assetMetadata.get(str)).put(PaymentConstants.ATTR_HASH_IN_DISK, "");
                ((JSONObject) this.assetMetadata.get(str)).put("zipHashInDisk", "");
            }
        } catch (JSONException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.REMOTE_ASSET_SERVICE, "Exception trying to read from KeyStore: asset_metadata.json", e2);
            throw new RuntimeException("Unexpected internal error.", e2);
        }
        return (JSONObject) this.assetMetadata.get(str);
    }

    public void renewFile(Context context, String str, String str2) {
        renewFile(context, str, str2, getAssetTtl(), null);
    }

    public void renewFile(Context context, String str, String str2, long j, String str3) {
        this.juspayServices.sdkDebug(LOG_TAG, "Looking to renew file: " + str);
        new AssetDownloadTask(context, str, str3, str2, j, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void renewFile(Context context, String str, String str2, String str3) {
        renewFile(context, str, str2, getAssetTtl(), str3);
    }

    public synchronized void resetMetadata(String str) {
        if (this.assetMetadata == null) {
            getMetadata(str);
        }
        this.assetMetadata.remove(str);
        KeyValueStore.write(this.juspayServices.getContext(), this.sdkName, "asset_metadata.json", this.assetMetadata.toString());
    }
}
