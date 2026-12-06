package live.hms.video.media.settings;

/* JADX INFO: compiled from: DefaultVideoSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HMSVideoTrackSettings f6327b;

    static {
        HMSVideoTrackSettings.a aVar = new HMSVideoTrackSettings.a();
        aVar.f(new f(320, 180));
        aVar.d(150000);
        f6327b = aVar.a();
        HMSVideoTrackSettings.a aVar2 = new HMSVideoTrackSettings.a();
        aVar2.f(new f(640, 360));
        aVar2.d(500000);
        aVar2.a();
        HMSVideoTrackSettings.a aVar3 = new HMSVideoTrackSettings.a();
        aVar3.f(new f(960, 540));
        aVar3.d(1200000);
        aVar3.a();
        HMSVideoTrackSettings.a aVar4 = new HMSVideoTrackSettings.a();
        aVar4.f(new f(1280, 720));
        aVar4.d(2500000);
        aVar4.a();
        HMSVideoTrackSettings.a aVar5 = new HMSVideoTrackSettings.a();
        aVar5.f(new f(1920, 1080));
        aVar5.d(4000000);
        aVar5.a();
        HMSVideoTrackSettings.a aVar6 = new HMSVideoTrackSettings.a();
        aVar6.f(new f(2560, 1440));
        aVar6.d(8000000);
        aVar6.a();
    }

    private a() {
    }

    public final HMSVideoTrackSettings a() {
        return f6327b;
    }
}
