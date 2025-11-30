package com.moneyfarm.data.publicApi.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.payment.BankAccount;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.List;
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

/* compiled from: BankAccount.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/payment/BankAccount.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class BankAccount$$serializer implements GeneratedSerializer<BankAccount> {
    public static final BankAccount$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private BankAccount$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        BankAccount$$serializer bankAccount$$serializer = new BankAccount$$serializer();
        INSTANCE = bankAccount$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.payment.BankAccount", bankAccount$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement(ViewHierarchyNode.JsonKeys.IDENTIFIER, false);
        pluginGeneratedSerialDescriptor.addElement("status", false);
        pluginGeneratedSerialDescriptor.addElement(ECommerceParamNames.PRODUCTS, false);
        pluginGeneratedSerialDescriptor.addElement("availablePaymentMethods", false);
        pluginGeneratedSerialDescriptor.addElement("bank", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = BankAccount.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, BankAccountIdentifier$$serializer.INSTANCE, lazyArr[3].getValue(), SafeProductListSerializer.INSTANCE, lazyArr[5].getValue(), BuiltinSerializersKt.getNullable(Bank$$serializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x007c. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final BankAccount deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        Bank bank;
        String str;
        BankAccountIdentifier bankAccountIdentifier;
        List list;
        List list2;
        String str2;
        BankAccount.Status status;
        int i;
        char c;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = BankAccount.$childSerializers;
        int i2 = 6;
        String str3 = null;
        if (beginStructure.decodeSequentially()) {
            String decodeStringElement = beginStructure.decodeStringElement(serialDescriptor, 0);
            String decodeStringElement2 = beginStructure.decodeStringElement(serialDescriptor, 1);
            BankAccountIdentifier bankAccountIdentifier2 = (BankAccountIdentifier) beginStructure.decodeSerializableElement(serialDescriptor, 2, BankAccountIdentifier$$serializer.INSTANCE, null);
            BankAccount.Status status2 = (BankAccount.Status) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            List list3 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 4, SafeProductListSerializer.INSTANCE, null);
            list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            bank = (Bank) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, Bank$$serializer.INSTANCE, null);
            list = list3;
            bankAccountIdentifier = bankAccountIdentifier2;
            status = status2;
            str2 = decodeStringElement2;
            str = decodeStringElement;
            i = 127;
        } else {
            boolean z = true;
            int i3 = 0;
            Bank bank2 = null;
            List list4 = null;
            String str4 = null;
            BankAccountIdentifier bankAccountIdentifier3 = null;
            BankAccount.Status status3 = null;
            List list5 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                    case 0:
                        i3 |= 1;
                        str3 = beginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 = 6;
                    case 1:
                        c = 2;
                        str4 = beginStructure.decodeStringElement(serialDescriptor, 1);
                        i3 |= 2;
                        i2 = 6;
                    case 2:
                        c = 2;
                        bankAccountIdentifier3 = (BankAccountIdentifier) beginStructure.decodeSerializableElement(serialDescriptor, 2, BankAccountIdentifier$$serializer.INSTANCE, bankAccountIdentifier3);
                        i3 |= 4;
                        i2 = 6;
                    case 3:
                        status3 = (BankAccount.Status) beginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), status3);
                        i3 |= 8;
                    case 4:
                        list5 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 4, SafeProductListSerializer.INSTANCE, list5);
                        i3 |= 16;
                    case 5:
                        list4 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list4);
                        i3 |= 32;
                    case 6:
                        bank2 = (Bank) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, Bank$$serializer.INSTANCE, bank2);
                        i3 |= 64;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            List list6 = list5;
            bank = bank2;
            str = str3;
            bankAccountIdentifier = bankAccountIdentifier3;
            list = list6;
            BankAccount.Status status4 = status3;
            list2 = list4;
            str2 = str4;
            status = status4;
            i = i3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new BankAccount(i, str, str2, bankAccountIdentifier, status, list, list2, bank, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, BankAccount value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        BankAccount.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
