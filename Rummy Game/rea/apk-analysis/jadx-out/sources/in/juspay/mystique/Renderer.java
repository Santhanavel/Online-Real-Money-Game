package in.juspay.mystique;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Renderer {
    private DynamicUI c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, ViewGroup> f5726b = new HashMap<>();
    private HashMap<String, View> a = new HashMap<>();

    private static class a {
        ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f5727b;

        a(ViewGroup viewGroup, View view) {
            this.a = viewGroup;
            this.f5727b = view;
        }
    }

    Renderer(DynamicUI dynamicUI) {
        this.c = dynamicUI;
    }

    public void a() {
        this.c.c().a();
    }

    public void b(String str, JSONObject jSONObject) throws Exception {
        this.c.c().c(str);
        if (jSONObject.has("node_id")) {
            this.c.c().d(jSONObject.getString("node_id"));
        }
        if (jSONObject.has("__filename")) {
            this.c.c().e(jSONObject.getString("__filename"));
        }
    }

    public InflateView c() {
        return this.c.c();
    }

    public View createView(JSONObject jSONObject) throws Exception {
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject("props");
        if (jSONObject.has("props")) {
            b(string, jSONObject2);
        }
        Object objA = a(string);
        Iterator<String> itKeys = jSONObject2.keys();
        InflateView inflateView = new InflateView(this.c);
        inflateView.a(true);
        while (itKeys.hasNext()) {
            this.c.c().a(itKeys.next(), jSONObject2, objA, inflateView.c());
        }
        JSONArray jSONArray = jSONObject.getJSONArray("children");
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                View viewCreateView = createView(jSONArray.getJSONObject(i));
                if (viewCreateView != null) {
                    ((ViewGroup) objA).addView(viewCreateView);
                }
            }
        }
        return (View) objA;
    }

    public void a(JSONObject jSONObject, ViewGroup viewGroup, boolean z, String str) throws Exception {
        HashMap<String, View> map;
        if (str == null) {
            str = "default";
        }
        this.f5726b.put(str, viewGroup);
        LinkedList linkedList = new LinkedList();
        InflateView inflateView = new InflateView(this.c);
        inflateView.a(true);
        View viewA = a(jSONObject, linkedList, inflateView.c());
        if (z && (map = this.a) != null && map.get(str) != viewA) {
            a(this.a.get(str), str);
        }
        a(linkedList);
        b(viewA, str);
        this.a.put(str, viewA);
    }

    private void b(View view, String str) {
        ViewGroup viewGroup = this.f5726b.get(str);
        if (view != null && viewGroup != null) {
            viewGroup.addView(view);
            return;
        }
        this.c.getErrorCallback().onError("ERROR", " isNull : fn__Render -  instance null " + b());
    }

    public String b() {
        return this.c.c().b();
    }

    private void a(Queue<a> queue) {
        while (!queue.isEmpty()) {
            a aVarPoll = queue.poll();
            aVarPoll.a.addView(aVarPoll.f5727b);
        }
    }

    public void a(String str, JSONObject jSONObject, int i, boolean z, String str2) throws Exception {
        int identifier = this.c.b().getResources().getIdentifier(str, "id", this.c.b().getPackageName());
        if (i >= 0 && this.c.a(str2) != null) {
            ViewGroup viewGroup = (ViewGroup) this.c.a(str2).findViewById(identifier);
            if (z) {
                viewGroup.removeAllViews();
            }
            LinkedList linkedList = new LinkedList();
            InflateView inflateView = new InflateView(this.c);
            inflateView.a(true);
            View viewA = a(jSONObject, linkedList, inflateView.c());
            a(linkedList);
            if (viewA != null) {
                viewGroup.addView(viewA, i);
                return;
            }
            this.c.getErrorCallback().onError("ERROR", " isNull : fn__addViewToParent - child null " + b());
            return;
        }
        if (this.c.a(str2) == null) {
            this.c.getLogger().e("Missing Container", "addViewToParent, InflateView, it is not  activity, it is applicationContext");
        }
        if (jSONObject.has("props")) {
            b(jSONObject.getString("type"), jSONObject.getJSONObject("props"));
        }
        this.c.getErrorCallback().onError("ERROR", " isNull : fn__addViewToParent - negative index " + b());
    }

    public void a(String str, JSONObject jSONObject) throws Exception {
        InflateView inflateView = new InflateView(this.c);
        inflateView.a(true);
        this.c.addToScreenMap(str, a(jSONObject, inflateView));
    }

    public void a(String str, String str2, int i, boolean z, String str3) {
        int identifier = this.c.b().getResources().getIdentifier(str, "id", this.c.b().getPackageName());
        if (i >= 0) {
            ViewGroup viewGroup = (ViewGroup) this.c.a(str3).findViewById(identifier);
            if (z) {
                viewGroup.removeAllViews();
            }
            View view = (View) this.c.getViewFromScreenName(str2);
            if (view != null) {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                viewGroup.addView(view, i);
                return;
            } else {
                this.c.getErrorCallback().onError("ERROR", " isNull : fn__addViewToParent - child null " + b());
                return;
            }
        }
        this.c.getErrorCallback().onError("ERROR", " isNull : fn__addViewToParent - negative index " + b());
    }

    private View a(JSONObject jSONObject, InflateView inflateView) throws Exception {
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject("props");
        if (jSONObject.has("props")) {
            b(string, jSONObject2);
        }
        Object objA = a(string);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            inflateView.a(itKeys.next(), jSONObject2, objA, inflateView.c());
        }
        JSONArray jSONArray = jSONObject.getJSONArray("children");
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                View viewA = a(jSONArray.getJSONObject(i), inflateView);
                if (viewA != null && objA != null) {
                    ((ViewGroup) objA).addView(viewA);
                }
            }
        }
        return (View) objA;
    }

    private View a(JSONObject jSONObject, Queue<a> queue, boolean z) throws Exception {
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject("props");
        if (jSONObject.has("props")) {
            b(string, jSONObject2);
        }
        Object objA = a(string);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            this.c.c().a(itKeys.next(), jSONObject2, objA, z);
        }
        JSONArray jSONArray = jSONObject.getJSONArray("children");
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                View viewA = a(jSONArray.getJSONObject(i), queue, z);
                if (viewA != null && objA != null) {
                    queue.add(new a((ViewGroup) objA, viewA));
                }
            }
        }
        return (View) objA;
    }

    private Object a(String str) throws Exception {
        Context contextB = this.c.b();
        if (contextB != null) {
            switch (str) {
                case "android.widget.RelativeLayout":
                    return new RelativeLayout(contextB);
                case "android.widget.LinearLayout":
                    return new LinearLayout(contextB);
                case "android.widget.FrameLayout":
                    return new FrameLayout(contextB);
                case "android.widget.ScrollView":
                    return new ScrollView(contextB);
                case "android.widget.TextView":
                    return new TextView(contextB);
                case "android.widget.Button":
                    return new Button(contextB);
                case "android.widget.EditText":
                    return new EditText(contextB);
                case "android.widget.ImageView":
                    return new ImageView(contextB);
                case "android.widget.ImageButton":
                    return new ImageButton(contextB);
                case "android.widget.CheckBox":
                    return new CheckBox(contextB);
                case "android.widget.RadioButton":
                    return new RadioButton(contextB);
                default:
                    return Class.forName(str).getConstructor(Context.class).newInstance(contextB);
            }
        }
        this.c.getLogger().e("Missing Context", "getNewInstanceFromClassName, it is not  context, it is applicationContext");
        throw new Exception("Failed to fetch context");
    }

    private void a(View view, String str) {
        ViewGroup viewGroup = this.f5726b.get(str);
        if (viewGroup != null) {
            viewGroup.removeViewAt(viewGroup.indexOfChild(view));
        }
    }

    public void a(Object obj, String str, String str2, String str3, boolean z) throws Exception {
        this.c.c().c("modifyDom");
        this.c.c().d("");
        this.c.c().e("ln: " + str2 + " " + str3);
        this.c.c().a(obj, str, z);
    }
}
