package com.moneyfarm.utils.serializer;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: BigDecimalSerializer.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/utils/serializer/NumberSerializer;", "Lkotlinx/serialization/KSerializer;", "", "<init>", "()V", "decodeNumber", "Lkotlinx/serialization/json/JsonDecoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "utils_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class NumberSerializer implements KSerializer<Number> {
    public static final NumberSerializer INSTANCE = new NumberSerializer();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("Number", PrimitiveKind.STRING.INSTANCE);

    private NumberSerializer() {
    }

    private final Number decodeNumber(JsonDecoder jsonDecoder) {
        JsonElement decodeJsonElement = jsonDecoder.decodeJsonElement();
        if (!(decodeJsonElement instanceof JsonPrimitive)) {
            throw new IllegalArgumentException(("Expected JsonPrimitive for Number, got " + decodeJsonElement).toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) decodeJsonElement;
        if (jsonPrimitive.getIsString()) {
            Number intOrNull = StringsKt.toIntOrNull(jsonPrimitive.getContent());
            if (intOrNull != null || (intOrNull = StringsKt.toLongOrNull(jsonPrimitive.getContent())) != null || (intOrNull = StringsKt.toDoubleOrNull(jsonPrimitive.getContent())) != null || (intOrNull = StringsKt.toFloatOrNull(jsonPrimitive.getContent())) != null) {
                return intOrNull;
            }
            throw new IllegalArgumentException("Invalid Number string: '" + jsonPrimitive.getContent() + "'");
        }
        Number intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull2 != null || (intOrNull2 = JsonElementKt.getLongOrNull(jsonPrimitive)) != null || (intOrNull2 = JsonElementKt.getDoubleOrNull(jsonPrimitive)) != null || (intOrNull2 = JsonElementKt.getFloatOrNull(jsonPrimitive)) != null) {
            return intOrNull2;
        }
        throw new IllegalArgumentException("Cannot decode Number from " + decodeJsonElement);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Number value) {
        JsonPrimitive JsonPrimitive;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (encoder instanceof JsonEncoder) {
            if (value instanceof Integer) {
                JsonPrimitive = JsonElementKt.JsonPrimitive(value);
            } else if (value instanceof Long) {
                JsonPrimitive = JsonElementKt.JsonPrimitive(value);
            } else if (value instanceof Double) {
                JsonPrimitive = JsonElementKt.JsonPrimitive(value);
            } else {
                JsonPrimitive = value instanceof Float ? JsonElementKt.JsonPrimitive(value) : JsonElementKt.JsonPrimitive(value.toString());
            }
            ((JsonEncoder) encoder).encodeJsonElement(JsonPrimitive);
            return;
        }
        encoder.encodeString(value.toString());
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Number deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder instanceof JsonDecoder) {
            return decodeNumber((JsonDecoder) decoder);
        }
        String decodeString = decoder.decodeString();
        Number intOrNull = StringsKt.toIntOrNull(decodeString);
        if (intOrNull != null || (intOrNull = StringsKt.toLongOrNull(decodeString)) != null || (intOrNull = StringsKt.toDoubleOrNull(decodeString)) != null) {
            return intOrNull;
        }
        throw new IllegalArgumentException("Invalid Number value: '" + decodeString + "'");
    }
}
