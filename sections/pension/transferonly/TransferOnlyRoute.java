package com.moneyfarm.sections.pension.transferonly;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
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
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: TransferOnlyRoute.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001e2\u00020\u0001:\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u0082\u0001\r\u001f !\"#$%&'()*+¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Loading", "Provider", "ProviderSearch", "Policy", "Value", "ValidationDate", "SafeGuard", "Review", "Error", "Empty", "Confirmation", "ReviewDeleteTransfer", "SafeguardUnsure", "TO2FCTransfer", "Companion", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Confirmation;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Empty;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Error;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Loading;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Policy;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Provider;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ProviderSearch;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Review;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ReviewDeleteTransfer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeGuard;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeguardUnsure;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ValidationDate;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Value;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public abstract class TransferOnlyRoute {
    public static final int $stable = 0;
    public static final String ARG_PART_VALUE = "partValue";
    public static final String ARG_POLICY_NUMBER = "policyNumber";
    public static final String ARG_PROVIDER_ID = "providerId";
    public static final String ARG_PROVIDER_NAME = "providerName";
    public static final String ARG_TOTAL_VALUE = "totalValue";
    public static final String ARG_VALUATION_DATE = "valuationDate";
    public static final String RETRY_CONFIRM_SEND = "retryTOReviewScreen-Send";
    public static final String RETRY_DELETE_CONFIRM = "retryTOReviewScreen-Delete";
    public static final String RETRY_DELETE_REFRESH = "retryTOReviewScreen-List";
    public static final String RETRY_VALUE_LIST = "retryTOValueScreen-List";
    public static final String RETRY_VALUE_SEND = "retryTOValueScreen-Send";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _init_$_anonymous_;
            _init_$_anonymous_ = TransferOnlyRoute._init_$_anonymous_();
            return _init_$_anonymous_;
        }
    });

    public /* synthetic */ TransferOnlyRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(TransferOnlyRoute self, CompositeEncoder output, SerialDescriptor serialDesc) {
    }

    private TransferOnlyRoute() {
    }

    public /* synthetic */ TransferOnlyRoute(int i, SerializationConstructorMarker serializationConstructorMarker) {
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Loading;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Loading extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$Loading$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.Loading._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1082926212;
        }

        public String toString() {
            return "Loading";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Loading", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Loading> serializer() {
            return get$cachedSerializer();
        }

        private Loading() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Provider;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Provider extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final Provider INSTANCE = new Provider();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$Provider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.Provider._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 672213929;
        }

        public String toString() {
            return "Provider";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Provider", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Provider> serializer() {
            return get$cachedSerializer();
        }

        private Provider() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ProviderSearch;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ProviderSearch extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final ProviderSearch INSTANCE = new ProviderSearch();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$ProviderSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.ProviderSearch._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProviderSearch)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1117870769;
        }

        public String toString() {
            return "ProviderSearch";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.ProviderSearch", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ProviderSearch> serializer() {
            return get$cachedSerializer();
        }

        private ProviderSearch() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Policy;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", TransferOnlyRoute.ARG_PROVIDER_ID, "", TransferOnlyRoute.ARG_PROVIDER_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderId", "()Ljava/lang/String;", "getProviderName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Policy extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String providerId;
        private final String providerName;

        public static /* synthetic */ Policy copy$default(Policy policy, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = policy.providerId;
            }
            if ((i & 2) != 0) {
                str2 = policy.providerName;
            }
            return policy.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProviderId() {
            return this.providerId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        public final Policy copy(String providerId, String providerName) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            return new Policy(providerId, providerName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Policy)) {
                return false;
            }
            Policy policy = (Policy) other;
            return Intrinsics.areEqual(this.providerId, policy.providerId) && Intrinsics.areEqual(this.providerName, policy.providerName);
        }

        public int hashCode() {
            return (this.providerId.hashCode() * 31) + this.providerName.hashCode();
        }

        public String toString() {
            return "Policy(providerId=" + this.providerId + ", providerName=" + this.providerName + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Policy$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Policy;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Policy> serializer() {
                return TransferOnlyRoute$Policy$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Policy(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, TransferOnlyRoute$Policy$$serializer.INSTANCE.getDescriptor());
            }
            this.providerId = str;
            this.providerName = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Policy self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.providerId);
            output.encodeStringElement(serialDesc, 1, self.providerName);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Policy(String providerId, String providerName) {
            super(null);
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            this.providerId = providerId;
            this.providerName = providerName;
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public final String getProviderName() {
            return this.providerName;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Value;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", TransferOnlyRoute.ARG_PROVIDER_ID, "", TransferOnlyRoute.ARG_PROVIDER_NAME, TransferOnlyRoute.ARG_POLICY_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderId", "()Ljava/lang/String;", "getProviderName", "getPolicyNumber", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Value extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String policyNumber;
        private final String providerId;
        private final String providerName;

        public static /* synthetic */ Value copy$default(Value value, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = value.providerId;
            }
            if ((i & 2) != 0) {
                str2 = value.providerName;
            }
            if ((i & 4) != 0) {
                str3 = value.policyNumber;
            }
            return value.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProviderId() {
            return this.providerId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final Value copy(String providerId, String providerName, String policyNumber) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            return new Value(providerId, providerName, policyNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Value)) {
                return false;
            }
            Value value = (Value) other;
            return Intrinsics.areEqual(this.providerId, value.providerId) && Intrinsics.areEqual(this.providerName, value.providerName) && Intrinsics.areEqual(this.policyNumber, value.policyNumber);
        }

        public int hashCode() {
            return (((this.providerId.hashCode() * 31) + this.providerName.hashCode()) * 31) + this.policyNumber.hashCode();
        }

        public String toString() {
            return "Value(providerId=" + this.providerId + ", providerName=" + this.providerName + ", policyNumber=" + this.policyNumber + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Value$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Value;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Value> serializer() {
                return TransferOnlyRoute$Value$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Value(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, TransferOnlyRoute$Value$$serializer.INSTANCE.getDescriptor());
            }
            this.providerId = str;
            this.providerName = str2;
            this.policyNumber = str3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Value self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.providerId);
            output.encodeStringElement(serialDesc, 1, self.providerName);
            output.encodeStringElement(serialDesc, 2, self.policyNumber);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(String providerId, String providerName, String policyNumber) {
            super(null);
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            this.providerId = providerId;
            this.providerName = providerName;
            this.policyNumber = policyNumber;
        }

        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public final String getProviderName() {
            return this.providerName;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ValidationDate;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ValidationDate extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final ValidationDate INSTANCE = new ValidationDate();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$ValidationDate$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.ValidationDate._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationDate)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -125516929;
        }

        public String toString() {
            return "ValidationDate";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.ValidationDate", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ValidationDate> serializer() {
            return get$cachedSerializer();
        }

        private ValidationDate() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\fHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006."}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeGuard;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", TransferOnlyRoute.ARG_PROVIDER_ID, "", TransferOnlyRoute.ARG_PROVIDER_NAME, TransferOnlyRoute.ARG_POLICY_NUMBER, TransferOnlyRoute.ARG_TOTAL_VALUE, TransferOnlyRoute.ARG_VALUATION_DATE, TransferOnlyRoute.ARG_PART_VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderId", "()Ljava/lang/String;", "getProviderName", "getPolicyNumber", "getTotalValue", "getValuationDate", "getPartValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class SafeGuard extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String partValue;
        private final String policyNumber;
        private final String providerId;
        private final String providerName;
        private final String totalValue;
        private final String valuationDate;

        public static /* synthetic */ SafeGuard copy$default(SafeGuard safeGuard, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = safeGuard.providerId;
            }
            if ((i & 2) != 0) {
                str2 = safeGuard.providerName;
            }
            if ((i & 4) != 0) {
                str3 = safeGuard.policyNumber;
            }
            if ((i & 8) != 0) {
                str4 = safeGuard.totalValue;
            }
            if ((i & 16) != 0) {
                str5 = safeGuard.valuationDate;
            }
            if ((i & 32) != 0) {
                str6 = safeGuard.partValue;
            }
            String str7 = str5;
            String str8 = str6;
            return safeGuard.copy(str, str2, str3, str4, str7, str8);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProviderId() {
            return this.providerId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        /* renamed from: component4, reason: from getter */
        public final String getTotalValue() {
            return this.totalValue;
        }

        /* renamed from: component5, reason: from getter */
        public final String getValuationDate() {
            return this.valuationDate;
        }

        /* renamed from: component6, reason: from getter */
        public final String getPartValue() {
            return this.partValue;
        }

        public final SafeGuard copy(String providerId, String providerName, String policyNumber, String totalValue, String valuationDate, String partValue) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
            return new SafeGuard(providerId, providerName, policyNumber, totalValue, valuationDate, partValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SafeGuard)) {
                return false;
            }
            SafeGuard safeGuard = (SafeGuard) other;
            return Intrinsics.areEqual(this.providerId, safeGuard.providerId) && Intrinsics.areEqual(this.providerName, safeGuard.providerName) && Intrinsics.areEqual(this.policyNumber, safeGuard.policyNumber) && Intrinsics.areEqual(this.totalValue, safeGuard.totalValue) && Intrinsics.areEqual(this.valuationDate, safeGuard.valuationDate) && Intrinsics.areEqual(this.partValue, safeGuard.partValue);
        }

        public int hashCode() {
            int hashCode = ((((((((this.providerId.hashCode() * 31) + this.providerName.hashCode()) * 31) + this.policyNumber.hashCode()) * 31) + this.totalValue.hashCode()) * 31) + this.valuationDate.hashCode()) * 31;
            String str = this.partValue;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "SafeGuard(providerId=" + this.providerId + ", providerName=" + this.providerName + ", policyNumber=" + this.policyNumber + ", totalValue=" + this.totalValue + ", valuationDate=" + this.valuationDate + ", partValue=" + this.partValue + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeGuard$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeGuard;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SafeGuard> serializer() {
                return TransferOnlyRoute$SafeGuard$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SafeGuard(int i, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, TransferOnlyRoute$SafeGuard$$serializer.INSTANCE.getDescriptor());
            }
            this.providerId = str;
            this.providerName = str2;
            this.policyNumber = str3;
            this.totalValue = str4;
            if ((i & 16) == 0) {
                this.valuationDate = "";
            } else {
                this.valuationDate = str5;
            }
            if ((i & 32) == 0) {
                this.partValue = null;
            } else {
                this.partValue = str6;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(SafeGuard self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.providerId);
            output.encodeStringElement(serialDesc, 1, self.providerName);
            output.encodeStringElement(serialDesc, 2, self.policyNumber);
            output.encodeStringElement(serialDesc, 3, self.totalValue);
            if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.valuationDate, "")) {
                output.encodeStringElement(serialDesc, 4, self.valuationDate);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.partValue == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.partValue);
        }

        public /* synthetic */ SafeGuard(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? null : str6);
        }

        public final String getPartValue() {
            return this.partValue;
        }

        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final String getTotalValue() {
            return this.totalValue;
        }

        public final String getValuationDate() {
            return this.valuationDate;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SafeGuard(String providerId, String providerName, String policyNumber, String totalValue, String valuationDate, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            Intrinsics.checkNotNullParameter(valuationDate, "valuationDate");
            this.providerId = providerId;
            this.providerName = providerName;
            this.policyNumber = policyNumber;
            this.totalValue = totalValue;
            this.valuationDate = valuationDate;
            this.partValue = str;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Review;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Review extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final Review INSTANCE = new Review();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$Review$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.Review._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Review)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1187370224;
        }

        public String toString() {
            return "Review";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Review", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Review> serializer() {
            return get$cachedSerializer();
        }

        private Review() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Error;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "retry", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRetry", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Error extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String retry;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.retry;
            }
            return error.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRetry() {
            return this.retry;
        }

        public final Error copy(String retry) {
            Intrinsics.checkNotNullParameter(retry, "retry");
            return new Error(retry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.retry, ((Error) other).retry);
        }

        public int hashCode() {
            return this.retry.hashCode();
        }

        public String toString() {
            return "Error(retry=" + this.retry + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Error$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Error;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Error> serializer() {
                return TransferOnlyRoute$Error$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Error(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TransferOnlyRoute$Error$$serializer.INSTANCE.getDescriptor());
            }
            this.retry = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Error self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.retry);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String retry) {
            super(null);
            Intrinsics.checkNotNullParameter(retry, "retry");
            this.retry = retry;
        }

        public final String getRetry() {
            return this.retry;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Empty;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Empty extends TransferOnlyRoute {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute$Empty$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = TransferOnlyRoute.Empty._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Empty)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 88472213;
        }

        public String toString() {
            return "Empty";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Empty", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Empty> serializer() {
            return get$cachedSerializer();
        }

        private Empty() {
            super(null);
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\tJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Confirmation;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "numberOfTransfers", "", "<init>", "(I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNumberOfTransfers", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Confirmation extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int numberOfTransfers;

        public static /* synthetic */ Confirmation copy$default(Confirmation confirmation, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = confirmation.numberOfTransfers;
            }
            return confirmation.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getNumberOfTransfers() {
            return this.numberOfTransfers;
        }

        public final Confirmation copy(int numberOfTransfers) {
            return new Confirmation(numberOfTransfers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Confirmation) && this.numberOfTransfers == ((Confirmation) other).numberOfTransfers;
        }

        public int hashCode() {
            return Integer.hashCode(this.numberOfTransfers);
        }

        public String toString() {
            return "Confirmation(numberOfTransfers=" + this.numberOfTransfers + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Confirmation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Confirmation;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Confirmation> serializer() {
                return TransferOnlyRoute$Confirmation$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Confirmation(int i, int i2, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TransferOnlyRoute$Confirmation$$serializer.INSTANCE.getDescriptor());
            }
            this.numberOfTransfers = i2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(Confirmation self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeIntElement(serialDesc, 0, self.numberOfTransfers);
        }

        public Confirmation(int i) {
            super(null);
            this.numberOfTransfers = i;
        }

        public final int getNumberOfTransfers() {
            return this.numberOfTransfers;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ReviewDeleteTransfer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "transferId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTransferId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ReviewDeleteTransfer extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String transferId;

        public static /* synthetic */ ReviewDeleteTransfer copy$default(ReviewDeleteTransfer reviewDeleteTransfer, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewDeleteTransfer.transferId;
            }
            return reviewDeleteTransfer.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTransferId() {
            return this.transferId;
        }

        public final ReviewDeleteTransfer copy(String transferId) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            return new ReviewDeleteTransfer(transferId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewDeleteTransfer) && Intrinsics.areEqual(this.transferId, ((ReviewDeleteTransfer) other).transferId);
        }

        public int hashCode() {
            return this.transferId.hashCode();
        }

        public String toString() {
            return "ReviewDeleteTransfer(transferId=" + this.transferId + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ReviewDeleteTransfer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$ReviewDeleteTransfer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ReviewDeleteTransfer> serializer() {
                return TransferOnlyRoute$ReviewDeleteTransfer$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ReviewDeleteTransfer(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TransferOnlyRoute$ReviewDeleteTransfer$$serializer.INSTANCE.getDescriptor());
            }
            this.transferId = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(ReviewDeleteTransfer self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.transferId);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewDeleteTransfer(String transferId) {
            super(null);
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            this.transferId = transferId;
        }

        public final String getTransferId() {
            return this.transferId;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\tHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeguardUnsure;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", TransferOnlyRoute.ARG_PROVIDER_NAME, "", TransferOnlyRoute.ARG_POLICY_NUMBER, TransferOnlyRoute.ARG_TOTAL_VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProviderName", "()Ljava/lang/String;", "getPolicyNumber", "getTotalValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class SafeguardUnsure extends TransferOnlyRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String policyNumber;
        private final String providerName;
        private final String totalValue;

        public static /* synthetic */ SafeguardUnsure copy$default(SafeguardUnsure safeguardUnsure, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = safeguardUnsure.providerName;
            }
            if ((i & 2) != 0) {
                str2 = safeguardUnsure.policyNumber;
            }
            if ((i & 4) != 0) {
                str3 = safeguardUnsure.totalValue;
            }
            return safeguardUnsure.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTotalValue() {
            return this.totalValue;
        }

        public final SafeguardUnsure copy(String providerName, String policyNumber, String totalValue) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            return new SafeguardUnsure(providerName, policyNumber, totalValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SafeguardUnsure)) {
                return false;
            }
            SafeguardUnsure safeguardUnsure = (SafeguardUnsure) other;
            return Intrinsics.areEqual(this.providerName, safeguardUnsure.providerName) && Intrinsics.areEqual(this.policyNumber, safeguardUnsure.policyNumber) && Intrinsics.areEqual(this.totalValue, safeguardUnsure.totalValue);
        }

        public int hashCode() {
            return (((this.providerName.hashCode() * 31) + this.policyNumber.hashCode()) * 31) + this.totalValue.hashCode();
        }

        public String toString() {
            return "SafeguardUnsure(providerName=" + this.providerName + ", policyNumber=" + this.policyNumber + ", totalValue=" + this.totalValue + ")";
        }

        /* compiled from: TransferOnlyRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeguardUnsure$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$SafeguardUnsure;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SafeguardUnsure> serializer() {
                return TransferOnlyRoute$SafeguardUnsure$$serializer.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SafeguardUnsure(int i, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            super(i, serializationConstructorMarker);
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, TransferOnlyRoute$SafeguardUnsure$$serializer.INSTANCE.getDescriptor());
            }
            this.providerName = str;
            this.policyNumber = str2;
            this.totalValue = str3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_playStoreRelease(SafeguardUnsure self, CompositeEncoder output, SerialDescriptor serialDesc) {
            TransferOnlyRoute.write$Self(self, output, serialDesc);
            output.encodeStringElement(serialDesc, 0, self.providerName);
            output.encodeStringElement(serialDesc, 1, self.policyNumber);
            output.encodeStringElement(serialDesc, 2, self.totalValue);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SafeguardUnsure(String providerName, String policyNumber, String totalValue) {
            super(null);
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            this.providerName = providerName;
            this.policyNumber = policyNumber;
            this.totalValue = totalValue;
        }

        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final String getTotalValue() {
            return this.totalValue;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;", "", TransferOnlyRoute.ARG_PROVIDER_NAME, "", TransferOnlyRoute.ARG_POLICY_NUMBER, TransferOnlyRoute.ARG_TOTAL_VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "getPolicyNumber", "getTotalValue", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TO2FCTransfer {
        public static final int $stable = 0;
        private final String policyNumber;
        private final String providerName;
        private final String totalValue;

        public static /* synthetic */ TO2FCTransfer copy$default(TO2FCTransfer tO2FCTransfer, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tO2FCTransfer.providerName;
            }
            if ((i & 2) != 0) {
                str2 = tO2FCTransfer.policyNumber;
            }
            if ((i & 4) != 0) {
                str3 = tO2FCTransfer.totalValue;
            }
            return tO2FCTransfer.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProviderName() {
            return this.providerName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTotalValue() {
            return this.totalValue;
        }

        public final TO2FCTransfer copy(String providerName, String policyNumber, String totalValue) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            return new TO2FCTransfer(providerName, policyNumber, totalValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TO2FCTransfer)) {
                return false;
            }
            TO2FCTransfer tO2FCTransfer = (TO2FCTransfer) other;
            return Intrinsics.areEqual(this.providerName, tO2FCTransfer.providerName) && Intrinsics.areEqual(this.policyNumber, tO2FCTransfer.policyNumber) && Intrinsics.areEqual(this.totalValue, tO2FCTransfer.totalValue);
        }

        public int hashCode() {
            return (((this.providerName.hashCode() * 31) + this.policyNumber.hashCode()) * 31) + this.totalValue.hashCode();
        }

        public String toString() {
            return "TO2FCTransfer(providerName=" + this.providerName + ", policyNumber=" + this.policyNumber + ", totalValue=" + this.totalValue + ")";
        }

        public TO2FCTransfer(String providerName, String policyNumber, String totalValue) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(policyNumber, "policyNumber");
            Intrinsics.checkNotNullParameter(totalValue, "totalValue");
            this.providerName = providerName;
            this.policyNumber = policyNumber;
            this.totalValue = totalValue;
        }

        public final String getPolicyNumber() {
            return this.policyNumber;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final String getTotalValue() {
            return this.totalValue;
        }
    }

    /* compiled from: TransferOnlyRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$Companion;", "", "<init>", "()V", "ARG_PROVIDER_ID", "", "ARG_PROVIDER_NAME", "ARG_POLICY_NUMBER", "ARG_TOTAL_VALUE", "ARG_VALUATION_DATE", "ARG_PART_VALUE", "RETRY_VALUE_SEND", "RETRY_VALUE_LIST", "RETRY_DELETE_CONFIRM", "RETRY_DELETE_REFRESH", "RETRY_CONFIRM_SEND", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) TransferOnlyRoute.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<TransferOnlyRoute> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return new SealedClassSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute", Reflection.getOrCreateKotlinClass(TransferOnlyRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(Confirmation.class), Reflection.getOrCreateKotlinClass(Empty.class), Reflection.getOrCreateKotlinClass(Error.class), Reflection.getOrCreateKotlinClass(Loading.class), Reflection.getOrCreateKotlinClass(Policy.class), Reflection.getOrCreateKotlinClass(Provider.class), Reflection.getOrCreateKotlinClass(ProviderSearch.class), Reflection.getOrCreateKotlinClass(Review.class), Reflection.getOrCreateKotlinClass(ReviewDeleteTransfer.class), Reflection.getOrCreateKotlinClass(SafeGuard.class), Reflection.getOrCreateKotlinClass(SafeguardUnsure.class), Reflection.getOrCreateKotlinClass(ValidationDate.class), Reflection.getOrCreateKotlinClass(Value.class)}, new KSerializer[]{TransferOnlyRoute$Confirmation$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Empty", Empty.INSTANCE, new Annotation[0]), TransferOnlyRoute$Error$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Loading", Loading.INSTANCE, new Annotation[0]), TransferOnlyRoute$Policy$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Provider", Provider.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.ProviderSearch", ProviderSearch.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.Review", Review.INSTANCE, new Annotation[0]), TransferOnlyRoute$ReviewDeleteTransfer$$serializer.INSTANCE, TransferOnlyRoute$SafeGuard$$serializer.INSTANCE, TransferOnlyRoute$SafeguardUnsure$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute.ValidationDate", ValidationDate.INSTANCE, new Annotation[0]), TransferOnlyRoute$Value$$serializer.INSTANCE}, new Annotation[0]);
    }
}
