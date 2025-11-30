package com.moneyfarm.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.SerializationLoggingUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* compiled from: MFSerializationConverter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010JE\u0010\u0011\u001a\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/data/MFSerializationConverter;", "Lretrofit2/Converter$Factory;", "gsonFactory", "kotlinSerializationFactory", "<init>", "(Lretrofit2/Converter$Factory;Lretrofit2/Converter$Factory;)V", "responseBodyConverter", "Lretrofit2/Converter;", "Lokhttp3/ResponseBody;", "type", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;", "requestBodyConverter", "Lokhttp3/RequestBody;", "parameterAnnotations", "methodAnnotations", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/Converter;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MFSerializationConverter extends Converter.Factory {
    private final Converter.Factory gsonFactory;
    private final Converter.Factory kotlinSerializationFactory;

    public MFSerializationConverter(Converter.Factory gsonFactory, Converter.Factory kotlinSerializationFactory) {
        Intrinsics.checkNotNullParameter(gsonFactory, "gsonFactory");
        Intrinsics.checkNotNullParameter(kotlinSerializationFactory, "kotlinSerializationFactory");
        this.gsonFactory = gsonFactory;
        this.kotlinSerializationFactory = kotlinSerializationFactory;
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(final Type type, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        final Converter<ResponseBody, ?> responseBodyConverter = this.kotlinSerializationFactory.responseBodyConverter(type, annotations, retrofit);
        final Converter<ResponseBody, ?> responseBodyConverter2 = this.gsonFactory.responseBodyConverter(type, annotations, retrofit);
        return responseBodyConverter == null ? responseBodyConverter2 : responseBodyConverter2 == null ? responseBodyConverter : new Converter() { // from class: com.moneyfarm.data.MFSerializationConverter$$ExternalSyntheticLambda0
            @Override // retrofit2.Converter
            public final Object convert(Object obj) {
                Object responseBodyConverter$lambda$1;
                responseBodyConverter$lambda$1 = MFSerializationConverter.responseBodyConverter$lambda$1(Converter.this, responseBodyConverter2, type, (ResponseBody) obj);
                return responseBodyConverter$lambda$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object responseBodyConverter$lambda$1(Converter converter, Converter converter2, Type type, ResponseBody responseBody) {
        byte[] bytes = responseBody.bytes();
        MediaType mediaType = responseBody.getMediaType();
        String str = new String(bytes, Charsets.UTF_8);
        try {
            try {
                Object convert = converter.convert(ResponseBody.INSTANCE.create(bytes, mediaType));
                if (convert == null) {
                    throw new IllegalStateException("Kotlinx returned null");
                }
                responseBody.close();
                return convert;
            } catch (Exception e) {
                try {
                    Object convert2 = converter2.convert(ResponseBody.INSTANCE.create(bytes, mediaType));
                    SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Deserialization, type.toString(), e, null, convert2, str, 8, null);
                    responseBody.close();
                    return convert2;
                } catch (Exception e2) {
                    SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Deserialization, type.toString(), e, e2, null, str, 16, null);
                    throw e2;
                }
            }
        } catch (Throwable th) {
            responseBody.close();
            throw th;
        }
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] parameterAnnotations, Annotation[] methodAnnotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(parameterAnnotations, "parameterAnnotations");
        Intrinsics.checkNotNullParameter(methodAnnotations, "methodAnnotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Converter<?, RequestBody> requestBodyConverter = this.kotlinSerializationFactory.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
        Converter<?, RequestBody> requestBodyConverter2 = this.gsonFactory.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
        if (requestBodyConverter != null) {
            return requestBodyConverter;
        }
        if (requestBodyConverter2 != null) {
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, type.toString(), new IllegalStateException("Using Gson converter (Kotlinx unavailable)"), null, null, null, 56, null);
            return requestBodyConverter2;
        }
        SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, type.toString(), new IllegalStateException("No request body converter available (both Kotlinx and Gson null)"), null, null, null, 56, null);
        return null;
    }
}
