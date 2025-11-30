package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.material.TextFieldImplKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioSuitabilityTypeEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.moneyfarm.sections.thematics.flow.ThematicState;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.interactors.MonthlyContributionsUseCase;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapAssetBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapComponentsBreakdownViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapPerformanceViewHolderModel;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsRecapSuitabilityErrorViewHolderModel;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$renderRecap$1", f = "ThematicsRecapViewModel.kt", i = {6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17}, l = {103, b.l, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, b.n, b.o, b.p, 117, 118, 127, 133, 161, 162, 163, 148, 149, TextFieldImplKt.AnimationDuration, 151, 152}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "promisedAmount", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderRecap$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "promisedAmount", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderRecap$1$1", "monthlyContributions", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", NotificationCompat.CATEGORY_RECOMMENDATION, "promisedAmount", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderRecap$1$1", "monthlyContributions", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "platform", "availablePortfolio", NotificationCompat.CATEGORY_RECOMMENDATION, "promisedAmount", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$renderRecap$1$1", "monthlyContributions", "this_$iv", "newState", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$4", "this_$iv", "newState", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$4", "this_$iv", "newState", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$4", "this_$iv", "error", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$3", "this_$iv", "error", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$3", "this_$iv", "error", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$3", "this_$iv", "error", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$3", "this_$iv", "error", "promisedAmount", "$i$f$fold", "$i$a$-fold-ThematicsRecapViewModel$renderRecap$1$3"}, s = {"L$3", "L$4", "D$0", "I$0", "I$1", "I$2", "I$3", "L$3", "L$4", "D$0", "I$0", "I$1", "I$2", "I$3", "D$1", "L$3", "L$4", "L$6", "D$0", "I$0", "I$1", "I$2", "I$3", "D$1", "L$1", "L$2", "L$4", "L$5", "L$6", "D$0", "I$0", "I$1", "I$2", "I$3", "D$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$1", "D$0", "I$0", "I$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$3", "D$0", "I$0", "I$1", "L$0", "L$1", "D$0", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$renderRecap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PortfolioEntity $selectedPortfolio;
    final /* synthetic */ ThematicState $thematicState;
    double D$0;
    double D$1;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$renderRecap$1(ThematicsRecapViewModel thematicsRecapViewModel, ThematicState thematicState, PortfolioEntity portfolioEntity, Continuation<? super ThematicsRecapViewModel$renderRecap$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsRecapViewModel;
        this.$thematicState = thematicState;
        this.$selectedPortfolio = portfolioEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsRecapViewModel$renderRecap$1(this.this$0, this.$thematicState, this.$selectedPortfolio, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsRecapViewModel$renderRecap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0473 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0355 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036e A[Catch: RaiseCancellationException -> 0x0363, all -> 0x0518, TRY_ENTER, TryCatch #7 {RaiseCancellationException -> 0x0363, blocks: (B:157:0x0355, B:164:0x036e, B:166:0x037d), top: B:156:0x0355 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x037d A[Catch: RaiseCancellationException -> 0x0363, all -> 0x0518, TRY_LEAVE, TryCatch #7 {RaiseCancellationException -> 0x0363, blocks: (B:157:0x0355, B:164:0x036e, B:166:0x037d), top: B:156:0x0355 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0448 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x047d A[Catch: all -> 0x0505, RaiseCancellationException -> 0x0508, TRY_LEAVE, TryCatch #2 {all -> 0x0505, blocks: (B:80:0x042a, B:81:0x0442, B:84:0x0448, B:87:0x045c, B:91:0x0477, B:93:0x047d, B:105:0x04f5, B:106:0x04ff, B:133:0x03e8), top: B:132:0x03e8 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        double d;
        double d2;
        Either.Left left;
        MutableStateFlow mutableStateFlow;
        int i;
        MfErrorEntity mfErrorEntity;
        double d3;
        ThematicsRecapViewModel thematicsRecapViewModel;
        Either either;
        ThematicState thematicState;
        int i2;
        MutableStateFlow mutableStateFlow2;
        Object obj2;
        Object renderSuitabilityError;
        PortfolioEntity portfolioEntity;
        double d4;
        ThematicsRecapViewModel thematicsRecapViewModel2;
        Either either2;
        ThematicState thematicState2;
        int i3;
        int i4;
        MutableStateFlow mutableStateFlow3;
        ModelPortfolioEntity portfolioModel;
        Object renderBreakdownSection;
        int i5;
        Object renderPerformance;
        MutableStateFlow mutableStateFlow4;
        ThematicsRecapAssetBreakdownViewHolderModel thematicsRecapAssetBreakdownViewHolderModel;
        int i6;
        int i7;
        MutableStateFlow mutableStateFlow5;
        ThematicsRecapComponentsBreakdownViewHolderModel thematicsRecapComponentsBreakdownViewHolderModel;
        MutableStateFlow mutableStateFlow6;
        ThematicsRecapPerformanceViewHolderModel thematicsRecapPerformanceViewHolderModel;
        Object emitRenderingErrorState;
        MutableStateFlow mutableStateFlow7;
        int i8;
        Object renderSupport;
        MutableStateFlow mutableStateFlow8;
        MutableStateFlow mutableStateFlow9;
        MutableStateFlow mutableStateFlow10;
        MutableStateFlow mutableStateFlow11;
        MutableStateFlow mutableStateFlow12;
        double doubleValue;
        ThematicsRecapViewModel thematicsRecapViewModel3;
        PortfolioEntity portfolioEntity2;
        ThematicState thematicState3;
        DefaultRaise defaultRaise2;
        MonthlyContributionsUseCase monthlyContributionsUseCase;
        Object execute2;
        PortfolioEntity portfolioEntity3;
        ThematicsRecapViewModel thematicsRecapViewModel4;
        int i9;
        int i10;
        Raise raise;
        DefaultRaise defaultRaise3;
        double d5;
        int i11;
        int i12;
        double doubleValue2;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Object obj3;
        Iterator<T> it;
        ThematicState thematicState4;
        int i13;
        int i14;
        int i15;
        int i16;
        Object askPortfolioRecommendations;
        double d6;
        PortfolioEntity portfolioEntity4;
        ThematicState thematicState5;
        int i17;
        int i18;
        int i19;
        int i20;
        double d7;
        DefaultRaise defaultRaise4;
        Raise raise2;
        PortfolioRecommendationsEntity portfolioRecommendationsEntity;
        UserDataSource userDataSource;
        ThematicState thematicState6;
        Object user;
        Object obj4;
        ThematicsRecapViewModel thematicsRecapViewModel5;
        ThematicState thematicState7;
        PortfolioEntity portfolioEntity5;
        Raise raise3;
        PlatformEntity platform;
        Iterator it2;
        Object obj5;
        PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio;
        PortfolioRecommendationRepository portfolioRecommendationRepository2;
        ThematicState thematicState8;
        Object modelPortfolio;
        double d8;
        PortfolioRecommendationsEntity portfolioRecommendationsEntity2;
        PortfolioRecommendationsEntity.AvailablePortfolio availablePortfolio2;
        Raise raise4;
        Iterator it3;
        ThematicsRecapViewModel$renderRecap$1 thematicsRecapViewModel$renderRecap$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (RaiseCancellationException e) {
            e = e;
        }
        switch (thematicsRecapViewModel$renderRecap$1.label) {
            case 0:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow7 = thematicsRecapViewModel$renderRecap$1.this$0.mErrorStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 1;
                if (mutableStateFlow7.emit(ThematicsRecapViewModel.ErrorState.Idle.INSTANCE, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i8 = 2;
                thematicsRecapViewModel$renderRecap$1.label = 2;
                renderSupport = thematicsRecapViewModel$renderRecap$1.this$0.renderSupport(thematicsRecapViewModel$renderRecap$1);
                if (renderSupport == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow8 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityErrorModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 3;
                if (mutableStateFlow8.emit(new ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState.LOADING, false, i8, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow9 = thematicsRecapViewModel$renderRecap$1.this$0.mAssetBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 4;
                if (mutableStateFlow9.emit(new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.LOADING, null, null, 6, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow10 = thematicsRecapViewModel$renderRecap$1.this$0.mComponentsBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 5;
                if (mutableStateFlow10.emit(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.LOADING, null, 2, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                doubleValue = promisedAmount != null ? promisedAmount.doubleValue() : d;
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                try {
                    defaultRaise2 = defaultRaise;
                    monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                    String id = portfolioEntity2.getId();
                    thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                    thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                    thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                    thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                    thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                    thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                    thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                    thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                    thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                    thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                    thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                    thematicsRecapViewModel$renderRecap$1.label = 7;
                    execute2 = monthlyContributionsUseCase.execute2(id, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    d2 = doubleValue;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel6 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel7 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState9 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity6 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                }
                if (execute2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                portfolioEntity3 = portfolioEntity2;
                thematicsRecapViewModel4 = thematicsRecapViewModel3;
                i9 = 0;
                i10 = 0;
                raise = defaultRaise2;
                defaultRaise3 = defaultRaise;
                d5 = doubleValue;
                i11 = 0;
                i12 = 0;
                try {
                    try {
                        doubleValue2 = ((Number) defaultRaise2.bind((Either) execute2)).doubleValue();
                        portfolioRecommendationRepository = thematicsRecapViewModel4.recommendationRepository;
                        String id2 = portfolioEntity3.getId();
                        int timeHorizonYears = portfolioEntity3.getTimeHorizonYears();
                        InvestmentAllocationEntity investmentAllocation = portfolioEntity3.getRecommendation().getInvestmentAllocation();
                        InvestmentStyleEntity investmentStyle = portfolioEntity3.getRecommendation().getInvestmentStyle();
                        List<Theme> themesList = thematicState3.getThemesList();
                        obj3 = coroutine_suspended;
                        try {
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(themesList, 10));
                            it = themesList.iterator();
                            while (it.hasNext()) {
                                try {
                                    arrayList.add(((Theme) it.next()).getId());
                                } catch (RaiseCancellationException e3) {
                                    e = e3;
                                    d2 = d5;
                                    defaultRaise = defaultRaise3;
                                    coroutine_suspended = obj3;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    ThematicsRecapViewModel thematicsRecapViewModel62 = thematicsRecapViewModel$renderRecap$1.this$0;
                                    if (left.isRight()) {
                                    }
                                    ThematicsRecapViewModel thematicsRecapViewModel72 = thematicsRecapViewModel$renderRecap$1.this$0;
                                    ThematicState thematicState92 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                                    PortfolioEntity portfolioEntity62 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                                    if (!(left instanceof Either.Right)) {
                                    }
                                }
                            }
                            ArrayList arrayList2 = arrayList;
                            double doubleValue3 = d5 <= d ? portfolioEntity3.getMarketValue().doubleValue() + d5 : d;
                            Double boxDouble = d5 <= d ? Boxing.boxDouble(doubleValue2) : null;
                            Double boxDouble2 = Boxing.boxDouble(doubleValue3);
                            Double d9 = boxDouble;
                            thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel4;
                            thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity3;
                            thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                            thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise3;
                            thematicsRecapViewModel$renderRecap$1.L$4 = raise;
                            thematicsRecapViewModel$renderRecap$1.L$5 = raise;
                            thematicsRecapViewModel$renderRecap$1.D$0 = d5;
                            thematicsRecapViewModel$renderRecap$1.I$0 = i11;
                            thematicsRecapViewModel$renderRecap$1.I$1 = i12;
                            thematicsRecapViewModel$renderRecap$1.I$2 = i9;
                            thematicsRecapViewModel$renderRecap$1.I$3 = i10;
                            thematicState4 = thematicState3;
                            i13 = i11;
                            thematicsRecapViewModel$renderRecap$1.D$1 = doubleValue2;
                            thematicsRecapViewModel$renderRecap$1.label = 8;
                            i14 = i12;
                            i15 = i9;
                            i16 = i10;
                        } catch (RaiseCancellationException e4) {
                            e = e4;
                        }
                    } catch (RaiseCancellationException e5) {
                        e = e5;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    askPortfolioRecommendations = portfolioRecommendationRepository.askPortfolioRecommendations(id2, timeHorizonYears, investmentStyle, investmentAllocation, arrayList2, boxDouble2, d9, thematicsRecapViewModel$renderRecap$1);
                    thematicsRecapViewModel$renderRecap$1 = thematicsRecapViewModel$renderRecap$1;
                } catch (RaiseCancellationException e6) {
                    e = e6;
                    thematicsRecapViewModel$renderRecap$1 = thematicsRecapViewModel$renderRecap$1;
                    coroutine_suspended = obj3;
                    d2 = d5;
                    defaultRaise = defaultRaise3;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel622 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel722 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState922 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity622 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise = defaultRaise3;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (askPortfolioRecommendations != obj3) {
                    return obj3;
                }
                obj = askPortfolioRecommendations;
                obj3 = obj3;
                d6 = d5;
                portfolioEntity4 = portfolioEntity3;
                thematicState5 = thematicState4;
                i17 = i13;
                i18 = i14;
                i19 = i15;
                i20 = i16;
                d7 = doubleValue2;
                defaultRaise4 = defaultRaise3;
                raise2 = raise;
                try {
                    try {
                        portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) raise.bind((Either) obj);
                        userDataSource = thematicsRecapViewModel4.userDataSource;
                        thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel4;
                        thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity4;
                        thematicsRecapViewModel$renderRecap$1.L$2 = thematicState5;
                        thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise4;
                        thematicsRecapViewModel$renderRecap$1.L$4 = raise2;
                        thematicsRecapViewModel$renderRecap$1.L$5 = raise2;
                        thematicsRecapViewModel$renderRecap$1.L$6 = portfolioRecommendationsEntity;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d6;
                        thematicsRecapViewModel$renderRecap$1.I$0 = i17;
                        thematicsRecapViewModel$renderRecap$1.I$1 = i18;
                        thematicsRecapViewModel$renderRecap$1.I$2 = i19;
                        thematicsRecapViewModel$renderRecap$1.I$3 = i20;
                        thematicsRecapViewModel$renderRecap$1.D$1 = d7;
                        thematicState6 = thematicState5;
                        thematicsRecapViewModel$renderRecap$1.label = 9;
                        user = userDataSource.getUser(thematicsRecapViewModel$renderRecap$1);
                        obj4 = obj3;
                    } catch (Throwable th4) {
                        th = th4;
                        defaultRaise = defaultRaise4;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } catch (RaiseCancellationException e7) {
                    e = e7;
                    coroutine_suspended = obj3;
                    d2 = d6;
                    defaultRaise = defaultRaise4;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel6222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel7222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState9222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity6222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                }
                if (user != obj4) {
                    return obj4;
                }
                obj = user;
                thematicsRecapViewModel5 = thematicsRecapViewModel4;
                thematicState7 = thematicState6;
                portfolioEntity5 = portfolioEntity4;
                raise3 = raise2;
                try {
                    platform = ((UserEntity) raise3.bind((Either) obj)).getPlatform();
                    it2 = portfolioRecommendationsEntity.getAvailablePortfolios().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj3 = obj4;
                            obj5 = null;
                        } else {
                            try {
                                obj5 = it2.next();
                                it3 = it2;
                                obj3 = obj4;
                                try {
                                    if (((PortfolioRecommendationsEntity.AvailablePortfolio) obj5).getRiskLevel() != portfolioEntity5.getRecommendation().getRiskLevel()) {
                                        it2 = it3;
                                        obj4 = obj3;
                                    }
                                } catch (RaiseCancellationException e8) {
                                    e = e8;
                                    d2 = d6;
                                    defaultRaise = defaultRaise4;
                                    coroutine_suspended = obj3;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    ThematicsRecapViewModel thematicsRecapViewModel62222 = thematicsRecapViewModel$renderRecap$1.this$0;
                                    if (left.isRight()) {
                                    }
                                    ThematicsRecapViewModel thematicsRecapViewModel72222 = thematicsRecapViewModel$renderRecap$1.this$0;
                                    ThematicState thematicState92222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                                    PortfolioEntity portfolioEntity62222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                                    if (!(left instanceof Either.Right)) {
                                    }
                                }
                            } catch (RaiseCancellationException e9) {
                                e = e9;
                                obj3 = obj4;
                            }
                        }
                    }
                    availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) obj5;
                } catch (RaiseCancellationException e10) {
                    e = e10;
                    coroutine_suspended = obj4;
                }
                if (availablePortfolio == null) {
                    portfolioRecommendationRepository2 = thematicsRecapViewModel5.recommendationRepository;
                    String modelPortfolioId = availablePortfolio.getModelPortfolioId();
                    thematicsRecapViewModel$renderRecap$1.L$0 = thematicState7;
                    thematicsRecapViewModel$renderRecap$1.L$1 = defaultRaise4;
                    thematicState8 = thematicState7;
                    thematicsRecapViewModel$renderRecap$1.L$2 = SpillingKt.nullOutSpilledVariable(raise2);
                    thematicsRecapViewModel$renderRecap$1.L$3 = raise2;
                    thematicsRecapViewModel$renderRecap$1.L$4 = SpillingKt.nullOutSpilledVariable(platform);
                    thematicsRecapViewModel$renderRecap$1.L$5 = availablePortfolio;
                    thematicsRecapViewModel$renderRecap$1.L$6 = portfolioRecommendationsEntity;
                    thematicsRecapViewModel$renderRecap$1.D$0 = d6;
                    thematicsRecapViewModel$renderRecap$1.I$0 = i17;
                    thematicsRecapViewModel$renderRecap$1.I$1 = i18;
                    thematicsRecapViewModel$renderRecap$1.I$2 = i19;
                    thematicsRecapViewModel$renderRecap$1.I$3 = i20;
                    thematicsRecapViewModel$renderRecap$1.D$1 = d7;
                    thematicsRecapViewModel$renderRecap$1.label = 10;
                    modelPortfolio = portfolioRecommendationRepository2.getModelPortfolio(modelPortfolioId, platform, thematicsRecapViewModel$renderRecap$1);
                    coroutine_suspended = obj3;
                    if (modelPortfolio == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    d8 = d7;
                    portfolioRecommendationsEntity2 = portfolioRecommendationsEntity;
                    d2 = d6;
                    availablePortfolio2 = availablePortfolio;
                    raise4 = raise2;
                    defaultRaise = defaultRaise4;
                    ThematicState copy$default = ThematicState.copy$default(thematicState8, null, null, portfolioRecommendationsEntity2, (ModelPortfolioEntity) raise4.bind((Either) modelPortfolio), availablePortfolio2.getStatus(), null, null, Boxing.boxDouble(d8), null, null, 867, null);
                    defaultRaise.complete();
                    left = new Either.Right(copy$default);
                    ThematicsRecapViewModel thematicsRecapViewModel622222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                        ThematicState thematicState10 = (ThematicState) ((Either.Right) left).getValue();
                        mutableStateFlow3 = thematicsRecapViewModel622222.mSharedThematicStateFlow;
                        mutableStateFlow3.setValue(thematicState10);
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel722222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState922222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity622222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                        ThematicState thematicState11 = (ThematicState) ((Either.Right) left).getValue();
                        PortfolioSuitabilityTypeEntity suitability = thematicState11.getSuitability();
                        if (suitability == null || !suitability.isSuitable()) {
                            mutableStateFlow2 = thematicsRecapViewModel722222.mSuitabilityReportFlow;
                            obj2 = null;
                            Boxing.boxBoolean(mutableStateFlow2.tryEmit(null));
                        } else {
                            thematicsRecapViewModel722222.generateSuitabilityReport();
                            Unit unit = Unit.INSTANCE;
                            obj2 = null;
                        }
                        PortfolioSuitabilityTypeEntity suitability2 = thematicState11.getSuitability();
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(left);
                        thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel722222;
                        thematicsRecapViewModel$renderRecap$1.L$2 = portfolioEntity622222;
                        thematicsRecapViewModel$renderRecap$1.L$3 = thematicState11;
                        thematicsRecapViewModel$renderRecap$1.L$4 = obj2;
                        thematicsRecapViewModel$renderRecap$1.L$5 = obj2;
                        thematicsRecapViewModel$renderRecap$1.L$6 = obj2;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d2;
                        thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                        thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                        thematicsRecapViewModel$renderRecap$1.label = 11;
                        renderSuitabilityError = thematicsRecapViewModel722222.renderSuitabilityError(suitability2, thematicsRecapViewModel$renderRecap$1);
                        if (renderSuitabilityError == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        portfolioEntity = portfolioEntity622222;
                        d4 = d2;
                        thematicsRecapViewModel2 = thematicsRecapViewModel722222;
                        either2 = left;
                        thematicState2 = thematicState11;
                        i3 = 0;
                        i4 = 0;
                        portfolioModel = thematicState2.getPortfolioModel();
                        if (portfolioModel == null) {
                            thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                            thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel2;
                            thematicsRecapViewModel$renderRecap$1.L$2 = portfolioEntity;
                            thematicsRecapViewModel$renderRecap$1.L$3 = thematicState2;
                            thematicsRecapViewModel$renderRecap$1.D$0 = d4;
                            thematicsRecapViewModel$renderRecap$1.I$0 = i4;
                            thematicsRecapViewModel$renderRecap$1.I$1 = i3;
                            thematicsRecapViewModel$renderRecap$1.label = 12;
                            renderBreakdownSection = thematicsRecapViewModel2.renderBreakdownSection(portfolioModel, thematicsRecapViewModel$renderRecap$1);
                            if (renderBreakdownSection == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i5 = i4;
                            PortfolioEntity portfolioEntity7 = portfolioEntity;
                            String id3 = thematicState2.getPortfolioModel().getId();
                            double d10 = portfolioEntity7.getNetContribution().doubleValue() != d ? d4 : d;
                            thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                            thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(thematicState2);
                            thematicsRecapViewModel$renderRecap$1.L$2 = null;
                            thematicsRecapViewModel$renderRecap$1.L$3 = null;
                            thematicsRecapViewModel$renderRecap$1.D$0 = d4;
                            thematicsRecapViewModel$renderRecap$1.I$0 = i5;
                            thematicsRecapViewModel$renderRecap$1.I$1 = i3;
                            thematicsRecapViewModel$renderRecap$1.label = 13;
                            renderPerformance = thematicsRecapViewModel2.renderPerformance(portfolioEntity7, id3, d10, thematicsRecapViewModel$renderRecap$1);
                            if (renderPerformance == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("Invalid state");
                    }
                    if (left instanceof Either.Left) {
                        MfErrorEntity mfErrorEntity2 = (MfErrorEntity) ((Either.Left) left).getValue();
                        mutableStateFlow = thematicsRecapViewModel722222.mSuitabilityErrorModelStateFlow;
                        i = 0;
                        ThematicsRecapSuitabilityErrorViewHolderModel thematicsRecapSuitabilityErrorViewHolderModel = new ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState.ERROR, false, 2, null);
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(left);
                        thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel722222;
                        thematicsRecapViewModel$renderRecap$1.L$2 = thematicState922222;
                        thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity2;
                        thematicsRecapViewModel$renderRecap$1.L$4 = null;
                        thematicsRecapViewModel$renderRecap$1.L$5 = null;
                        thematicsRecapViewModel$renderRecap$1.L$6 = null;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d2;
                        thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                        thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                        thematicsRecapViewModel$renderRecap$1.label = 14;
                        if (mutableStateFlow.emit(thematicsRecapSuitabilityErrorViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        double d11 = d2;
                        mfErrorEntity = mfErrorEntity2;
                        d3 = d11;
                        thematicsRecapViewModel = thematicsRecapViewModel722222;
                        either = left;
                        thematicState = thematicState922222;
                        i2 = 0;
                        mutableStateFlow4 = thematicsRecapViewModel.mAssetBreakdownModelStateFlow;
                        thematicsRecapAssetBreakdownViewHolderModel = new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.ERROR, null, null, 6, null);
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                        thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                        thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                        thematicsRecapViewModel$renderRecap$1.I$0 = i2;
                        thematicsRecapViewModel$renderRecap$1.I$1 = i;
                        thematicsRecapViewModel$renderRecap$1.label = 15;
                        if (mutableStateFlow4.emit(thematicsRecapAssetBreakdownViewHolderModel, thematicsRecapViewModel$renderRecap$1) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i6 = i;
                        i7 = i2;
                        mutableStateFlow5 = thematicsRecapViewModel.mComponentsBreakdownModelStateFlow;
                        thematicsRecapComponentsBreakdownViewHolderModel = new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.ERROR, null, 2, null);
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                        thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                        thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                        thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                        thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                        thematicsRecapViewModel$renderRecap$1.label = 16;
                        if (mutableStateFlow5.emit(thematicsRecapComponentsBreakdownViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableStateFlow6 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                        thematicsRecapPerformanceViewHolderModel = new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.ERROR, null, null, null, null, null, 62, null);
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                        thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                        thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                        thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                        thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                        thematicsRecapViewModel$renderRecap$1.label = 17;
                        if (mutableStateFlow6.emit(thematicsRecapPerformanceViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                        thematicsRecapViewModel$renderRecap$1.L$2 = null;
                        thematicsRecapViewModel$renderRecap$1.L$3 = null;
                        thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                        thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                        thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                        thematicsRecapViewModel$renderRecap$1.label = 18;
                        emitRenderingErrorState = thematicsRecapViewModel.emitRenderingErrorState(thematicState, mfErrorEntity, thematicsRecapViewModel$renderRecap$1);
                        if (emitRenderingErrorState == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                coroutine_suspended = obj3;
                try {
                    raise2.raise(MfErrorEntity.EmptyError.INSTANCE);
                    throw new KotlinNothingValueException();
                } catch (RaiseCancellationException e11) {
                    e = e11;
                    d2 = d6;
                    defaultRaise = defaultRaise4;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel6222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel7222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState9222222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity6222222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                }
                break;
            case 1:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                i8 = 2;
                thematicsRecapViewModel$renderRecap$1.label = 2;
                renderSupport = thematicsRecapViewModel$renderRecap$1.this$0.renderSupport(thematicsRecapViewModel$renderRecap$1);
                if (renderSupport == coroutine_suspended) {
                }
                mutableStateFlow8 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityErrorModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 3;
                if (mutableStateFlow8.emit(new ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState.LOADING, false, i8, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow9 = thematicsRecapViewModel$renderRecap$1.this$0.mAssetBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 4;
                if (mutableStateFlow9.emit(new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.LOADING, null, null, 6, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow10 = thematicsRecapViewModel$renderRecap$1.this$0.mComponentsBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 5;
                if (mutableStateFlow10.emit(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.LOADING, null, 2, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount2 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount2 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id4 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id4, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 2:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                i8 = 2;
                mutableStateFlow8 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityErrorModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 3;
                if (mutableStateFlow8.emit(new ThematicsRecapSuitabilityErrorViewHolderModel(ViewHolderState.LOADING, false, i8, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow9 = thematicsRecapViewModel$renderRecap$1.this$0.mAssetBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 4;
                if (mutableStateFlow9.emit(new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.LOADING, null, null, 6, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow10 = thematicsRecapViewModel$renderRecap$1.this$0.mComponentsBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 5;
                if (mutableStateFlow10.emit(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.LOADING, null, 2, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount22 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount22 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id42 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id42, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 3:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow9 = thematicsRecapViewModel$renderRecap$1.this$0.mAssetBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 4;
                if (mutableStateFlow9.emit(new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.LOADING, null, null, 6, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow10 = thematicsRecapViewModel$renderRecap$1.this$0.mComponentsBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 5;
                if (mutableStateFlow10.emit(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.LOADING, null, 2, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount222 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount222 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id422 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id422, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 4:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow10 = thematicsRecapViewModel$renderRecap$1.this$0.mComponentsBreakdownModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 5;
                if (mutableStateFlow10.emit(new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.LOADING, null, 2, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount2222 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount2222 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id4222 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id4222, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 5:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow11 = thematicsRecapViewModel$renderRecap$1.this$0.mPerformanceModelStateFlow;
                thematicsRecapViewModel$renderRecap$1.label = 6;
                if (mutableStateFlow11.emit(new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.LOADING, null, null, null, null, null, 62, null), thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount22222 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount22222 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id42222 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id42222, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 6:
                d = 0.0d;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow12 = thematicsRecapViewModel$renderRecap$1.this$0.mSuitabilityReportFlow;
                mutableStateFlow12.tryEmit(SuitabilityReportState.Loading.INSTANCE);
                Double promisedAmount222222 = thematicsRecapViewModel$renderRecap$1.$thematicState.getPromisedAmount();
                if (promisedAmount222222 != null) {
                }
                thematicsRecapViewModel3 = thematicsRecapViewModel$renderRecap$1.this$0;
                portfolioEntity2 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                thematicState3 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                defaultRaise = new DefaultRaise(false);
                defaultRaise2 = defaultRaise;
                monthlyContributionsUseCase = thematicsRecapViewModel3.monthlyContributionsUseCase;
                String id422222 = portfolioEntity2.getId();
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel3;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity2;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise;
                thematicsRecapViewModel$renderRecap$1.L$4 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.L$5 = defaultRaise2;
                thematicsRecapViewModel$renderRecap$1.D$0 = doubleValue;
                thematicsRecapViewModel$renderRecap$1.I$0 = 0;
                thematicsRecapViewModel$renderRecap$1.I$1 = 0;
                thematicsRecapViewModel$renderRecap$1.I$2 = 0;
                thematicsRecapViewModel$renderRecap$1.I$3 = 0;
                thematicsRecapViewModel$renderRecap$1.label = 7;
                execute2 = monthlyContributionsUseCase.execute2(id422222, (Continuation<? super Either<? extends MfErrorEntity, Double>>) thematicsRecapViewModel$renderRecap$1);
                if (execute2 == coroutine_suspended) {
                }
                break;
            case 7:
                d = 0.0d;
                int i21 = thematicsRecapViewModel$renderRecap$1.I$3;
                int i22 = thematicsRecapViewModel$renderRecap$1.I$2;
                i12 = thematicsRecapViewModel$renderRecap$1.I$1;
                int i23 = thematicsRecapViewModel$renderRecap$1.I$0;
                double d12 = thematicsRecapViewModel$renderRecap$1.D$0;
                defaultRaise2 = (Raise) thematicsRecapViewModel$renderRecap$1.L$5;
                Raise raise5 = (Raise) thematicsRecapViewModel$renderRecap$1.L$4;
                DefaultRaise defaultRaise5 = (DefaultRaise) thematicsRecapViewModel$renderRecap$1.L$3;
                ThematicState thematicState12 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                PortfolioEntity portfolioEntity8 = (PortfolioEntity) thematicsRecapViewModel$renderRecap$1.L$1;
                ThematicsRecapViewModel thematicsRecapViewModel8 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioEntity3 = portfolioEntity8;
                thematicsRecapViewModel4 = thematicsRecapViewModel8;
                raise = raise5;
                defaultRaise3 = defaultRaise5;
                i10 = i21;
                thematicState3 = thematicState12;
                d5 = d12;
                i9 = i22;
                i11 = i23;
                execute2 = obj;
                doubleValue2 = ((Number) defaultRaise2.bind((Either) execute2)).doubleValue();
                portfolioRecommendationRepository = thematicsRecapViewModel4.recommendationRepository;
                String id22 = portfolioEntity3.getId();
                int timeHorizonYears2 = portfolioEntity3.getTimeHorizonYears();
                InvestmentAllocationEntity investmentAllocation2 = portfolioEntity3.getRecommendation().getInvestmentAllocation();
                InvestmentStyleEntity investmentStyle2 = portfolioEntity3.getRecommendation().getInvestmentStyle();
                List<Theme> themesList2 = thematicState3.getThemesList();
                obj3 = coroutine_suspended;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(themesList2, 10));
                it = themesList2.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayList22 = arrayList3;
                if (d5 <= d) {
                }
                if (d5 <= d) {
                }
                Double boxDouble22 = Boxing.boxDouble(doubleValue3);
                Double d92 = boxDouble;
                thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel4;
                thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity3;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState3;
                thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise3;
                thematicsRecapViewModel$renderRecap$1.L$4 = raise;
                thematicsRecapViewModel$renderRecap$1.L$5 = raise;
                thematicsRecapViewModel$renderRecap$1.D$0 = d5;
                thematicsRecapViewModel$renderRecap$1.I$0 = i11;
                thematicsRecapViewModel$renderRecap$1.I$1 = i12;
                thematicsRecapViewModel$renderRecap$1.I$2 = i9;
                thematicsRecapViewModel$renderRecap$1.I$3 = i10;
                thematicState4 = thematicState3;
                i13 = i11;
                thematicsRecapViewModel$renderRecap$1.D$1 = doubleValue2;
                thematicsRecapViewModel$renderRecap$1.label = 8;
                i14 = i12;
                i15 = i9;
                i16 = i10;
                askPortfolioRecommendations = portfolioRecommendationRepository.askPortfolioRecommendations(id22, timeHorizonYears2, investmentStyle2, investmentAllocation2, arrayList22, boxDouble22, d92, thematicsRecapViewModel$renderRecap$1);
                thematicsRecapViewModel$renderRecap$1 = thematicsRecapViewModel$renderRecap$1;
                if (askPortfolioRecommendations != obj3) {
                }
                break;
            case 8:
                d = 0.0d;
                double d13 = thematicsRecapViewModel$renderRecap$1.D$1;
                i20 = thematicsRecapViewModel$renderRecap$1.I$3;
                int i24 = thematicsRecapViewModel$renderRecap$1.I$2;
                int i25 = thematicsRecapViewModel$renderRecap$1.I$1;
                int i26 = thematicsRecapViewModel$renderRecap$1.I$0;
                d6 = thematicsRecapViewModel$renderRecap$1.D$0;
                Raise raise6 = (Raise) thematicsRecapViewModel$renderRecap$1.L$5;
                Raise raise7 = (Raise) thematicsRecapViewModel$renderRecap$1.L$4;
                DefaultRaise defaultRaise6 = (DefaultRaise) thematicsRecapViewModel$renderRecap$1.L$3;
                ThematicState thematicState13 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                PortfolioEntity portfolioEntity9 = (PortfolioEntity) thematicsRecapViewModel$renderRecap$1.L$1;
                thematicsRecapViewModel4 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj3 = coroutine_suspended;
                    portfolioEntity4 = portfolioEntity9;
                    defaultRaise4 = defaultRaise6;
                    raise = raise6;
                    i18 = i25;
                    i19 = i24;
                    d7 = d13;
                    thematicState5 = thematicState13;
                    raise2 = raise7;
                    i17 = i26;
                    portfolioRecommendationsEntity = (PortfolioRecommendationsEntity) raise.bind((Either) obj);
                    userDataSource = thematicsRecapViewModel4.userDataSource;
                    thematicsRecapViewModel$renderRecap$1.L$0 = thematicsRecapViewModel4;
                    thematicsRecapViewModel$renderRecap$1.L$1 = portfolioEntity4;
                    thematicsRecapViewModel$renderRecap$1.L$2 = thematicState5;
                    thematicsRecapViewModel$renderRecap$1.L$3 = defaultRaise4;
                    thematicsRecapViewModel$renderRecap$1.L$4 = raise2;
                    thematicsRecapViewModel$renderRecap$1.L$5 = raise2;
                    thematicsRecapViewModel$renderRecap$1.L$6 = portfolioRecommendationsEntity;
                    thematicsRecapViewModel$renderRecap$1.D$0 = d6;
                    thematicsRecapViewModel$renderRecap$1.I$0 = i17;
                    thematicsRecapViewModel$renderRecap$1.I$1 = i18;
                    thematicsRecapViewModel$renderRecap$1.I$2 = i19;
                    thematicsRecapViewModel$renderRecap$1.I$3 = i20;
                    thematicsRecapViewModel$renderRecap$1.D$1 = d7;
                    thematicState6 = thematicState5;
                    thematicsRecapViewModel$renderRecap$1.label = 9;
                    user = userDataSource.getUser(thematicsRecapViewModel$renderRecap$1);
                    obj4 = obj3;
                    if (user != obj4) {
                    }
                } catch (RaiseCancellationException e12) {
                    e = e12;
                    d2 = d6;
                    defaultRaise = defaultRaise6;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel62222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel72222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState92222222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity62222222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    defaultRaise = defaultRaise6;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 9:
                d = 0.0d;
                double d14 = thematicsRecapViewModel$renderRecap$1.D$1;
                int i27 = thematicsRecapViewModel$renderRecap$1.I$3;
                int i28 = thematicsRecapViewModel$renderRecap$1.I$2;
                int i29 = thematicsRecapViewModel$renderRecap$1.I$1;
                int i30 = thematicsRecapViewModel$renderRecap$1.I$0;
                double d15 = thematicsRecapViewModel$renderRecap$1.D$0;
                PortfolioRecommendationsEntity portfolioRecommendationsEntity3 = (PortfolioRecommendationsEntity) thematicsRecapViewModel$renderRecap$1.L$6;
                Raise raise8 = (Raise) thematicsRecapViewModel$renderRecap$1.L$5;
                Raise raise9 = (Raise) thematicsRecapViewModel$renderRecap$1.L$4;
                DefaultRaise defaultRaise7 = (DefaultRaise) thematicsRecapViewModel$renderRecap$1.L$3;
                ThematicState thematicState14 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                PortfolioEntity portfolioEntity10 = (PortfolioEntity) thematicsRecapViewModel$renderRecap$1.L$1;
                ThematicsRecapViewModel thematicsRecapViewModel9 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    thematicsRecapViewModel5 = thematicsRecapViewModel9;
                    thematicState7 = thematicState14;
                    defaultRaise4 = defaultRaise7;
                    raise2 = raise9;
                    i19 = i28;
                    obj4 = coroutine_suspended;
                    raise3 = raise8;
                    d7 = d14;
                    i18 = i29;
                    portfolioRecommendationsEntity = portfolioRecommendationsEntity3;
                    i20 = i27;
                    portfolioEntity5 = portfolioEntity10;
                    i17 = i30;
                    d6 = d15;
                    platform = ((UserEntity) raise3.bind((Either) obj)).getPlatform();
                    it2 = portfolioRecommendationsEntity.getAvailablePortfolios().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                        }
                        it2 = it3;
                        obj4 = obj3;
                    }
                    availablePortfolio = (PortfolioRecommendationsEntity.AvailablePortfolio) obj5;
                    if (availablePortfolio == null) {
                    }
                } catch (RaiseCancellationException e13) {
                    e = e13;
                    d2 = d15;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    ThematicsRecapViewModel thematicsRecapViewModel622222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    if (left.isRight()) {
                    }
                    ThematicsRecapViewModel thematicsRecapViewModel722222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                    ThematicState thematicState922222222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                    PortfolioEntity portfolioEntity622222222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                    if (!(left instanceof Either.Right)) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    defaultRaise = defaultRaise7;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                break;
            case 10:
                d8 = thematicsRecapViewModel$renderRecap$1.D$1;
                d2 = thematicsRecapViewModel$renderRecap$1.D$0;
                PortfolioRecommendationsEntity portfolioRecommendationsEntity4 = (PortfolioRecommendationsEntity) thematicsRecapViewModel$renderRecap$1.L$6;
                availablePortfolio2 = (PortfolioRecommendationsEntity.AvailablePortfolio) thematicsRecapViewModel$renderRecap$1.L$5;
                raise4 = (Raise) thematicsRecapViewModel$renderRecap$1.L$3;
                defaultRaise = (DefaultRaise) thematicsRecapViewModel$renderRecap$1.L$1;
                d = 0.0d;
                ThematicState thematicState15 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioRecommendationsEntity2 = portfolioRecommendationsEntity4;
                thematicState8 = thematicState15;
                modelPortfolio = obj;
                ThematicState copy$default2 = ThematicState.copy$default(thematicState8, null, null, portfolioRecommendationsEntity2, (ModelPortfolioEntity) raise4.bind((Either) modelPortfolio), availablePortfolio2.getStatus(), null, null, Boxing.boxDouble(d8), null, null, 867, null);
                defaultRaise.complete();
                left = new Either.Right(copy$default2);
                ThematicsRecapViewModel thematicsRecapViewModel6222222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                if (left.isRight()) {
                }
                ThematicsRecapViewModel thematicsRecapViewModel7222222222 = thematicsRecapViewModel$renderRecap$1.this$0;
                ThematicState thematicState9222222222 = thematicsRecapViewModel$renderRecap$1.$thematicState;
                PortfolioEntity portfolioEntity6222222222 = thematicsRecapViewModel$renderRecap$1.$selectedPortfolio;
                if (!(left instanceof Either.Right)) {
                }
                break;
            case 11:
                int i31 = thematicsRecapViewModel$renderRecap$1.I$1;
                int i32 = thematicsRecapViewModel$renderRecap$1.I$0;
                double d16 = thematicsRecapViewModel$renderRecap$1.D$0;
                ThematicState thematicState16 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$3;
                PortfolioEntity portfolioEntity11 = (PortfolioEntity) thematicsRecapViewModel$renderRecap$1.L$2;
                ThematicsRecapViewModel thematicsRecapViewModel10 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                Either either3 = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                i4 = i32;
                i3 = i31;
                either2 = either3;
                d = 0.0d;
                thematicsRecapViewModel2 = thematicsRecapViewModel10;
                portfolioEntity = portfolioEntity11;
                thematicState2 = thematicState16;
                d4 = d16;
                portfolioModel = thematicState2.getPortfolioModel();
                if (portfolioModel == null) {
                }
                break;
            case 12:
                i3 = thematicsRecapViewModel$renderRecap$1.I$1;
                i5 = thematicsRecapViewModel$renderRecap$1.I$0;
                d4 = thematicsRecapViewModel$renderRecap$1.D$0;
                thematicState2 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$3;
                portfolioEntity = (PortfolioEntity) thematicsRecapViewModel$renderRecap$1.L$2;
                thematicsRecapViewModel2 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                either2 = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                d = 0.0d;
                PortfolioEntity portfolioEntity72 = portfolioEntity;
                String id32 = thematicState2.getPortfolioModel().getId();
                if (portfolioEntity72.getNetContribution().doubleValue() != d) {
                }
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(thematicState2);
                thematicsRecapViewModel$renderRecap$1.L$2 = null;
                thematicsRecapViewModel$renderRecap$1.L$3 = null;
                thematicsRecapViewModel$renderRecap$1.D$0 = d4;
                thematicsRecapViewModel$renderRecap$1.I$0 = i5;
                thematicsRecapViewModel$renderRecap$1.I$1 = i3;
                thematicsRecapViewModel$renderRecap$1.label = 13;
                renderPerformance = thematicsRecapViewModel2.renderPerformance(portfolioEntity72, id32, d10, thematicsRecapViewModel$renderRecap$1);
                if (renderPerformance == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 13:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 14:
                int i33 = thematicsRecapViewModel$renderRecap$1.I$1;
                int i34 = thematicsRecapViewModel$renderRecap$1.I$0;
                double d17 = thematicsRecapViewModel$renderRecap$1.D$0;
                MfErrorEntity mfErrorEntity3 = (MfErrorEntity) thematicsRecapViewModel$renderRecap$1.L$3;
                ThematicState thematicState17 = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                ThematicsRecapViewModel thematicsRecapViewModel11 = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                Either either4 = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                either = either4;
                i = i33;
                i2 = i34;
                thematicsRecapViewModel = thematicsRecapViewModel11;
                thematicState = thematicState17;
                mfErrorEntity = mfErrorEntity3;
                d3 = d17;
                mutableStateFlow4 = thematicsRecapViewModel.mAssetBreakdownModelStateFlow;
                thematicsRecapAssetBreakdownViewHolderModel = new ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState.ERROR, null, null, 6, null);
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i2;
                thematicsRecapViewModel$renderRecap$1.I$1 = i;
                thematicsRecapViewModel$renderRecap$1.label = 15;
                if (mutableStateFlow4.emit(thematicsRecapAssetBreakdownViewHolderModel, thematicsRecapViewModel$renderRecap$1) != coroutine_suspended) {
                }
                break;
            case 15:
                i6 = thematicsRecapViewModel$renderRecap$1.I$1;
                i7 = thematicsRecapViewModel$renderRecap$1.I$0;
                d3 = thematicsRecapViewModel$renderRecap$1.D$0;
                mfErrorEntity = (MfErrorEntity) thematicsRecapViewModel$renderRecap$1.L$3;
                thematicState = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                thematicsRecapViewModel = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                either = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow5 = thematicsRecapViewModel.mComponentsBreakdownModelStateFlow;
                thematicsRecapComponentsBreakdownViewHolderModel = new ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState.ERROR, null, 2, null);
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 16;
                if (mutableStateFlow5.emit(thematicsRecapComponentsBreakdownViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                mutableStateFlow6 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                thematicsRecapPerformanceViewHolderModel = new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.ERROR, null, null, null, null, null, 62, null);
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 17;
                if (mutableStateFlow6.emit(thematicsRecapPerformanceViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                thematicsRecapViewModel$renderRecap$1.L$2 = null;
                thematicsRecapViewModel$renderRecap$1.L$3 = null;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 18;
                emitRenderingErrorState = thematicsRecapViewModel.emitRenderingErrorState(thematicState, mfErrorEntity, thematicsRecapViewModel$renderRecap$1);
                if (emitRenderingErrorState == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 16:
                i6 = thematicsRecapViewModel$renderRecap$1.I$1;
                i7 = thematicsRecapViewModel$renderRecap$1.I$0;
                d3 = thematicsRecapViewModel$renderRecap$1.D$0;
                mfErrorEntity = (MfErrorEntity) thematicsRecapViewModel$renderRecap$1.L$3;
                thematicState = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                thematicsRecapViewModel = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                either = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                mutableStateFlow6 = thematicsRecapViewModel.mPerformanceModelStateFlow;
                thematicsRecapPerformanceViewHolderModel = new ThematicsRecapPerformanceViewHolderModel(ViewHolderState.ERROR, null, null, null, null, null, 62, null);
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = thematicsRecapViewModel;
                thematicsRecapViewModel$renderRecap$1.L$2 = thematicState;
                thematicsRecapViewModel$renderRecap$1.L$3 = mfErrorEntity;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 17;
                if (mutableStateFlow6.emit(thematicsRecapPerformanceViewHolderModel, thematicsRecapViewModel$renderRecap$1) == coroutine_suspended) {
                }
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                thematicsRecapViewModel$renderRecap$1.L$2 = null;
                thematicsRecapViewModel$renderRecap$1.L$3 = null;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 18;
                emitRenderingErrorState = thematicsRecapViewModel.emitRenderingErrorState(thematicState, mfErrorEntity, thematicsRecapViewModel$renderRecap$1);
                if (emitRenderingErrorState == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 17:
                i6 = thematicsRecapViewModel$renderRecap$1.I$1;
                i7 = thematicsRecapViewModel$renderRecap$1.I$0;
                d3 = thematicsRecapViewModel$renderRecap$1.D$0;
                mfErrorEntity = (MfErrorEntity) thematicsRecapViewModel$renderRecap$1.L$3;
                thematicState = (ThematicState) thematicsRecapViewModel$renderRecap$1.L$2;
                thematicsRecapViewModel = (ThematicsRecapViewModel) thematicsRecapViewModel$renderRecap$1.L$1;
                either = (Either) thematicsRecapViewModel$renderRecap$1.L$0;
                ResultKt.throwOnFailure(obj);
                thematicsRecapViewModel$renderRecap$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                thematicsRecapViewModel$renderRecap$1.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                thematicsRecapViewModel$renderRecap$1.L$2 = null;
                thematicsRecapViewModel$renderRecap$1.L$3 = null;
                thematicsRecapViewModel$renderRecap$1.D$0 = d3;
                thematicsRecapViewModel$renderRecap$1.I$0 = i7;
                thematicsRecapViewModel$renderRecap$1.I$1 = i6;
                thematicsRecapViewModel$renderRecap$1.label = 18;
                emitRenderingErrorState = thematicsRecapViewModel.emitRenderingErrorState(thematicState, mfErrorEntity, thematicsRecapViewModel$renderRecap$1);
                if (emitRenderingErrorState == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 18:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
