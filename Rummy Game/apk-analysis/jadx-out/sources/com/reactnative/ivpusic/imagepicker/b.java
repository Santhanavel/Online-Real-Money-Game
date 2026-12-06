package com.reactnative.ivpusic.imagepicker;

import android.media.ExifInterface;
import android.os.Build;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: ExifExtractor.java */
/* JADX INFO: loaded from: classes2.dex */
class b {
    static WritableMap a(String str) throws IOException {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        List<String> listB = b();
        if (Build.VERSION.SDK_INT >= 23) {
            listB.addAll(c());
        }
        ExifInterface exifInterface = new ExifInterface(str);
        try {
            c cVar = new c(exifInterface);
            if (cVar.b() != null && cVar.c() != null) {
                writableNativeMap.putDouble("Latitude", cVar.b().floatValue());
                writableNativeMap.putDouble("Longitude", cVar.c().floatValue());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        for (String str2 : listB) {
            writableNativeMap.putString(str2, exifInterface.getAttribute(str2));
        }
        return writableNativeMap;
    }

    private static List<String> b() {
        return new ArrayList(Arrays.asList("FNumber", "DateTime", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "ImageLength", "ImageWidth", "ISOSpeedRatings", "Make", "Model", "Orientation", "WhiteBalance"));
    }

    private static List<String> c() {
        return new ArrayList(Arrays.asList("DateTimeDigitized", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal"));
    }
}
