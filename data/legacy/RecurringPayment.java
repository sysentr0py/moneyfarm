package com.moneyfarm.data.legacy;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.p002enum.LegacyPaymentMethod;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: RecurringPayment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002BCB[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\b\u0010*\u001a\u0004\u0018\u00010+J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#Jb\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u000bHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001e\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010 R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010$\u0012\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0011\u0010'\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006D"}, d2 = {"Lcom/moneyfarm/data/legacy/RecurringPayment;", "", "id", "", "portfolioId", "from", TypedValues.TransitionType.S_TO, "method", "mAmount", "Ljava/math/BigDecimal;", "mPaymentDay", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getPortfolioId$annotations", "getPortfolioId", "getFrom$annotations", "getFrom", "getTo$annotations", "getTo", "getMethod$annotations", "getMethod", "getMAmount$annotations", "getMAmount", "()Ljava/math/BigDecimal;", "getMPaymentDay$annotations", "getMPaymentDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "getAmount", "paymentDay", "getPaymentDay", "()I", "getPaymentMethod", "Lcom/moneyfarm/data/enum/LegacyPaymentMethod;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;)Lcom/moneyfarm/data/legacy/RecurringPayment;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class RecurringPayment {

    @SerializedName("from")
    private final String from;

    @SerializedName("id")
    private final String id;

    @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    private final BigDecimal mAmount;

    @SerializedName("paymentDay")
    private final Integer mPaymentDay;

    @SerializedName("method")
    private final String method;

    @SerializedName("portfolioId")
    private final String portfolioId;

    @SerializedName(TypedValues.TransitionType.S_TO)
    private final String to;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.legacy.RecurringPayment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = RecurringPayment._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null};

    public RecurringPayment() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (BigDecimal) null, (Integer) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ RecurringPayment copy$default(RecurringPayment recurringPayment, String str, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recurringPayment.id;
        }
        if ((i & 2) != 0) {
            str2 = recurringPayment.portfolioId;
        }
        if ((i & 4) != 0) {
            str3 = recurringPayment.from;
        }
        if ((i & 8) != 0) {
            str4 = recurringPayment.to;
        }
        if ((i & 16) != 0) {
            str5 = recurringPayment.method;
        }
        if ((i & 32) != 0) {
            bigDecimal = recurringPayment.mAmount;
        }
        if ((i & 64) != 0) {
            num = recurringPayment.mPaymentDay;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        Integer num2 = num;
        String str6 = str5;
        String str7 = str3;
        return recurringPayment.copy(str, str2, str7, str4, str6, bigDecimal2, num2);
    }

    @SerialName("from")
    public static /* synthetic */ void getFrom$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
    public static /* synthetic */ void getMAmount$annotations() {
    }

    @SerialName("paymentDay")
    public static /* synthetic */ void getMPaymentDay$annotations() {
    }

    @SerialName("method")
    public static /* synthetic */ void getMethod$annotations() {
    }

    @SerialName("portfolioId")
    public static /* synthetic */ void getPortfolioId$annotations() {
    }

    @SerialName(TypedValues.TransitionType.S_TO)
    public static /* synthetic */ void getTo$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getMAmount() {
        return this.mAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getMPaymentDay() {
        return this.mPaymentDay;
    }

    public final RecurringPayment copy(String id, String portfolioId, String from, String to, String method, BigDecimal mAmount, Integer mPaymentDay) {
        return new RecurringPayment(id, portfolioId, from, to, method, mAmount, mPaymentDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringPayment)) {
            return false;
        }
        RecurringPayment recurringPayment = (RecurringPayment) other;
        return Intrinsics.areEqual(this.id, recurringPayment.id) && Intrinsics.areEqual(this.portfolioId, recurringPayment.portfolioId) && Intrinsics.areEqual(this.from, recurringPayment.from) && Intrinsics.areEqual(this.to, recurringPayment.to) && Intrinsics.areEqual(this.method, recurringPayment.method) && Intrinsics.areEqual(this.mAmount, recurringPayment.mAmount) && Intrinsics.areEqual(this.mPaymentDay, recurringPayment.mPaymentDay);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.portfolioId;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.from;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.to;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.method;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        BigDecimal bigDecimal = this.mAmount;
        int hashCode6 = (hashCode5 + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        Integer num = this.mPaymentDay;
        return hashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "RecurringPayment(id=" + this.id + ", portfolioId=" + this.portfolioId + ", from=" + this.from + ", to=" + this.to + ", method=" + this.method + ", mAmount=" + this.mAmount + ", mPaymentDay=" + this.mPaymentDay + ")";
    }

    /* compiled from: RecurringPayment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/legacy/RecurringPayment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<RecurringPayment> serializer() {
            return RecurringPayment$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RecurringPayment(int i, String str, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Integer num, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.portfolioId = null;
        } else {
            this.portfolioId = str2;
        }
        if ((i & 4) == 0) {
            this.from = null;
        } else {
            this.from = str3;
        }
        if ((i & 8) == 0) {
            this.to = null;
        } else {
            this.to = str4;
        }
        if ((i & 16) == 0) {
            this.method = null;
        } else {
            this.method = str5;
        }
        if ((i & 32) == 0) {
            this.mAmount = null;
        } else {
            this.mAmount = bigDecimal;
        }
        if ((i & 64) == 0) {
            this.mPaymentDay = null;
        } else {
            this.mPaymentDay = num;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(RecurringPayment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.portfolioId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.portfolioId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.from != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.from);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.to != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.to);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.method != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.method);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.mAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.mAmount);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.mPaymentDay == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.mPaymentDay);
    }

    public RecurringPayment(String str, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Integer num) {
        this.id = str;
        this.portfolioId = str2;
        this.from = str3;
        this.to = str4;
        this.method = str5;
        this.mAmount = bigDecimal;
        this.mPaymentDay = num;
    }

    public /* synthetic */ RecurringPayment(String str, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : bigDecimal, (i & 64) != 0 ? null : num);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getTo() {
        return this.to;
    }

    public final String getMethod() {
        return this.method;
    }

    public final BigDecimal getMAmount() {
        return this.mAmount;
    }

    public final Integer getMPaymentDay() {
        return this.mPaymentDay;
    }

    public final BigDecimal getAmount() {
        BigDecimal bigDecimal = this.mAmount;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        return ZERO;
    }

    public final int getPaymentDay() {
        Integer num = this.mPaymentDay;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final LegacyPaymentMethod getPaymentMethod() {
        LegacyPaymentMethod legacyPaymentMethod;
        String str = this.method;
        LegacyPaymentMethod[] values = LegacyPaymentMethod.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                legacyPaymentMethod = null;
                break;
            }
            legacyPaymentMethod = values[i];
            LegacyPaymentMethod legacyPaymentMethod2 = legacyPaymentMethod;
            if (str != null && StringsKt.equals(str, legacyPaymentMethod2.getKey(), true)) {
                break;
            }
            i++;
        }
        return legacyPaymentMethod;
    }
}
