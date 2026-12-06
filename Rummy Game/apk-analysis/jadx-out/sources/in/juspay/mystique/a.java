package in.juspay.mystique;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DynamicUI f5728b;
    private WeakHashMap<View, HashMap<String, b>> d = new WeakHashMap<>();
    private WeakHashMap<View, C0321a> c = new WeakHashMap<>();

    class b {
        private WeakReference<View> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f5730b;
        private JSONObject c;
        private ObjectAnimator d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<PropertyValuesHolder> f5731e = new ArrayList<>();

        /* JADX INFO: renamed from: in.juspay.mystique.a$b$a, reason: collision with other inner class name */
        class C0322a implements Animator.AnimatorListener {
            final /* synthetic */ C0321a a;

            C0322a(C0321a c0321a) {
                this.a = c0321a;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.a.a() != null) {
                    a.this.f5728b.addJsToWebView("window.callUICallback('" + this.a.a() + "','" + b.this.a() + "');");
                }
                animator.removeListener(this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (this.a.b() != null) {
                    a.this.f5728b.addJsToWebView("window.callUICallback('" + this.a.b() + "','" + b.this.a() + "');");
                }
            }
        }

        public b(JSONObject jSONObject, View view) {
            this.a = new WeakReference<>(view);
            this.f5730b = jSONObject;
        }

        private void e() {
            if (this.a.get() == null) {
                return;
            }
            View view = this.a.get();
            this.f5731e = new ArrayList<>();
            ObjectAnimator objectAnimator = new ObjectAnimator();
            this.d = objectAnimator;
            objectAnimator.setTarget(view);
            this.d.setInterpolator(f());
            this.d.setDuration((int) a.this.a(this.f5730b, "duration", 0.0f, 1.0f));
            this.d.setStartDelay((int) a.this.a(this.f5730b, "delay", 0.0f, 1.0f));
            this.d.setRepeatCount((int) a.this.a(this.f5730b, "repeatCount", 0.0f, 1.0f));
            if (this.f5730b.has("repeatMode")) {
                this.d.setRepeatMode("reverse".equals(a.this.a(this.f5730b, "repeatMode", (String) null)) ? 2 : 1);
            }
            a(View.ALPHA, view.getAlpha(), "fromAlpha", "toAlpha");
            a(View.ROTATION, view.getRotation(), "fromRotation", "toRotation");
            a(View.ROTATION_X, view.getRotationX(), "fromRotationX", "toRotationX");
            a(View.ROTATION_Y, view.getRotationY(), "fromRotationY", "toRotationY");
            a(View.SCALE_X, view.getScaleX(), "fromScaleX", "toScaleX");
            a(View.SCALE_Y, view.getScaleY(), "fromScaleY", "toScaleY");
            a(View.TRANSLATION_X, view.getTranslationX(), "fromX", "toX");
            a(View.TRANSLATION_Y, view.getTranslationY(), "fromY", "toY");
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f5731e.size()];
            for (int i = 0; i < this.f5731e.size(); i++) {
                propertyValuesHolderArr[i] = this.f5731e.get(i);
            }
            this.d.setValues(propertyValuesHolderArr);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0051  */
        private Interpolator f() {
            byte b2;
            String strA = a.this.a(this.f5730b, "interpolator", "linear");
            int iHashCode = strA.hashCode();
            if (iHashCode != -1965056864) {
                if (iHashCode != -1383205240) {
                    if (iHashCode != -1310315117) {
                        if (iHashCode == 1360213211 && strA.equals("easeinout")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                    } else if (strA.equals("easein")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                } else if (strA.equals("bounce")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (strA.equals("easeout")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                return new BounceInterpolator();
            }
            if (b2 == 1) {
                return new AccelerateInterpolator();
            }
            if (b2 == 2) {
                return new DecelerateInterpolator();
            }
            if (b2 == 3) {
                return new AccelerateDecelerateInterpolator();
            }
            if (strA.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String[] strArrSplit = strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
                for (int i = 0; i < strArrSplit.length; i++) {
                    fArr[i] = Float.parseFloat(strArrSplit[i]);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    return new PathInterpolator(fArr[0], fArr[1], fArr[2], fArr[3]);
                }
            }
            return new LinearInterpolator();
        }

        private void g() {
            b(View.ALPHA, 1.0f, "fromAlpha", "toAlpha");
            b(View.ROTATION, 0.0f, "fromRotation", "toRotation");
            b(View.ROTATION_X, 0.0f, "fromRotationX", "toRotationX");
            b(View.ROTATION_Y, 0.0f, "fromRotationY", "toRotationY");
            b(View.SCALE_X, 1.0f, "fromScaleX", "toScaleX");
            b(View.SCALE_Y, 1.0f, "fromScaleY", "toScaleY");
            b(View.TRANSLATION_X, 0.0f, "fromX", "toX");
            b(View.TRANSLATION_Y, 0.0f, "fromY", "toY");
        }

        private void h() {
            if (a.this.f5728b == null) {
                return;
            }
            C0321a c0321a = (C0321a) a.this.c.get(this.a.get());
            if (c0321a.a() == null && c0321a.b() == null) {
                return;
            }
            this.d.addListener(new C0322a(c0321a));
        }

        public String a() {
            return a.this.a(this.f5730b, "tag", "untagged");
        }

        public void b() {
            d();
            g();
        }

        public void c() {
            e();
            h();
            this.d.start();
        }

        public void d() {
            if (this.d.isRunning()) {
                this.d.cancel();
            }
        }

        public void a(JSONObject jSONObject, Boolean bool) {
            if (bool.booleanValue() || !a(jSONObject)) {
                d();
                this.c = jSONObject;
                g();
                this.c = null;
                this.f5730b = jSONObject;
                c();
            }
        }

        private void b(Property<View, Float> property, float f, String... strArr) {
            if (a.this.a(this.f5730b, strArr)) {
                JSONObject jSONObject = this.c;
                if (jSONObject == null || !a.this.a(jSONObject, strArr)) {
                    property.set(this.a.get(), Float.valueOf(f));
                }
            }
        }

        private boolean a(JSONObject jSONObject) {
            ArrayList arrayListA = a.this.a(this.f5730b);
            for (String str : a.this.a(jSONObject)) {
                if (!arrayListA.contains(str) || !a.this.a(this.f5730b, str, "").equals(a.this.a(jSONObject, str, (String) null))) {
                    return false;
                }
                arrayListA.remove(str);
            }
            return arrayListA.size() == 0;
        }

        private void a(Property<View, Float> property, float f, String... strArr) {
            if (a.this.a(this.f5730b, strArr)) {
                float f3 = (property == View.TRANSLATION_Y || property == View.TRANSLATION_X) ? a.this.a : 1.0f;
                float[] fArr = new float[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    fArr[i] = a.this.a(this.f5730b, strArr[i], f, f3);
                }
                this.f5731e.add(PropertyValuesHolder.ofFloat(property, fArr));
            }
        }
    }

    public a(DynamicUI dynamicUI, float f) {
        this.a = f;
        this.f5728b = dynamicUI;
    }

    private Boolean b(JSONObject jSONObject) {
        if (!jSONObject.has("resetAnimation")) {
            return Boolean.FALSE;
        }
        try {
            return Boolean.valueOf(jSONObject.getBoolean("resetAnimation"));
        } catch (JSONException unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: in.juspay.mystique.a$a, reason: collision with other inner class name */
    class C0321a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5729b;
        private String c;

        C0321a() {
        }

        void a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.c = a.this.a(jSONObject, "onAnimationEnd", this.c);
            this.a = a.this.a(jSONObject, "onAnimationStart", this.a);
            this.f5729b = a.this.a(jSONObject, "onAnimationUpdate", this.f5729b);
        }

        public String b() {
            return this.a;
        }

        public String a() {
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(JSONObject jSONObject, String str, float f, float f3) {
        try {
            return (float) (((double) f3) * jSONObject.getDouble(str));
        } catch (JSONException unused) {
            return f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<String> a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList<String> arrayList = new ArrayList<>();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        return arrayList;
    }

    private JSONObject a(JSONArray jSONArray, int i) {
        try {
            return jSONArray.getJSONObject(i);
        } catch (JSONException unused) {
            return null;
        }
    }

    public void a(Object obj, JSONArray jSONArray, JSONObject jSONObject) {
        if (obj instanceof View) {
            a(obj);
            View view = (View) obj;
            a(view, jSONObject);
            a(view, jSONArray, b(jSONObject));
        }
    }

    private void a(View view, JSONArray jSONArray, Boolean bool) {
        HashMap<String, b> map = this.d.get(view);
        if (map == null) {
            map = new HashMap<>();
            this.d.put(view, map);
        }
        HashMap map2 = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectA = a(jSONArray, i);
            if (jSONObjectA != null) {
                String strA = a(jSONObjectA, "name", "");
                if (map.containsKey(strA)) {
                    map.get(strA).a(jSONObjectA, bool);
                } else {
                    b bVar = new b(jSONObjectA, view);
                    bVar.c();
                    map.put(strA, bVar);
                }
                map2.put(strA, Boolean.TRUE);
            }
        }
        for (String str : new ArrayList(map.keySet())) {
            if (!map2.containsKey(str)) {
                map.get(str).b();
                map.remove(str);
            }
        }
    }

    private void a(View view, JSONObject jSONObject) {
        C0321a c0321a = this.c.get(view);
        if (c0321a == null) {
            c0321a = new C0321a();
        }
        c0321a.a(jSONObject);
        this.c.put(view, c0321a);
    }

    private void a(Object obj) {
        if (!(obj instanceof View)) {
            throw new Error("Instance object is not a view");
        }
    }
}
