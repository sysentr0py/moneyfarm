package com.moneyfarm.sections.recommendationReview;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolio.PortfolioCompositionReviewRecommendationMapper;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.RecommendationReviewPortfolioModelEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;", "state", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$getRiskLevelViewHolderModel$2", f = "RecommendationReviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$getRiskLevelViewHolderModel$2 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super RecommendationReviewUiState.RiskLevel>, Object> {
    final /* synthetic */ RecommendationReviewPortfolioModelEntity $portfolioLevelEntity;
    final /* synthetic */ List<RecommendationReviewViewModel.StubPortfolioModel> $portfolioModels;
    final /* synthetic */ int $selectedRiskLevel;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$getRiskLevelViewHolderModel$2(RecommendationReviewPortfolioModelEntity recommendationReviewPortfolioModelEntity, RecommendationReviewViewModel recommendationReviewViewModel, List<RecommendationReviewViewModel.StubPortfolioModel> list, int i, Continuation<? super RecommendationReviewViewModel$getRiskLevelViewHolderModel$2> continuation) {
        super(2, continuation);
        this.$portfolioLevelEntity = recommendationReviewPortfolioModelEntity;
        this.this$0 = recommendationReviewViewModel;
        this.$portfolioModels = list;
        this.$selectedRiskLevel = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$getRiskLevelViewHolderModel$2 recommendationReviewViewModel$getRiskLevelViewHolderModel$2 = new RecommendationReviewViewModel$getRiskLevelViewHolderModel$2(this.$portfolioLevelEntity, this.this$0, this.$portfolioModels, this.$selectedRiskLevel, continuation);
        recommendationReviewViewModel$getRiskLevelViewHolderModel$2.L$0 = obj;
        return recommendationReviewViewModel$getRiskLevelViewHolderModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super RecommendationReviewUiState.RiskLevel> continuation) {
        return ((RecommendationReviewViewModel$getRiskLevelViewHolderModel$2) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0379 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String m12700smithersCeaDx_A;
        String m12700smithersCeaDx_A2;
        Object obj2;
        char c;
        RecommendationReviewUiState.RiskLevel.PensionData pensionData;
        RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData;
        RecommendationReviewState recommendationReviewState;
        PieChartData pieChartData;
        Set set;
        RecommendationReviewPortfolioModelEntity.Returns.Value expected;
        BigDecimal value;
        RecommendationReviewPortfolioModelEntity.Returns.Value expected2;
        Double percentage;
        RecommendationReviewPortfolioModelEntity.Returns.Value best;
        BigDecimal value2;
        RecommendationReviewPortfolioModelEntity.Returns.Value best2;
        Double percentage2;
        RecommendationReviewState recommendationReviewState2 = (RecommendationReviewState) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int portfolioLevel = this.$portfolioLevelEntity.getPortfolioLevel();
        if (portfolioLevel == 0) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15893getPortfolioRecommendationsReviewDetailCashTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15892getPortfolioRecommendationsReviewDetailCashDescriptionJxLJQgU(), new MfSParam[0]);
        } else if (portfolioLevel == invokeSuspend$getPortfolioByStatus(recommendationReviewState2, PortfolioSuitabilityTypeEntity.SuitableRecommendedRisk)) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15909getPortfolioRecommendationsReviewDetailMediumRiskTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15908x7cb6534d(), new MfSParam[0]);
        } else if (portfolioLevel == invokeSuspend$getPortfolioByStatus(recommendationReviewState2, PortfolioSuitabilityTypeEntity.SuitableLowerRisk)) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15907getPortfolioRecommendationsReviewDetailLowRiskTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15906xfc8ab990(), new MfSParam[0]);
        } else if (portfolioLevel == invokeSuspend$getPortfolioByStatus(recommendationReviewState2, PortfolioSuitabilityTypeEntity.SuitableHigherRisk)) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15905getPortfolioRecommendationsReviewDetailHighRiskTitleJxLJQgU(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15904x1446c240(), new MfSParam[0]);
        } else {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15911xa9ac0f45(), new MfSParam[0]);
            m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15910xfbb5ba9(), new MfSParam[0]);
        }
        String str = m12700smithersCeaDx_A;
        TimeHorizonEntity selectedTimeHorizon = this.this$0.getSelectedTimeHorizon(recommendationReviewState2);
        RecommendationReviewPortfolioModelEntity.Returns returns = this.$portfolioLevelEntity.getExpectedPerformances().get(Boxing.boxInt(selectedTimeHorizon.getDefaultYear()));
        String formatPercentage$default = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Boxing.boxDouble((returns == null || (best2 = returns.getBest()) == null || (percentage2 = best2.getPercentage()) == null) ? 0.0d : percentage2.doubleValue()), false, 2, null);
        String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, (returns == null || (best = returns.getBest()) == null || (value2 = best.getValue()) == null) ? 0.0d : value2.doubleValue(), false, false, (String) null, false, 28, (Object) null);
        String formatPercentage$default2 = MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Boxing.boxDouble((returns == null || (expected2 = returns.getExpected()) == null || (percentage = expected2.getPercentage()) == null) ? 0.0d : percentage.doubleValue()), false, 2, null);
        String formatAmount$default2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, (returns == null || (expected = returns.getExpected()) == null || (value = expected.getValue()) == null) ? 0.0d : value.doubleValue(), false, false, (String) null, false, 28, (Object) null);
        int defaultYear = selectedTimeHorizon.getDefaultYear();
        List<RecommendationReviewViewModel.StubPortfolioModel> list = this.$portfolioModels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommendationReviewViewModel.StubPortfolioModel stubPortfolioModel : list) {
            arrayList.add(TuplesKt.to(Boxing.boxInt(stubPortfolioModel.getRisk()), stubPortfolioModel.getLabel()));
        }
        ArrayList arrayList2 = arrayList;
        List<RecommendationReviewViewModel.StubPortfolioModel> list2 = this.$portfolioModels;
        RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            set = recommendationReviewViewModel.suggestedRiskLevels;
            if (set.contains(((RecommendationReviewViewModel.StubPortfolioModel) obj3).getAppearance())) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList5.add(Boxing.boxInt(((RecommendationReviewViewModel.StubPortfolioModel) it.next()).getRisk()));
        }
        ArrayList arrayList6 = arrayList5;
        Iterator<T> it2 = this.$portfolioModels.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (((RecommendationReviewViewModel.StubPortfolioModel) obj2).getAppearance() == RecommendationReviewViewModel.StubPortfolioModel.Appearance.Recommended) {
                break;
            }
        }
        RecommendationReviewViewModel.StubPortfolioModel stubPortfolioModel2 = (RecommendationReviewViewModel.StubPortfolioModel) obj2;
        int risk = stubPortfolioModel2 != null ? stubPortfolioModel2.getRisk() : -1;
        RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData = new RecommendationReviewUiState.RiskLevel.RiskLevelData(arrayList2, arrayList6, risk, this.$selectedRiskLevel, str, m12700smithersCeaDx_A2 + "\n\n" + this.$portfolioLevelEntity.getDescription());
        PortfolioCompositionReviewRecommendationMapper portfolioCompositionReviewRecommendationMapper = new PortfolioCompositionReviewRecommendationMapper();
        Double bondsPercentage = this.$portfolioLevelEntity.getBondsPercentage();
        Double equitiesPercentage = this.$portfolioLevelEntity.getEquitiesPercentage();
        Double otherPercentage = this.$portfolioLevelEntity.getOtherPercentage();
        List<PortfolioCompositionEntity.Asset> assets = portfolioCompositionReviewRecommendationMapper.mapFrom(new PortfolioCompositionReviewRecommendationMapper.Percentages(bondsPercentage, equitiesPercentage, Boxing.boxDouble(Math.max(0.01d, otherPercentage != null ? otherPercentage.doubleValue() : 0.0d)), null)).getAssets();
        EnumEntries<PortfolioCommons.Category> entries = PortfolioCommons.Category.getEntries();
        ArrayList arrayList7 = new ArrayList();
        for (final PortfolioCommons.Category category : entries) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : assets) {
                if (Intrinsics.areEqual(((PortfolioCompositionEntity.Asset) obj4).getCategory(), category.getId())) {
                    arrayList8.add(obj4);
                }
            }
            ArrayList arrayList9 = arrayList8;
            if (arrayList9.isEmpty()) {
                recommendationReviewState = recommendationReviewState2;
            } else {
                Iterator it3 = arrayList9.iterator();
                double d = 0.0d;
                while (it3.hasNext()) {
                    d += ((PortfolioCompositionEntity.Asset) it3.next()).getWeight();
                }
                recommendationReviewState = recommendationReviewState2;
                double d2 = d;
                PieChartData pieChartData2 = new PieChartData(MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[0]), MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".body", new MfSParam[0]), MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(d), d2, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$getRiskLevelViewHolderModel$2$6$1$2$1
                    /* renamed from: invoke-WaAFU9c, reason: not valid java name */
                    public final long m20640invokeWaAFU9c(Composer composer, int i) {
                        composer.startReplaceGroup(1482478937);
                        ComposerKt.sourceInformation(composer, "C1057@49362L12:RecommendationReviewViewModel.kt#87iuk4");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1482478937, i, -1, "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel.getRiskLevelViewHolderModel.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecommendationReviewViewModel.kt:1057)");
                        }
                        long composeColor = DomainmodelExtensionsKt.getComposeColor(PortfolioCommons.Category.this, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return composeColor;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                        return Color.m6094boximpl(m20640invokeWaAFU9c(composer, num.intValue()));
                    }
                });
                if (d2 > 0.0d) {
                    pieChartData = pieChartData2;
                    if (pieChartData == null) {
                        arrayList7.add(pieChartData);
                    }
                    recommendationReviewState2 = recommendationReviewState;
                }
            }
            pieChartData = null;
            if (pieChartData == null) {
            }
            recommendationReviewState2 = recommendationReviewState;
        }
        RecommendationReviewState recommendationReviewState3 = recommendationReviewState2;
        ArrayList arrayList10 = arrayList7;
        RecommendationReviewUiState.RiskLevel.ExpectedReturnsData expectedReturnsData = this.$portfolioLevelEntity.getPortfolioLevel() == 0 ? null : new RecommendationReviewUiState.RiskLevel.ExpectedReturnsData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15902xd5bbe9ff(), new MfSParam((MfSParam.Key) MfSParam.Key.Years.INSTANCE, defaultYear)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15900x11c8d3df(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatPercentage$default2)), formatAmount$default2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15900x11c8d3df(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatPercentage$default)), formatAmount$default);
        if (this.$portfolioLevelEntity.getPortfolioLevel() != 0) {
            c = 0;
            pensionData = null;
            p0InfoData = null;
        } else {
            c = 0;
            pensionData = null;
            p0InfoData = new RecommendationReviewUiState.RiskLevel.P0InfoData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15899x1ddb09a0(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15898xc3857bdc(), new MfSParam[0]), MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Boxing.boxDouble(this.$portfolioLevelEntity.getExpectedAnnualReturn().doubleValue()), false, 2, null), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15897x3fe697a4(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15896xe304560(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15895xef51134d(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15894xa439b58c(), new MfSParam[0]));
        }
        ProductEntity[] productEntityArr = new ProductEntity[2];
        productEntityArr[c] = ProductEntity.PipDiscretionary;
        productEntityArr[1] = ProductEntity.SIPPDiscretionary;
        if (SetsKt.setOf((Object[]) productEntityArr).contains(recommendationReviewState3.getProduct())) {
            pensionData = new RecommendationReviewUiState.RiskLevel.PensionData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15913getPortfolioRecommendationsReviewDetailPensionTitleJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Year.INSTANCE, Calendar.getInstance().get(1) + recommendationReviewState3.getRemainingYears())), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15912x12e56ca5(), new MfSParam[0]));
        }
        return new RecommendationReviewUiState.RiskLevel(riskLevelData, arrayList10, expectedReturnsData, p0InfoData, pensionData);
    }

    private static final int invokeSuspend$getPortfolioByStatus(RecommendationReviewState recommendationReviewState, PortfolioSuitabilityTypeEntity portfolioSuitabilityTypeEntity) {
        Integer portfolioByStatus = recommendationReviewState.getPortfolioRecommendations().getPortfolioByStatus(portfolioSuitabilityTypeEntity);
        if (portfolioByStatus != null) {
            return portfolioByStatus.intValue();
        }
        return 0;
    }
}
