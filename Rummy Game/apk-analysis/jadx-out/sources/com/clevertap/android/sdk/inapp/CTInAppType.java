package com.clevertap.android.sdk.inapp;

/* JADX INFO: loaded from: classes.dex */
public enum CTInAppType {
    CTInAppTypeHTML("html"),
    CTInAppTypeCoverHTML("coverHtml"),
    CTInAppTypeInterstitialHTML("interstitialHtml"),
    CTInAppTypeHeaderHTML("headerHtml"),
    CTInAppTypeFooterHTML("footerHtml"),
    CTInAppTypeHalfInterstitialHTML("halfInterstitialHtml"),
    CTInAppTypeCover("cover"),
    CTInAppTypeInterstitial("interstitial"),
    CTInAppTypeHalfInterstitial("half-interstitial"),
    CTInAppTypeHeader("header-template"),
    CTInAppTypeFooter("footer-template"),
    CTInAppTypeAlert("alert-template"),
    CTInAppTypeCoverImageOnly("cover-image"),
    CTInAppTypeInterstitialImageOnly("interstitial-image"),
    CTInAppTypeHalfInterstitialImageOnly("half-interstitial-image");

    private final String inAppType;

    CTInAppType(String str) {
        this.inAppType = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    static CTInAppType fromString(String str) {
        switch (str) {
            case "html":
                return CTInAppTypeHTML;
            case "coverHtml":
                return CTInAppTypeCoverHTML;
            case "interstitialHtml":
                return CTInAppTypeInterstitialHTML;
            case "headerHtml":
                return CTInAppTypeHeaderHTML;
            case "footerHtml":
                return CTInAppTypeFooterHTML;
            case "halfInterstitialHtml":
                return CTInAppTypeHalfInterstitialHTML;
            case "half-interstitial":
                return CTInAppTypeHalfInterstitial;
            case "interstitial":
                return CTInAppTypeInterstitial;
            case "cover":
                return CTInAppTypeCover;
            case "header-template":
                return CTInAppTypeHeader;
            case "footer-template":
                return CTInAppTypeFooter;
            case "alert-template":
                return CTInAppTypeAlert;
            case "cover-image":
                return CTInAppTypeCoverImageOnly;
            case "interstitial-image":
                return CTInAppTypeInterstitialImageOnly;
            case "half-interstitial-image":
                return CTInAppTypeHalfInterstitialImageOnly;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.inAppType;
    }
}
