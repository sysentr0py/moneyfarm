package com.moneyfarm.i18n;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import io.sentry.Session;
import io.sentry.protocol.Message;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;
import org.apache.commons.text.StringEscapeUtils;
import org.apache.commons.text.StringSubstitutor;

/* compiled from: MfS.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/i18n/MfS;", "", "<init>", "()V", "Companion", "DiffWrapper", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfS {
    private static boolean showKeys;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Platform, Map<String, String>> smithersStrings = new LinkedHashMap();
    private static final Regex regex = new Regex("\\{.*?\\|.*?\\}");

    /* compiled from: MfS.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ,\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J$\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J)\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%2\u000e\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'H\u0002¢\u0006\u0004\b)\u0010*J1\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u000f2\u000e\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'H\u0002¢\u0006\u0002\u0010,J)\u0010-\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u000f2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'\"\u00020(¢\u0006\u0002\u0010*J+\u0010-\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'\"\u00020(¢\u0006\u0004\b.\u0010*J3\u00101\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%2\u001a\u0010&\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020(020'¢\u0006\u0004\b3\u00104J1\u00101\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\u000f2\u001a\u0010&\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020(020'¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\rR$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR4\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/moneyfarm/i18n/MfS$Companion;", "", "<init>", "()V", "showKeys", "", "getShowKeys$annotations", "getShowKeys", "()Z", "setShowKeys", "(Z)V", "smithersStrings", "", "Lcom/moneyfarm/i18n/Platform;", "", "", "getSmithersStrings$annotations", "getSmithersStrings", "()Ljava/util/Map;", Session.JsonKeys.INIT, "", "context", "Landroid/content/Context;", "initSmithers", "Lcom/moneyfarm/i18n/MfS$DiffWrapper;", "initSmithersForPreview", "resources", "Landroid/content/res/Resources;", "get", "fileName", "dumpRes", "", "getResources", "resId", "platformSmithersStrings", "smithersInternal", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/i18n/MfSParam;", "smithersInternal-CeaDx_A", "(Ljava/lang/String;[Lcom/moneyfarm/i18n/MfSParam;)Ljava/lang/String;", "rawCopy", "(Ljava/lang/String;Ljava/lang/String;[Lcom/moneyfarm/i18n/MfSParam;)Ljava/lang/String;", "smithers", "smithers-CeaDx_A", "regex", "Lkotlin/text/Regex;", "smithersHtml", "Lkotlin/Pair;", "smithersHtml-CeaDx_A", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "getCurrentPlatform", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getShowKeys$annotations() {
        }

        public static /* synthetic */ void getSmithersStrings$annotations() {
        }

        private Companion() {
        }

        public final boolean getShowKeys() {
            return MfS.showKeys;
        }

        public final void setShowKeys(boolean z) {
            MfS.showKeys = z;
        }

        public final Map<Platform, Map<String, String>> getSmithersStrings() {
            return MfS.smithersStrings;
        }

        public final void init(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            initSmithers(context);
        }

        public final DiffWrapper initSmithers(Context context) {
            DiffWrapper diffWrapper;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (getSmithersStrings()) {
                new LinkedHashMap().putAll(MfS.INSTANCE.getSmithersStrings());
                MfS.INSTANCE.getSmithersStrings().clear();
                MfS.INSTANCE.getSmithersStrings().put(Platform.UK, MfS.INSTANCE.get(context, BuildConfig.SmithersFilenameUK, R.raw.autogenerated_smithers_copies_uk));
                MfS.INSTANCE.getSmithersStrings().put(Platform.IT, MfS.INSTANCE.get(context, BuildConfig.SmithersFilenameIT, R.raw.autogenerated_smithers_copies_it));
                diffWrapper = new DiffWrapper(!Intrinsics.areEqual(r1.get(Platform.IT), MfS.INSTANCE.getSmithersStrings().get(Platform.IT)), !Intrinsics.areEqual(r1.get(Platform.UK), MfS.INSTANCE.getSmithersStrings().get(Platform.UK)));
            }
            return diffWrapper;
        }

        public final void initSmithersForPreview(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            synchronized (getSmithersStrings()) {
                MfS.INSTANCE.getSmithersStrings().clear();
                MfS.INSTANCE.getSmithersStrings().put(Platform.UK, MfS.INSTANCE.getResources(resources, R.raw.autogenerated_smithers_copies_uk));
                MfS.INSTANCE.getSmithersStrings().put(Platform.IT, MfS.INSTANCE.getResources(resources, R.raw.autogenerated_smithers_copies_it));
                Unit unit = Unit.INSTANCE;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0198 A[ORIG_RETURN, RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final Map<String, String> get(Context context, String fileName, int dumpRes) {
            Map<String, String> map;
            Object m22924constructorimpl;
            Object m22924constructorimpl2;
            File file = new File(context.getCacheDir(), fileName);
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (file.exists()) {
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String readText = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.moneyfarm.i18n.MfS$Companion$get$$inlined$deserializeStreamWithFallback$default$1
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Json kotlinxJson = serializationUtils.getKotlinxJson();
                        SerializersModule serializersModule = kotlinxJson.getSerializersModule();
                        KType typeOf = Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                        m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson.decodeFromString(SerializersKt.serializer(serializersModule, typeOf), readText));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
                    if (m22927exceptionOrNullimpl != null) {
                        Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                        SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                        SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                        String simpleName = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                        SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName == null ? "Unknown" : simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                        m22924constructorimpl2 = fromJson;
                    }
                    map = (Map) m22924constructorimpl2;
                    if (map == null) {
                        return map;
                    }
                    SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
                    InputStream openRawResource = context.getResources().openRawResource(dumpRes);
                    Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)");
                    Reader inputStreamReader2 = new InputStreamReader(openRawResource, Charsets.UTF_8);
                    bufferedReader = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                    try {
                        String readText2 = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        Type type2 = new TypeToken<Map<String, ? extends String>>() { // from class: com.moneyfarm.i18n.MfS$Companion$get$$inlined$deserializeStreamWithFallback$default$2
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                            SerializersModule serializersModule2 = kotlinxJson2.getSerializersModule();
                            KType typeOf2 = Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(SerializersKt.serializer(serializersModule2, typeOf2), readText2));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                        if (m22927exceptionOrNullimpl2 != null) {
                            Object fromJson2 = SerializationUtils.INSTANCE.getGson().fromJson(readText2, type2);
                            SerializationLoggingUtils serializationLoggingUtils2 = SerializationLoggingUtils.INSTANCE;
                            SerializationLoggingUtils.Operation operation2 = SerializationLoggingUtils.Operation.Deserialization;
                            String simpleName2 = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                            SerializationLoggingUtils.log$default(serializationLoggingUtils2, operation2, simpleName2 == null ? "Unknown" : simpleName2, m22927exceptionOrNullimpl2, null, fromJson2, null, 40, null);
                            m22924constructorimpl = fromJson2;
                        }
                        return (Map) m22924constructorimpl;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } finally {
                        }
                    }
                } finally {
                }
            }
            map = null;
            if (map == null) {
            }
        }

        private final Map<String, String> getResources(Resources resources, int resId) {
            Object m22924constructorimpl;
            new TypeToken<Map<String, ? extends String>>() { // from class: com.moneyfarm.i18n.MfS$Companion$getResources$type$1
            }.getType();
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            InputStream openRawResource = resources.openRawResource(resId);
            Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)");
            Reader inputStreamReader = new InputStreamReader(openRawResource, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.moneyfarm.i18n.MfS$Companion$getResources$$inlined$deserializeStreamWithFallback$default$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    SerializersModule serializersModule = kotlinxJson.getSerializersModule();
                    KType typeOf = Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                    MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                    m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(SerializersKt.serializer(serializersModule, typeOf), readText));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                if (m22927exceptionOrNullimpl != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "Unknown";
                    }
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                    m22924constructorimpl = fromJson;
                }
                return (Map) m22924constructorimpl;
            } finally {
            }
        }

        private final Map<String, String> platformSmithersStrings() {
            Map<String, String> map = getSmithersStrings().get(I18n.INSTANCE.getPlatformData().getPlatform());
            if (map != null) {
                return map;
            }
            throw new IllegalArgumentException("Unable to find strings for platform " + I18n.INSTANCE.getPlatformData().getPlatform() + ". Check your code!");
        }

        /* renamed from: smithersInternal-CeaDx_A, reason: not valid java name */
        private final String m12699smithersInternalCeaDx_A(String key, MfSParam[] params) {
            String str = MfSSmithersKey.INSTANCE.get(key != null ? MfSSmithersKey.m12702boximpl(key) : null);
            Map<String, String> platformSmithersStrings = platformSmithersStrings();
            String lowerCase = MfSSmithersKey.INSTANCE.get(key != null ? MfSSmithersKey.m12702boximpl(key) : null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return smithersInternal(str, platformSmithersStrings.get(lowerCase), params);
        }

        private final String smithersInternal(String key, String rawCopy, MfSParam[] params) {
            String unescapeJson = StringEscapeUtils.unescapeJson(MfStringICU.INSTANCE.format(rawCopy, params));
            return unescapeJson == null ? key == null ? "" : key : unescapeJson;
        }

        public final String smithers(String key, MfSParam... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (key == null || getShowKeys()) {
                return key == null ? "" : key;
            }
            Map<String, String> platformSmithersStrings = platformSmithersStrings();
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return smithersInternal(key, platformSmithersStrings.get(lowerCase), params);
        }

        /* renamed from: smithers-CeaDx_A, reason: not valid java name */
        public final String m12700smithersCeaDx_A(String key, MfSParam... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (getShowKeys()) {
                return MfSSmithersKey.INSTANCE.get(key != null ? MfSSmithersKey.m12702boximpl(key) : null);
            }
            return m12699smithersInternalCeaDx_A(key, params);
        }

        /* renamed from: smithersHtml-CeaDx_A, reason: not valid java name */
        public final String m12701smithersHtmlCeaDx_A(String key, Pair<String, MfSParam>[] params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (getShowKeys()) {
                return MfSSmithersKey.INSTANCE.get(key != null ? MfSSmithersKey.m12702boximpl(key) : null);
            }
            return smithersHtml(m12699smithersInternalCeaDx_A(key, new MfSParam[0]), params);
        }

        public final String smithersHtml(String rawCopy, Pair<String, MfSParam>[] params) {
            Object obj;
            Intrinsics.checkNotNullParameter(params, "params");
            String str = rawCopy == null ? "" : rawCopy;
            List mutableList = ArraysKt.toMutableList(params);
            String str2 = str;
            for (MatchResult matchResult : Regex.findAll$default(MfS.regex, str, 0, 2, null)) {
                Iterator it = mutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(StringsKt.trim((CharSequence) ((Pair) obj).getFirst()).toString(), StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.removeSurrounding(matchResult.getValue(), (CharSequence) "{", (CharSequence) StringSubstitutor.DEFAULT_VAR_END), '|', (String) null, 2, (Object) null)).toString())) {
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null) {
                    str2 = StringsKt.replace$default(str2, matchResult.getValue(), "{" + pair.getFirst() + StringSubstitutor.DEFAULT_VAR_END, false, 4, (Object) null);
                    mutableList.remove(pair);
                    if (((MfSParam) pair.getSecond()).value().length() == 0) {
                        ((MfSParam) pair.getSecond()).replaceValue(StringsKt.substringAfter$default(StringsKt.removeSurrounding(matchResult.getValue(), (CharSequence) "{", (CharSequence) StringSubstitutor.DEFAULT_VAR_END), '|', (String) null, 2, (Object) null));
                    }
                    mutableList.add(pair);
                }
            }
            List<Pair> list = mutableList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Pair pair2 : list) {
                arrayList.add(new MfSParam(((MfSParam) pair2.getSecond()).getKey(), "<a href=\"" + pair2.getFirst() + "\">" + ((MfSParam) pair2.getSecond()).value() + "</a>"));
            }
            return "<html>" + smithersInternal(null, str2, (MfSParam[]) arrayList.toArray(new MfSParam[0])) + "</html>";
        }

        public final Platform getCurrentPlatform() {
            return I18n.INSTANCE.getPlatformData().getPlatform();
        }
    }

    /* compiled from: MfS.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/i18n/MfS$DiffWrapper;", "", "hasDiffIT", "", "hasDiffUK", "<init>", "(ZZ)V", "getHasDiffIT", "()Z", "getHasDiffUK", "i18n_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DiffWrapper {
        private final boolean hasDiffIT;
        private final boolean hasDiffUK;

        public DiffWrapper(boolean z, boolean z2) {
            this.hasDiffIT = z;
            this.hasDiffUK = z2;
        }

        public final boolean getHasDiffIT() {
            return this.hasDiffIT;
        }

        public final boolean getHasDiffUK() {
            return this.hasDiffUK;
        }
    }
}
