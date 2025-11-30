package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PaymentOrder.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/payment/PaymentOrder.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class PaymentOrder$$serializer implements GeneratedSerializer<PaymentOrder> {
    public static final PaymentOrder$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private PaymentOrder$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PaymentOrder$$serializer paymentOrder$$serializer = new PaymentOrder$$serializer();
        INSTANCE = paymentOrder$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.payment.PaymentOrder", paymentOrder$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("paymentMethod", false);
        pluginGeneratedSerialDescriptor.addElement("frequency", false);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.DESTINATION, false);
        pluginGeneratedSerialDescriptor.addElement("createdAt", false);
        pluginGeneratedSerialDescriptor.addElement("confirmedAt", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = PaymentOrder.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, PaymentOrderPaymentMethod$$serializer.INSTANCE, PaymentOrderFrequency$$serializer.INSTANCE, lazyArr[3].getValue(), lazyArr[4].getValue(), PaymentOrderDestination$$serializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x008f. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final PaymentOrder deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        String str;
        PaymentOrderStatus paymentOrderStatus;
        String str2;
        PaymentOrderPaymentMethod paymentOrderPaymentMethod;
        PaymentOrderFrequency paymentOrderFrequency;
        BigDecimal bigDecimal;
        String str3;
        PaymentOrderDestination paymentOrderDestination;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = PaymentOrder.$childSerializers;
        int i2 = 7;
        int i3 = 3;
        String str4 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            PaymentOrderPaymentMethod paymentOrderPaymentMethod2 = (PaymentOrderPaymentMethod) beginStructure.decodeSerializableElement(serialDescriptor, 1, PaymentOrderPaymentMethod$$serializer.INSTANCE, null);
            PaymentOrderFrequency paymentOrderFrequency2 = (PaymentOrderFrequency) beginStructure.decodeSerializableElement(serialDescriptor, 2, PaymentOrderFrequency$$serializer.INSTANCE, null);
            BigDecimal bigDecimal2 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            PaymentOrderStatus paymentOrderStatus2 = (PaymentOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            PaymentOrderDestination paymentOrderDestination2 = (PaymentOrderDestination) beginStructure.decodeSerializableElement(serialDescriptor, 5, PaymentOrderDestination$$serializer.INSTANCE, null);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 6);
            paymentOrderStatus = paymentOrderStatus2;
            str2 = decodeStringElement;
            str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            str = decodeStringElement2;
            paymentOrderDestination = paymentOrderDestination2;
            paymentOrderFrequency = paymentOrderFrequency2;
            bigDecimal = bigDecimal2;
            paymentOrderPaymentMethod = paymentOrderPaymentMethod2;
            i = 255;
        } else {
            boolean z = true;
            int i4 = 0;
            String str5 = null;
            PaymentOrderDestination paymentOrderDestination3 = null;
            PaymentOrderStatus paymentOrderStatus3 = null;
            PaymentOrderPaymentMethod paymentOrderPaymentMethod3 = null;
            PaymentOrderFrequency paymentOrderFrequency3 = null;
            BigDecimal bigDecimal3 = null;
            str = null;
            while (z) {
                int i5 = i3;
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 3;
                    case 0:
                        str4 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i2 = 7;
                        i3 = 3;
                    case 1:
                        paymentOrderPaymentMethod3 = (PaymentOrderPaymentMethod) beginStructure.decodeSerializableElement(serialDescriptor, 1, PaymentOrderPaymentMethod$$serializer.INSTANCE, paymentOrderPaymentMethod3);
                        i4 |= 2;
                        i2 = 7;
                        i3 = 3;
                    case 2:
                        paymentOrderFrequency3 = (PaymentOrderFrequency) beginStructure.decodeSerializableElement(serialDescriptor, 2, PaymentOrderFrequency$$serializer.INSTANCE, paymentOrderFrequency3);
                        i4 |= 4;
                        i2 = 7;
                        i3 = 3;
                    case 3:
                        bigDecimal3 = (BigDecimal) beginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), bigDecimal3);
                        i4 |= 8;
                        i3 = i5;
                        i2 = 7;
                    case 4:
                        paymentOrderStatus3 = (PaymentOrderStatus) beginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), paymentOrderStatus3);
                        i4 |= 16;
                        i3 = i5;
                    case 5:
                        paymentOrderDestination3 = (PaymentOrderDestination) beginStructure.decodeSerializableElement(serialDescriptor, 5, PaymentOrderDestination$$serializer.INSTANCE, paymentOrderDestination3);
                        i4 |= 32;
                        i3 = i5;
                    case 6:
                        str = beginStructure.decodeStringElement(serialDescriptor, 6);
                        i4 |= 64;
                        i3 = i5;
                    case 7:
                        str5 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, StringSerializer.INSTANCE, str5);
                        i4 |= 128;
                        i3 = i5;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            BigDecimal bigDecimal4 = bigDecimal3;
            paymentOrderStatus = paymentOrderStatus3;
            str2 = str4;
            paymentOrderPaymentMethod = paymentOrderPaymentMethod3;
            paymentOrderFrequency = paymentOrderFrequency3;
            bigDecimal = bigDecimal4;
            str3 = str5;
            paymentOrderDestination = paymentOrderDestination3;
            i = i4;
        }
        beginStructure.endStructure(serialDescriptor);
        return new PaymentOrder(i, str2, paymentOrderPaymentMethod, paymentOrderFrequency, bigDecimal, paymentOrderStatus, paymentOrderDestination, str, str3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PaymentOrder value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        PaymentOrder.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
