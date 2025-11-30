package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Product;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BankAccount.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/data/publicApi/payment/SafeProductListSerializer;", "Lkotlinx/serialization/KSerializer;", "", "Lcom/moneyfarm/data/publicApi/Product;", "<init>", "()V", "delegate", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SafeProductListSerializer implements KSerializer<List<? extends Product>> {
    public static final SafeProductListSerializer INSTANCE = new SafeProductListSerializer();
    private static final KSerializer<List<Product>> delegate;
    private static final SerialDescriptor descriptor;

    private SafeProductListSerializer() {
    }

    static {
        KSerializer<List<Product>> ListSerializer = BuiltinSerializersKt.ListSerializer(Product.INSTANCE.serializer());
        delegate = ListSerializer;
        descriptor = ListSerializer.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public List<Product> deserialize(Decoder decoder) {
        Object m22924constructorimpl;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
        if (jsonDecoder == null) {
            throw new SerializationException("This serializer can only be used with JSON");
        }
        JsonElement decodeJsonElement = jsonDecoder.decodeJsonElement();
        JsonArray jsonArray = decodeJsonElement instanceof JsonArray ? (JsonArray) decodeJsonElement : null;
        if (jsonArray == null) {
            return CollectionsKt.emptyList();
        }
        Json json = jsonDecoder.getJson();
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            try {
                Result.Companion companion = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl((Product) json.decodeFromJsonElement(Product.INSTANCE.serializer(), jsonElement));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m22930isFailureimpl(m22924constructorimpl)) {
                m22924constructorimpl = null;
            }
            Product product = (Product) m22924constructorimpl;
            if (product != null) {
                arrayList.add(product);
            }
        }
        return arrayList;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, List<? extends Product> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        delegate.serialize(encoder, value);
    }
}
