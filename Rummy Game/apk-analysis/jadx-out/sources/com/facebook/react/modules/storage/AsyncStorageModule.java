package com.facebook.react.modules.storage;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.AsyncTask;
import com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = AsyncStorageModule.NAME)
public final class AsyncStorageModule extends NativeAsyncSQLiteDBStorageSpec {
    private static final int MAX_SQL_KEYS = 999;
    public static final String NAME = "AsyncSQLiteDBStorage";
    private final g executor;
    private com.facebook.react.modules.storage.c mReactDatabaseSupplier;
    private boolean mShuttingDown;

    class a extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableArray f3100b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ReactContext reactContext, Callback callback, ReadableArray readableArray) {
            super(reactContext);
            this.a = callback;
            this.f3100b = readableArray;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            if (!AsyncStorageModule.this.ensureDatabase()) {
                this.a.invoke(com.facebook.react.modules.storage.b.a(null), null);
                return;
            }
            String[] strArr = {"key", "value"};
            HashSet<String> hashSet = new HashSet();
            WritableArray writableArrayCreateArray = Arguments.createArray();
            int i = 0;
            while (i < this.f3100b.size()) {
                int iMin = Math.min(this.f3100b.size() - i, AsyncStorageModule.MAX_SQL_KEYS);
                int i2 = i;
                Cursor cursorQuery = AsyncStorageModule.this.mReactDatabaseSupplier.l().query("catalystLocalStorage", strArr, com.facebook.react.modules.storage.a.a(iMin), com.facebook.react.modules.storage.a.b(this.f3100b, i, iMin), null, null, null);
                hashSet.clear();
                try {
                    try {
                        if (cursorQuery.getCount() != this.f3100b.size()) {
                            for (int i3 = i2; i3 < i2 + iMin; i3++) {
                                hashSet.add(this.f3100b.getString(i3));
                            }
                        }
                        if (cursorQuery.moveToFirst()) {
                            do {
                                WritableArray writableArrayCreateArray2 = Arguments.createArray();
                                writableArrayCreateArray2.pushString(cursorQuery.getString(0));
                                writableArrayCreateArray2.pushString(cursorQuery.getString(1));
                                writableArrayCreateArray.pushArray(writableArrayCreateArray2);
                                hashSet.remove(cursorQuery.getString(0));
                            } while (cursorQuery.moveToNext());
                        }
                        cursorQuery.close();
                        for (String str : hashSet) {
                            WritableArray writableArrayCreateArray3 = Arguments.createArray();
                            writableArrayCreateArray3.pushString(str);
                            writableArrayCreateArray3.pushNull();
                            writableArrayCreateArray.pushArray(writableArrayCreateArray3);
                        }
                        hashSet.clear();
                        i = i2 + AsyncStorageModule.MAX_SQL_KEYS;
                    } catch (Exception e2) {
                        p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                        this.a.invoke(com.facebook.react.modules.storage.b.b(null, e2.getMessage()), null);
                        cursorQuery.close();
                        return;
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            this.a.invoke(null, writableArrayCreateArray);
        }
    }

    class b extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableArray f3101b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ReactContext reactContext, Callback callback, ReadableArray readableArray) {
            super(reactContext);
            this.a = callback;
            this.f3101b = readableArray;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:57:0x0158  */
        /* JADX WARN: Code duplicated, block: B:58:0x0162  */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            WritableMap writableMapB = null;
            if (!AsyncStorageModule.this.ensureDatabase()) {
                this.a.invoke(com.facebook.react.modules.storage.b.a(null));
                return;
            }
            SQLiteStatement sQLiteStatementCompileStatement = AsyncStorageModule.this.mReactDatabaseSupplier.l().compileStatement("INSERT OR REPLACE INTO catalystLocalStorage VALUES (?, ?);");
            try {
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().beginTransaction();
                    for (int i = 0; i < this.f3101b.size(); i++) {
                        if (this.f3101b.getArray(i).size() != 2) {
                            WritableMap writableMapD = com.facebook.react.modules.storage.b.d(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e2) {
                                p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                                if (writableMapD == null) {
                                    com.facebook.react.modules.storage.b.b(null, e2.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.f3101b.getArray(i).getString(0) == null) {
                            WritableMap writableMapC = com.facebook.react.modules.storage.b.c(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e3) {
                                p1.b.d.d.a.G("ReactNative", e3.getMessage(), e3);
                                if (writableMapC == null) {
                                    com.facebook.react.modules.storage.b.b(null, e3.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.f3101b.getArray(i).getString(1) == null) {
                            WritableMap writableMapD2 = com.facebook.react.modules.storage.b.d(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e4) {
                                p1.b.d.d.a.G("ReactNative", e4.getMessage(), e4);
                                if (writableMapD2 == null) {
                                    com.facebook.react.modules.storage.b.b(null, e4.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        sQLiteStatementCompileStatement.clearBindings();
                        sQLiteStatementCompileStatement.bindString(1, this.f3101b.getArray(i).getString(0));
                        sQLiteStatementCompileStatement.bindString(2, this.f3101b.getArray(i).getString(1));
                        sQLiteStatementCompileStatement.execute();
                    }
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().setTransactionSuccessful();
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e5) {
                        p1.b.d.d.a.G("ReactNative", e5.getMessage(), e5);
                        writableMapB = com.facebook.react.modules.storage.b.b(null, e5.getMessage());
                    }
                } catch (Throwable th) {
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e6) {
                        p1.b.d.d.a.G("ReactNative", e6.getMessage(), e6);
                        com.facebook.react.modules.storage.b.b(null, e6.getMessage());
                    }
                    throw th;
                }
            } catch (Exception e7) {
                p1.b.d.d.a.G("ReactNative", e7.getMessage(), e7);
                WritableMap writableMapB2 = com.facebook.react.modules.storage.b.b(null, e7.getMessage());
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                } catch (Exception e8) {
                    p1.b.d.d.a.G("ReactNative", e8.getMessage(), e8);
                    if (writableMapB2 == null) {
                        writableMapB = com.facebook.react.modules.storage.b.b(null, e8.getMessage());
                    }
                    if (writableMapB != null) {
                        this.a.invoke(writableMapB);
                    } else {
                        this.a.invoke(new Object[0]);
                    }
                }
                writableMapB = writableMapB2;
            }
            if (writableMapB != null) {
                this.a.invoke(writableMapB);
            } else {
                this.a.invoke(new Object[0]);
            }
        }
    }

    class c extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableArray f3102b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ReactContext reactContext, Callback callback, ReadableArray readableArray) {
            super(reactContext);
            this.a = callback;
            this.f3102b = readableArray;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:26:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            WritableMap writableMapB = null;
            try {
                if (!AsyncStorageModule.this.ensureDatabase()) {
                    this.a.invoke(com.facebook.react.modules.storage.b.a(null));
                    return;
                }
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().beginTransaction();
                    for (int i = 0; i < this.f3102b.size(); i += AsyncStorageModule.MAX_SQL_KEYS) {
                        int iMin = Math.min(this.f3102b.size() - i, AsyncStorageModule.MAX_SQL_KEYS);
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().delete("catalystLocalStorage", com.facebook.react.modules.storage.a.a(iMin), com.facebook.react.modules.storage.a.b(this.f3102b, i, iMin));
                    }
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().setTransactionSuccessful();
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e2) {
                        p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                        writableMapB = com.facebook.react.modules.storage.b.b(null, e2.getMessage());
                    }
                } catch (Exception e3) {
                    p1.b.d.d.a.G("ReactNative", e3.getMessage(), e3);
                    WritableMap writableMapB2 = com.facebook.react.modules.storage.b.b(null, e3.getMessage());
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e4) {
                        p1.b.d.d.a.G("ReactNative", e4.getMessage(), e4);
                        if (writableMapB2 == null) {
                            writableMapB = com.facebook.react.modules.storage.b.b(null, e4.getMessage());
                        }
                        if (writableMapB != null) {
                            this.a.invoke(writableMapB);
                        } else {
                            this.a.invoke(new Object[0]);
                        }
                    }
                    writableMapB = writableMapB2;
                }
                if (writableMapB != null) {
                    this.a.invoke(writableMapB);
                } else {
                    this.a.invoke(new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                } catch (Exception e5) {
                    p1.b.d.d.a.G("ReactNative", e5.getMessage(), e5);
                    com.facebook.react.modules.storage.b.b(null, e5.getMessage());
                }
                throw th;
            }
        }
    }

    class d extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReadableArray f3103b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ReactContext reactContext, Callback callback, ReadableArray readableArray) {
            super(reactContext);
            this.a = callback;
            this.f3103b = readableArray;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:66:0x0170  */
        /* JADX WARN: Code duplicated, block: B:67:0x017a  */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            WritableMap writableMapB = null;
            try {
                if (!AsyncStorageModule.this.ensureDatabase()) {
                    this.a.invoke(com.facebook.react.modules.storage.b.a(null));
                    return;
                }
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().beginTransaction();
                    for (int i = 0; i < this.f3103b.size(); i++) {
                        if (this.f3103b.getArray(i).size() != 2) {
                            WritableMap writableMapD = com.facebook.react.modules.storage.b.d(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e2) {
                                p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                                if (writableMapD == null) {
                                    com.facebook.react.modules.storage.b.b(null, e2.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.f3103b.getArray(i).getString(0) == null) {
                            WritableMap writableMapC = com.facebook.react.modules.storage.b.c(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e3) {
                                p1.b.d.d.a.G("ReactNative", e3.getMessage(), e3);
                                if (writableMapC == null) {
                                    com.facebook.react.modules.storage.b.b(null, e3.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.f3103b.getArray(i).getString(1) == null) {
                            WritableMap writableMapD2 = com.facebook.react.modules.storage.b.d(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e4) {
                                p1.b.d.d.a.G("ReactNative", e4.getMessage(), e4);
                                if (writableMapD2 == null) {
                                    com.facebook.react.modules.storage.b.b(null, e4.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                        if (!com.facebook.react.modules.storage.a.e(AsyncStorageModule.this.mReactDatabaseSupplier.l(), this.f3103b.getArray(i).getString(0), this.f3103b.getArray(i).getString(1))) {
                            WritableMap writableMapA = com.facebook.react.modules.storage.b.a(null);
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                                return;
                            } catch (Exception e5) {
                                p1.b.d.d.a.G("ReactNative", e5.getMessage(), e5);
                                if (writableMapA == null) {
                                    com.facebook.react.modules.storage.b.b(null, e5.getMessage());
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().setTransactionSuccessful();
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e6) {
                        p1.b.d.d.a.G("ReactNative", e6.getMessage(), e6);
                        writableMapB = com.facebook.react.modules.storage.b.b(null, e6.getMessage());
                    }
                } catch (Exception e7) {
                    p1.b.d.d.a.G("ReactNative", e7.getMessage(), e7);
                    WritableMap writableMapB2 = com.facebook.react.modules.storage.b.b(null, e7.getMessage());
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                    } catch (Exception e8) {
                        p1.b.d.d.a.G("ReactNative", e8.getMessage(), e8);
                        if (writableMapB2 == null) {
                            writableMapB = com.facebook.react.modules.storage.b.b(null, e8.getMessage());
                        }
                        if (writableMapB != null) {
                            this.a.invoke(writableMapB);
                        } else {
                            this.a.invoke(new Object[0]);
                        }
                    }
                    writableMapB = writableMapB2;
                }
                if (writableMapB != null) {
                    this.a.invoke(writableMapB);
                } else {
                    this.a.invoke(new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.l().endTransaction();
                } catch (Exception e9) {
                    p1.b.d.d.a.G("ReactNative", e9.getMessage(), e9);
                    com.facebook.react.modules.storage.b.b(null, e9.getMessage());
                }
                throw th;
            }
        }
    }

    class e extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ReactContext reactContext, Callback callback) {
            super(reactContext);
            this.a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            if (!AsyncStorageModule.this.mReactDatabaseSupplier.g()) {
                this.a.invoke(com.facebook.react.modules.storage.b.a(null));
                return;
            }
            try {
                AsyncStorageModule.this.mReactDatabaseSupplier.a();
                this.a.invoke(new Object[0]);
            } catch (Exception e2) {
                p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                this.a.invoke(com.facebook.react.modules.storage.b.b(null, e2.getMessage()));
            }
        }
    }

    class f extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ Callback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ReactContext reactContext, Callback callback) {
            super(reactContext);
            this.a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            if (!AsyncStorageModule.this.ensureDatabase()) {
                this.a.invoke(com.facebook.react.modules.storage.b.a(null), null);
                return;
            }
            WritableArray writableArrayCreateArray = Arguments.createArray();
            Cursor cursorQuery = AsyncStorageModule.this.mReactDatabaseSupplier.l().query("catalystLocalStorage", new String[]{"key"}, null, null, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            writableArrayCreateArray.pushString(cursorQuery.getString(0));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    this.a.invoke(null, writableArrayCreateArray);
                } catch (Exception e2) {
                    p1.b.d.d.a.G("ReactNative", e2.getMessage(), e2);
                    this.a.invoke(com.facebook.react.modules.storage.b.b(null, e2.getMessage()), null);
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
    }

    private class g implements Executor {
        private final ArrayDeque<Runnable> a = new ArrayDeque<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f3106b;
        private final Executor c;

        class a implements Runnable {
            final /* synthetic */ Runnable a;

            a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.a.run();
                } finally {
                    g.this.a();
                }
            }
        }

        g(AsyncStorageModule asyncStorageModule, Executor executor) {
            this.c = executor;
        }

        synchronized void a() {
            Runnable runnablePoll = this.a.poll();
            this.f3106b = runnablePoll;
            if (runnablePoll != null) {
                this.c.execute(runnablePoll);
            }
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            this.a.offer(new a(runnable));
            if (this.f3106b == null) {
                a();
            }
        }
    }

    public AsyncStorageModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, AsyncTask.THREAD_POOL_EXECUTOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ensureDatabase() {
        return !this.mShuttingDown && this.mReactDatabaseSupplier.g();
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void clear(Callback callback) {
        new e(getReactApplicationContext(), callback).executeOnExecutor(this.executor, new Void[0]);
    }

    public void clearSensitiveData() {
        this.mReactDatabaseSupplier.b();
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void getAllKeys(Callback callback) {
        new f(getReactApplicationContext(), callback).executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        this.mShuttingDown = false;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.mShuttingDown = true;
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void multiGet(ReadableArray readableArray, Callback callback) {
        if (readableArray == null) {
            callback.invoke(com.facebook.react.modules.storage.b.c(null), null);
        } else {
            new a(getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void multiMerge(ReadableArray readableArray, Callback callback) {
        new d(getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void multiRemove(ReadableArray readableArray, Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(com.facebook.react.modules.storage.b.c(null));
        } else {
            new c(getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeAsyncSQLiteDBStorageSpec
    public void multiSet(ReadableArray readableArray, Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(com.facebook.react.modules.storage.b.c(null));
        } else {
            new b(getReactApplicationContext(), callback, readableArray).executeOnExecutor(this.executor, new Void[0]);
        }
    }

    AsyncStorageModule(ReactApplicationContext reactApplicationContext, Executor executor) {
        super(reactApplicationContext);
        this.mShuttingDown = false;
        this.executor = new g(this, executor);
        this.mReactDatabaseSupplier = com.facebook.react.modules.storage.c.m(reactApplicationContext);
    }
}
