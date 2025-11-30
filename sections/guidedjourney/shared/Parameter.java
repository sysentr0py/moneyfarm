package com.moneyfarm.sections.guidedjourney.shared;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: Parameter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0004%&'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Parameter;", "", "placeholder", "Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Placeholder;", "resolver", "Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Resolver;", "<init>", "(Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Placeholder;Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Resolver;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/sections/guidedjourney/shared/Parameter$Placeholder;Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Resolver;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlaceholder$annotations", "()V", "getPlaceholder", "()Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Placeholder;", "getResolver$annotations", "getResolver", "()Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Resolver;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "Placeholder", "Resolver", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final /* data */ class Parameter {
    public static final int $stable = 0;

    @SerializedName("placeholder")
    private final Placeholder placeholder;

    @SerializedName("resolverId")
    private final Resolver resolver;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.shared.Parameter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = Parameter._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.shared.Parameter$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = Parameter._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.guidedjourney.shared.Parameter.Placeholder", Placeholder.values(), new String[]{"value"}, new Annotation[][]{null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.sections.guidedjourney.shared.Parameter.Resolver", Resolver.values(), new String[]{"isaCashInterestRate"}, new Annotation[][]{null}, null);
    }

    public static /* synthetic */ Parameter copy$default(Parameter parameter, Placeholder placeholder, Resolver resolver, int i, Object obj) {
        if ((i & 1) != 0) {
            placeholder = parameter.placeholder;
        }
        if ((i & 2) != 0) {
            resolver = parameter.resolver;
        }
        return parameter.copy(placeholder, resolver);
    }

    @SerialName("placeholder")
    public static /* synthetic */ void getPlaceholder$annotations() {
    }

    @SerialName("resolverId")
    public static /* synthetic */ void getResolver$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: component2, reason: from getter */
    public final Resolver getResolver() {
        return this.resolver;
    }

    public final Parameter copy(Placeholder placeholder, Resolver resolver) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return new Parameter(placeholder, resolver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Parameter)) {
            return false;
        }
        Parameter parameter = (Parameter) other;
        return this.placeholder == parameter.placeholder && this.resolver == parameter.resolver;
    }

    public int hashCode() {
        return (this.placeholder.hashCode() * 31) + this.resolver.hashCode();
    }

    public String toString() {
        return "Parameter(placeholder=" + this.placeholder + ", resolver=" + this.resolver + ")";
    }

    /* compiled from: Parameter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/guidedjourney/shared/Parameter;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Parameter> serializer() {
            return Parameter$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Parameter(int i, Placeholder placeholder, Resolver resolver, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, Parameter$$serializer.INSTANCE.getDescriptor());
        }
        this.placeholder = placeholder;
        this.resolver = resolver;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_playStoreRelease(Parameter self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.placeholder);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.resolver);
    }

    public Parameter(Placeholder placeholder, Resolver resolver) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.placeholder = placeholder;
        this.resolver = resolver;
    }

    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }

    public final Resolver getResolver() {
        return this.resolver;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Parameter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Placeholder;", "", "<init>", "(Ljava/lang/String;I)V", "Value", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Placeholder {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Placeholder[] $VALUES;

        @SerializedName("value")
        @SerialName("value")
        public static final Placeholder Value = new Placeholder("Value", 0);

        private static final /* synthetic */ Placeholder[] $values() {
            return new Placeholder[]{Value};
        }

        public static EnumEntries<Placeholder> getEntries() {
            return $ENTRIES;
        }

        public static Placeholder valueOf(String str) {
            return (Placeholder) Enum.valueOf(Placeholder.class, str);
        }

        public static Placeholder[] values() {
            return (Placeholder[]) $VALUES.clone();
        }

        private Placeholder(String str, int i) {
        }

        static {
            Placeholder[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Parameter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/guidedjourney/shared/Parameter$Resolver;", "", "<init>", "(Ljava/lang/String;I)V", "IsaCashInterestRate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Resolver {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Resolver[] $VALUES;

        @SerializedName("isaCashInterestRate")
        @SerialName("isaCashInterestRate")
        public static final Resolver IsaCashInterestRate = new Resolver("IsaCashInterestRate", 0);

        private static final /* synthetic */ Resolver[] $values() {
            return new Resolver[]{IsaCashInterestRate};
        }

        public static EnumEntries<Resolver> getEntries() {
            return $ENTRIES;
        }

        public static Resolver valueOf(String str) {
            return (Resolver) Enum.valueOf(Resolver.class, str);
        }

        public static Resolver[] values() {
            return (Resolver[]) $VALUES.clone();
        }

        private Resolver(String str, int i) {
        }

        static {
            Resolver[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
