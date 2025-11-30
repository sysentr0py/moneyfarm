package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import java.math.BigDecimal;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioApplication.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/data/publicApi/PortfolioApplication.Product.Details.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioApplication$Product$Details;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class PortfolioApplication$Product$Details$$serializer implements GeneratedSerializer<PortfolioApplication.Product.Details> {
    public static final PortfolioApplication$Product$Details$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private PortfolioApplication$Product$Details$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PortfolioApplication$Product$Details$$serializer portfolioApplication$Product$Details$$serializer = new PortfolioApplication$Product$Details$$serializer();
        INSTANCE = portfolioApplication$Product$Details$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.data.publicApi.PortfolioApplication.Product.Details", portfolioApplication$Product$Details$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("investmentStyle", false);
        pluginGeneratedSerialDescriptor.addElement("investmentAllocation", false);
        pluginGeneratedSerialDescriptor.addElement("initialInvestment", false);
        pluginGeneratedSerialDescriptor.addElement(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, true);
        pluginGeneratedSerialDescriptor.addElement("riskLevel", true);
        pluginGeneratedSerialDescriptor.addElement("maxPortfolioLevels", true);
        pluginGeneratedSerialDescriptor.addElement(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, true);
        pluginGeneratedSerialDescriptor.addElement(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, true);
        pluginGeneratedSerialDescriptor.addElement(ProductIntroRoute.ProductIntroName.IS_TRANSFER, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = PortfolioApplication.Product.Details.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) lazyArr[0].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE)};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x00b4. Please report as an issue. */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final PortfolioApplication.Product.Details deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        Boolean bool;
        InvestmentStyle investmentStyle;
        Integer num;
        BigDecimal bigDecimal;
        String str;
        InvestmentAllocation investmentAllocation;
        Integer num2;
        List list;
        int i;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = PortfolioApplication.Product.Details.$childSerializers;
        int i2 = 7;
        InvestmentStyle investmentStyle2 = null;
        if (beginStructure.decodeSequentially()) {
            InvestmentStyle investmentStyle3 = (InvestmentStyle) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            InvestmentAllocation investmentAllocation2 = (InvestmentAllocation) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            bigDecimal = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            List list2 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Integer num3 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, IntSerializer.INSTANCE, null);
            String str2 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            bool = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 7, BooleanSerializer.INSTANCE, null);
            str = str2;
            num = num4;
            bool2 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, null);
            num2 = num3;
            i = 511;
            investmentAllocation = investmentAllocation2;
            list = list2;
            investmentStyle = investmentStyle3;
        } else {
            int i3 = 3;
            int i4 = 2;
            int i5 = 1;
            boolean z = true;
            int i6 = 0;
            Boolean bool3 = null;
            Boolean bool4 = null;
            String str3 = null;
            Integer num5 = null;
            Integer num6 = null;
            List list3 = null;
            InvestmentAllocation investmentAllocation3 = null;
            BigDecimal bigDecimal2 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                switch (decodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        i5 = 1;
                        i4 = 2;
                        i3 = 3;
                    case 0:
                        investmentStyle2 = (InvestmentStyle) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), investmentStyle2);
                        i6 |= 1;
                        i2 = 7;
                        i5 = 1;
                        i4 = 2;
                        i3 = 3;
                    case 1:
                        investmentAllocation3 = (InvestmentAllocation) beginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), investmentAllocation3);
                        i6 |= 2;
                        i2 = 7;
                        i4 = 2;
                        i3 = 3;
                    case 2:
                        bigDecimal2 = (BigDecimal) beginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), bigDecimal2);
                        i6 |= 4;
                        i2 = 7;
                        i3 = 3;
                    case 3:
                        list3 = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), list3);
                        i6 |= 8;
                        i2 = 7;
                    case 4:
                        num6 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, num6);
                        i6 |= 16;
                        i2 = 7;
                    case 5:
                        num5 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, IntSerializer.INSTANCE, num5);
                        i6 |= 32;
                        i2 = 7;
                    case 6:
                        str3 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str3);
                        i6 |= 64;
                        i2 = 7;
                    case 7:
                        bool4 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, i2, BooleanSerializer.INSTANCE, bool4);
                        i6 |= 128;
                    case 8:
                        bool3 = (Boolean) beginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, bool3);
                        i6 |= 256;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            BigDecimal bigDecimal3 = bigDecimal2;
            bool = bool4;
            investmentStyle = investmentStyle2;
            num = num5;
            bigDecimal = bigDecimal3;
            InvestmentAllocation investmentAllocation4 = investmentAllocation3;
            str = str3;
            investmentAllocation = investmentAllocation4;
            List list4 = list3;
            num2 = num6;
            list = list4;
            i = i6;
            bool2 = bool3;
        }
        beginStructure.endStructure(serialDescriptor);
        return new PortfolioApplication.Product.Details(i, investmentStyle, investmentAllocation, bigDecimal, list, num2, num, str, bool, bool2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PortfolioApplication.Product.Details value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        PortfolioApplication.Product.Details.write$Self$data_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
