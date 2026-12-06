package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.q1;

/* JADX INFO: loaded from: classes.dex */
public class AuthError extends Exception implements Parcelable, IInterface {
    private final ERROR_TYPE a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2152b = AuthError.class.getName();
    public static final Parcelable.Creator<AuthError> CREATOR = new a();

    public enum ERROR_CATEGORY {
        ACTION,
        BAD_REQUEST,
        NETWORK,
        INTERNAL,
        UNKNOWN
    }

    public enum ERROR_TYPE {
        ERROR_INVALID_TOKEN(ERROR_CATEGORY.ACTION, 1),
        ERROR_INVALID_GRANT(ERROR_CATEGORY.ACTION, 2),
        ERROR_INVALID_CLIENT(ERROR_CATEGORY.ACTION, 3),
        ERROR_INVALID_SCOPE(ERROR_CATEGORY.ACTION, 4),
        ERROR_UNAUTHORIZED_CLIENT(ERROR_CATEGORY.ACTION, 5),
        ERROR_WEBVIEW_SSL(ERROR_CATEGORY.ACTION, 6),
        ERROR_ACCESS_DENIED(ERROR_CATEGORY.ACTION, 7),
        ERROR_COM(ERROR_CATEGORY.NETWORK, 8),
        ERROR_IO(ERROR_CATEGORY.NETWORK, 9),
        ERROR_BAD_PARAM(ERROR_CATEGORY.INTERNAL, 10),
        ERROR_JSON(ERROR_CATEGORY.INTERNAL, 11),
        ERROR_PARSE(ERROR_CATEGORY.INTERNAL, 12),
        ERROR_SERVER_REPSONSE(ERROR_CATEGORY.INTERNAL, 13),
        ERROR_DATA_STORAGE(ERROR_CATEGORY.INTERNAL, 14),
        ERROR_THREAD(ERROR_CATEGORY.INTERNAL, 15),
        ERROR_DCP_DMS(ERROR_CATEGORY.ACTION, 16),
        ERROR_FORCE_UPDATE(ERROR_CATEGORY.ACTION, 17),
        ERROR_REVOKE_AUTH(ERROR_CATEGORY.INTERNAL, 18),
        ERROR_AUTH_DIALOG(ERROR_CATEGORY.INTERNAL, 19),
        ERROR_BAD_API_PARAM(ERROR_CATEGORY.BAD_REQUEST, 20),
        ERROR_INIT(ERROR_CATEGORY.BAD_REQUEST, 21),
        ERROR_RESOURCES(ERROR_CATEGORY.BAD_REQUEST, 22),
        ERROR_DIRECTED_ID_NOT_FOUND(ERROR_CATEGORY.BAD_REQUEST, 23),
        ERROR_INVALID_API(ERROR_CATEGORY.BAD_REQUEST, 24),
        ERROR_SECURITY(ERROR_CATEGORY.BAD_REQUEST, 25),
        ERROR_UNKNOWN(ERROR_CATEGORY.UNKNOWN, 26),
        ERROR_REGISTRATION(ERROR_CATEGORY.ACTION, 27),
        ERROR_MISSING_CODE_CHALLENGE(ERROR_CATEGORY.BAD_REQUEST, 28),
        ERROR_MISSING_TOKEN_FOR_REQUIRED_SCOPES(ERROR_CATEGORY.BAD_REQUEST, 29);

        private static int a = 27;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final ERROR_CATEGORY f24a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2153b;

        ERROR_TYPE(ERROR_CATEGORY error_category, int i) {
            this.f24a = error_category;
            this.f2153b = i;
        }

        public static ERROR_TYPE fromValue(int i) {
            for (ERROR_TYPE error_type : values()) {
                if (error_type.value() == i) {
                    return error_type;
                }
            }
            return ERROR_UNKNOWN;
        }

        public ERROR_CATEGORY getCategory() {
            return this.f24a;
        }

        public int value() {
            return this.f2153b;
        }
    }

    static class a implements Parcelable.Creator<AuthError> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthError createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            Throwable th = (Throwable) parcel.readValue(Throwable.class.getClassLoader());
            ERROR_TYPE error_typeFromValue = (ERROR_TYPE) parcel.readSerializable();
            if (error_typeFromValue == ERROR_TYPE.ERROR_UNKNOWN) {
                error_typeFromValue = ERROR_TYPE.fromValue(parcel.readInt());
            }
            return new AuthError(string, th, error_typeFromValue);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthError[] newArray(int i) {
            return new AuthError[i];
        }
    }

    public AuthError(String str, ERROR_TYPE error_type) {
        super(str);
        this.a = error_type;
    }

    public AuthError(String str, Throwable th, ERROR_TYPE error_type) {
        super(str, th);
        this.a = error_type;
    }

    public static AuthError j(Bundle bundle) {
        try {
            return (AuthError) bundle.getParcelable("AUTH_ERROR_EXECEPTION");
        } catch (Exception unused) {
            q1.h(f2152b, "Error Extracting AuthError");
            return null;
        }
    }

    public static Bundle k(AuthError authError) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("AUTH_ERROR_EXECEPTION", authError);
        return bundle;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ERROR_TYPE m() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "AuthError cat= " + this.a.getCategory() + " type=" + this.a + " - " + super.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getMessage());
        parcel.writeValue(getCause() != null ? getCause() : null);
        parcel.writeSerializable(this.a.value() < ERROR_TYPE.a ? this.a : ERROR_TYPE.ERROR_UNKNOWN);
        parcel.writeInt(this.a.value());
    }
}
