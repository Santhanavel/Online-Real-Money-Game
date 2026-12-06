package in.juspay.mystique;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.widget.BaseAdapter;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes3.dex */
public class c extends AsyncTask<String, Void, Bitmap> {
    private final DynamicUI a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseAdapter f5734b;
    private String c;
    private b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f5735e;
    private Context f;

    public c(BaseAdapter baseAdapter, Integer num, Context context, b bVar, DynamicUI dynamicUI) {
        this.f5734b = baseAdapter;
        this.f5735e = num;
        this.f = context;
        this.d = bVar;
        this.a = dynamicUI;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap doInBackground(String... strArr) {
        String str = strArr[0];
        this.c = str;
        return a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Bitmap bitmap) {
        super.onPostExecute(bitmap);
        if (bitmap != null) {
            this.d.a(this.c, bitmap);
            BaseAdapter baseAdapter = this.f5734b;
            if (baseAdapter != null) {
                baseAdapter.notifyDataSetChanged();
            } else {
                this.a.getLogger().e("IMG_ERR", "Fetching image from url failed. Null adapter passed");
            }
        }
    }

    private Bitmap a(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        if (this.d.a(str) == null) {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                try {
                    try {
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.connect();
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                        httpURLConnection.disconnect();
                        return bitmapDecodeStream;
                    } catch (Exception unused) {
                        try {
                            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.f.getResources(), this.f5735e.intValue());
                            httpURLConnection.disconnect();
                            return bitmapDecodeResource;
                        } catch (Exception unused2) {
                            this.a.getLogger().e("IMG_ERR", "Not able to apply placeholder");
                            httpURLConnection.disconnect();
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    httpURLConnection2.disconnect();
                    throw th;
                }
            } catch (Exception unused3) {
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2.disconnect();
                throw th;
            }
        }
        return null;
    }
}
