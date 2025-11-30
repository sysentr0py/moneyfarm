package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: CorporateActionElectionOption.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 X2\u00020\u0001:\u0003VWXB\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015B¥\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J§\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010J\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0017HÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010#R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u001c\u001a\u0004\b\b\u0010'R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010#R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010#R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001c\u001a\u0004\b/\u00100R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u001c\u001a\u0004\b2\u0010#R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010#R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010\u001c\u001a\u0004\b6\u0010#R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u001c\u001a\u0004\b8\u0010\u001eR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u0010\u001c\u001a\u0004\b:\u0010\u001e¨\u0006Y"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "", "id", "", "optionCode", "totalHoldings", "Ljava/math/BigDecimal;", "electedHoldings", "isDefaultOption", "", "minExercisableMultipleQuantity", "minExercisableQuantity", "price", "cashMovementType", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;", "unelectedHoldings", "maximumElectableHoldings", "totalAvailableCash", "payDate", "replyDeadline", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ZLjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ZLjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getOptionCode$annotations", "getOptionCode", "getTotalHoldings$annotations", "getTotalHoldings", "()Ljava/math/BigDecimal;", "getElectedHoldings$annotations", "getElectedHoldings", "isDefaultOption$annotations", "()Z", "getMinExercisableMultipleQuantity$annotations", "getMinExercisableMultipleQuantity", "getMinExercisableQuantity$annotations", "getMinExercisableQuantity", "getPrice$annotations", "getPrice", "getCashMovementType$annotations", "getCashMovementType", "()Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;", "getUnelectedHoldings$annotations", "getUnelectedHoldings", "getMaximumElectableHoldings$annotations", "getMaximumElectableHoldings", "getTotalAvailableCash$annotations", "getTotalAvailableCash", "getPayDate$annotations", "getPayDate", "getReplyDeadline$annotations", "getReplyDeadline", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "CashMovementType", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class CorporateActionElectionOption {

    @SerializedName("cashMovementType")
    private final CashMovementType cashMovementType;

    @SerializedName("electedHoldings")
    private final BigDecimal electedHoldings;

    @SerializedName("id")
    private final String id;

    @SerializedName("isDefaultOption")
    private final boolean isDefaultOption;

    @SerializedName("maximumElectableHoldings")
    private final BigDecimal maximumElectableHoldings;

    @SerializedName("minExercisableMultipleQuantity")
    private final BigDecimal minExercisableMultipleQuantity;

    @SerializedName("minExercisableQuantity")
    private final BigDecimal minExercisableQuantity;

    @SerializedName("optionCode")
    private final String optionCode;

    @SerializedName("payDate")
    private final String payDate;

    @SerializedName("price")
    private final BigDecimal price;

    @SerializedName("replyDeadline")
    private final String replyDeadline;

    @SerializedName("totalAvailableCash")
    private final BigDecimal totalAvailableCash;

    @SerializedName("totalHoldings")
    private final BigDecimal totalHoldings;

    @SerializedName("unelectedHoldings")
    private final BigDecimal unelectedHoldings;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = CorporateActionElectionOption._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = CorporateActionElectionOption._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = CorporateActionElectionOption._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = CorporateActionElectionOption._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = CorporateActionElectionOption._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = CorporateActionElectionOption._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$5;
            _childSerializers$_anonymous_$5 = CorporateActionElectionOption._childSerializers$_anonymous_$5();
            return _childSerializers$_anonymous_$5;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$6;
            _childSerializers$_anonymous_$6 = CorporateActionElectionOption._childSerializers$_anonymous_$6();
            return _childSerializers$_anonymous_$6;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$7;
            _childSerializers$_anonymous_$7 = CorporateActionElectionOption._childSerializers$_anonymous_$7();
            return _childSerializers$_anonymous_$7;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption.CashMovementType", CashMovementType.values(), new String[]{"debit", "credit"}, new Annotation[][]{null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    @SerialName("cashMovementType")
    public static /* synthetic */ void getCashMovementType$annotations() {
    }

    @SerialName("electedHoldings")
    public static /* synthetic */ void getElectedHoldings$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("maximumElectableHoldings")
    public static /* synthetic */ void getMaximumElectableHoldings$annotations() {
    }

    @SerialName("minExercisableMultipleQuantity")
    public static /* synthetic */ void getMinExercisableMultipleQuantity$annotations() {
    }

    @SerialName("minExercisableQuantity")
    public static /* synthetic */ void getMinExercisableQuantity$annotations() {
    }

    @SerialName("optionCode")
    public static /* synthetic */ void getOptionCode$annotations() {
    }

    @SerialName("payDate")
    public static /* synthetic */ void getPayDate$annotations() {
    }

    @SerialName("price")
    public static /* synthetic */ void getPrice$annotations() {
    }

    @SerialName("replyDeadline")
    public static /* synthetic */ void getReplyDeadline$annotations() {
    }

    @SerialName("totalAvailableCash")
    public static /* synthetic */ void getTotalAvailableCash$annotations() {
    }

    @SerialName("totalHoldings")
    public static /* synthetic */ void getTotalHoldings$annotations() {
    }

    @SerialName("unelectedHoldings")
    public static /* synthetic */ void getUnelectedHoldings$annotations() {
    }

    @SerialName("isDefaultOption")
    public static /* synthetic */ void isDefaultOption$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final BigDecimal getUnelectedHoldings() {
        return this.unelectedHoldings;
    }

    /* renamed from: component11, reason: from getter */
    public final BigDecimal getMaximumElectableHoldings() {
        return this.maximumElectableHoldings;
    }

    /* renamed from: component12, reason: from getter */
    public final BigDecimal getTotalAvailableCash() {
        return this.totalAvailableCash;
    }

    /* renamed from: component13, reason: from getter */
    public final String getPayDate() {
        return this.payDate;
    }

    /* renamed from: component14, reason: from getter */
    public final String getReplyDeadline() {
        return this.replyDeadline;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOptionCode() {
        return this.optionCode;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getTotalHoldings() {
        return this.totalHoldings;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getElectedHoldings() {
        return this.electedHoldings;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDefaultOption() {
        return this.isDefaultOption;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getMinExercisableMultipleQuantity() {
        return this.minExercisableMultipleQuantity;
    }

    /* renamed from: component7, reason: from getter */
    public final BigDecimal getMinExercisableQuantity() {
        return this.minExercisableQuantity;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }

    public final CorporateActionElectionOption copy(String id, String optionCode, BigDecimal totalHoldings, BigDecimal electedHoldings, boolean isDefaultOption, BigDecimal minExercisableMultipleQuantity, BigDecimal minExercisableQuantity, BigDecimal price, CashMovementType cashMovementType, BigDecimal unelectedHoldings, BigDecimal maximumElectableHoldings, BigDecimal totalAvailableCash, String payDate, String replyDeadline) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(optionCode, "optionCode");
        Intrinsics.checkNotNullParameter(totalHoldings, "totalHoldings");
        Intrinsics.checkNotNullParameter(electedHoldings, "electedHoldings");
        return new CorporateActionElectionOption(id, optionCode, totalHoldings, electedHoldings, isDefaultOption, minExercisableMultipleQuantity, minExercisableQuantity, price, cashMovementType, unelectedHoldings, maximumElectableHoldings, totalAvailableCash, payDate, replyDeadline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionElectionOption)) {
            return false;
        }
        CorporateActionElectionOption corporateActionElectionOption = (CorporateActionElectionOption) other;
        return Intrinsics.areEqual(this.id, corporateActionElectionOption.id) && Intrinsics.areEqual(this.optionCode, corporateActionElectionOption.optionCode) && Intrinsics.areEqual(this.totalHoldings, corporateActionElectionOption.totalHoldings) && Intrinsics.areEqual(this.electedHoldings, corporateActionElectionOption.electedHoldings) && this.isDefaultOption == corporateActionElectionOption.isDefaultOption && Intrinsics.areEqual(this.minExercisableMultipleQuantity, corporateActionElectionOption.minExercisableMultipleQuantity) && Intrinsics.areEqual(this.minExercisableQuantity, corporateActionElectionOption.minExercisableQuantity) && Intrinsics.areEqual(this.price, corporateActionElectionOption.price) && this.cashMovementType == corporateActionElectionOption.cashMovementType && Intrinsics.areEqual(this.unelectedHoldings, corporateActionElectionOption.unelectedHoldings) && Intrinsics.areEqual(this.maximumElectableHoldings, corporateActionElectionOption.maximumElectableHoldings) && Intrinsics.areEqual(this.totalAvailableCash, corporateActionElectionOption.totalAvailableCash) && Intrinsics.areEqual(this.payDate, corporateActionElectionOption.payDate) && Intrinsics.areEqual(this.replyDeadline, corporateActionElectionOption.replyDeadline);
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.optionCode.hashCode()) * 31) + this.totalHoldings.hashCode()) * 31) + this.electedHoldings.hashCode()) * 31) + Boolean.hashCode(this.isDefaultOption)) * 31;
        BigDecimal bigDecimal = this.minExercisableMultipleQuantity;
        int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.minExercisableQuantity;
        int hashCode3 = (hashCode2 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
        BigDecimal bigDecimal3 = this.price;
        int hashCode4 = (hashCode3 + (bigDecimal3 == null ? 0 : bigDecimal3.hashCode())) * 31;
        CashMovementType cashMovementType = this.cashMovementType;
        int hashCode5 = (hashCode4 + (cashMovementType == null ? 0 : cashMovementType.hashCode())) * 31;
        BigDecimal bigDecimal4 = this.unelectedHoldings;
        int hashCode6 = (hashCode5 + (bigDecimal4 == null ? 0 : bigDecimal4.hashCode())) * 31;
        BigDecimal bigDecimal5 = this.maximumElectableHoldings;
        int hashCode7 = (hashCode6 + (bigDecimal5 == null ? 0 : bigDecimal5.hashCode())) * 31;
        BigDecimal bigDecimal6 = this.totalAvailableCash;
        int hashCode8 = (hashCode7 + (bigDecimal6 == null ? 0 : bigDecimal6.hashCode())) * 31;
        String str = this.payDate;
        int hashCode9 = (hashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.replyDeadline;
        return hashCode9 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CorporateActionElectionOption(id=" + this.id + ", optionCode=" + this.optionCode + ", totalHoldings=" + this.totalHoldings + ", electedHoldings=" + this.electedHoldings + ", isDefaultOption=" + this.isDefaultOption + ", minExercisableMultipleQuantity=" + this.minExercisableMultipleQuantity + ", minExercisableQuantity=" + this.minExercisableQuantity + ", price=" + this.price + ", cashMovementType=" + this.cashMovementType + ", unelectedHoldings=" + this.unelectedHoldings + ", maximumElectableHoldings=" + this.maximumElectableHoldings + ", totalAvailableCash=" + this.totalAvailableCash + ", payDate=" + this.payDate + ", replyDeadline=" + this.replyDeadline + ")";
    }

    /* compiled from: CorporateActionElectionOption.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CorporateActionElectionOption> serializer() {
            return CorporateActionElectionOption$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CorporateActionElectionOption(int i, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, boolean z, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, CashMovementType cashMovementType, BigDecimal bigDecimal6, BigDecimal bigDecimal7, BigDecimal bigDecimal8, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, CorporateActionElectionOption$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.optionCode = str2;
        this.totalHoldings = bigDecimal;
        this.electedHoldings = bigDecimal2;
        this.isDefaultOption = z;
        if ((i & 32) == 0) {
            this.minExercisableMultipleQuantity = null;
        } else {
            this.minExercisableMultipleQuantity = bigDecimal3;
        }
        if ((i & 64) == 0) {
            this.minExercisableQuantity = null;
        } else {
            this.minExercisableQuantity = bigDecimal4;
        }
        if ((i & 128) == 0) {
            this.price = null;
        } else {
            this.price = bigDecimal5;
        }
        if ((i & 256) == 0) {
            this.cashMovementType = null;
        } else {
            this.cashMovementType = cashMovementType;
        }
        if ((i & 512) == 0) {
            this.unelectedHoldings = null;
        } else {
            this.unelectedHoldings = bigDecimal6;
        }
        if ((i & 1024) == 0) {
            this.maximumElectableHoldings = null;
        } else {
            this.maximumElectableHoldings = bigDecimal7;
        }
        if ((i & 2048) == 0) {
            this.totalAvailableCash = null;
        } else {
            this.totalAvailableCash = bigDecimal8;
        }
        if ((i & 4096) == 0) {
            this.payDate = null;
        } else {
            this.payDate = str3;
        }
        if ((i & 8192) == 0) {
            this.replyDeadline = null;
        } else {
            this.replyDeadline = str4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(CorporateActionElectionOption self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.optionCode);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.totalHoldings);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.electedHoldings);
        output.encodeBooleanElement(serialDesc, 4, self.isDefaultOption);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.minExercisableMultipleQuantity != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.minExercisableMultipleQuantity);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.minExercisableQuantity != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.minExercisableQuantity);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.price != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.price);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.cashMovementType != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.cashMovementType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.unelectedHoldings != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.unelectedHoldings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.maximumElectableHoldings != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.maximumElectableHoldings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.totalAvailableCash != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.totalAvailableCash);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.payDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.payDate);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && self.replyDeadline == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.replyDeadline);
    }

    public CorporateActionElectionOption(String id, String optionCode, BigDecimal totalHoldings, BigDecimal electedHoldings, boolean z, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, CashMovementType cashMovementType, BigDecimal bigDecimal4, BigDecimal bigDecimal5, BigDecimal bigDecimal6, String str, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(optionCode, "optionCode");
        Intrinsics.checkNotNullParameter(totalHoldings, "totalHoldings");
        Intrinsics.checkNotNullParameter(electedHoldings, "electedHoldings");
        this.id = id;
        this.optionCode = optionCode;
        this.totalHoldings = totalHoldings;
        this.electedHoldings = electedHoldings;
        this.isDefaultOption = z;
        this.minExercisableMultipleQuantity = bigDecimal;
        this.minExercisableQuantity = bigDecimal2;
        this.price = bigDecimal3;
        this.cashMovementType = cashMovementType;
        this.unelectedHoldings = bigDecimal4;
        this.maximumElectableHoldings = bigDecimal5;
        this.totalAvailableCash = bigDecimal6;
        this.payDate = str;
        this.replyDeadline = str2;
    }

    public /* synthetic */ CorporateActionElectionOption(String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, boolean z, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, CashMovementType cashMovementType, BigDecimal bigDecimal6, BigDecimal bigDecimal7, BigDecimal bigDecimal8, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bigDecimal, bigDecimal2, z, (i & 32) != 0 ? null : bigDecimal3, (i & 64) != 0 ? null : bigDecimal4, (i & 128) != 0 ? null : bigDecimal5, (i & 256) != 0 ? null : cashMovementType, (i & 512) != 0 ? null : bigDecimal6, (i & 1024) != 0 ? null : bigDecimal7, (i & 2048) != 0 ? null : bigDecimal8, (i & 4096) != 0 ? null : str3, (i & 8192) != 0 ? null : str4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getOptionCode() {
        return this.optionCode;
    }

    public final BigDecimal getTotalHoldings() {
        return this.totalHoldings;
    }

    public final BigDecimal getElectedHoldings() {
        return this.electedHoldings;
    }

    public final boolean isDefaultOption() {
        return this.isDefaultOption;
    }

    public final BigDecimal getMinExercisableMultipleQuantity() {
        return this.minExercisableMultipleQuantity;
    }

    public final BigDecimal getMinExercisableQuantity() {
        return this.minExercisableQuantity;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }

    public final BigDecimal getUnelectedHoldings() {
        return this.unelectedHoldings;
    }

    public final BigDecimal getMaximumElectableHoldings() {
        return this.maximumElectableHoldings;
    }

    public final BigDecimal getTotalAvailableCash() {
        return this.totalAvailableCash;
    }

    public final String getPayDate() {
        return this.payDate;
    }

    public final String getReplyDeadline() {
        return this.replyDeadline;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CorporateActionElectionOption.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;", "", "<init>", "(Ljava/lang/String;I)V", "Debit", "Credit", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CashMovementType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CashMovementType[] $VALUES;

        @SerializedName("debit")
        @SerialName("debit")
        public static final CashMovementType Debit = new CashMovementType("Debit", 0);

        @SerializedName("credit")
        @SerialName("credit")
        public static final CashMovementType Credit = new CashMovementType("Credit", 1);

        private static final /* synthetic */ CashMovementType[] $values() {
            return new CashMovementType[]{Debit, Credit};
        }

        public static EnumEntries<CashMovementType> getEntries() {
            return $ENTRIES;
        }

        public static CashMovementType valueOf(String str) {
            return (CashMovementType) Enum.valueOf(CashMovementType.class, str);
        }

        public static CashMovementType[] values() {
            return (CashMovementType[]) $VALUES.clone();
        }

        private CashMovementType(String str, int i) {
        }

        static {
            CashMovementType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
