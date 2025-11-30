package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PortfolioDisinvestmentCreationRequest.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0002\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentCreationRequest;", "", "isLiquidation", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "reason", "", "<init>", "(ZLjava/lang/Number;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/Number;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "isLiquidation$annotations", "()V", "()Z", "getAmount$annotations", "getAmount", "()Ljava/lang/Number;", "getReason$annotations", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class PortfolioDisinvestmentCreationRequest {

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final Number amount;

    @SerializedName("isLiquidation")
    private final boolean isLiquidation;

    @SerializedName("reason")
    private final String reason;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.PortfolioDisinvestmentCreationRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PortfolioDisinvestmentCreationRequest._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    public PortfolioDisinvestmentCreationRequest() {
        this(false, (Number) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ PortfolioDisinvestmentCreationRequest copy$default(PortfolioDisinvestmentCreationRequest portfolioDisinvestmentCreationRequest, boolean z, Number number, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = portfolioDisinvestmentCreationRequest.isLiquidation;
        }
        if ((i & 2) != 0) {
            number = portfolioDisinvestmentCreationRequest.amount;
        }
        if ((i & 4) != 0) {
            str = portfolioDisinvestmentCreationRequest.reason;
        }
        return portfolioDisinvestmentCreationRequest.copy(z, number, str);
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getAmount$annotations() {
    }

    @SerialName("reason")
    public static /* synthetic */ void getReason$annotations() {
    }

    @SerialName("isLiquidation")
    public static /* synthetic */ void isLiquidation$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLiquidation() {
        return this.isLiquidation;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final PortfolioDisinvestmentCreationRequest copy(boolean isLiquidation, Number amount, String reason) {
        return new PortfolioDisinvestmentCreationRequest(isLiquidation, amount, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioDisinvestmentCreationRequest)) {
            return false;
        }
        PortfolioDisinvestmentCreationRequest portfolioDisinvestmentCreationRequest = (PortfolioDisinvestmentCreationRequest) other;
        return this.isLiquidation == portfolioDisinvestmentCreationRequest.isLiquidation && Intrinsics.areEqual(this.amount, portfolioDisinvestmentCreationRequest.amount) && Intrinsics.areEqual(this.reason, portfolioDisinvestmentCreationRequest.reason);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isLiquidation) * 31;
        Number number = this.amount;
        int hashCode2 = (hashCode + (number == null ? 0 : number.hashCode())) * 31;
        String str = this.reason;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PortfolioDisinvestmentCreationRequest(isLiquidation=" + this.isLiquidation + ", amount=" + this.amount + ", reason=" + this.reason + ")";
    }

    /* compiled from: PortfolioDisinvestmentCreationRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentCreationRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentCreationRequest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PortfolioDisinvestmentCreationRequest> serializer() {
            return PortfolioDisinvestmentCreationRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PortfolioDisinvestmentCreationRequest(int i, boolean z, Number number, String str, SerializationConstructorMarker serializationConstructorMarker) {
        this.isLiquidation = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.amount = null;
        } else {
            this.amount = number;
        }
        if ((i & 4) == 0) {
            this.reason = null;
        } else {
            this.reason = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(PortfolioDisinvestmentCreationRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isLiquidation) {
            output.encodeBooleanElement(serialDesc, 0, self.isLiquidation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.amount != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.amount);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.reason == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.reason);
    }

    public PortfolioDisinvestmentCreationRequest(boolean z, Number number, String str) {
        this.isLiquidation = z;
        this.amount = number;
        this.reason = str;
    }

    public /* synthetic */ PortfolioDisinvestmentCreationRequest(boolean z, Number number, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : number, (i & 4) != 0 ? null : str);
    }

    public final boolean isLiquidation() {
        return this.isLiquidation;
    }

    public final Number getAmount() {
        return this.amount;
    }

    public final String getReason() {
        return this.reason;
    }
}
