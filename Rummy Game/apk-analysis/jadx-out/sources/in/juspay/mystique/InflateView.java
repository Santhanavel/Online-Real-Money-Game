package in.juspay.mystique;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.AdapterView;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.SeekBar;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class InflateView {
    private static final String o = "in.juspay.mystique.InflateView";
    private static final Map<Class<?>, Class<?>> p = new Hashtable();
    private static final Pattern q = Pattern.compile("(?<!\\\\)" + Pattern.quote(Constants.ACCEPT_TIME_SEPARATOR_SP));
    private static final Pattern r = Pattern.compile("(?<!\\\\)" + Pattern.quote(";"));
    private final HashMap<r, Method> a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5680b;
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5681e;
    private PopupMenu f;
    private HashMap<String, Object> g;
    private String h;
    private String i;
    private String j;
    private String k;
    private boolean l;
    private DynamicUI m;
    private in.juspay.mystique.a n;

    class a implements PopupMenu.OnMenuItemClickListener {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "', '" + menuItem.getItemId() + "');");
            return true;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ PopupMenu a;

        b(InflateView inflateView, PopupMenu popupMenu) {
            this.a = popupMenu;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 11) {
                this.a.show();
            }
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "', 'PROGRESS_CHANGED', '" + i + "','" + z + "');");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "', 'START_TRACKING_TOUCH');");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "', 'STOP_TRACKING_TOUCH');");
        }
    }

    class d implements Animator.AnimatorListener {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ObjectAnimator objectAnimator;
            if (!InflateView.this.g.containsKey(this.a) || (objectAnimator = (ObjectAnimator) ((Pair) InflateView.this.g.get(this.a)).second) == null || Build.VERSION.SDK_INT < 11) {
                return;
            }
            objectAnimator.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class e implements TimeInterpolator {
        final /* synthetic */ float[] a;

        e(InflateView inflateView, float[] fArr) {
            this.a = fArr;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            double dPow = Math.pow(2.0d, (-10.0f) * f);
            float[] fArr = this.a;
            return ((float) (dPow * Math.sin((6.283185307179586d / ((double) fArr[0])) * ((double) (f - (fArr[0] / 4.0f)))))) + 1.0f;
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InflateView.this.f.dismiss();
        }
    }

    class g implements TextWatcher {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5685b;

        g(String str) {
            this.f5685b = str;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.a = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.a.equals(charSequence.toString())) {
                return;
            }
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.f5685b + "', '" + ((Object) charSequence) + "');");
        }
    }

    class i implements InputFilter {
        final /* synthetic */ String a;

        i(InflateView inflateView, String str) {
            this.a = str;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (!Pattern.compile(this.a).matcher(String.valueOf(charSequence.charAt(i))).matches()) {
                    return "";
                }
                i++;
            }
            return null;
        }
    }

    class j implements View.OnKeyListener {
        final /* synthetic */ String a;

        j(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + i + "');");
            return false;
        }
    }

    class k implements View.OnLongClickListener {
        final /* synthetic */ String a;

        k(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "');");
            return false;
        }
    }

    class l implements View.OnClickListener {
        final /* synthetic */ String a;

        l(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "');");
        }
    }

    class m implements AdapterView.OnItemClickListener {
        final /* synthetic */ String a;

        m(String str) {
            this.a = str;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "'," + i + ");");
        }
    }

    class n implements View.OnFocusChangeListener {
        final /* synthetic */ String a;

        n(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + z + "');");
        }
    }

    class o implements View.OnTouchListener {
        final /* synthetic */ String a;

        o(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + motionEvent.getX() + "','" + motionEvent.getY() + "');");
            return false;
        }
    }

    class p implements CalendarView.OnDateChangeListener {
        final /* synthetic */ String a;

        p(String str) {
            this.a = str;
        }

        @Override // android.widget.CalendarView.OnDateChangeListener
        public void onSelectedDayChange(CalendarView calendarView, int i, int i2, int i3) {
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + i + "','" + i2 + "','" + i3 + "');");
        }
    }

    class q implements View.OnTouchListener {
        final /* synthetic */ String a;

        q(String str) {
            this.a = str;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            String str;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    InflateView.this.c = motionEvent.getX();
                    InflateView.this.f5681e = motionEvent.getY();
                    float degrees = (float) Math.toDegrees(Math.atan2(InflateView.this.f5681e - InflateView.this.d, InflateView.this.c - InflateView.this.f5680b));
                    if (degrees < 0.0f) {
                        degrees += 360.0f;
                    }
                    if ((degrees < 45.0f || degrees > 135.0f) && (degrees < 225.0f || degrees > 315.0f)) {
                        if (InflateView.this.c - InflateView.this.f5680b > 100.0f) {
                            str = BuildConfig.DISABLE_CONSOLE;
                        } else if (InflateView.this.f5680b - InflateView.this.c > 100.0f) {
                            str = "-1";
                        }
                    } else if (InflateView.this.f5681e - InflateView.this.d > 100.0f) {
                        str = "2";
                    } else if (InflateView.this.d - InflateView.this.f5681e > 100.0f) {
                        str = "-2";
                    }
                }
                InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + str + "');");
                return true;
            }
            InflateView.this.f5680b = motionEvent.getX();
            InflateView.this.d = motionEvent.getY();
            str = "0";
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.a + "','" + str + "');");
            return true;
        }
    }

    private static class r {
        private Class<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5696b;
        private Class<?>[] c;

        public r(Class<?> cls, String str, Class<?>[] clsArr) {
            this.a = cls;
            this.f5696b = str;
            this.c = clsArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || r.class != obj.getClass()) {
                return false;
            }
            r rVar = (r) obj;
            if (this.a.equals(rVar.a) && this.f5696b.equals(rVar.f5696b)) {
                return Arrays.equals(this.c, rVar.c);
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = ((this.a.hashCode() * 31) + this.f5696b.hashCode()) * 31;
            Class<?>[] clsArr = this.c;
            return iHashCode + (clsArr != null ? Arrays.hashCode(clsArr) : 0);
        }
    }

    static {
        p.put(Boolean.class, Boolean.TYPE);
        p.put(Character.class, Character.TYPE);
        p.put(Byte.class, Byte.TYPE);
        p.put(Short.class, Short.TYPE);
        p.put(Integer.class, Integer.TYPE);
        p.put(Long.class, Long.TYPE);
        p.put(Float.class, Float.TYPE);
        p.put(Double.class, Double.TYPE);
        p.put(Void.class, Void.TYPE);
    }

    InflateView(DynamicUI dynamicUI) {
        HashMap<String, Object> map = new HashMap<>();
        this.g = map;
        this.h = "-1";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = false;
        this.m = dynamicUI;
        map.put("duiObj", dynamicUI);
        this.n = new in.juspay.mystique.a(dynamicUI, dynamicUI.b().getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    private TimeInterpolator h(String str) {
        byte b2;
        switch (str) {
            case "ease-in":
                b2 = 0;
                break;
            case "bounce":
                b2 = 3;
                break;
            case "linear":
                b2 = 4;
                break;
            case "ease-out":
                b2 = 1;
                break;
            case "ease-in-out":
                b2 = 2;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return new AccelerateInterpolator();
        }
        if (b2 == 1) {
            return new DecelerateInterpolator();
        }
        if (b2 == 2) {
            return new AccelerateDecelerateInterpolator();
        }
        if (b2 == 3) {
            return new BounceInterpolator();
        }
        if (b2 == 4) {
            return new LinearInterpolator();
        }
        try {
            if (str.contains("[")) {
                String strSubstring = str.substring(0, str.indexOf("["));
                JSONArray jSONArray = new JSONArray(str.substring(str.indexOf("[")));
                int length = jSONArray.length();
                float[] fArr = new float[length];
                for (int i2 = 0; i2 < length; i2++) {
                    fArr[i2] = (float) jSONArray.getDouble(i2);
                }
                return a(strSubstring, fArr);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return new LinearInterpolator();
    }

    private Class<?>[] i(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("_");
        if (a(str, Constants.ACCEPT_TIME_SEPARATOR_SP, 0) != -1 && strArrSplit.length != 2) {
            String[] strArrSplit2 = q.split(str);
            if (strArrSplit2.length > 1) {
                Class<?>[] clsArr = new Class[strArrSplit2.length];
                for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                    clsArr[i2] = (Class) g(strArrSplit2[i2]);
                }
                return clsArr;
            }
        }
        return new Class[]{(Class) g(str)};
    }

    public void convertAndStoreArray(ArrayList<?> arrayList, Class<?> cls, String str, boolean z) {
        int size = arrayList.size();
        if (z) {
            cls = p.get(cls);
        }
        Object objNewInstance = Array.newInstance(cls, size);
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(objNewInstance, i2, arrayList.get(i2));
        }
        this.g.put(str, objNewInstance);
    }

    private Context e() {
        return this.l ? this.m.b() : this.m.a();
    }

    private int f(String str) {
        return q.split(str).length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    private <Any> Any g(String str) {
        if (str != null) {
            String[] strArrA = a(str, "_");
            byte b2 = 0;
            String str2 = strArrA[0];
            switch (str2.hashCode()) {
                case -891988091:
                    if (!str2.equals("strget")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case 98:
                    if (!str2.equals("b")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 102:
                    if (!str2.equals("f")) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                case 105:
                    if (!str2.equals("i")) {
                        b2 = -1;
                    }
                    break;
                case 108:
                    if (!str2.equals("l")) {
                        b2 = -1;
                    } else {
                        b2 = 7;
                    }
                    break;
                case 115:
                    if (!str2.equals("s")) {
                        b2 = -1;
                    } else {
                        b2 = 11;
                    }
                    break;
                case 3184:
                    if (!str2.equals("cs")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 3212:
                    if (!str2.equals("dp")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case 3677:
                    if (!str2.equals("sp")) {
                        b2 = -1;
                    } else {
                        b2 = 6;
                    }
                    break;
                case 98855:
                    if (!str2.equals("ctx")) {
                        b2 = -1;
                    } else {
                        b2 = 10;
                    }
                    break;
                case 99674:
                    if (!str2.equals("dpf")) {
                        b2 = -1;
                    } else {
                        b2 = 9;
                    }
                    break;
                case 102230:
                    if (!str2.equals("get")) {
                        b2 = -1;
                    } else {
                        b2 = 8;
                    }
                    break;
                case 3392903:
                    if (!str2.equals("null")) {
                        b2 = -1;
                    } else {
                        b2 = 12;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                case 1:
                    return (Any) Integer.TYPE;
                case 2:
                    return (Any) Boolean.TYPE;
                case 3:
                case 4:
                    return CharSequence.class;
                case 5:
                    return (Any) Float.TYPE;
                case 6:
                    return Float.class;
                case 7:
                    return (Any) Long.TYPE;
                case 8:
                    Object obj = this.g.get(strArrA[1]);
                    if (obj != null) {
                        return (Any) obj.getClass();
                    }
                    this.m.getLogger().e("WARNING", " isNull : fn__getClassType - " + str + " " + b());
                    this.m.getErrorCallback().onError("WARNING", " isNull : fn__getClassType - " + str + " " + b());
                    break;
                case 9:
                    return (Any) Float.TYPE;
                case 10:
                    return Context.class;
                case 11:
                    return String.class;
                case 12:
                    return null;
                default:
                    try {
                        return (Any) Class.forName(str2);
                    } catch (ClassNotFoundException unused) {
                        this.m.getLogger().e("WARNING", " no class with name " + str2 + " : fn__getClassType - " + str + " " + b());
                        this.m.getErrorCallback().onError("WARNING", " no class with name " + str2 + " : fn__getClassType - " + str + " " + b());
                    }
                    break;
            }
        } else {
            this.m.getLogger().e("WARNING", " isNull : fn__getClassType -  toConvert " + b());
            this.m.getErrorCallback().onError("WARNING", " isNull : fn__getClassType -  toConvert " + b());
        }
        return String.class;
    }

    public static boolean a(Class<?> cls) {
        return p.containsKey(cls);
    }

    public String b() {
        return this.h + " - " + this.j + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.k + " - " + this.i;
    }

    public void c(String str) {
        this.j = str;
    }

    public void d() {
        this.g = new HashMap<>();
    }

    public void a(String str, Object obj) {
        this.g.put(str, obj);
    }

    public <T> T b(String str) {
        return (T) this.g.get(str);
    }

    public boolean c() {
        return this.l;
    }

    public void d(String str) {
        this.h = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    private <Any> Any a(String str, boolean z) {
        if (str != null) {
            this.m.getLogger().d("getValue!", str);
            String[] strArrA = a(str, "_");
            byte b2 = 0;
            String str2 = strArrA[0];
            String str3 = strArrA[1];
            int iIndexOf = str3.indexOf(92);
            String strReplace = str3;
            if (iIndexOf != -1) {
                boolean zContains = str3.contains(";");
                strReplace = str3;
                if (zContains) {
                    strReplace = str3.replace("\\\\;", ";");
                }
            }
            int iIndexOf2 = strReplace.indexOf(92);
            String strReplace2 = strReplace;
            if (iIndexOf2 != -1) {
                boolean zContains2 = strReplace.contains("_");
                strReplace2 = strReplace;
                if (zContains2) {
                    strReplace2 = strReplace.replace("\\\\_", "_");
                }
            }
            int iIndexOf3 = strReplace2.indexOf(92);
            String strReplace3 = strReplace2;
            if (iIndexOf3 != -1) {
                boolean zContains3 = strReplace2.contains(Constants.COLON_SEPARATOR);
                strReplace3 = strReplace2;
                if (zContains3) {
                    strReplace3 = strReplace2.replace("\\\\:", Constants.COLON_SEPARATOR);
                }
            }
            int iIndexOf4 = strReplace3.indexOf(92);
            String str4 = strReplace3;
            if (iIndexOf4 != -1) {
                boolean zContains4 = strReplace3.contains(Constants.ACCEPT_TIME_SEPARATOR_SP);
                str4 = strReplace3;
                if (zContains4) {
                    str4 = (Any) strReplace3.replace("\\\\,", Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            int iIndexOf5 = str4.indexOf(92);
            Object obj = str4;
            if (iIndexOf5 != -1) {
                boolean zContains5 = str4.contains("=");
                obj = str4;
                if (zContains5) {
                    obj = (Any) str4.replace("\\\\=", "=");
                }
            }
            switch (str2.hashCode()) {
                case -891988091:
                    if (!str2.equals("strget")) {
                        b2 = -1;
                    } else {
                        b2 = 11;
                    }
                    break;
                case 98:
                    if (!str2.equals("b")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case 102:
                    if (!str2.equals("f")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 105:
                    if (!str2.equals("i")) {
                        b2 = -1;
                    }
                    break;
                case 108:
                    if (!str2.equals("l")) {
                        b2 = -1;
                    } else {
                        b2 = 7;
                    }
                    break;
                case 115:
                    if (!str2.equals("s")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 3212:
                    if (!str2.equals("dp")) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                case 3677:
                    if (!str2.equals("sp")) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case 98855:
                    if (!str2.equals("ctx")) {
                        b2 = -1;
                    } else {
                        b2 = 9;
                    }
                    break;
                case 99674:
                    if (!str2.equals("dpf")) {
                        b2 = -1;
                    } else {
                        b2 = 6;
                    }
                    break;
                case 102230:
                    if (!str2.equals("get")) {
                        b2 = -1;
                    } else {
                        b2 = 8;
                    }
                    break;
                case 3392903:
                    if (!str2.equals("null")) {
                        b2 = -1;
                    } else {
                        b2 = 10;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    return (Any) Integer.valueOf(Integer.parseInt((String) obj));
                case 1:
                    return (Any) Boolean.valueOf(Boolean.parseBoolean((String) obj));
                case 2:
                    return (Any) Float.valueOf(Float.parseFloat((String) obj));
                case 3:
                    return (Any) obj;
                case 4:
                    if (this.m.b() != null) {
                        return (Any) Float.valueOf(Float.parseFloat((String) obj) * this.m.b().getResources().getDisplayMetrics().scaledDensity);
                    }
                    this.m.getLogger().e("Missing Activity", "getValue sp, it is not  activity, it is applicationContext");
                    return null;
                case 5:
                    return (Any) Integer.valueOf(a(Integer.parseInt((String) obj)));
                case 6:
                    return (Any) Float.valueOf(a(Float.parseFloat((String) obj)));
                case 7:
                    return (Any) Long.valueOf(Long.parseLong((String) obj));
                case 8:
                    return (Any) this.g.get(obj);
                case 9:
                    if (this.l) {
                        return (Any) this.m.b();
                    }
                    if (e() != null) {
                        return (Any) e();
                    }
                    this.m.getLogger().e("Missing Activity", "getValue ctx, it is not  activity, it is applicationContext");
                    return (Any) this.m.b();
                case 10:
                    return null;
                case 11:
                    return (Any) (this.g.get(obj) + "");
                default:
                    return obj;
            }
        }
        this.m.getLogger().e("WARNING", " isNull : fn__getValue - value " + b());
        this.m.getErrorCallback().onError("WARNING", " isNull : fn__getValue - value " + b());
        return null;
    }

    private Object[] b(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("_");
        if (a(str, Constants.ACCEPT_TIME_SEPARATOR_SP, 0) == -1 || strArrSplit.length == 2) {
            arrayList.add(a(str, z));
        } else {
            for (String str2 : q.split(str)) {
                arrayList.add(a(str2, z));
            }
        }
        return arrayList.toArray();
    }

    public void e(String str) {
        this.k = str;
    }

    class h implements TextWatcher {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5686b;
        private final char c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5687e;
        final /* synthetic */ JSONObject f;
        final /* synthetic */ String g;
        final /* synthetic */ EditText h;

        h(JSONObject jSONObject, String str, EditText editText) throws JSONException {
            this.f = jSONObject;
            this.g = str;
            this.h = editText;
            int i = this.f.getInt("separatorRepeat");
            this.a = i;
            this.f5686b = i + 1;
            this.c = this.f.getString("separator").charAt(0);
            this.f5687e = true;
        }

        private String a(char[] cArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < cArr.length; i++) {
                if (cArr[i] != 0) {
                    sb.append(cArr[i]);
                    if (i > 0 && i < cArr.length - 1 && (i + 1) % this.a == 0) {
                        sb.append(this.c);
                    }
                }
            }
            return sb.toString();
        }

        private boolean b(Editable editable) {
            boolean zIsDigit = editable.length() <= 26;
            for (int i = 0; i < editable.length(); i++) {
                zIsDigit &= (i <= 0 || (i + 1) % this.f5686b != 0) ? Character.isDigit(editable.charAt(i)) : this.c == editable.charAt(i);
            }
            return zIsDigit;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() != 0 && this.h.isFocused() && !this.d.equals(editable.toString()) && this.f5687e) {
                boolean z = this.d.length() > editable.length();
                InputFilter[] filters = editable.getFilters();
                editable.setFilters(new InputFilter[0]);
                int selectionStart = this.h.getSelectionStart();
                this.f5687e = false;
                int i = selectionStart + 1;
                if (i % this.f5686b == 0 && z) {
                    editable.delete(selectionStart - 1, selectionStart);
                }
                if (!b(editable)) {
                    editable.replace(0, editable.length(), a(a(editable)));
                    if (editable.length() > 0 && this.c == editable.charAt(editable.length() - 1) && z) {
                        editable.delete(editable.length() - 1, editable.length());
                    }
                }
                if (selectionStart != 0 && selectionStart % this.f5686b == 0 && editable.length() > selectionStart && !z) {
                    this.h.setSelection(i);
                }
                this.f5687e = true;
                editable.setFilters(filters);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.d = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.d.equals(charSequence.toString()) || !this.f5687e) {
                return;
            }
            InflateView.this.m.addJsToWebView("window.callUICallback('" + this.g + "', '" + ((Object) charSequence) + "');");
        }

        private char[] a(Editable editable) {
            char[] cArr = new char[21];
            int i = 0;
            for (int i2 = 0; i2 < editable.length() && i < 21; i2++) {
                char cCharAt = editable.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    cArr[i] = cCharAt;
                    i++;
                }
            }
            return cArr;
        }
    }

    private Method b(Class<?> cls, String str, Class<?>[] clsArr) {
        if ("undefined".equals(str)) {
            return null;
        }
        this.m.getLogger().d(o, "tryMultiAgrumentDeepMatch reached. Beware slow function.. " + cls.toString() + " : " + str + " : " + clsArr.length);
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == clsArr.length && a(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    private void b(JSONObject jSONObject, Object obj) throws Exception {
        obj.getClass().getMethod("addTextChangedListener", TextWatcher.class).invoke(obj, new h(jSONObject, jSONObject.getString("onChange"), (EditText) obj));
    }

    public int a(int i2) {
        if (i2 > 0) {
            return Math.round(i2 * this.m.b().getResources().getDisplayMetrics().density);
        }
        return 0;
    }

    public float a(float f3) {
        if (f3 > 0.0f) {
            return Math.round(f3 * this.m.b().getResources().getDisplayMetrics().density);
        }
        return 0.0f;
    }

    private int a(String str, String str2, int i2) {
        int iIndexOf = str.substring(i2).indexOf(str2);
        if (iIndexOf != -1 && iIndexOf != 0 && iIndexOf < str.length()) {
            int i3 = iIndexOf + i2;
            if (str.charAt(i3 - 1) == '\\') {
                return a(str, str2, i3 + str2.length());
            }
        }
        return iIndexOf == -1 ? iIndexOf : iIndexOf + i2;
    }

    private String[] a(String str, String str2) {
        int iA = a(str, str2, 0);
        return iA == -1 ? new String[]{str} : new String[]{str.substring(0, iA), str.substring(iA + str2.length())};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    private Object a(Object obj, Object obj2, String str, boolean z) throws Exception {
        String str2;
        String str3;
        String str4;
        String str5;
        byte b2;
        this.i = str;
        if (a(str, "->", 0) == -1) {
            if (obj2 == null) {
                if (a(str, Constants.COLON_SEPARATOR, 0) != -1) {
                    return a(obj.getClass(), str).invoke(obj, b(a(str, Constants.COLON_SEPARATOR)[1], z));
                }
                return a(obj.getClass(), str).invoke(obj, new Object[0]);
            }
            if (a(str, Constants.COLON_SEPARATOR, 0) != -1) {
                return a(obj2.getClass(), str).invoke(obj2, b(a(str, Constants.COLON_SEPARATOR)[1], z));
            }
            return a(obj2.getClass(), str).invoke(obj2, new Object[0]);
        }
        String str6 = a(str, "->")[0];
        if (a(str6, "_", 0) == -1 || !str6.substring(0, 3).equals("get")) {
            str2 = null;
        } else {
            String[] strArrA = a(str6, "_");
            str2 = strArrA[1];
            str6 = strArrA[0];
        }
        if (a(str, Constants.COLON_SEPARATOR, 0) != -1) {
            str3 = a(str, "->")[1];
            String[] strArrA2 = a(str3, Constants.COLON_SEPARATOR);
            str4 = strArrA2[0];
            str5 = strArrA2[1];
        } else {
            str3 = a(str, "->")[1];
            str4 = str3;
            str5 = null;
        }
        switch (str6) {
            case "parent":
                b2 = 2;
                break;
            case "ctx":
                b2 = 3;
                break;
            case "get":
                b2 = 4;
                break;
            case "infl":
                b2 = 0;
                break;
            case "this":
                b2 = 1;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            Method methodA = a(InflateView.class, str3);
            if (str5 != null) {
                if (methodA != null) {
                    return methodA.invoke(this, b(str5, z));
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - infl  classMethodDetails " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - infl  classMethodDetails " + str3 + " " + b());
            } else {
                if (methodA != null) {
                    return methodA.invoke(this, new Object[0]);
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - infl classMethodDetails  " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - infl classMethodDetails  " + str3 + " " + b());
            }
        } else if (b2 == 1) {
            Method methodA2 = a(obj.getClass(), str3);
            if (str5 != null) {
                if (methodA2 != null) {
                    return methodA2.invoke(obj, b(str5, z));
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - classMethodDetails  " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - classMethodDetails  " + str3 + " " + b());
            } else {
                if (methodA2 != null) {
                    return methodA2.invoke(obj, new Object[0]);
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - this  classMethodDetails " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - this  classMethodDetails " + str3 + " " + b());
            }
        } else if (b2 == 2) {
            Method methodA3 = a(obj.getClass(), str3);
            if (str5 != null) {
                if (methodA3 != null) {
                    return methodA3.invoke(obj, b(str5, z));
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - parent  classMethodDetails " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - parent  classMethodDetails " + str3 + " " + b());
            } else {
                if (methodA3 != null) {
                    return methodA3.invoke(obj, new Object[0]);
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - parent  classMethodDetails " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - parent classMethodDetails  " + str3 + " " + b());
            }
        } else if (b2 == 3) {
            Context contextA = this.m.a();
            if (contextA == null) {
                contextA = this.m.b();
            }
            if (contextA != null) {
                Method methodA4 = a(contextA.getClass(), str3);
                if (str5 != null) {
                    if (methodA4 != null) {
                        return methodA4.invoke(contextA, b(str5, z));
                    }
                    this.m.getLogger().e("WARNING", " isNull : fn__runCommand - ctx  classMethodDetails " + str3 + " " + b());
                    this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - ctx  classMethodDetails " + str3 + " " + b());
                } else {
                    if (methodA4 != null) {
                        return methodA4.invoke(contextA, new Object[0]);
                    }
                    this.m.getLogger().e("WARNING", " isNull : fn__runCommand - ctx classMethodDetails  " + str3 + " " + b());
                    this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - ctx classMethodDetails  " + str3 + " " + b());
                }
            } else {
                this.m.getLogger().e("Missing Activity", "ctx, it is not  activity, it is applicationContext");
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - ctx classMethodDetails  " + str3 + " " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - ctx classMethodDetails  " + str3 + " " + b());
            }
        } else if (b2 != 4) {
            if (a(str4, "var_", 0) != -1) {
                Field declaredField = Class.forName(str4).getDeclaredField(a(str4, "_")[1]);
                declaredField.setAccessible(true);
                declaredField.set(null, a(a(str3, Constants.COLON_SEPARATOR)[1], z));
            } else if (!str3.equals("new") && !a(str3, Constants.COLON_SEPARATOR)[0].equals("new")) {
                Method methodA5 = a(Class.forName(str6), str3);
                if (methodA5 != null) {
                    if (methodA5.getName().equals("forName")) {
                        return Class.forName((String) a(str5, z));
                    }
                    if (str5 != null) {
                        return methodA5.invoke(null, b(str5, z));
                    }
                    return methodA5.invoke(null, new Object[0]);
                }
            } else if (str5 != null) {
                if (str6.equals("in.juspay.mystique.DuiInvocationHandler")) {
                    b(str5, z);
                } else {
                    Class<?>[] clsArrI = i(str5);
                    Constructor<?>[] constructors = Class.forName(str6).getConstructors();
                    for (Constructor<?> constructor : constructors) {
                        if (constructor.getParameterTypes().length == f(str5) && a(constructor.getParameterTypes(), clsArrI)) {
                            return constructor.newInstance(b(str5, z));
                        }
                    }
                }
            } else {
                return Class.forName(str6).newInstance();
            }
        } else if (str2 != null) {
            Object obj3 = this.g.get(str2);
            if (a(str4, "_", 0) == -1 && obj3 != null) {
                Method methodA6 = a(obj3.getClass(), str3);
                if (str5 != null) {
                    if (methodA6 != null) {
                        return methodA6.invoke(obj3, b(str5, z));
                    }
                    this.m.getLogger().e("WARNING", " isNull : fn__runCommand - get classMethodDetails " + str3 + " " + b());
                    this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - get classMethodDetails " + str3 + " " + b());
                } else {
                    if (methodA6 != null) {
                        return methodA6.invoke(obj3, new Object[0]);
                    }
                    this.m.getLogger().e("WARNING", " isNull : fn__runCommand - get classMethodDetails : " + str3 + " " + b());
                    this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - get classMethodDetails : " + str3 + " " + b());
                }
            } else {
                if (obj3 != null) {
                    return a(this.g.get(str2), a(str4, "_")[1], a(str3, Constants.COLON_SEPARATOR)[1], z);
                }
                this.m.getLogger().e("WARNING", " isNull : fn__runCommand - get_" + str2 + " is null " + b());
                this.m.getErrorCallback().onError("WARNING", " isNull : fn__runCommand - get_" + str2 + " is null " + b());
            }
        }
        return obj2;
    }

    public Object a(Object obj, String str, boolean z) throws Exception {
        Object objA = null;
        for (String str2 : r.split(str)) {
            if (!str2.equals("")) {
                if (a(str2, "=", 0) != -1) {
                    String[] strArrA = a(str2, "=");
                    String str3 = a(strArrA[0], "_")[1];
                    Object objA2 = a(obj, objA, strArrA[1], z);
                    this.g.put(str3, objA2);
                    this.m.getLogger().d(o, "setting " + str3 + " to " + objA2);
                } else {
                    objA = a(obj, objA, str2, z);
                }
            }
        }
        return obj;
    }

    private boolean a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            if (clsArr2[i2] != null && clsArr[i2] != null && ((!clsArr[i2].equals(Object.class) || clsArr2[i2].isPrimitive()) && !clsArr[i2].equals(clsArr2[i2]))) {
                if (clsArr[i2].isPrimitive() && !clsArr2[i2].isArray()) {
                    try {
                        if (!((Class) clsArr2[i2].getField("TYPE").get(null)).equals(clsArr[i2])) {
                            return false;
                        }
                    } catch (NoSuchFieldException unused) {
                        return false;
                    } catch (Exception unused2) {
                        return true;
                    }
                } else if (clsArr[i2].equals(ClassLoader.class)) {
                    if (clsArr2[i2].getName().equals("dalvik.system.PathClassLoader")) {
                        return true;
                    }
                } else if (!clsArr[i2].equals(clsArr2[i2]) || !clsArr[i2].isAssignableFrom(clsArr2[i2])) {
                    return false;
                }
            }
        }
        return true;
    }

    private Method a(Class<?> cls, String str, Class<?>[] clsArr) throws Exception {
        return cls.getMethod(str, clsArr);
    }

    private Method a(Class<?> cls, String str, Class<?> cls2) {
        if (a(cls2)) {
            try {
                return cls.getMethod(str, p.get(cls2));
            } catch (NoSuchMethodException unused) {
            }
        }
        do {
            for (Class<?> cls3 : cls2.getInterfaces()) {
                try {
                    return cls.getMethod(str, cls3);
                } catch (NoSuchMethodException unused2) {
                }
            }
            try {
                return cls.getMethod(str, cls2);
            } catch (NoSuchMethodException unused3) {
                cls2 = cls2.getSuperclass();
            }
        } while (cls2 != null);
        this.m.getLogger().e(o, "Never reach here");
        return null;
    }

    private Method a(Class<?> cls, String str) throws Exception {
        String str2;
        String str3;
        Method methodB;
        if (cls == null) {
            return null;
        }
        if (a(str, Constants.COLON_SEPARATOR, 0) != -1) {
            String[] strArrA = a(str, Constants.COLON_SEPARATOR);
            str2 = strArrA[0];
            str3 = strArrA[1];
        } else {
            str2 = str;
            str3 = null;
        }
        Class<?>[] clsArrI = str3 != null ? i(str3) : null;
        r rVar = new r(cls, str2, clsArrI);
        if (this.a.containsKey(rVar)) {
            return this.a.get(rVar);
        }
        try {
            methodB = a(cls, str2, clsArrI);
        } catch (NoSuchMethodException unused) {
            if (clsArrI != null && clsArrI.length == 1) {
                methodB = a(cls, str2, clsArrI[0]);
            } else {
                methodB = b(cls, str2, clsArrI);
            }
        }
        this.a.put(rVar, methodB);
        return methodB;
    }

    private Object a(Object obj, String str, String str2, boolean z) throws IllegalAccessException {
        Field field;
        try {
            field = obj.getClass().getField(str);
        } catch (NoSuchFieldException unused) {
            Field field2 = null;
            for (Field field3 : obj.getClass().getFields()) {
                if (field3.getName().equals(str)) {
                    field2 = field3;
                }
            }
            field = field2;
        }
        if (field != null) {
            field.set(obj, a(str2, z));
        } else {
            this.m.getLogger().d(o, "Couldn't set field for " + str);
        }
        return obj;
    }

    public void a(String str, JSONObject jSONObject, Object obj, boolean z) {
        Object objA = obj;
        try {
            if ("inlineAnimation".equals(str)) {
                this.n.a(objA, new JSONArray(jSONObject.getString(str)), jSONObject);
                return;
            }
            if ("listItem".equals(str) && jSONObject.has("listData")) {
                if (this.m.a() == null) {
                    this.m.getLogger().e("Missing Activity", "listData, it is not  activity, it is applicationContext");
                    return;
                }
                if (objA instanceof ListView) {
                    ListView listView = (ListView) objA;
                    listView.setDivider(null);
                    Renderer renderer = this.m.getJsInterface().getRenderer();
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("listItem"));
                    listView.setAdapter((ListAdapter) new in.juspay.mystique.d(this.m.a(), renderer, jSONObject2.getJSONObject("itemView"), jSONObject2.getJSONArray("holderViews"), new JSONArray(jSONObject.getString("listData")), this.m));
                    return;
                }
                return;
            }
            if ("listData".equals(str)) {
                if (objA instanceof ListView) {
                    ListView listView2 = (ListView) objA;
                    JSONArray jSONArray = new JSONArray(jSONObject.getString("listData"));
                    if (listView2.getAdapter() instanceof in.juspay.mystique.d) {
                        in.juspay.mystique.d dVar = (in.juspay.mystique.d) listView2.getAdapter();
                        dVar.a(jSONArray);
                        dVar.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.m.getHandler() == null || !this.m.getHandler().a(str, jSONObject, objA)) {
                if (str.equals("pattern")) {
                    Method method = obj.getClass().getMethod("setFilters", InputFilter[].class);
                    String[] strArrSplit = jSONObject.getString("pattern").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    method.invoke(objA, new InputFilter[]{new i(this, strArrSplit[0]), new InputFilter.LengthFilter(strArrSplit.length == 1 ? 10000 : Integer.parseInt(strArrSplit[1].trim()))});
                }
                if (str.equals("onKeyUp")) {
                    obj.getClass().getMethod("setOnKeyListener", View.OnKeyListener.class).invoke(objA, new j(jSONObject.getString("onKeyUp")));
                }
                if (str.equals("onLongPress")) {
                    obj.getClass().getMethod("setOnLongClickListener", View.OnLongClickListener.class).invoke(objA, new k(jSONObject.getString("onLongPress")));
                }
                if (str.equals("onClick")) {
                    obj.getClass().getMethod("setOnClickListener", View.OnClickListener.class).invoke(objA, new l(jSONObject.getString("onClick")));
                }
                if (str.equals("onItemClick")) {
                    if (!(objA instanceof ListView)) {
                        return;
                    } else {
                        ((ListView) objA).setOnItemClickListener(new m(jSONObject.getString("onItemClick")));
                    }
                }
                if (str.equals("onChange")) {
                    if (jSONObject.has("separator")) {
                        b(jSONObject, objA);
                    } else {
                        a(jSONObject, objA);
                    }
                }
                if (str.equals("onFocus")) {
                    obj.getClass().getMethod("setOnFocusChangeListener", View.OnFocusChangeListener.class).invoke(objA, new n(jSONObject.getString("onFocus")));
                }
                if (str.equals("onTouch")) {
                    obj.getClass().getMethod("setOnTouchListener", View.OnTouchListener.class).invoke(objA, new o(jSONObject.getString("onTouch")));
                }
                if (str.equals("onDateChange")) {
                    String string = jSONObject.getString("onDateChange");
                    if (Build.VERSION.SDK_INT >= 11) {
                        obj.getClass().getMethod("setOnDateChangeListener", CalendarView.OnDateChangeListener.class).invoke(objA, new p(string));
                    }
                }
                if (str.equals("onSwipe")) {
                    obj.getClass().getMethod("setOnTouchListener", View.OnTouchListener.class).invoke(objA, new q(jSONObject.getString("onSwipe")));
                }
                if (str.equals("popupMenu") && Build.VERSION.SDK_INT >= 11) {
                    if (this.m.a() == null) {
                        this.m.getLogger().e("Missing Activity", "popupMenu, it is not  activity, it is applicationContext");
                        return;
                    }
                    String[] strArrSplit2 = jSONObject.getString("popupMenu").split(q.toString());
                    String string2 = jSONObject.getString("onMenuItemClick");
                    this.f = new PopupMenu(this.m.a(), (View) objA);
                    for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                        if (strArrSplit2[i2].contains("\\") && strArrSplit2[i2].contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            strArrSplit2[i2] = strArrSplit2[i2].replace("\\\\,", Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        this.f.getMenu().add(0, i2, 0, strArrSplit2[i2]);
                    }
                    this.f.setOnMenuItemClickListener(new a(string2));
                    ((View) objA).setOnClickListener(new b(this, this.f));
                }
                if (str.equals("onSeekBarChanged")) {
                    obj.getClass().getMethod("setOnSeekBarChangeListener", SeekBar.OnSeekBarChangeListener.class).invoke(objA, new c(jSONObject.getString("onSeekBarChanged")));
                }
                if (str.equals("runInUI")) {
                    objA = a(objA, jSONObject.getString(str), z);
                }
                if (str.equals("animation")) {
                    a(objA, new JSONArray(jSONObject.getString("animation")));
                }
                if (str.equals("afterRender")) {
                    this.m.addJsToWebView("javascript:window.callUICallback('" + jSONObject.getString("afterRender") + "', '" + jSONObject.getString("id") + "');");
                }
                if (str.equals("feedback")) {
                    this.m.addJsToWebView("javascript:window.callUICallback('" + jSONObject.getString("feedback") + "', '" + jSONObject.getString("id") + "', 'feedback');");
                }
            }
        } catch (Exception e2) {
            this.m.getErrorCallback().onException("WARNING", " excep: fn__parseKeys  - " + b(), e2);
        }
    }

    public void a(Object obj, JSONArray jSONArray) throws JSONException {
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            JSONArray jSONArray2 = new JSONArray(jSONObject.getString("props"));
            String string = jSONObject.has("id") ? jSONObject.getString("id") : "";
            String string2 = jSONObject.has("onEnd") ? jSONObject.getString("onEnd") : "";
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[jSONArray2.length()];
            int i3 = 0;
            while (i3 < jSONArray2.length()) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                float f3 = (float) jSONObject2.getDouble("from");
                int i4 = i2;
                float f4 = (float) jSONObject2.getDouble("to");
                String string3 = jSONObject2.getString("prop");
                if (Build.VERSION.SDK_INT >= 11) {
                    propertyValuesHolderArr[i3] = PropertyValuesHolder.ofFloat(string3, f3, f4);
                }
                i3++;
                i2 = i4;
            }
            int i5 = i2;
            ObjectAnimator objectAnimatorA = a(obj, propertyValuesHolderArr, jSONObject);
            Pair pair = new Pair(Integer.valueOf(((View) obj).getId()), objectAnimatorA);
            this.g.put("M_anim_" + string, pair);
            if (jSONObject.has("onEnd") && Build.VERSION.SDK_INT >= 11) {
                objectAnimatorA.addListener(new d("M_anim_" + string2));
            }
            i2 = i5 + 1;
        }
    }

    public Pair<String, ObjectAnimator> a(String str) {
        String str2 = "M_anim_" + str;
        if (this.g.containsKey(str2)) {
            return (Pair) this.g.get(str2);
        }
        return null;
    }

    private ObjectAnimator a(Object obj, PropertyValuesHolder[] propertyValuesHolderArr, JSONObject jSONObject) throws JSONException {
        float f3 = jSONObject.has("duration") ? (float) jSONObject.getDouble("duration") : 0.0f;
        float f4 = jSONObject.has("delay") ? (float) jSONObject.getDouble("delay") : 0.0f;
        boolean z = false;
        int i2 = jSONObject.has("repeatCount") ? jSONObject.getInt("repeatCount") : 0;
        if (jSONObject.has("startImmediate") && jSONObject.getBoolean("startImmediate")) {
            z = true;
        }
        String string = jSONObject.has("easing") ? jSONObject.getString("easing") : "linear";
        if (Build.VERSION.SDK_INT < 11) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration((long) f3);
        objectAnimatorOfPropertyValuesHolder.setStartDelay((long) f4);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(i2);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(h(string));
        if (z) {
            objectAnimatorOfPropertyValuesHolder.start();
        }
        return objectAnimatorOfPropertyValuesHolder;
    }

    private TimeInterpolator a(String str, float[] fArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            byte b2 = -1;
            int iHashCode = str.hashCode();
            if (iHashCode != -1392296225) {
                if (iHashCode == -895679987 && str.equals("spring")) {
                    b2 = 1;
                }
            } else if (str.equals("bezier")) {
                b2 = 0;
            }
            if (b2 == 0) {
                return new PathInterpolator(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            if (b2 == 1) {
                return new e(this, fArr);
            }
        }
        return new LinearInterpolator();
    }

    @TargetApi(14)
    public void a() {
        if (this.m.a() != null) {
            this.m.a().runOnUiThread(new f());
        } else {
            this.m.getLogger().e("Missing Activity", "dismissPopUp, it is not  activity, it is applicationContext");
        }
    }

    private void a(JSONObject jSONObject, Object obj) throws Exception {
        obj.getClass().getMethod("addTextChangedListener", TextWatcher.class).invoke(obj, new g(jSONObject.getString("onChange")));
    }

    public void a(boolean z) {
        this.l = z;
    }
}
