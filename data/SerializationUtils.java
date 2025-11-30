package com.moneyfarm.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.utils.serializer.BigDecimalSerializer;
import com.moneyfarm.utils.serializer.NumberSerializer;
import defpackage.read;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuilder;

/* compiled from: SerializationUtils.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u0002H\r\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013¢\u0006\u0002\u0010\u0014J\u001e\u0010\f\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\b¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u00020\u000f\"\u0006\b\u0000\u0010\r\u0018\u00012\b\u0010\u0017\u001a\u0004\u0018\u0001H\rH\u0086\b¢\u0006\u0002\u0010\u0018J(\u0010\u0019\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0086\b¢\u0006\u0002\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/data/SerializationUtils;", "", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "kotlinxJson", "Lkotlinx/serialization/json/Json;", "getKotlinxJson", "()Lkotlinx/serialization/json/Json;", "deserializeWithFallback", ExifInterface.GPS_DIRECTION_TRUE, "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;Ljava/lang/Class;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "serializeWithFallback", "obj", "(Ljava/lang/Object;)Ljava/lang/String;", "deserializeStreamWithFallback", "inputStream", "Ljava/io/InputStream;", "charset", "Ljava/nio/charset/Charset;", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/Object;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SerializationUtils {
    public static final SerializationUtils INSTANCE = new SerializationUtils();
    private static final Gson gson;
    private static final Json kotlinxJson;

    private SerializationUtils() {
    }

    static {
        Gson create = read.gsonBuilder().serializeNulls().create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        gson = create;
        kotlinxJson = JsonKt.Json$default(null, new Function1() { // from class: com.moneyfarm.data.SerializationUtils$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit kotlinxJson$lambda$1;
                kotlinxJson$lambda$1 = SerializationUtils.kotlinxJson$lambda$1((JsonBuilder) obj);
                return kotlinxJson$lambda$1;
            }
        }, 1, null);
    }

    public final Gson getGson() {
        return gson;
    }

    public final Json getKotlinxJson() {
        return kotlinxJson;
    }

    public final <T> T deserializeWithFallback(String json, KSerializer<T> serializer, Class<T> clazz) {
        T t;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Result.Companion companion = Result.INSTANCE;
            SerializationUtils serializationUtils = this;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            t = (T) Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        if (serializer != null) {
            t = (T) Result.m22924constructorimpl(kotlinxJson.decodeFromString(serializer, json));
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(t);
            if (m22927exceptionOrNullimpl == null) {
                return t;
            }
            T t2 = (T) gson.fromJson(json, (Class) clazz);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            String simpleName = clazz.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, t2, null, 40, null);
            return t2;
        }
        throw new SerializationException("No Serializer found for " + clazz.getSimpleName());
    }

    public final /* synthetic */ <T> T deserializeWithFallback(String json) {
        T t;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() { // from class: com.moneyfarm.data.SerializationUtils$deserializeWithFallback$gsonType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            SerializationUtils serializationUtils = this;
            Json kotlinxJson2 = getKotlinxJson();
            SerializersModule serializersModule = kotlinxJson2.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            t = (T) Result.m22924constructorimpl(kotlinxJson2.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            t = (T) Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(t);
        if (m22927exceptionOrNullimpl == null) {
            return t;
        }
        T t2 = (T) INSTANCE.getGson().fromJson(json, type);
        SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
        SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "Unknown";
        }
        SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, t2, null, 40, null);
        return t2;
    }

    public final /* synthetic */ <T> String serializeWithFallback(T obj) {
        String str;
        Object m22924constructorimpl;
        if (obj == null || (str = Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName()) == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        String str2 = str;
        try {
            Result.Companion companion = Result.INSTANCE;
            SerializationUtils serializationUtils = this;
            Json kotlinxJson2 = getKotlinxJson();
            SerializersModule serializersModule = kotlinxJson2.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T?");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.encodeToString(SerializersKt.serializer(serializersModule, (KType) null), obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = INSTANCE.getGson().toJson(obj);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        return (String) m22924constructorimpl;
    }

    public static /* synthetic */ Object deserializeStreamWithFallback$default(SerializationUtils serializationUtils, InputStream inputStream, Charset charset, int i, Object obj) {
        Object m22924constructorimpl;
        if ((i & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Intrinsics.needClassReification();
            Type type = new SerializationUtils$deserializeStreamWithFallback$$inlined$deserializeWithFallback$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                SerializationUtils serializationUtils2 = serializationUtils;
                Json kotlinxJson2 = serializationUtils.getKotlinxJson();
                SerializersModule serializersModule = kotlinxJson2.getSerializersModule();
                Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
                MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), readText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl == null) {
                return m22924constructorimpl;
            }
            Object fromJson = INSTANCE.getGson().fromJson(readText, type);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            String simpleName = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "Unknown";
            }
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
            return fromJson;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bufferedReader, th2);
                throw th3;
            }
        }
    }

    public final /* synthetic */ <T> T deserializeStreamWithFallback(InputStream inputStream, Charset charset) {
        T t;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Intrinsics.needClassReification();
            Type type = new SerializationUtils$deserializeStreamWithFallback$$inlined$deserializeWithFallback$1().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                SerializationUtils serializationUtils = this;
                Json kotlinxJson2 = getKotlinxJson();
                SerializersModule serializersModule = kotlinxJson2.getSerializersModule();
                Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
                MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                t = (T) Result.m22924constructorimpl(kotlinxJson2.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), readText));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                t = (T) Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(t);
            if (m22927exceptionOrNullimpl == null) {
                return t;
            }
            T t2 = (T) INSTANCE.getGson().fromJson(readText, type);
            SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
            SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            String simpleName = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "Unknown";
            }
            SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, t2, null, 40, null);
            return t2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kotlinxJson$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Object.class), AnySerializer.INSTANCE);
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(JsonAny.class), JsonAnySerializer.INSTANCE);
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(BigDecimal.class), BigDecimalSerializer.INSTANCE);
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Number.class), NumberSerializer.INSTANCE);
        Json.setSerializersModule(serializersModuleBuilder.build());
        Json.setEncodeDefaults(true);
        Json.setExplicitNulls(false);
        Json.setIgnoreUnknownKeys(true);
        Json.setLenient(true);
        Json.setAllowSpecialFloatingPointValues(true);
        Json.setPrettyPrint(false);
        Json.setCoerceInputValues(true);
        return Unit.INSTANCE;
    }
}
