package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: UpdateRecurringPaymentOrderRoute.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00052\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute;", "", "Main", "Result", "UpdateAmount", "Companion", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Main;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public interface UpdateRecurringPaymentOrderRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<UpdateRecurringPaymentOrderRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute", Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(Main.class), Reflection.getOrCreateKotlinClass(Result.class), Reflection.getOrCreateKotlinClass(UpdateAmount.class)}, new KSerializer[]{new ObjectSerializer("com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute.Main", Main.INSTANCE, new Annotation[0]), UpdateRecurringPaymentOrderRoute$Result$$serializer.INSTANCE, UpdateRecurringPaymentOrderRoute$UpdateAmount$$serializer.INSTANCE}, new Annotation[0]);
        }
    }

    /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Main;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Main implements UpdateRecurringPaymentOrderRoute {
        public static final int $stable = 0;
        public static final Main INSTANCE = new Main();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute$Main$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = UpdateRecurringPaymentOrderRoute.Main._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Main)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 51085620;
        }

        public String toString() {
            return "Main";
        }

        private Main() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute.Main", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Main> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute;", "portfolioId", "", "portfolioName", "success", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Result implements UpdateRecurringPaymentOrderRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String portfolioId;
        private final String portfolioName;
        private final boolean success;

        public static /* synthetic */ Result copy$default(Result result, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = result.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = result.portfolioName;
            }
            if ((i & 4) != 0) {
                z = result.success;
            }
            return result.copy(str, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final Result copy(String portfolioId, String portfolioName, boolean success) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            return new Result(portfolioId, portfolioName, success);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.portfolioId, result.portfolioId) && Intrinsics.areEqual(this.portfolioName, result.portfolioName) && this.success == result.success;
        }

        public int hashCode() {
            return (((this.portfolioId.hashCode() * 31) + this.portfolioName.hashCode()) * 31) + Boolean.hashCode(this.success);
        }

        public String toString() {
            return "Result(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", success=" + this.success + ")";
        }

        /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Result> serializer() {
                return UpdateRecurringPaymentOrderRoute$Result$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Result(int i, String str, String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, UpdateRecurringPaymentOrderRoute$Result$$serializer.INSTANCE.getDescriptor());
            }
            this.portfolioId = str;
            this.portfolioName = str2;
            this.success = z;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Result self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.portfolioId);
            output.encodeStringElement(serialDesc, 1, self.portfolioName);
            output.encodeBooleanElement(serialDesc, 2, self.success);
        }

        public Result(String portfolioId, String portfolioName, boolean z) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.success = z;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final boolean getSuccess() {
            return this.success;
        }
    }

    /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B3\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute;", "recurringPlanAmount", "", "paymentAmount", "prefillValue", "<init>", "(DDD)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDDDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecurringPlanAmount", "()D", "getPaymentAmount", "getPrefillValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class UpdateAmount implements UpdateRecurringPaymentOrderRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final double paymentAmount;
        private final double prefillValue;
        private final double recurringPlanAmount;

        public static /* synthetic */ UpdateAmount copy$default(UpdateAmount updateAmount, double d, double d2, double d3, int i, Object obj) {
            if ((i & 1) != 0) {
                d = updateAmount.recurringPlanAmount;
            }
            double d4 = d;
            if ((i & 2) != 0) {
                d2 = updateAmount.paymentAmount;
            }
            double d5 = d2;
            if ((i & 4) != 0) {
                d3 = updateAmount.prefillValue;
            }
            return updateAmount.copy(d4, d5, d3);
        }

        /* renamed from: component1, reason: from getter */
        public final double getRecurringPlanAmount() {
            return this.recurringPlanAmount;
        }

        /* renamed from: component2, reason: from getter */
        public final double getPaymentAmount() {
            return this.paymentAmount;
        }

        /* renamed from: component3, reason: from getter */
        public final double getPrefillValue() {
            return this.prefillValue;
        }

        public final UpdateAmount copy(double recurringPlanAmount, double paymentAmount, double prefillValue) {
            return new UpdateAmount(recurringPlanAmount, paymentAmount, prefillValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAmount)) {
                return false;
            }
            UpdateAmount updateAmount = (UpdateAmount) other;
            return Double.compare(this.recurringPlanAmount, updateAmount.recurringPlanAmount) == 0 && Double.compare(this.paymentAmount, updateAmount.paymentAmount) == 0 && Double.compare(this.prefillValue, updateAmount.prefillValue) == 0;
        }

        public int hashCode() {
            return (((Double.hashCode(this.recurringPlanAmount) * 31) + Double.hashCode(this.paymentAmount)) * 31) + Double.hashCode(this.prefillValue);
        }

        public String toString() {
            return "UpdateAmount(recurringPlanAmount=" + this.recurringPlanAmount + ", paymentAmount=" + this.paymentAmount + ", prefillValue=" + this.prefillValue + ")";
        }

        /* compiled from: UpdateRecurringPaymentOrderRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$UpdateAmount;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<UpdateAmount> serializer() {
                return UpdateRecurringPaymentOrderRoute$UpdateAmount$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ UpdateAmount(int i, double d, double d2, double d3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, UpdateRecurringPaymentOrderRoute$UpdateAmount$$serializer.INSTANCE.getDescriptor());
            }
            this.recurringPlanAmount = d;
            this.paymentAmount = d2;
            this.prefillValue = d3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(UpdateAmount self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeDoubleElement(serialDesc, 0, self.recurringPlanAmount);
            output.encodeDoubleElement(serialDesc, 1, self.paymentAmount);
            output.encodeDoubleElement(serialDesc, 2, self.prefillValue);
        }

        public UpdateAmount(double d, double d2, double d3) {
            this.recurringPlanAmount = d;
            this.paymentAmount = d2;
            this.prefillValue = d3;
        }

        public final double getPaymentAmount() {
            return this.paymentAmount;
        }

        public final double getPrefillValue() {
            return this.prefillValue;
        }

        public final double getRecurringPlanAmount() {
            return this.recurringPlanAmount;
        }
    }
}
