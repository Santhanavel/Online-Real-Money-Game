package com.facebook.drawee.backends.pipeline.i;

import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: ImageOriginUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    public static int a(String str) {
        switch (str) {
            case "BitmapMemoryCacheGetProducer":
            case "BitmapMemoryCacheProducer":
            case "PostprocessedBitmapMemoryCacheProducer":
                return 5;
            case "EncodedMemoryCacheProducer":
                return 4;
            case "DiskCacheProducer":
            case "PartialDiskCacheProducer":
                return 3;
            case "NetworkFetchProducer":
                return 2;
            case "DataFetchProducer":
            case "LocalAssetFetchProducer":
            case "LocalContentUriFetchProducer":
            case "LocalContentUriThumbnailFetchProducer":
            case "LocalFileFetchProducer":
            case "LocalResourceFetchProducer":
            case "VideoThumbnailProducer":
            case "QualifiedResourceFetchProducer":
                return 7;
            default:
                return 1;
        }
    }

    public static String b(int i) {
        switch (i) {
            case 2:
                return PaymentConstants.SubCategory.ApiCall.NETWORK;
            case 3:
                return "disk";
            case 4:
                return "memory_encoded";
            case 5:
                return "memory_bitmap";
            case 6:
                return "memory_bitmap_shortcut";
            case 7:
                return "local";
            default:
                return "unknown";
        }
    }
}
