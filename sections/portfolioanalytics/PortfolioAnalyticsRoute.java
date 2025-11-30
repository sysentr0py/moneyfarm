package com.moneyfarm.sections.portfolioanalytics;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: PortfolioAnalyticsRoute.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00062\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "", "ProductDistribution", "PortfolioInsight", "PortfolioInsightFilters", "ModelPortfolioBreakdownDetail", "Companion", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$PortfolioInsight;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$PortfolioInsightFilters;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ProductDistribution;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public interface PortfolioAnalyticsRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: PortfolioAnalyticsRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<PortfolioAnalyticsRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute", Reflection.getOrCreateKotlinClass(PortfolioAnalyticsRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(ModelPortfolioBreakdownDetail.class), Reflection.getOrCreateKotlinClass(PortfolioInsight.class), Reflection.getOrCreateKotlinClass(PortfolioInsightFilters.class), Reflection.getOrCreateKotlinClass(ProductDistribution.class)}, new KSerializer[]{PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.PortfolioInsight", PortfolioInsight.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.PortfolioInsightFilters", PortfolioInsightFilters.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.ProductDistribution", ProductDistribution.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    /* compiled from: PortfolioAnalyticsRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ProductDistribution;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductDistribution implements PortfolioAnalyticsRoute {
        public static final int $stable = 0;
        public static final ProductDistribution INSTANCE = new ProductDistribution();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute$ProductDistribution$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = PortfolioAnalyticsRoute.ProductDistribution._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductDistribution)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -480409317;
        }

        public String toString() {
            return "ProductDistribution";
        }

        private ProductDistribution() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.ProductDistribution", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ProductDistribution> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: PortfolioAnalyticsRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$PortfolioInsight;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class PortfolioInsight implements PortfolioAnalyticsRoute {
        public static final int $stable = 0;
        public static final PortfolioInsight INSTANCE = new PortfolioInsight();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute$PortfolioInsight$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = PortfolioAnalyticsRoute.PortfolioInsight._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioInsight)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -254606808;
        }

        public String toString() {
            return "PortfolioInsight";
        }

        private PortfolioInsight() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.PortfolioInsight", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PortfolioInsight> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: PortfolioAnalyticsRoute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\rJ\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$PortfolioInsightFilters;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "<init>", "()V", "ROUTE", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class PortfolioInsightFilters implements PortfolioAnalyticsRoute {
        public static final int $stable = 0;
        public static final String ROUTE = "PortfolioAnalyticsRoute.PortfolioInsightFilters";
        public static final PortfolioInsightFilters INSTANCE = new PortfolioInsightFilters();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute$PortfolioInsightFilters$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = PortfolioAnalyticsRoute.PortfolioInsightFilters._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PortfolioInsightFilters)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 966720691;
        }

        public String toString() {
            return "PortfolioInsightFilters";
        }

        private PortfolioInsightFilters() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute.PortfolioInsightFilters", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PortfolioInsightFilters> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: PortfolioAnalyticsRoute.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute;", "composition", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getComposition$annotations", "()V", "getComposition", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class ModelPortfolioBreakdownDetail implements PortfolioAnalyticsRoute {
        private final PortfolioCompositionEntity composition;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = PortfolioAnalyticsRoute.ModelPortfolioBreakdownDetail._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(PortfolioCompositionEntity.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ ModelPortfolioBreakdownDetail copy$default(ModelPortfolioBreakdownDetail modelPortfolioBreakdownDetail, PortfolioCompositionEntity portfolioCompositionEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                portfolioCompositionEntity = modelPortfolioBreakdownDetail.composition;
            }
            return modelPortfolioBreakdownDetail.copy(portfolioCompositionEntity);
        }

        public static /* synthetic */ void getComposition$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final PortfolioCompositionEntity getComposition() {
            return this.composition;
        }

        public final ModelPortfolioBreakdownDetail copy(PortfolioCompositionEntity composition) {
            Intrinsics.checkNotNullParameter(composition, "composition");
            return new ModelPortfolioBreakdownDetail(composition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ModelPortfolioBreakdownDetail) && Intrinsics.areEqual(this.composition, ((ModelPortfolioBreakdownDetail) other).composition);
        }

        public int hashCode() {
            return this.composition.hashCode();
        }

        public String toString() {
            return "ModelPortfolioBreakdownDetail(composition=" + this.composition + ")";
        }

        /* compiled from: PortfolioAnalyticsRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ModelPortfolioBreakdownDetail> serializer() {
                return PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ModelPortfolioBreakdownDetail(int i, PortfolioCompositionEntity portfolioCompositionEntity, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, PortfolioAnalyticsRoute$ModelPortfolioBreakdownDetail$$serializer.INSTANCE.getDescriptor());
            }
            this.composition = portfolioCompositionEntity;
        }

        public ModelPortfolioBreakdownDetail(PortfolioCompositionEntity composition) {
            Intrinsics.checkNotNullParameter(composition, "composition");
            this.composition = composition;
        }

        public final PortfolioCompositionEntity getComposition() {
            return this.composition;
        }
    }
}
