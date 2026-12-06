package in.juspay.mystique;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.core.view.w;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JsInterface {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DynamicUI f5697b;
    private Map<String, u> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f5698e = new HashSet();
    private Handler c = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        final /* synthetic */ View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5699b;

        a(View view, String str) {
            this.a = view;
            this.f5699b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InflateView inflateView = new InflateView(JsInterface.this.f5697b);
                inflateView.a(false);
                JsInterface.this.f5697b.d().a(this.a, this.f5699b, "", "", inflateView.c());
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__runInUI  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__runInUI  - " + JsInterface.this.f5697b.d().b(), e2);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5700b;

        b(String str, String str2) {
            this.a = str;
            this.f5700b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.a);
                View viewFindViewById = JsInterface.this.f5697b.a(this.f5700b).findViewById(jSONObject.getInt("id"));
                jSONObject.remove("id");
                InflateView inflateView = new InflateView(JsInterface.this.f5697b);
                inflateView.a(true);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    JsInterface.this.f5697b.d().c().a(itKeys.next(), jSONObject, viewFindViewById, inflateView.c());
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5701b;
        final /* synthetic */ String c;

        c(String str, int i, String str2) {
            this.a = str;
            this.f5701b = i;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ImageView imageView = (ImageView) JsInterface.this.f5697b.a(this.a).findViewById(this.f5701b);
                byte[] bArrDecode = Base64.decode(this.c, 0);
                imageView.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__setImage  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__setImage  - " + JsInterface.this.f5697b.d().b(), e2);
            }
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5702b;
        final /* synthetic */ String c;

        d(String str, int i, String str2) {
            this.a = str;
            this.f5702b = i;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = JsInterface.this.f5697b.a(this.a).findViewById(this.f5702b);
            InputMethodManager inputMethodManager = (InputMethodManager) JsInterface.this.f5697b.a().getSystemService("input_method");
            if (this.c.equals("show")) {
                inputMethodManager.showSoftInput(viewFindViewById, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(viewFindViewById.getWindowToken(), 0);
            }
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5703b;
        final /* synthetic */ int c;
        final /* synthetic */ String[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5704e;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e eVar = e.this;
                JsInterface.this.showPopup(view, eVar.d, eVar.f5704e);
            }
        }

        e(String str, String str2, int i, String[] strArr, String str3) {
            this.a = str;
            this.f5703b = str2;
            this.c = i;
            this.d = strArr;
            this.f5704e = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.equals("PopupMenu")) {
                JsInterface.this.f5697b.a(this.f5703b).findViewById(this.c).setOnClickListener(new a());
            }
        }
    }

    class f implements PopupMenu.OnMenuItemClickListener {
        final /* synthetic */ String a;

        f(String str) {
            this.a = str;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.a + "', '" + menuItem.getItemId() + "');");
            Activity activityA = JsInterface.this.f5697b.a();
            StringBuilder sb = new StringBuilder();
            sb.append("You Clicked : ");
            sb.append((Object) menuItem.getTitle());
            Toast.makeText(activityA, sb.toString(), 0).show();
            return true;
        }
    }

    class g implements Runnable {
        final /* synthetic */ Pair a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5706b;
        final /* synthetic */ String c;

        class a implements Animator.AnimatorListener {
            a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                String str = g.this.f5706b;
                if (str == null || str.isEmpty()) {
                    return;
                }
                JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + g.this.f5706b + "', '" + g.this.c + "');");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        g(Pair pair, String str, String str2) {
            this.a = pair;
            this.f5706b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.a == null || Build.VERSION.SDK_INT < 11 || this.a.second == null) {
                    return;
                }
                ((ObjectAnimator) this.a.second).start();
                ((ObjectAnimator) this.a.second).addListener(new a());
            } catch (Exception unused) {
                JsInterface.this.f5697b.getLogger().e("JSONERROR", "Error parsing json for animation with id " + this.c);
            }
        }
    }

    class h implements Runnable {
        final /* synthetic */ ObjectAnimator a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5707b;
        final /* synthetic */ String c;

        h(ObjectAnimator objectAnimator, String str, String str2) {
            this.a = objectAnimator;
            this.f5707b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (Build.VERSION.SDK_INT >= 11) {
                    this.a.cancel();
                    float fFloatValue = ((Float) this.a.getAnimatedValue()).floatValue();
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.f5707b + "', '" + fFloatValue + "');");
                }
            } catch (Exception unused) {
                JsInterface.this.f5697b.getLogger().e("JSONERROR", "Error parsing json for animation with id " + this.c);
            }
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5708b;
        final /* synthetic */ JSONArray c;

        i(String str, int i, JSONArray jSONArray) {
            this.a = str;
            this.f5708b = i;
            this.c = jSONArray;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JsInterface.this.f5697b.d().c().a(JsInterface.this.f5697b.a(this.a).findViewById(this.f5708b), this.c);
            } catch (Exception unused) {
                JsInterface.this.f5697b.getLogger().e("ERROR", "updateAnim: View doesn't exist for id -" + this.f5708b);
            }
        }
    }

    class j implements Runnable {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5709b;

        j(boolean z, String str) {
            this.a = z;
            this.f5709b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                JsInterface.this.f5698e.add(this.f5709b);
            } else {
                JsInterface.this.f5698e.remove(this.f5709b);
            }
        }
    }

    class k implements Runnable {
        final /* synthetic */ JSONObject a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5710b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        k(JSONObject jSONObject, String str, String str2, String str3) {
            this.a = jSONObject;
            this.f5710b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JsInterface.this.f5697b.d().a(this.a, JsInterface.this.f5697b.a(this.f5710b), Boolean.parseBoolean(this.c), this.f5710b);
                if (this.d != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.d + ",'success');");
                }
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__Render  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__Render  - " + JsInterface.this.f5697b.d().b(), e2);
                if (this.d != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.d + ",'failure');");
                }
            }
        }
    }

    class l implements Runnable {
        final /* synthetic */ String a;

        l(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVar = (u) JsInterface.this.d.get(this.a);
            if (uVar != null) {
                JsInterface.this.d.remove(this.a);
                JsInterface.this.addStoredViewToParent(uVar.a, uVar.f5724b, uVar.c, uVar.d, uVar.f5725e, uVar.f, null);
            }
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f5713b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5714e;
        final /* synthetic */ String f;

        m(String str, JSONObject jSONObject, int i, boolean z, String str2, String str3) {
            this.a = str;
            this.f5713b = jSONObject;
            this.c = i;
            this.d = z;
            this.f5714e = str2;
            this.f = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JsInterface.this.f5697b.d().a(this.a, this.f5713b, this.c, this.d, this.f5714e);
                if (this.f != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.f + "','success');");
                }
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__addViewToParent  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__addViewToParent  - " + JsInterface.this.f5697b.d().b(), e2);
                if (this.f != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.f + "','failure');");
                }
            }
        }
    }

    class n implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f5715b;
        final /* synthetic */ String c;

        n(String str, JSONObject jSONObject, String str2) {
            this.a = str;
            this.f5715b = jSONObject;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JsInterface.this.a(this.a, true);
                JsInterface.this.f5697b.d().a(this.a, this.f5715b);
                if (this.c != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.c + "','success');");
                }
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__prepareAndStoreView  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__prepareAndStoreView  - " + JsInterface.this.f5697b.d().b(), e2);
                if (this.c != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.c + "','failure');");
                }
            }
            JsInterface.this.a(this.a, false);
            JsInterface.this.a(this.a);
        }
    }

    class o implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5716b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f5717e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        o(String str, String str2, int i, String str3, boolean z, String str4, String str5) {
            this.a = str;
            this.f5716b = str2;
            this.c = i;
            this.d = str3;
            this.f5717e = z;
            this.f = str4;
            this.g = str5;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (JsInterface.this.f5698e.contains(this.a)) {
                    JsInterface.this.d.put(this.a, new u(this.f5716b, this.a, this.c, this.d, this.f5717e, this.f));
                } else {
                    JsInterface.this.f5697b.d().a(this.f5716b, this.a, this.c, this.f5717e, this.g);
                    InflateView inflateView = new InflateView(JsInterface.this.f5697b);
                    inflateView.a(true);
                    JsInterface.this.f5697b.d().a(JsInterface.this.f5697b.b(), this.f, "", "", inflateView.c());
                    if (this.d != null) {
                        JsInterface.this.f5697b.addJsToWebView("window.callUICallback('" + this.d + "','success');");
                    }
                }
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__addStoredViewToParent  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__addStoredViewToParent  - " + JsInterface.this.f5697b.d().b(), e2);
            }
        }
    }

    class p implements Runnable {
        final /* synthetic */ JSONObject a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5718b;
        final /* synthetic */ int c;

        p(JSONObject jSONObject, String str, int i) {
            this.a = jSONObject;
            this.f5718b = str;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                View viewCreateView = JsInterface.this.f5697b.d().createView(this.a);
                View viewFindViewById = JsInterface.this.f5697b.a(this.f5718b).findViewById(this.c);
                if (viewFindViewById != null) {
                    if (viewFindViewById instanceof ViewGroup) {
                        int childCount = ((ViewGroup) viewFindViewById).getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                            if (childAt != null) {
                                ((ViewGroup) viewFindViewById).removeViewAt(0);
                                ((ViewGroup) viewCreateView).addView(childAt, i);
                            }
                        }
                    }
                    if (JsInterface.this.a(viewCreateView, viewFindViewById)) {
                        viewCreateView.requestLayout();
                    }
                }
            } catch (JSONException unused) {
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    class q implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5719b;
        final /* synthetic */ String c;

        q(String str, String str2, String str3) {
            this.a = str;
            this.f5719b = str2;
            this.c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                View viewFindViewById = JsInterface.this.f5697b.a(this.a).findViewById(Integer.parseInt(this.f5719b));
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                viewGroup.removeView(viewFindViewById);
                viewGroup.addView(viewFindViewById, Integer.parseInt(this.c));
            } catch (Exception unused) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " fn__moveView - " + JsInterface.this.f5697b.d().b());
            }
        }
    }

    class r implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5720b;

        r(String str, int i) {
            this.a = str;
            this.f5720b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = JsInterface.this.f5697b.a(this.a).findViewById(this.f5720b);
            if (viewFindViewById == null) {
                return;
            }
            ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
        }
    }

    class s implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5721b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        s(String str, String str2, String str3, String str4) {
            this.a = str;
            this.f5721b = str2;
            this.c = str3;
            this.d = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InflateView inflateView = new InflateView(JsInterface.this.f5697b);
                if (JsInterface.this.f5697b.a() != null) {
                    inflateView.a(false);
                    JsInterface.this.f5697b.d().a(JsInterface.this.f5697b.a(), this.a, this.f5721b, this.c, inflateView.c());
                } else {
                    inflateView.a(true);
                    JsInterface.this.f5697b.d().a(JsInterface.this.f5697b.b(), this.a, this.f5721b, this.c, inflateView.c());
                }
                if (this.d != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.d + ",'success');");
                }
            } catch (Exception e2) {
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__runInUI  - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onException("ERROR", " excep: fn__runInUI  - " + JsInterface.this.f5697b.d().b(), e2);
                if (this.d != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.d + ",'failure');");
                }
            }
        }
    }

    class t implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5723b;

        t(String str, String str2) {
            this.a = str;
            this.f5723b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InflateView inflateView = new InflateView(JsInterface.this.f5697b);
                if (JsInterface.this.f5697b.a() != null) {
                    inflateView.a(false);
                    JsInterface.this.f5697b.d().a(JsInterface.this.f5697b.a(), this.a, "", "", inflateView.c());
                } else {
                    inflateView.a(true);
                    JsInterface.this.f5697b.d().a(JsInterface.this.f5697b.b(), this.a, "", "", inflateView.c());
                }
                if (this.f5723b != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.f5723b + ",'success');");
                }
            } catch (Exception e2) {
                String name = e2.getClass().getName();
                JsInterface.this.f5697b.getLogger().e("ERROR", " excep: fn__runInUI  - " + name + " - " + JsInterface.this.f5697b.d().b());
                JsInterface.this.f5697b.getErrorCallback().onError("ERROR", " excep: fn__runInUI  - " + name + " - " + JsInterface.this.f5697b.d().b());
                if (this.f5723b != null) {
                    JsInterface.this.f5697b.addJsToWebView("window.callUICallback(" + this.f5723b + ",'failure');");
                }
            }
        }
    }

    private static final class u {
        String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f5724b;
        int c;
        String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5725e;
        String f;

        u(String str, String str2, int i, String str3, boolean z, String str4) {
            this.a = str;
            this.f5724b = str2;
            this.c = i;
            this.d = str3;
            this.f5725e = z;
            this.f = str4;
        }
    }

    JsInterface(DynamicUI dynamicUI) {
        this.f5697b = dynamicUI;
    }

    @JavascriptInterface
    @Deprecated
    public void Render(String str, String str2) {
        Log.d("DynamicUI", "Method Android.Render is deprecated. Use Android.render() instead");
        render(str, str2, null);
    }

    @JavascriptInterface
    public void addStoredViewToParent(String str, String str2, int i2, String str3, boolean z, String str4) {
        addStoredViewToParent(str, str2, i2, str3, z, str4, null);
    }

    @JavascriptInterface
    public String addToContainerList(int i2, String str) {
        ViewGroup viewGroupA = this.f5697b.a(str);
        return (viewGroupA == null || !(viewGroupA.findViewById(i2) instanceof ViewGroup)) ? "__failed" : this.f5697b.addToContainerList((ViewGroup) viewGroupA.findViewById(i2));
    }

    @JavascriptInterface
    public void addViewToParent(String str, String str2, int i2, String str3, boolean z) {
        addViewToParent(str, str2, i2, str3, z, null);
    }

    @JavascriptInterface
    public void cancelAnim(String str, String str2) {
        a(new h((ObjectAnimator) ((Pair) this.f5697b.d().c().b("M_anim_" + str)).second, str2, str));
    }

    @JavascriptInterface
    public void dismissPopUp() {
        this.f5697b.d().a();
    }

    @JavascriptInterface
    public int dpToPx(int i2) {
        if (i2 > 0) {
            return Math.round(i2 * this.f5697b.b().getResources().getDisplayMetrics().density);
        }
        return 0;
    }

    @JavascriptInterface
    public String fetchData(String str) {
        return this.f5697b.b().getSharedPreferences("DUI", 0).getString(str, "null");
    }

    @JavascriptInterface
    public void generateUIElement(String str, int i2, String[] strArr, String str2) {
        generateUIElement(str, i2, strArr, str2, null);
    }

    @JavascriptInterface
    public String getInternalStorageBaseFilePath() {
        return this.f5697b.b().getDir("juspay", 0).getAbsolutePath();
    }

    @JavascriptInterface
    public String getNewID() {
        return String.valueOf(w.j());
    }

    public Renderer getRenderer() {
        return this.f5697b.d();
    }

    @JavascriptInterface
    public String getScreenDimensions() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (this.f5697b.a() != null) {
            this.f5697b.a().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            this.f5697b.getLogger().e("Missing Activity", "getScreenDimensions, it is not  activity, it is applicationContext");
        }
        int i2 = displayMetrics.heightPixels;
        return "{\"width\":" + displayMetrics.widthPixels + ",\"height\":" + i2 + " }";
    }

    @JavascriptInterface
    public String getState() {
        String str = this.a;
        return str != null ? str : "{}";
    }

    @JavascriptInterface
    public boolean isFilePresent(String str) {
        return new File(str).exists();
    }

    @JavascriptInterface
    public void moveView(String str, String str2) {
        moveView(str, str2, null);
    }

    @JavascriptInterface
    public void prepareAndStoreView(String str, String str2, String str3) {
        try {
            new Thread(new n(str, new JSONObject(str2), str3)).start();
        } catch (JSONException unused) {
            this.f5697b.getLogger().e("JSONERROR", "Error while parsing " + str2);
        }
    }

    @JavascriptInterface
    public void removeView(int i2) {
        removeView(i2, null);
    }

    @JavascriptInterface
    public void render(String str, String str2) {
        render(str, str2, "true", null);
    }

    @JavascriptInterface
    public void replaceView(String str, int i2) {
        replaceView(str, i2, null);
    }

    @JavascriptInterface
    public void run(String str, String str2) {
        try {
            InflateView inflateView = new InflateView(this.f5697b);
            if (this.f5697b.a() != null) {
                inflateView.a(false);
                this.f5697b.d().a(this.f5697b.a(), str, "", "", inflateView.c());
            } else {
                inflateView.a(true);
                this.f5697b.d().a(this.f5697b.b(), str, "", "", inflateView.c());
            }
            if (str2 != null) {
                this.f5697b.addJsToWebView("window.callUICallback(" + str2 + ",'success');");
            }
        } catch (Exception e2) {
            String name = e2.getClass().getName();
            this.f5697b.getLogger().e("runInUI", name);
            this.f5697b.getErrorCallback().onError("runInUI", name + " - " + this.f5697b.d().b());
            if (str2 != null) {
                this.f5697b.addJsToWebView("window.callUICallback(" + str2 + ",'failure');");
            }
        }
    }

    @JavascriptInterface
    public void runInUI(String str, String str2, String str3, String str4) {
        a(new s(str, str3, str4, str2));
    }

    public void runInUIOnView(View view, String str) {
        a(new a(view, str));
    }

    @JavascriptInterface
    public void saveData(String str, String str2) {
        this.f5697b.b().getSharedPreferences("DUI", 0).edit().putString(str, str2).apply();
    }

    @JavascriptInterface
    public void saveState(String str) {
        this.a = str;
    }

    @JavascriptInterface
    public String setFragmentContainer(int i2, String str) {
        if (this.f5697b.a(str) == null) {
            return "__failed";
        }
        View viewFindViewById = this.f5697b.a(str).findViewById(i2);
        return viewFindViewById instanceof ViewGroup ? this.f5697b.addToContainerList((ViewGroup) viewFindViewById) : "__failed";
    }

    @JavascriptInterface
    public void setImage(int i2, String str, String str2) {
        if (this.f5697b.a(str2) != null) {
            a(new c(str2, i2, str));
        } else {
            this.f5697b.getLogger().e("missing_container", "setImage, no container");
        }
    }

    @JavascriptInterface
    public void setState(String str) {
        this.a = str;
    }

    @JavascriptInterface
    @Deprecated
    public void showLoading() {
        Log.d("DynamicUI", "Android.showLoading() method is deprecated. This method does nothing.");
    }

    public void showPopup(View view, String[] strArr, String str) {
        if (this.f5697b.a() == null) {
            this.f5697b.getLogger().e("Missing Activity", "showPopup, it is not  activity, it is applicationContext");
            return;
        }
        PopupMenu popupMenu = new PopupMenu(this.f5697b.a(), view);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            popupMenu.getMenu().add(0, i2, 0, strArr[i2]);
        }
        popupMenu.setOnMenuItemClickListener(new f(str));
        popupMenu.show();
    }

    @JavascriptInterface
    public void startAnim(String str) {
        startAnim(str, null);
    }

    @JavascriptInterface
    public void throwError(String str) {
        this.f5697b.getLogger().e("throwError", str);
    }

    @JavascriptInterface
    public void toggleKeyboard(int i2, String str, String str2) {
        if (this.f5697b.a() != null) {
            a(new d(str2, i2, str));
        } else {
            this.f5697b.getLogger().e("Missing Activity", "toggleKeyboard, it is not  activity, it is applicationContext");
        }
    }

    @JavascriptInterface
    public void updateAnim(int i2, String str) {
        updateAnim(i2, str, null);
    }

    @JavascriptInterface
    public void updateProperties(String str) {
        updateProperties(str, null);
    }

    @JavascriptInterface
    public void addStoredViewToParent(String str, String str2, int i2, String str3, boolean z, String str4, String str5) {
        a(new o(str2, str, i2, str3, z, str4, str5));
    }

    @JavascriptInterface
    public void addViewToParent(String str, String str2, int i2, String str3, boolean z, String str4) {
        try {
            a(new m(str, new JSONObject(str2), i2, z, str4, str3));
        } catch (JSONException unused) {
            this.f5697b.getLogger().e("JSONERROR", "Error while parsing " + str2);
        }
    }

    @JavascriptInterface
    public void generateUIElement(String str, int i2, String[] strArr, String str2, String str3) {
        if (this.f5697b.a(str3) != null) {
            a(new e(str, str3, i2, strArr, str2));
        } else {
            this.f5697b.getLogger().e("missing_container", "render, no container");
        }
    }

    @JavascriptInterface
    public void moveView(String str, String str2, String str3) {
        if (this.f5697b.a(str3) != null) {
            a(new q(str3, str, str2));
        } else {
            this.f5697b.getLogger().e("missing_container", "moveView, no container");
        }
    }

    @JavascriptInterface
    public void removeView(int i2, String str) {
        if (this.f5697b.a(str) != null) {
            a(new r(str, i2));
        } else {
            this.f5697b.getLogger().e("missing_container", "removeView, no container");
        }
    }

    @JavascriptInterface
    public void render(String str, String str2, String str3) {
        render(str, str2, str3, null);
    }

    @JavascriptInterface
    public void replaceView(String str, int i2, String str2) {
        if (this.f5697b.a(str2) == null) {
            this.f5697b.getLogger().e("missing_container", "replaceView, no container");
            return;
        }
        try {
            a(new p(new JSONObject(str), str2, i2));
        } catch (JSONException unused) {
            this.f5697b.getLogger().e("JSONERROR", "fn__replaceView - " + this.f5697b.d().b() + " - " + str);
        }
    }

    @JavascriptInterface
    public void runInUI(String str, String str2) {
        a(new t(str, str2));
    }

    @JavascriptInterface
    public void startAnim(String str, String str2) {
        a(new g(this.f5697b.d().c().a(str), str2, str));
    }

    @JavascriptInterface
    public void updateAnim(int i2, String str, String str2) {
        if (this.f5697b.a(str2) == null) {
            this.f5697b.getLogger().e("missing_container", "updateAnim, no container");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            a(new i(str2, i2, jSONArray));
        } catch (JSONException unused) {
            this.f5697b.getLogger().e("JSONERROR", "Error parsing json for animation string " + str);
        }
    }

    @JavascriptInterface
    public void updateProperties(String str, String str2) {
        if (this.f5697b.a(str2) != null) {
            a(new b(str, str2));
        } else {
            this.f5697b.getLogger().e("missing_container", "updateProperties, no container");
        }
    }

    private void a(Runnable runnable) {
        this.c.post(runnable);
    }

    @JavascriptInterface
    @Deprecated
    public void Render(String str, String str2, String str3) {
        Log.d("DynamicUI", "Method Android.Render is deprecated. Use Android.render() instead");
        render(str, str2, str3, null);
    }

    @JavascriptInterface
    public void render(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f5697b.a(str4) != null) {
                new Handler(Looper.getMainLooper()).post(new k(jSONObject, str4, str3, str2));
            } else {
                this.f5697b.getLogger().e("missing_container", "render, it is not activity, it is applicationContext/ no container");
                this.f5697b.getErrorCallback().onError("ERROR", " excep: fn__Render  - missing_container - " + this.f5697b.d().b());
                if (str2 != null) {
                    this.f5697b.addJsToWebView("window.callUICallback(" + str2 + ",'failure');");
                }
            }
        } catch (JSONException unused) {
            this.f5697b.getLogger().e("JSONERROR", "fn__render - " + this.f5697b.d().b() + " - " + str);
        }
    }

    private int a(int i2, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (viewGroup.getChildAt(i3).getId() == i2) {
                return i3;
            }
        }
        return -1;
    }

    @JavascriptInterface
    public void addViewToParent(String str, String str2, int i2, String str3) {
        addViewToParent(str, str2, i2, str3, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view2.getParent();
        int iA = a(view2.getId(), viewGroup);
        if (iA == -1) {
            return false;
        }
        viewGroup.removeViewAt(iA);
        viewGroup.addView(view, iA);
        return true;
    }

    @JavascriptInterface
    public void addViewToParent(String str, String str2, int i2, String str3, String str4) {
        addViewToParent(str, str2, i2, str3, false, str4);
    }

    void a(String str, boolean z) {
        a(new j(z, str));
    }

    void a(String str) {
        a(new l(str));
    }
}
