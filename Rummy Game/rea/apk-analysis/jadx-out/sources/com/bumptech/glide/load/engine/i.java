package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: compiled from: DiskCacheStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final i a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f2259b = new b();
    public static final i c = new c();

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class a extends i {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class b extends i {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DiskCacheStrategy.java */
    class c extends i {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.engine.i
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
