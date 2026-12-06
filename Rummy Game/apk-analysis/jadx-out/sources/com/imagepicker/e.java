package com.imagepicker;

import android.app.Activity;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static String a = "rn_image_picker_lib_temp_";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f5018b = "camera_unavailable";
    public static String c = "permission";
    public static String d = "others";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f5019e = "photo";
    public static String f = "video";
    public static String g = "This library does not require Manifest.permission.CAMERA, if you add this permission in manifest then you have to obtain the same.";

    static boolean A(Uri uri, Context context) {
        return x("video/", uri, context);
    }

    public static Uri B(Uri uri, Context context, d dVar) throws Throwable {
        try {
            int[] iArrN = n(uri, context);
            if (!F(iArrN[0], iArrN[1], dVar)) {
                return uri;
            }
            int[] iArrM = m(iArrN[0], iArrN[1], dVar);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            String strQ = q(uri);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream), iArrM[0], iArrM[1], true);
            String strR = r(uri, context);
            File fileC = c(context, l(strQ));
            bitmapCreateScaledBitmap.compress(h(strQ), dVar.f5017e, context.getContentResolver().openOutputStream(Uri.fromFile(fileC)));
            E(fileC, strR, context);
            e(uri);
            return Uri.fromFile(fileC);
        } catch (Exception e2) {
            e2.printStackTrace();
            return uri;
        }
    }

    public static void C(Uri uri, Context context, String str) {
        Uri uriInsert;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        if (str.equals("video")) {
            contentValues.put("_display_name", UUID.randomUUID().toString());
            contentValues.put("mime_type", contentResolver.getType(uri));
            uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        } else {
            contentValues.put("_display_name", UUID.randomUUID().toString());
            contentValues.put("mime_type", contentResolver.getType(uri));
            uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
        b(uri, uriInsert, contentResolver);
    }

    public static void D(Intent intent) {
        if (Build.VERSION.SDK_INT < 22) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            return;
        }
        intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
        if (Build.VERSION.SDK_INT >= 26) {
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
    }

    static void E(File file, String str, Context context) throws Throwable {
        if (str.equals(String.valueOf(1)) || str.equals(String.valueOf(0))) {
            return;
        }
        u.d.a.a aVar = new u.d.a.a(file);
        aVar.a0("Orientation", str);
        aVar.W();
    }

    static boolean F(int i, int i2, d dVar) {
        if ((dVar.f == 0 || dVar.g == 0) && dVar.f5017e == 100) {
            return false;
        }
        return dVar.f < i || dVar.g < i2 || dVar.f5017e != 100;
    }

    static List<Uri> a(Intent intent) {
        if (intent.getClipData() == null) {
            return Collections.singletonList(intent.getData());
        }
        ClipData clipData = intent.getClipData();
        ArrayList arrayList = new ArrayList(clipData.getItemCount());
        for (int i = 0; i < clipData.getItemCount(); i++) {
            arrayList.add(clipData.getItemAt(i).getUri());
        }
        return arrayList;
    }

    public static void b(Uri uri, Uri uri2, ContentResolver contentResolver) {
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri2);
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStreamOpenInputStream.read(bArr);
                if (i == -1) {
                    return;
                } else {
                    outputStreamOpenOutputStream.write(bArr, 0, i);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static File c(Context context, String str) {
        try {
            File file = new File(context.getCacheDir(), a + UUID.randomUUID() + "." + str);
            file.createNewFile();
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Uri d(File file, Context context) {
        return FileProvider.e(context, context.getApplicationContext().getPackageName() + ".imagepickerprovider", file);
    }

    static void e(Uri uri) {
        new File(uri.getPath()).delete();
    }

    public static Uri f(Uri uri, Context context) {
        if (uri == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriFromFile = Uri.fromFile(c(context, l(contentResolver.getType(uri))));
        b(uri, uriFromFile, contentResolver);
        return uriFromFile;
    }

    static String g(Uri uri, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            byte[] bArr = new byte[8192];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    static Bitmap.CompressFormat h(String str) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1487394660) {
            if (iHashCode == -879258763 && str.equals("image/png")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("image/jpeg")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 != 0) {
            return b2 != 1 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    static ReadableMap i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("didCancel", true);
        return writableMapCreateMap;
    }

    static ReadableMap j(String str, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("errorCode", str);
        if (str2 != null) {
            writableMapCreateMap.putString("errorMessage", str2);
        }
        return writableMapCreateMap;
    }

    static double k(Uri uri, Context context) {
        try {
            return context.getContentResolver().openFileDescriptor(uri, "r").getStatSize();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    static String l(String str) {
        if (str == null) {
            return "jpg";
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -1487394660) {
            if (iHashCode != -879267568) {
                if (iHashCode == -879258763 && str.equals("image/png")) {
                    b2 = 1;
                }
            } else if (str.equals("image/gif")) {
                b2 = 2;
            }
        } else if (str.equals("image/jpeg")) {
            b2 = 0;
        }
        if (b2 != 1) {
            return b2 != 2 ? "jpg" : "gif";
        }
        return "png";
    }

    static int[] m(int i, int i2, d dVar) {
        int i3 = dVar.f;
        if (i3 == 0 || dVar.g == 0) {
            return new int[]{i, i2};
        }
        if (i3 < i) {
            i2 = (int) ((i3 / i) * i2);
            i = i3;
        }
        int i4 = dVar.g;
        if (i4 < i2) {
            i = (int) ((i4 / i2) * i);
            i2 = i4;
        }
        return new int[]{i, i2};
    }

    public static int[] n(Uri uri, Context context) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            return new int[]{options.outWidth, options.outHeight};
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return new int[]{0, 0};
        }
    }

    static ReadableMap o(Uri uri, d dVar, Context context) {
        String lastPathSegment = uri.getLastPathSegment();
        a aVar = new a(uri, context);
        int[] iArrN = n(uri, context);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", uri.toString());
        writableMapCreateMap.putDouble("fileSize", k(uri, context));
        writableMapCreateMap.putString("fileName", lastPathSegment);
        writableMapCreateMap.putString("type", q(uri));
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, iArrN[0]);
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, iArrN[1]);
        writableMapCreateMap.putString("type", p(uri, context));
        if (dVar.f5016b.booleanValue()) {
            writableMapCreateMap.putString("base64", g(uri, context));
        }
        if (dVar.c.booleanValue()) {
            writableMapCreateMap.putString(PaymentConstants.TIMESTAMP, aVar.b());
            writableMapCreateMap.putString("id", lastPathSegment);
        }
        return writableMapCreateMap;
    }

    static String p(Uri uri, Context context) {
        return uri.getScheme().equals("file") ? q(uri) : context.getContentResolver().getType(uri);
    }

    static String q(Uri uri) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()));
    }

    static String r(Uri uri, Context context) throws IOException {
        return new u.d.a.a(context.getContentResolver().openInputStream(uri)).j("Orientation");
    }

    static ReadableMap s(List<Uri> list, d dVar, Context context) throws RuntimeException {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i = 0; i < list.size(); i++) {
            Uri uriF = list.get(i);
            if (y(uriF, context)) {
                if (uriF.getScheme().contains("content")) {
                    uriF = f(uriF, context);
                }
                writableArrayCreateArray.pushMap(o(B(uriF, context, dVar), dVar, context));
            } else {
                if (!A(uriF, context)) {
                    throw new RuntimeException("Unsupported file type");
                }
                writableArrayCreateArray.pushMap(t(uriF, dVar, context));
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putArray("assets", writableArrayCreateArray);
        return writableMapCreateMap;
    }

    static ReadableMap t(Uri uri, d dVar, Context context) {
        String lastPathSegment = uri.getLastPathSegment();
        WritableMap writableMapCreateMap = Arguments.createMap();
        f fVar = new f(uri, context);
        writableMapCreateMap.putString("uri", uri.toString());
        writableMapCreateMap.putDouble("fileSize", k(uri, context));
        writableMapCreateMap.putInt("duration", fVar.e());
        writableMapCreateMap.putInt("bitrate", fVar.c());
        writableMapCreateMap.putString("fileName", lastPathSegment);
        writableMapCreateMap.putString("type", p(uri, context));
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, fVar.g());
        writableMapCreateMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, fVar.f());
        if (dVar.c.booleanValue()) {
            writableMapCreateMap.putString(PaymentConstants.TIMESTAMP, fVar.d());
            writableMapCreateMap.putString("id", lastPathSegment);
        }
        return writableMapCreateMap;
    }

    static boolean u(Activity activity) {
        return androidx.core.content.b.a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static boolean v(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera") || context.getPackageManager().hasSystemFeature("android.hardware.camera.any");
    }

    public static boolean w(Context context, Activity activity) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            return strArr == null || !Arrays.asList(strArr).contains("android.permission.CAMERA") || androidx.core.content.b.a(activity, "android.permission.CAMERA") == 0;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return true;
        }
    }

    static boolean x(String str, Uri uri, Context context) {
        String strP = p(uri, context);
        if (strP != null) {
            return strP.contains(str);
        }
        return false;
    }

    static boolean y(Uri uri, Context context) {
        return x("image/", uri, context);
    }

    static boolean z(int i) {
        switch (i) {
            case ImagePickerModule.REQUEST_LAUNCH_IMAGE_CAPTURE /* 13001 */:
            case ImagePickerModule.REQUEST_LAUNCH_VIDEO_CAPTURE /* 13002 */:
            case ImagePickerModule.REQUEST_LAUNCH_LIBRARY /* 13003 */:
                return true;
            default:
                return false;
        }
    }
}
