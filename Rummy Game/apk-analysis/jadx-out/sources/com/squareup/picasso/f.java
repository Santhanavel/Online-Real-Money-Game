package com.squareup.picasso;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContactsPhotoRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class f extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final UriMatcher f5202b;
    private final Context a;

    /* JADX INFO: compiled from: ContactsPhotoRequestHandler.java */
    @TargetApi(14)
    private static class a {
        static InputStream a(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f5202b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        f5202b.addURI("com.android.contacts", "contacts/lookup/*", 1);
        f5202b.addURI("com.android.contacts", "contacts/#/photo", 2);
        f5202b.addURI("com.android.contacts", "contacts/#", 3);
        f5202b.addURI("com.android.contacts", "display_photo/#", 4);
    }

    f(Context context) {
        this.a = context;
    }

    private InputStream j(r rVar) throws IOException {
        ContentResolver contentResolver = this.a.getContentResolver();
        Uri uriLookupContact = rVar.d;
        int iMatch = f5202b.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        throw new IllegalStateException("Invalid uri: " + uriLookupContact);
                    }
                }
            }
            return contentResolver.openInputStream(uriLookupContact);
        }
        uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
        if (uriLookupContact == null) {
            return null;
        }
        return Build.VERSION.SDK_INT < 14 ? ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact) : a.a(contentResolver, uriLookupContact);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.d;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f5202b.match(rVar.d) != -1;
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        InputStream inputStreamJ = j(rVar);
        if (inputStreamJ != null) {
            return new t.a(inputStreamJ, Picasso.LoadedFrom.DISK);
        }
        return null;
    }
}
