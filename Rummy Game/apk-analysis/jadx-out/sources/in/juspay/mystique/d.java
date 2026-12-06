package in.juspay.mystique;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.f.f;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d extends BaseAdapter {
    private final DynamicUI a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5736b;
    private Context c;
    private Renderer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f5737e;
    private JSONArray f;
    private JSONArray g;
    private in.juspay.mystique.b l = in.juspay.mystique.b.a();
    private LruCache<String, Integer> h = new LruCache<>(20);
    private LruCache<String, Drawable> i = new LruCache<>(50);
    private LruCache<String, Typeface> j = new LruCache<>(20);
    private LruCache<String, Integer> k = new LruCache<>(20);

    class a implements View.OnClickListener {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5738b;

        a(String str, int i) {
            this.a = str;
            this.f5738b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a.addJsToWebView("window.callUICallback('" + this.a + "'," + this.f5738b + ");");
        }
    }

    class b {
        View[] a;

        b(d dVar, View view) {
            this.a = new View[dVar.g.length()];
            for (int i = 0; i < dVar.g.length(); i++) {
                try {
                    this.a[i] = view.findViewById(dVar.g.getJSONObject(i).getInt("id"));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    d(Context context, Renderer renderer, JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2, DynamicUI dynamicUI) {
        this.d = renderer;
        this.f = jSONArray2;
        this.f5737e = jSONObject;
        this.g = jSONArray;
        this.a = dynamicUI;
        this.c = context;
        this.f5736b = context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc A[Catch: Exception -> 0x01cd, TryCatch #0 {Exception -> 0x01cd, blocks: (B:5:0x000b, B:7:0x0023, B:10:0x002b, B:11:0x0033, B:15:0x003b, B:17:0x0043, B:19:0x004f, B:87:0x01b5, B:89:0x01bc, B:90:0x01c9, B:41:0x0093, B:62:0x00ce, B:64:0x00d4, B:65:0x00e0, B:66:0x00ed, B:48:0x00a7, B:51:0x00b1, B:54:0x00bb, B:68:0x00fd, B:70:0x0109, B:71:0x0119, B:72:0x0129, B:74:0x012f, B:75:0x013f, B:77:0x0147, B:79:0x0161, B:81:0x0173, B:82:0x0182, B:26:0x006a, B:29:0x0074, B:32:0x007e, B:85:0x0194), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9 A[Catch: Exception -> 0x01cd, TRY_LEAVE, TryCatch #0 {Exception -> 0x01cd, blocks: (B:5:0x000b, B:7:0x0023, B:10:0x002b, B:11:0x0033, B:15:0x003b, B:17:0x0043, B:19:0x004f, B:87:0x01b5, B:89:0x01bc, B:90:0x01c9, B:41:0x0093, B:62:0x00ce, B:64:0x00d4, B:65:0x00e0, B:66:0x00ed, B:48:0x00a7, B:51:0x00b1, B:54:0x00bb, B:68:0x00fd, B:70:0x0109, B:71:0x0119, B:72:0x0129, B:74:0x012f, B:75:0x013f, B:77:0x0147, B:79:0x0161, B:81:0x0173, B:82:0x0182, B:26:0x006a, B:29:0x0074, B:32:0x007e, B:85:0x0194), top: B:95:0x000b }] */
    private void c(View view, String str) {
        Typeface typefaceCreateFromAsset;
        byte b2;
        Integer num;
        Typeface typefaceCreate;
        if (view instanceof TextView) {
            try {
                TextView textView = (TextView) view;
                boolean zContains = str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP);
                Integer num2 = this.k.get(str);
                Typeface typefaceCreate2 = this.j.get(str);
                if (typefaceCreate2 != null) {
                    if (textView.getTypeface() != typefaceCreate2) {
                        if (num2 != null) {
                            textView.setTypeface(typefaceCreate2, num2.intValue());
                            return;
                        } else {
                            textView.setTypeface(typefaceCreate2);
                            return;
                        }
                    }
                    return;
                }
                if (zContains) {
                    String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length != 2) {
                        this.a.getLogger().e("FONT_ERROR", "incorrect font format recieved");
                        return;
                    }
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    int iHashCode = str2.hashCode();
                    byte b3 = -1;
                    if (iHashCode != 3433509) {
                        if (iHashCode != 108403163) {
                            if (iHashCode == 1544803905 && str2.equals("default")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                        } else if (str2.equals("resId")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                    } else if (str2.equals("path")) {
                        b2 = 0;
                    } else {
                        b2 = -1;
                    }
                    if (b2 != 0) {
                        if (b2 == 1) {
                            Integer numValueOf = Integer.valueOf(Integer.parseInt(str3));
                            typefaceCreateFromAsset = Build.VERSION.SDK_INT >= 26 ? this.c.getResources().getFont(numValueOf.intValue()) : f.f(this.c.getApplicationContext(), numValueOf.intValue());
                        } else if (b2 == 2) {
                            int iHashCode2 = str3.hashCode();
                            if (iHashCode2 != 3029637) {
                                if (iHashCode2 != 1086463900) {
                                    if (iHashCode2 == 1222907667 && str3.equals("semiBold")) {
                                        b3 = 2;
                                    }
                                } else if (str3.equals("regular")) {
                                    b3 = 0;
                                }
                            } else if (str3.equals("bold")) {
                                b3 = 1;
                            }
                            if (b3 == 0) {
                                num = 0;
                                typefaceCreate = Typeface.create("sans-serif", num.intValue());
                            } else if (b3 == 1) {
                                num = 1;
                                typefaceCreate = Typeface.create("sans-serif", num.intValue());
                            } else if (b3 == 2) {
                                Integer num3 = 0;
                                num2 = num3;
                                typefaceCreate2 = Typeface.create("sans-serif-medium", num3.intValue());
                            }
                            typefaceCreate2 = typefaceCreate;
                            num2 = num;
                        }
                    } else if (str3.contains("assets/")) {
                        typefaceCreateFromAsset = Typeface.createFromAsset(this.c.getAssets(), str3.replace("assets/", ""));
                    } else if (str3.contains("res/")) {
                        String[] strArrSplit2 = str3.split("/");
                        Integer numValueOf2 = Integer.valueOf(this.c.getResources().getIdentifier(strArrSplit2[strArrSplit2.length - 1].split("\\.")[0], "font", this.c.getPackageName()));
                        typefaceCreateFromAsset = Build.VERSION.SDK_INT >= 26 ? this.c.getResources().getFont(numValueOf2.intValue()) : f.f(this.c.getApplicationContext(), numValueOf2.intValue());
                    }
                    this.j.put(str, typefaceCreate2);
                    if (num2 != null) {
                        textView.setTypeface(typefaceCreate2);
                    } else {
                        this.k.put(str, num2);
                        textView.setTypeface(typefaceCreate2, num2.intValue());
                    }
                }
                if (str == null) {
                    str = "";
                }
                typefaceCreateFromAsset = Typeface.createFromAsset(this.c.getAssets(), "fonts/" + str + ".ttf");
                typefaceCreate2 = typefaceCreateFromAsset;
                this.j.put(str, typefaceCreate2);
                if (num2 != null) {
                    textView.setTypeface(typefaceCreate2);
                } else {
                    this.k.put(str, num2);
                    textView.setTypeface(typefaceCreate2, num2.intValue());
                }
            } catch (Exception e2) {
                this.a.getLogger().e("FONT_ERROR", e2.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01ca A[PHI: r9
  0x01ca: PHI (r9v3 android.graphics.drawable.Drawable) = 
  (r9v0 android.graphics.drawable.Drawable)
  (r9v2 android.graphics.drawable.Drawable)
  (r9v5 android.graphics.drawable.Drawable)
  (r9v0 android.graphics.drawable.Drawable)
  (r9v0 android.graphics.drawable.Drawable)
  (r9v0 android.graphics.drawable.Drawable)
 binds: [B:59:0x016c, B:65:0x01b8, B:46:0x0109, B:44:0x00df, B:41:0x00c7, B:38:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    private void d(View view, String str) {
        Drawable drawable;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            try {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                Drawable drawable2 = null;
                Integer numValueOf = (strArrSplit.length <= 1 || strArrSplit[1].isEmpty()) ? null : Integer.valueOf(this.c.getResources().getIdentifier(strArrSplit[1], "drawable", this.c.getPackageName()));
                String[] strArrSplit2 = strArrSplit[0].split("->");
                String str2 = "";
                if (strArrSplit2.length == 1) {
                    String str3 = strArrSplit2[0];
                    Integer numValueOf2 = Integer.valueOf(this.c.getResources().getIdentifier(str3, "drawable", this.c.getPackageName()));
                    drawable = this.i.get(str3);
                    if (drawable == null) {
                        drawable = this.c.getResources().getDrawable(numValueOf2.intValue());
                        str2 = str3;
                    }
                } else {
                    String str4 = strArrSplit2[0];
                    byte b2 = -1;
                    int iHashCode = str4.hashCode();
                    if (iHashCode != 116079) {
                        if (iHashCode != 3433509) {
                            if (iHashCode == 108403163 && str4.equals("resId")) {
                                b2 = 1;
                            }
                        } else if (str4.equals("path")) {
                            b2 = 0;
                        }
                    } else if (str4.equals(PaymentConstants.URL)) {
                        b2 = 2;
                    }
                    if (b2 != 0) {
                        if (b2 == 1) {
                            drawable2 = this.i.get(strArrSplit2[1]);
                            if (drawable2 == null) {
                                drawable = this.c.getResources().getDrawable(Integer.valueOf(Integer.parseInt(strArrSplit2[1])).intValue());
                                str2 = strArrSplit2[1];
                            }
                        } else if (b2 == 2) {
                            String str5 = strArrSplit2[1];
                            Bitmap bitmapA = this.l.a(str5);
                            if (bitmapA != null) {
                                imageView.setImageBitmap(bitmapA);
                            } else {
                                if (numValueOf != null) {
                                    imageView.setImageDrawable(this.c.getResources().getDrawable(numValueOf.intValue()));
                                }
                                new c(this, numValueOf, this.c.getApplicationContext(), this.l, this.a).execute(str5);
                            }
                        }
                        drawable = drawable2;
                    } else if (strArrSplit2[1].contains("assets/")) {
                        String strReplace = strArrSplit2[1].replace("assets/", "");
                        Drawable drawableCreateFromStream = this.i.get(strReplace);
                        if (drawableCreateFromStream == null) {
                            try {
                                InputStream inputStreamOpen = this.c.getApplicationContext().getAssets().open(strReplace);
                                drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, null);
                                try {
                                    inputStreamOpen.close();
                                    str2 = strReplace;
                                } catch (Exception unused) {
                                    str2 = strReplace;
                                    this.a.getLogger().e("IMG_ERR", "Couldn't read from assets");
                                }
                            } catch (Exception unused2) {
                            }
                        }
                        drawable = drawableCreateFromStream;
                    } else if (strArrSplit2[1].contains("res/")) {
                        String[] strArrSplit3 = strArrSplit2[1].split("/");
                        String str6 = strArrSplit3[strArrSplit3.length - 1].split("\\.")[0];
                        Integer numValueOf3 = Integer.valueOf(this.c.getResources().getIdentifier(str6, Build.VERSION.SDK_INT >= 26 ? TextUtils.join("/", Arrays.copyOfRange(strArrSplit3, 1, strArrSplit3.length - 1)) : TextUtils.join("/", Arrays.copyOfRange(strArrSplit3, 1, strArrSplit3.length - 1)), this.c.getPackageName()));
                        drawable2 = this.i.get(str6);
                        if (drawable2 == null) {
                            drawable = this.c.getResources().getDrawable(numValueOf3.intValue());
                            str2 = str6;
                        } else {
                            drawable = drawable2;
                        }
                    } else {
                        drawable = drawable2;
                    }
                }
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    if (str2.isEmpty()) {
                        return;
                    }
                    this.i.put(str2, drawable);
                }
            } catch (Exception unused3) {
                this.a.getLogger().e("IMG_ERR", "Unable to set drawable, input error");
            }
        }
    }

    private void e(View view, String str) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.c.getPackageManager();
        ((ImageView) view).setImageDrawable(packageManager.getApplicationInfo(str, 0).loadIcon(packageManager));
    }

    private void f(View view, String str) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getText().equals(str)) {
                return;
            }
            textView.setText(str);
        }
    }

    private void g(View view, String str) {
        if (view instanceof TextView) {
            if (str == null) {
                ((TextView) view).setTextColor(-16777216);
                return;
            }
            Integer numValueOf = this.h.get(str);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(Color.parseColor(str));
                this.h.put(str, numValueOf);
            }
            ((TextView) view).setTextColor(numValueOf.intValue());
        }
    }

    private void h(View view, String str) {
        if (view instanceof TextView) {
            float f = Integer.parseInt(str) * this.f5736b;
            TextView textView = (TextView) view;
            if (textView.getTextSize() != f) {
                textView.setTextSize(0, f);
            }
        }
    }

    private void i(View view, String str) {
        int i;
        if (str.equalsIgnoreCase("gone")) {
            i = 8;
        } else {
            i = str.equalsIgnoreCase("invisible") ? 4 : 0;
        }
        view.setVisibility(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f.length();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = a();
            if (view == null) {
                return new View(this.c);
            }
            view.setTag(new b(this, view));
        }
        try {
            a(view, i);
        } catch (Exception unused) {
        }
        return view;
    }

    private View a() {
        try {
            return this.d.createView(this.f5737e);
        } catch (Exception unused) {
            return null;
        }
    }

    private void b(View view, String str) {
        if (str == null) {
            if (view.getBackground() instanceof GradientDrawable) {
                ((GradientDrawable) view.getBackground()).setColor(0);
            } else {
                view.setBackgroundDrawable(null);
            }
            view.setBackgroundDrawable(null);
            return;
        }
        Integer numValueOf = this.h.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Color.parseColor(str));
            this.h.put(str, numValueOf);
        }
        Drawable background = view.getBackground();
        if (background == null || ((background instanceof ColorDrawable) && ((ColorDrawable) background).getColor() != numValueOf.intValue())) {
            view.setBackgroundColor(numValueOf.intValue());
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(numValueOf.intValue());
        }
    }

    private String a(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return str2;
        }
    }

    private void a(View view, String str) {
        view.setAlpha(Float.parseFloat(str));
    }

    private void a(View view, String str, int i) {
        view.setOnClickListener(new a(str, i));
    }

    private String a(String str, String str2) {
        if (str.equals("onClick")) {
            return str2;
        }
        return null;
    }

    private void a(View view, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strA = a(jSONObject2, a(jSONObject, next, ""), a(next, a(jSONObject, next, "")));
            try {
                switch (next) {
                    case "background":
                        b(view, strA);
                        continue;
                        break;
                    case "text":
                        f(view, strA);
                        continue;
                        break;
                    case "color":
                        g(view, strA);
                        continue;
                        break;
                    case "imageUrl":
                        d(view, strA);
                        continue;
                        break;
                    case "visibility":
                        i(view, strA);
                        continue;
                        break;
                    case "fontStyle":
                        c(view, strA);
                        continue;
                        break;
                    case "textSize":
                        h(view, strA);
                        continue;
                        break;
                    case "packageIcon":
                        e(view, strA);
                        continue;
                        break;
                    case "alpha":
                        a(view, strA);
                        continue;
                        break;
                    case "onClick":
                        a(view, strA, i);
                        continue;
                        break;
                    default:
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(next, strA);
                            if (this.a.c() == null) {
                                continue;
                            } else if (strA != null) {
                                this.a.c().a("view", view);
                                this.a.c().a(next, jSONObject3, (Object) view, false);
                            }
                        } catch (Exception e2) {
                            this.a.getLogger().e("Error while adding properties to list item", e2.toString());
                        }
                        break;
                }
            } catch (Exception unused) {
            }
        }
    }

    private void a(View view, int i) throws Exception {
        if (view.getTag() == null) {
            return;
        }
        b bVar = (b) view.getTag();
        int i2 = 0;
        while (true) {
            View[] viewArr = bVar.a;
            if (i2 >= viewArr.length) {
                return;
            }
            if (viewArr[i2] != null) {
                a(viewArr[i2], this.g.getJSONObject(i2), this.f.getJSONObject(i), i);
            }
            i2++;
        }
    }

    public void a(JSONArray jSONArray) {
        this.f = jSONArray;
    }
}
