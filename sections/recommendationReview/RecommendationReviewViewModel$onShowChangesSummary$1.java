package com.moneyfarm.sections.recommendationReview;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.recommendationReview.ReviewRecommendationRoute;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewState;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewSummary;
import com.moneyfarm.ui.ButtonSimple;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecommendationReviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onShowChangesSummary$1", f = "RecommendationReviewViewModel.kt", i = {0}, l = {886}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class RecommendationReviewViewModel$onShowChangesSummary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecommendationReviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationReviewViewModel$onShowChangesSummary$1(RecommendationReviewViewModel recommendationReviewViewModel, Continuation<? super RecommendationReviewViewModel$onShowChangesSummary$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendationReviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendationReviewViewModel$onShowChangesSummary$1 recommendationReviewViewModel$onShowChangesSummary$1 = new RecommendationReviewViewModel$onShowChangesSummary$1(this.this$0, continuation);
        recommendationReviewViewModel$onShowChangesSummary$1.L$0 = obj;
        return recommendationReviewViewModel$onShowChangesSummary$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendationReviewViewModel$onShowChangesSummary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendationReviewViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onShowChangesSummary$1$1", f = "RecommendationReviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.recommendationReview.RecommendationReviewViewModel$onShowChangesSummary$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<RecommendationReviewState, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $$this$launch;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RecommendationReviewViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecommendationReviewViewModel recommendationReviewViewModel, CoroutineScope coroutineScope, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recommendationReviewViewModel;
            this.$$this$launch = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$$this$launch, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RecommendationReviewState recommendationReviewState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(recommendationReviewState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigationFlow navigationFlow;
            boolean isInvestmentAllocationEnabled;
            RecommendationReviewSummary.Entry.SimpleEntry simpleEntry;
            String label;
            String label2;
            String riskLevelLabel;
            String riskLevelLabel2;
            String label3;
            String label4;
            String label5;
            String label6;
            RecommendationReviewState recommendationReviewState = (RecommendationReviewState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                navigationFlow = this.this$0.navigationFlow;
                String portfolioId = recommendationReviewState.getPortfolioId();
                String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15938getPortfolioRecommendationsReviewSummaryTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15939getPortfolioRecommendationsReviewSummaryUnchangedTitleJxLJQgU(), new MfSParam[0]);
                isInvestmentAllocationEnabled = this.this$0.isInvestmentAllocationEnabled();
                if (isInvestmentAllocationEnabled) {
                    String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15880getPortfolioRecommendationsInvestmentAllocationLabelJxLJQgU(), new MfSParam[0]);
                    label5 = this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getInvestmentAllocation());
                    label6 = this.this$0.label(recommendationReviewState.getSelectedInvestmentAllocation());
                    simpleEntry = new RecommendationReviewSummary.Entry.SimpleEntry(m12700smithersCeaDx_A3, label5, label6);
                } else {
                    simpleEntry = null;
                }
                String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15883getPortfolioRecommendationsInvestmentStyleLabelJxLJQgU(), new MfSParam[0]);
                label = this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getInvestmentStyle());
                label2 = this.this$0.label(recommendationReviewState.getSelectedInvestmentStyle());
                RecommendationReviewSummary.Entry.SimpleEntry simpleEntry2 = new RecommendationReviewSummary.Entry.SimpleEntry(m12700smithersCeaDx_A4, label, label2);
                String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15951getPortfolioRecommendationsRiskLevelLabelJxLJQgU(), new MfSParam[0]);
                riskLevelLabel = this.this$0.riskLevelLabel(recommendationReviewState.getRemotePortfolioProfile().getLevel());
                riskLevelLabel2 = this.this$0.riskLevelLabel(recommendationReviewState.getSelectedLevel());
                RecommendationReviewSummary.Entry.SimpleEntry simpleEntry3 = new RecommendationReviewSummary.Entry.SimpleEntry(m12700smithersCeaDx_A5, riskLevelLabel, riskLevelLabel2);
                String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15955getPortfolioRecommendationsTimeHorizonLabelJxLJQgU(), new MfSParam[0]);
                label3 = this.this$0.label(recommendationReviewState.getRemotePortfolioProfile().getTimeHorizon());
                label4 = this.this$0.label(recommendationReviewState.getSelectedTimeHorizon());
                RecommendationReviewSummary.Entry.SimpleEntry simpleEntry4 = new RecommendationReviewSummary.Entry.SimpleEntry(m12700smithersCeaDx_A6, label3, label4);
                RecommendationReviewViewModel recommendationReviewViewModel = this.this$0;
                List<String> selectedSatellites = recommendationReviewState.getRemotePortfolioProfile().getSelectedSatellites();
                List<String> selectedThemes = recommendationReviewState.getSelectedThemes();
                NavigationFlow.goToRoute$default(navigationFlow, new ReviewRecommendationRoute.EditSummary(new RecommendationReviewSummary(portfolioId, m12700smithersCeaDx_A, m12700smithersCeaDx_A2, simpleEntry, simpleEntry2, simpleEntry3, simpleEntry4, new RecommendationReviewSummary.Entry.ListEntry(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15953getPortfolioRecommendationsThemesLabelJxLJQgU(), new MfSParam[0]), invokeSuspend$lambda$2$localized(selectedSatellites, recommendationReviewViewModel, recommendationReviewState, selectedSatellites, selectedThemes), invokeSuspend$lambda$2$localized(selectedThemes, recommendationReviewViewModel, recommendationReviewState, selectedSatellites, selectedThemes)), ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13899getGenericCtaConfirmJxLJQgU(), new MfSParam[0]))), null, 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        private static final List<String> invokeSuspend$lambda$2$localized(List<String> list, RecommendationReviewViewModel recommendationReviewViewModel, RecommendationReviewState recommendationReviewState, List<String> list2, List<String> list3) {
            String themeLabel;
            if (list2.isEmpty() && list3.isEmpty()) {
                list = null;
            }
            if (list != null) {
                List<String> list4 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    themeLabel = recommendationReviewViewModel.themeLabel((String) it.next());
                    arrayList.add(themeLabel);
                }
                return arrayList;
            }
            if (recommendationReviewViewModel.themesAvailableForPortfolio(recommendationReviewState)) {
                return CollectionsKt.listOf(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15954getPortfolioRecommendationsThemesValuePlaceholderJxLJQgU(), new MfSParam[0]));
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object onRecommendationReviewState;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            onRecommendationReviewState = this.this$0.onRecommendationReviewState(new AnonymousClass1(this.this$0, coroutineScope, null), this);
            if (onRecommendationReviewState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
