package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalContentUriFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 extends d0 {
    private final ContentResolver c;

    public b0(Executor executor, com.facebook.common.memory.g gVar, ContentResolver contentResolver) {
        super(executor, gVar);
        this.c = contentResolver;
    }

    private com.facebook.imagepipeline.image.d g(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.c.openFileDescriptor(uri, "r");
            return e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected com.facebook.imagepipeline.image.d d(ImageRequest imageRequest) throws IOException {
        com.facebook.imagepipeline.image.d dVarG;
        InputStream inputStreamCreateInputStream;
        Uri uriR = imageRequest.r();
        if (!com.facebook.common.util.d.h(uriR)) {
            return (!com.facebook.common.util.d.g(uriR) || (dVarG = g(uriR)) == null) ? e(this.c.openInputStream(uriR), -1) : dVarG;
        }
        if (uriR.toString().endsWith("/photo")) {
            inputStreamCreateInputStream = this.c.openInputStream(uriR);
        } else if (uriR.toString().endsWith("/display_photo")) {
            try {
                inputStreamCreateInputStream = this.c.openAssetFileDescriptor(uriR, "r").createInputStream();
            } catch (IOException unused) {
                throw new IOException("Contact photo does not exist: " + uriR);
            }
        } else {
            InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.c, uriR);
            if (inputStreamOpenContactPhotoInputStream == null) {
                throw new IOException("Contact photo does not exist: " + uriR);
            }
            inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
        }
        return e(inputStreamCreateInputStream, -1);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected String f() {
        return "LocalContentUriFetchProducer";
    }
}
