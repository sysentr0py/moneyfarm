package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes11.dex */
public final /* synthetic */ class VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer implements GeneratedSerializer<VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement> {
    public static final int $stable;
    public static final VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer vMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer = new VMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer();
        INSTANCE = vMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement", vMPortfolioRecommendationPreview$IllustrationData$MediumProjectedBenefitsAtRetirement$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("annuityIncomeWithPensionCommencementLumpSum", false);
        pluginGeneratedSerialDescriptor.addElement("pensionCommencementLumpSum", false);
        pluginGeneratedSerialDescriptor.addElement("totalAmount", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), lazyArr[1].getValue(), lazyArr[2].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        int i;
        Number number;
        Number number2;
        Number number3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        lazyArr = VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement.$childSerializers;
        Number number4 = null;
        if (beginStructure.decodeSequentially()) {
            Number number5 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            Number number6 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            number3 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            number = number5;
            i = 7;
            number2 = number6;
        } else {
            boolean z = true;
            int i2 = 0;
            Number number7 = null;
            Number number8 = null;
            while (z) {
                int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                if (decodeElementIndex == -1) {
                    z = false;
                } else if (decodeElementIndex == 0) {
                    number4 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), number4);
                    i2 |= 1;
                } else if (decodeElementIndex == 1) {
                    number7 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), number7);
                    i2 |= 2;
                } else {
                    if (decodeElementIndex != 2) {
                        throw new UnknownFieldException(decodeElementIndex);
                    }
                    number8 = (Number) beginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), number8);
                    i2 |= 4;
                }
            }
            i = i2;
            number = number4;
            number2 = number7;
            number3 = number8;
        }
        beginStructure.endStructure(serialDescriptor);
        return new VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement(i, number, number2, number3, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder beginStructure = encoder.beginStructure(serialDescriptor);
        VMPortfolioRecommendationPreview.IllustrationData.MediumProjectedBenefitsAtRetirement.write$Self$app_playStoreRelease(value, beginStructure, serialDescriptor);
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
