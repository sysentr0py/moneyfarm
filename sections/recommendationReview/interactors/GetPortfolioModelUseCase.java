package com.moneyfarm.sections.recommendationReview.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.domain.DoubleExtensions;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioAssetClassEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: GetPortfolioModelUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \r2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001:\u0002\r\u000eB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase$Input;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/recommendations/RecommendationReviewPortfolioModelEntity;", "recommendationRepository", "Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRecommendationRepository;)V", "execute", "input", "(Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Input", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GetPortfolioModelUseCase extends AbsUseCase<Input, Either<? extends MfErrorEntity, ? extends RecommendationReviewPortfolioModelEntity>> {
    public static final double PERCENTAGE_AVERAGE = 0.5d;
    public static final double PERCENTAGE_BEST = 0.025d;
    private final PortfolioRecommendationRepository recommendationRepository;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.moneyfarm.core.interactors.AbsUseCase
    public /* bridge */ /* synthetic */ Object execute(Input input, Continuation<? super Either<? extends MfErrorEntity, ? extends RecommendationReviewPortfolioModelEntity>> continuation) {
        return execute2(input, (Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewPortfolioModelEntity>>) continuation);
    }

    public GetPortfolioModelUseCase(PortfolioRecommendationRepository recommendationRepository) {
        Intrinsics.checkNotNullParameter(recommendationRepository, "recommendationRepository");
        this.recommendationRepository = recommendationRepository;
    }

    /* compiled from: GetPortfolioModelUseCase.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\u0005*\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase$Companion;", "", "<init>", "()V", "PERCENTAGE_BEST", "", "PERCENTAGE_AVERAGE", "percentageForAssetClasses", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity;", "filter", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioAssetClassEntity;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final double percentageForAssetClasses(ModelPortfolioEntity modelPortfolioEntity, Function1<? super PortfolioAssetClassEntity, Boolean> function1) {
            List<PortfolioAssetClassEntity> assetClasses = modelPortfolioEntity.getAssetClasses();
            ArrayList arrayList = new ArrayList();
            for (Object obj : assetClasses) {
                if (function1.invoke(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += DoubleExtensions.INSTANCE.round(((PortfolioAssetClassEntity) it.next()).getWeight().doubleValue(), 2);
            }
            return d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x01e4, code lost:
    
        r0 = kotlin.TuplesKt.to(r5, new com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity.Returns(r9, new com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity.Returns.Value(r7, java.math.BigDecimal.valueOf(r11.getExpectedValue().doubleValue()))));
        r6.put(r0.getFirst(), r0.getSecond());
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute2(Input input, Continuation<? super Either<? extends MfErrorEntity, RecommendationReviewPortfolioModelEntity>> continuation) {
        GetPortfolioModelUseCase$execute$1 getPortfolioModelUseCase$execute$1;
        int i;
        Object obj;
        Input input2;
        Either either;
        Input input3;
        ModelPortfolioEntity modelPortfolioEntity;
        Either either2;
        Object obj2;
        if (continuation instanceof GetPortfolioModelUseCase$execute$1) {
            getPortfolioModelUseCase$execute$1 = (GetPortfolioModelUseCase$execute$1) continuation;
            if ((getPortfolioModelUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                getPortfolioModelUseCase$execute$1.label -= Integer.MIN_VALUE;
                GetPortfolioModelUseCase$execute$1 getPortfolioModelUseCase$execute$12 = getPortfolioModelUseCase$execute$1;
                Object obj3 = getPortfolioModelUseCase$execute$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = getPortfolioModelUseCase$execute$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    PortfolioRecommendationRepository portfolioRecommendationRepository = this.recommendationRepository;
                    String modelPortfolioId = input.getModelPortfolioId();
                    PlatformEntity platformEntity = input.getPlatformEntity();
                    getPortfolioModelUseCase$execute$12.L$0 = input;
                    getPortfolioModelUseCase$execute$12.label = 1;
                    Object modelPortfolio = portfolioRecommendationRepository.getModelPortfolio(modelPortfolioId, platformEntity, getPortfolioModelUseCase$execute$12);
                    if (modelPortfolio != coroutine_suspended) {
                        obj = modelPortfolio;
                        input2 = input;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = getPortfolioModelUseCase$execute$12.I$1;
                    int i3 = getPortfolioModelUseCase$execute$12.I$0;
                    modelPortfolioEntity = (ModelPortfolioEntity) getPortfolioModelUseCase$execute$12.L$2;
                    input3 = (Input) getPortfolioModelUseCase$execute$12.L$0;
                    ResultKt.throwOnFailure(obj3);
                    either2 = (Either) obj3;
                    if (!(either2 instanceof Either.Right)) {
                        ModelPortfolioEntity.ExpectedPerformances expectedPerformances = (ModelPortfolioEntity.ExpectedPerformances) ((Either.Right) either2).getValue();
                        int riskLevel = modelPortfolioEntity.getRiskLevel();
                        MfS.Companion companion = MfS.INSTANCE;
                        Iterator<T> it = modelPortfolioEntity.getComponents().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (((PortfolioComponentEntity) obj2).getType() == PortfolioComponentEntity.ComponentType.Core) {
                                break;
                            }
                        }
                        PortfolioComponentEntity portfolioComponentEntity = (PortfolioComponentEntity) obj2;
                        String smithers = companion.smithers("portfolio.model." + (portfolioComponentEntity != null ? portfolioComponentEntity.getId() : null) + ".description", new MfSParam[0]);
                        Companion companion2 = INSTANCE;
                        Double boxDouble = Boxing.boxDouble(companion2.percentageForAssetClasses(modelPortfolioEntity, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                boolean execute$lambda$8$lambda$7$lambda$1;
                                execute$lambda$8$lambda$7$lambda$1 = GetPortfolioModelUseCase.execute$lambda$8$lambda$7$lambda$1((PortfolioAssetClassEntity) obj4);
                                return Boolean.valueOf(execute$lambda$8$lambda$7$lambda$1);
                            }
                        }));
                        Double boxDouble2 = Boxing.boxDouble(companion2.percentageForAssetClasses(modelPortfolioEntity, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                boolean execute$lambda$8$lambda$7$lambda$2;
                                execute$lambda$8$lambda$7$lambda$2 = GetPortfolioModelUseCase.execute$lambda$8$lambda$7$lambda$2((PortfolioAssetClassEntity) obj4);
                                return Boolean.valueOf(execute$lambda$8$lambda$7$lambda$2);
                            }
                        }));
                        Double boxDouble3 = Boxing.boxDouble(DoubleExtensions.INSTANCE.round(1.0d - companion2.percentageForAssetClasses(modelPortfolioEntity, new Function1() { // from class: com.moneyfarm.sections.recommendationReview.interactors.GetPortfolioModelUseCase$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                boolean execute$lambda$8$lambda$7$lambda$3;
                                execute$lambda$8$lambda$7$lambda$3 = GetPortfolioModelUseCase.execute$lambda$8$lambda$7$lambda$3((PortfolioAssetClassEntity) obj4);
                                return Boolean.valueOf(execute$lambda$8$lambda$7$lambda$3);
                            }
                        }), 2));
                        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> percentage0975 = expectedPerformances.getPercentage0975();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(percentage0975, 10)), 16));
                        Iterator<T> it2 = percentage0975.iterator();
                        while (it2.hasNext()) {
                            Integer boxInt = Boxing.boxInt(((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it2.next()).getYear());
                            Double boxDouble4 = Boxing.boxDouble(0.025d);
                            for (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance expectedPerformance : expectedPerformances.getPercentage0975()) {
                                if (expectedPerformance.getYear() == input3.getSelectedYear()) {
                                    RecommendationReviewPortfolioModelEntity.Returns.Value value = new RecommendationReviewPortfolioModelEntity.Returns.Value(boxDouble4, BigDecimal.valueOf(expectedPerformance.getExpectedValue().doubleValue()));
                                    Double boxDouble5 = Boxing.boxDouble(0.5d);
                                    for (ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance expectedPerformance2 : expectedPerformances.getMean()) {
                                        if (expectedPerformance2.getYear() == input3.getSelectedYear()) {
                                            break;
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        return new Either.Right(new RecommendationReviewPortfolioModelEntity(riskLevel, smithers, boxDouble, boxDouble2, boxDouble3, linkedHashMap, modelPortfolioEntity.getExpectedAnnualReturn()));
                    }
                    if (either2 instanceof Either.Left) {
                        return either2;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Input input4 = (Input) getPortfolioModelUseCase$execute$12.L$0;
                ResultKt.throwOnFailure(obj3);
                obj = obj3;
                input2 = input4;
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    ModelPortfolioEntity modelPortfolioEntity2 = (ModelPortfolioEntity) ((Either.Right) either).getValue();
                    PortfolioRecommendationRepository portfolioRecommendationRepository2 = this.recommendationRepository;
                    String id = modelPortfolioEntity2.getId();
                    int selectedYear = input2.getSelectedYear();
                    Integer portfolioValue = input2.getPortfolioValue();
                    if (portfolioValue == null) {
                        portfolioValue = Boxing.boxInt(0);
                    }
                    Number monthlyContribution = input2.getMonthlyContribution();
                    PlatformEntity platformEntity2 = input2.getPlatformEntity();
                    getPortfolioModelUseCase$execute$12.L$0 = input2;
                    getPortfolioModelUseCase$execute$12.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    getPortfolioModelUseCase$execute$12.L$2 = modelPortfolioEntity2;
                    getPortfolioModelUseCase$execute$12.I$0 = 0;
                    getPortfolioModelUseCase$execute$12.I$1 = 0;
                    getPortfolioModelUseCase$execute$12.label = 2;
                    Object projectedValues = portfolioRecommendationRepository2.getProjectedValues(id, selectedYear, portfolioValue, monthlyContribution, platformEntity2, getPortfolioModelUseCase$execute$12);
                    if (projectedValues != coroutine_suspended) {
                        input3 = input2;
                        obj3 = projectedValues;
                        modelPortfolioEntity = modelPortfolioEntity2;
                        either2 = (Either) obj3;
                        if (!(either2 instanceof Either.Right)) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (either instanceof Either.Left) {
                    return either;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        getPortfolioModelUseCase$execute$1 = new GetPortfolioModelUseCase$execute$1(this, continuation);
        GetPortfolioModelUseCase$execute$1 getPortfolioModelUseCase$execute$122 = getPortfolioModelUseCase$execute$1;
        Object obj32 = getPortfolioModelUseCase$execute$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = getPortfolioModelUseCase$execute$122.label;
        if (i != 0) {
        }
        either = (Either) obj;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$8$lambda$7$lambda$1(PortfolioAssetClassEntity assetClass) {
        Intrinsics.checkNotNullParameter(assetClass, "assetClass");
        return assetClass.getType() == PortfolioCommons.Category.Bonds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$8$lambda$7$lambda$2(PortfolioAssetClassEntity assetClass) {
        Intrinsics.checkNotNullParameter(assetClass, "assetClass");
        return assetClass.getType() == PortfolioCommons.Category.Equity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean execute$lambda$8$lambda$7$lambda$3(PortfolioAssetClassEntity assetClass) {
        Intrinsics.checkNotNullParameter(assetClass, "assetClass");
        return assetClass.getType() != PortfolioCommons.Category.Other;
    }

    /* compiled from: GetPortfolioModelUseCase.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/interactors/GetPortfolioModelUseCase$Input;", "", "modelPortfolioId", "", "selectedYear", "", "platformEntity", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "portfolioValue", "", "monthlyContribution", "<init>", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/Number;Ljava/lang/Number;)V", "getModelPortfolioId", "()Ljava/lang/String;", "getSelectedYear", "()I", "getPlatformEntity", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getPortfolioValue", "()Ljava/lang/Number;", "getMonthlyContribution", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Input {
        public static final int $stable = 8;
        private final String modelPortfolioId;
        private final Number monthlyContribution;
        private final PlatformEntity platformEntity;
        private final Number portfolioValue;
        private final int selectedYear;

        public static /* synthetic */ Input copy$default(Input input, String str, int i, PlatformEntity platformEntity, Number number, Number number2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = input.modelPortfolioId;
            }
            if ((i2 & 2) != 0) {
                i = input.selectedYear;
            }
            if ((i2 & 4) != 0) {
                platformEntity = input.platformEntity;
            }
            if ((i2 & 8) != 0) {
                number = input.portfolioValue;
            }
            if ((i2 & 16) != 0) {
                number2 = input.monthlyContribution;
            }
            Number number3 = number2;
            PlatformEntity platformEntity2 = platformEntity;
            return input.copy(str, i, platformEntity2, number, number3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSelectedYear() {
            return this.selectedYear;
        }

        /* renamed from: component3, reason: from getter */
        public final PlatformEntity getPlatformEntity() {
            return this.platformEntity;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getPortfolioValue() {
            return this.portfolioValue;
        }

        /* renamed from: component5, reason: from getter */
        public final Number getMonthlyContribution() {
            return this.monthlyContribution;
        }

        public final Input copy(String modelPortfolioId, int selectedYear, PlatformEntity platformEntity, Number portfolioValue, Number monthlyContribution) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(platformEntity, "platformEntity");
            return new Input(modelPortfolioId, selectedYear, platformEntity, portfolioValue, monthlyContribution);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.modelPortfolioId, input.modelPortfolioId) && this.selectedYear == input.selectedYear && this.platformEntity == input.platformEntity && Intrinsics.areEqual(this.portfolioValue, input.portfolioValue) && Intrinsics.areEqual(this.monthlyContribution, input.monthlyContribution);
        }

        public int hashCode() {
            int hashCode = ((((this.modelPortfolioId.hashCode() * 31) + Integer.hashCode(this.selectedYear)) * 31) + this.platformEntity.hashCode()) * 31;
            Number number = this.portfolioValue;
            int hashCode2 = (hashCode + (number == null ? 0 : number.hashCode())) * 31;
            Number number2 = this.monthlyContribution;
            return hashCode2 + (number2 != null ? number2.hashCode() : 0);
        }

        public String toString() {
            return "Input(modelPortfolioId=" + this.modelPortfolioId + ", selectedYear=" + this.selectedYear + ", platformEntity=" + this.platformEntity + ", portfolioValue=" + this.portfolioValue + ", monthlyContribution=" + this.monthlyContribution + ")";
        }

        public Input(String modelPortfolioId, int i, PlatformEntity platformEntity, Number number, Number number2) {
            Intrinsics.checkNotNullParameter(modelPortfolioId, "modelPortfolioId");
            Intrinsics.checkNotNullParameter(platformEntity, "platformEntity");
            this.modelPortfolioId = modelPortfolioId;
            this.selectedYear = i;
            this.platformEntity = platformEntity;
            this.portfolioValue = number;
            this.monthlyContribution = number2;
        }

        public final String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final Number getMonthlyContribution() {
            return this.monthlyContribution;
        }

        public final PlatformEntity getPlatformEntity() {
            return this.platformEntity;
        }

        public final Number getPortfolioValue() {
            return this.portfolioValue;
        }

        public final int getSelectedYear() {
            return this.selectedYear;
        }
    }
}
