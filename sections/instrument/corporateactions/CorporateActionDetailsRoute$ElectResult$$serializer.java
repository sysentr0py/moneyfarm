package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;

/* compiled from: CorporateActionDetailsRoute.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute.ElectResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "deserialize-Wba-rhc", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "serialize-3judOeU", "(Lkotlinx/serialization/encoding/Encoder;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes10.dex */
public final /* synthetic */ class CorporateActionDetailsRoute$ElectResult$$serializer implements GeneratedSerializer<CorporateActionDetailsRoute.ElectResult> {
    public static final int $stable;
    public static final CorporateActionDetailsRoute$ElectResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CorporateActionDetailsRoute$ElectResult$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CorporateActionDetailsRoute$ElectResult$$serializer corporateActionDetailsRoute$ElectResult$$serializer = new CorporateActionDetailsRoute$ElectResult$$serializer();
        INSTANCE = corporateActionDetailsRoute$ElectResult$$serializer;
        $stable = 8;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute.ElectResult", corporateActionDetailsRoute$ElectResult$$serializer);
        inlineClassDescriptor.addElement("args", false);
        descriptor = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{CorporateActionDetailsRoute$ElectResult$ArgsWrapper$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        return CorporateActionDetailsRoute.ElectResult.m19114boximpl(m19111deserializeWbarhc(decoder));
    }

    /* renamed from: deserialize-Wba-rhc, reason: not valid java name */
    public final CorporateActionDetailsRoute.ElectResult.ArgsWrapper m19111deserializeWbarhc(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return CorporateActionDetailsRoute.ElectResult.m19115constructorimpl((CorporateActionDetailsRoute.ElectResult.ArgsWrapper) decoder.decodeInline(descriptor).decodeSerializableValue(CorporateActionDetailsRoute$ElectResult$ArgsWrapper$$serializer.INSTANCE));
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        m19112serialize3judOeU(encoder, ((CorporateActionDetailsRoute.ElectResult) obj).getArgs());
    }

    /* renamed from: serialize-3judOeU, reason: not valid java name */
    public final void m19112serialize3judOeU(Encoder encoder, CorporateActionDetailsRoute.ElectResult.ArgsWrapper value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Encoder encodeInline = encoder.encodeInline(descriptor);
        if (encodeInline == null) {
            return;
        }
        encodeInline.encodeSerializableValue(CorporateActionDetailsRoute$ElectResult$ArgsWrapper$$serializer.INSTANCE, value);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
