package com.moneyfarm.utils.serializer;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.math.BigDecimal;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/utils/serializer/BigDecimalSerializer;", "Lkotlinx/serialization/KSerializer;", "Ljava/math/BigDecimal;", "<init>", "()V", "decodeBigDecimal", "Lkotlinx/serialization/json/JsonDecoder;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "utils_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BigDecimalSerializer implements KSerializer<BigDecimal> {
    public static final BigDecimalSerializer INSTANCE = new BigDecimalSerializer();
    private static final SerialDescriptor descriptor = SerialDescriptorsKt.PrimitiveSerialDescriptor("BigDecimal", PrimitiveKind.STRING.INSTANCE);

    private BigDecimalSerializer() {
    }

    private final BigDecimal decodeBigDecimal(JsonDecoder jsonDecoder) {
        BigDecimal valueOf;
        JsonElement decodeJsonElement = jsonDecoder.decodeJsonElement();
        if (!(decodeJsonElement instanceof JsonPrimitive)) {
            throw new IllegalArgumentException(("Expected JsonPrimitive for BigDecimal, got " + decodeJsonElement).toString());
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) decodeJsonElement;
        if (jsonPrimitive.getIsString()) {
            BigDecimal bigDecimalOrNull = StringsKt.toBigDecimalOrNull(jsonPrimitive.getContent());
            if (bigDecimalOrNull != null) {
                return bigDecimalOrNull;
            }
            throw new IllegalArgumentException("Invalid BigDecimal string: '" + jsonPrimitive.getContent() + "'");
        }
        Long longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
        if (longOrNull != null && (valueOf = BigDecimal.valueOf(longOrNull.longValue())) != null) {
            return valueOf;
        }
        BigDecimal bigDecimal = null;
        BigDecimal valueOf2 = JsonElementKt.getIntOrNull(jsonPrimitive) != null ? BigDecimal.valueOf(r1.intValue()) : null;
        if (valueOf2 == null) {
            Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
            if (doubleOrNull != null) {
                doubleOrNull.doubleValue();
                valueOf2 = new BigDecimal(jsonPrimitive.getContent());
            } else {
                valueOf2 = null;
            }
            if (valueOf2 == null) {
                Float floatOrNull = JsonElementKt.getFloatOrNull(jsonPrimitive);
                if (floatOrNull != null) {
                    floatOrNull.floatValue();
                    bigDecimal = new BigDecimal(jsonPrimitive.getContent());
                }
                if (bigDecimal != null) {
                    return bigDecimal;
                }
                BigDecimal bigDecimalOrNull2 = StringsKt.toBigDecimalOrNull(jsonPrimitive.getContent());
                if (bigDecimalOrNull2 != null) {
                    return bigDecimalOrNull2;
                }
                throw new IllegalArgumentException("Cannot decode BigDecimal from " + decodeJsonElement);
            }
        }
        return valueOf2;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, BigDecimal value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (encoder instanceof JsonEncoder) {
            ((JsonEncoder) encoder).encodeJsonElement(JsonElementKt.JsonPrimitive(value));
            return;
        }
        String plainString = value.toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        encoder.encodeString(plainString);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public BigDecimal deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder instanceof JsonDecoder ? decodeBigDecimal((JsonDecoder) decoder) : new BigDecimal(decoder.decodeString());
    }
}
