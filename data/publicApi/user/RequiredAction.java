package com.moneyfarm.data.publicApi.user;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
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

/* compiled from: RequiredAction.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0003()*B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J)\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0014¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/RequiredAction;", "", "claim", "Lcom/moneyfarm/data/publicApi/user/RequiredAction$ClaimType;", "dueDate", "", "resourceId", "<init>", "(Lcom/moneyfarm/data/publicApi/user/RequiredAction$ClaimType;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/data/publicApi/user/RequiredAction$ClaimType;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClaim$annotations", "()V", "getClaim", "()Lcom/moneyfarm/data/publicApi/user/RequiredAction$ClaimType;", "getDueDate$annotations", "getDueDate", "()Ljava/lang/String;", "getResourceId$annotations", "getResourceId", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "ClaimType", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class RequiredAction {

    @SerializedName("claim")
    private final ClaimType claim;

    @SerializedName("dueDate")
    private final String dueDate;

    @SerializedName("resource")
    private final String resourceId;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.user.RequiredAction$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = RequiredAction._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.user.RequiredAction.ClaimType", ClaimType.values(), new String[]{"required", "warning"}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ RequiredAction copy$default(RequiredAction requiredAction, ClaimType claimType, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            claimType = requiredAction.claim;
        }
        if ((i & 2) != 0) {
            str = requiredAction.dueDate;
        }
        if ((i & 4) != 0) {
            str2 = requiredAction.resourceId;
        }
        return requiredAction.copy(claimType, str, str2);
    }

    @SerialName("claim")
    public static /* synthetic */ void getClaim$annotations() {
    }

    @SerialName("dueDate")
    public static /* synthetic */ void getDueDate$annotations() {
    }

    @SerialName("resource")
    public static /* synthetic */ void getResourceId$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final ClaimType getClaim() {
        return this.claim;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDueDate() {
        return this.dueDate;
    }

    /* renamed from: component3, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    public final RequiredAction copy(ClaimType claim, String dueDate, String resourceId) {
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        return new RequiredAction(claim, dueDate, resourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequiredAction)) {
            return false;
        }
        RequiredAction requiredAction = (RequiredAction) other;
        return this.claim == requiredAction.claim && Intrinsics.areEqual(this.dueDate, requiredAction.dueDate) && Intrinsics.areEqual(this.resourceId, requiredAction.resourceId);
    }

    public int hashCode() {
        ClaimType claimType = this.claim;
        return ((((claimType == null ? 0 : claimType.hashCode()) * 31) + this.dueDate.hashCode()) * 31) + this.resourceId.hashCode();
    }

    public String toString() {
        return "RequiredAction(claim=" + this.claim + ", dueDate=" + this.dueDate + ", resourceId=" + this.resourceId + ")";
    }

    /* compiled from: RequiredAction.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/RequiredAction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/user/RequiredAction;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RequiredAction> serializer() {
            return RequiredAction$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RequiredAction(int i, ClaimType claimType, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, RequiredAction$$serializer.INSTANCE.getDescriptor());
        }
        this.claim = claimType;
        this.dueDate = str;
        this.resourceId = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(RequiredAction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.claim);
        output.encodeStringElement(serialDesc, 1, self.dueDate);
        output.encodeStringElement(serialDesc, 2, self.resourceId);
    }

    public RequiredAction(ClaimType claimType, String dueDate, String resourceId) {
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.claim = claimType;
        this.dueDate = dueDate;
        this.resourceId = resourceId;
    }

    public final ClaimType getClaim() {
        return this.claim;
    }

    public final String getDueDate() {
        return this.dueDate;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RequiredAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/user/RequiredAction$ClaimType;", "", "<init>", "(Ljava/lang/String;I)V", "Required", HttpHeaders.WARNING, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ClaimType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ClaimType[] $VALUES;

        @SerializedName("required")
        @SerialName("required")
        public static final ClaimType Required = new ClaimType("Required", 0);

        @SerializedName("warning")
        @SerialName("warning")
        public static final ClaimType Warning = new ClaimType(HttpHeaders.WARNING, 1);

        private static final /* synthetic */ ClaimType[] $values() {
            return new ClaimType[]{Required, Warning};
        }

        public static EnumEntries<ClaimType> getEntries() {
            return $ENTRIES;
        }

        public static ClaimType valueOf(String str) {
            return (ClaimType) Enum.valueOf(ClaimType.class, str);
        }

        public static ClaimType[] values() {
            return (ClaimType[]) $VALUES.clone();
        }

        private ClaimType(String str, int i) {
        }

        static {
            ClaimType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
