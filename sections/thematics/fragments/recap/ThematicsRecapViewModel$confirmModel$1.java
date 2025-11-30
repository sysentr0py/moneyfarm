package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsExAnteSuitabilityReportEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportState;
import com.moneyfarm.sections.thematics.flow.ThematicState;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel$confirmModel$1", f = "ThematicsRecapViewModel.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {309, 310, 321, 325, 333, 337}, m = "invokeSuspend", n = {"state", "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "state", "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "state", "portfolioId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243_u24lambda_u240", "suitabilityDocumentId", "recommendationId", "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "$i$f$_foldOrThrow", "$i$f$either", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$confirmModel$1$1$1", "state", "portfolioId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u243_u24lambda_u240", "suitabilityDocumentId", "recommendationId", "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "$i$f$_foldOrThrow", "$i$f$either", "$i$f$_fold", "$i$a$-either-ThematicsRecapViewModel$confirmModel$1$1$1", "state", "portfolioId", "this_$iv", "it$iv", g.h, "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-ThematicsRecapViewModel$confirmModel$1$1$2", "state", "portfolioId", "this_$iv", "it$iv", g.h, "$i$a$-let-ThematicsRecapViewModel$confirmModel$1$1", "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-ThematicsRecapViewModel$confirmModel$1$1$3"}, s = {"L$1", "I$0", "L$1", "I$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes11.dex */
public final class ThematicsRecapViewModel$confirmModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ ThematicsRecapViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapViewModel$confirmModel$1(ThematicsRecapViewModel thematicsRecapViewModel, Continuation<? super ThematicsRecapViewModel$confirmModel$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsRecapViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsRecapViewModel$confirmModel$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsRecapViewModel$confirmModel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0131, code lost:
    
        if (r6.emit(r7, r19) != r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x032d, code lost:
    
        if (r5.emit(r8, r19) == r2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x02cb, code lost:
    
        if (r4 == r2) goto L108;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01cd A[Catch: all -> 0x007f, RaiseCancellationException -> 0x024c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {RaiseCancellationException -> 0x024c, blocks: (B:33:0x01b1, B:38:0x01cd, B:43:0x01e3), top: B:32:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x023c A[Catch: all -> 0x007f, RaiseCancellationException -> 0x024a, TryCatch #0 {RaiseCancellationException -> 0x024a, blocks: (B:45:0x01e7, B:50:0x0232, B:51:0x023b, B:57:0x023c, B:58:0x0249), top: B:36:0x01cb }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v53, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v4, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r13v3, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, com.moneyfarm.sections.thematics.flow.ThematicState] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v17, types: [com.moneyfarm.sections.thematics.flow.ThematicState] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        ThematicState thematicState;
        ThematicsRecapViewModel thematicsRecapViewModel;
        MutableStateFlow mutableStateFlow2;
        int i;
        MutableStateFlow mutableStateFlow3;
        ?? r8;
        ThematicsRecapViewModel thematicsRecapViewModel2;
        String portfolioId;
        DefaultRaise defaultRaise;
        int i2;
        DefaultRaise defaultRaise2;
        String recommendationId;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Object postRecommendationExAnteSuitabilityReportAccept;
        ThematicsRecapViewModel thematicsRecapViewModel3;
        DefaultRaise defaultRaise3;
        String str;
        String str2;
        int i3;
        int i4;
        int i5;
        ThematicState thematicState2;
        int i6;
        int i7;
        PortfolioRecommendationsExAnteSuitabilityReportEntity report;
        PortfolioRecommendationRepository portfolioRecommendationRepository2;
        PortfolioRecommendationsEntity recommendation;
        String recommendationId2;
        Object obj2;
        String str3;
        Object changePortfolioModel;
        Either.Left left;
        ThematicState thematicState3;
        int i8;
        Either either;
        String str4;
        ThematicState thematicState4;
        ThematicsRecapViewModel thematicsRecapViewModel4;
        Object emitConfirmModelErrorState;
        UserDataSource userDataSource;
        Trackers trackers;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutableStateFlow = this.this$0.mSharedThematicStateFlow;
                    thematicState = (ThematicState) mutableStateFlow.getValue();
                    if (thematicState != null) {
                        thematicsRecapViewModel = this.this$0;
                        mutableStateFlow2 = thematicsRecapViewModel.mErrorStateFlow;
                        ThematicsRecapViewModel.ErrorState.Idle idle = ThematicsRecapViewModel.ErrorState.Idle.INSTANCE;
                        this.L$0 = thematicsRecapViewModel;
                        this.L$1 = thematicState;
                        this.I$0 = 0;
                        this.label = 1;
                        if (mutableStateFlow2.emit(idle, this) != coroutine_suspended) {
                            i = 0;
                            mutableStateFlow3 = thematicsRecapViewModel.mConfirmStateFlow;
                            ThematicsRecapViewModel.ConfirmState.Loading loading = ThematicsRecapViewModel.ConfirmState.Loading.INSTANCE;
                            this.L$0 = thematicsRecapViewModel;
                            this.L$1 = thematicState;
                            this.I$0 = i;
                            this.label = 2;
                            break;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    i = this.I$0;
                    thematicState = (ThematicState) this.L$1;
                    thematicsRecapViewModel = (ThematicsRecapViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutableStateFlow3 = thematicsRecapViewModel.mConfirmStateFlow;
                    ThematicsRecapViewModel.ConfirmState.Loading loading2 = ThematicsRecapViewModel.ConfirmState.Loading.INSTANCE;
                    this.L$0 = thematicsRecapViewModel;
                    this.L$1 = thematicState;
                    this.I$0 = i;
                    this.label = 2;
                    break;
                case 2:
                    i = this.I$0;
                    thematicState = (ThematicState) this.L$1;
                    thematicsRecapViewModel = (ThematicsRecapViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r8 = thematicState;
                    thematicsRecapViewModel2 = thematicsRecapViewModel;
                    int i9 = i;
                    portfolioId = r8.getPortfolioId();
                    if (portfolioId == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    defaultRaise = new DefaultRaise(false);
                    try {
                        defaultRaise2 = defaultRaise;
                        PortfolioRecommendationsEntity recommendation2 = r8.getRecommendation();
                        recommendationId = recommendation2 != null ? recommendation2.getRecommendationId() : null;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        i2 = i9;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        thematicState3 = r8;
                        i8 = i2;
                        either = left;
                        str4 = portfolioId;
                        thematicState4 = thematicState3;
                        thematicsRecapViewModel4 = thematicsRecapViewModel2;
                        if (either.isLeft()) {
                        }
                        if (either.isRight()) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (recommendationId == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    SuitabilityReportState value = thematicsRecapViewModel2.getSuitabilityReportFlow().getValue();
                    SuitabilityReportState.Success success = value instanceof SuitabilityReportState.Success ? (SuitabilityReportState.Success) value : null;
                    String documentId = (success == null || (report = success.getReport()) == null) ? null : report.getDocumentId();
                    if (documentId != null) {
                        portfolioRecommendationRepository = thematicsRecapViewModel2.recommendationRepository;
                        this.L$0 = thematicsRecapViewModel2;
                        this.L$1 = r8;
                        this.L$2 = portfolioId;
                        this.L$3 = defaultRaise;
                        this.L$4 = defaultRaise2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(documentId);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(recommendationId);
                        this.L$7 = defaultRaise2;
                        this.I$0 = i9;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.label = 3;
                        postRecommendationExAnteSuitabilityReportAccept = portfolioRecommendationRepository.postRecommendationExAnteSuitabilityReportAccept(recommendationId, documentId, this);
                        if (postRecommendationExAnteSuitabilityReportAccept != coroutine_suspended) {
                            thematicsRecapViewModel3 = thematicsRecapViewModel2;
                            defaultRaise3 = defaultRaise2;
                            str = recommendationId;
                            str2 = documentId;
                            i3 = 0;
                            i4 = 0;
                            i5 = i9;
                            thematicState2 = r8;
                            i6 = 0;
                            i7 = 0;
                            try {
                                defaultRaise3.bind((Either) postRecommendationExAnteSuitabilityReportAccept);
                                portfolioRecommendationRepository2 = thematicsRecapViewModel3.recommendationRepository;
                                recommendation = thematicState2.getRecommendation();
                                if (recommendation == null) {
                                    try {
                                        recommendationId2 = recommendation.getRecommendationId();
                                    } catch (RaiseCancellationException e2) {
                                        e = e2;
                                        i2 = i5;
                                        r8 = thematicState2;
                                        thematicsRecapViewModel2 = thematicsRecapViewModel3;
                                        defaultRaise.complete();
                                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                        thematicState3 = r8;
                                        i8 = i2;
                                        either = left;
                                        str4 = portfolioId;
                                        thematicState4 = thematicState3;
                                        thematicsRecapViewModel4 = thematicsRecapViewModel2;
                                        if (either.isLeft()) {
                                        }
                                        if (either.isRight()) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                } else {
                                    recommendationId2 = null;
                                }
                                try {
                                } catch (RaiseCancellationException e3) {
                                    e = e3;
                                    r8 = obj;
                                    i2 = i5;
                                    thematicsRecapViewModel2 = thematicsRecapViewModel3;
                                    defaultRaise.complete();
                                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                                    thematicState3 = r8;
                                    i8 = i2;
                                    either = left;
                                    str4 = portfolioId;
                                    thematicState4 = thematicState3;
                                    thematicsRecapViewModel4 = thematicsRecapViewModel2;
                                    if (either.isLeft()) {
                                    }
                                    if (either.isRight()) {
                                    }
                                    return Unit.INSTANCE;
                                }
                            } catch (RaiseCancellationException e4) {
                                e = e4;
                                obj = thematicState2;
                            }
                            if (recommendationId2 != null) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            ModelPortfolioEntity portfolioModel = thematicState2.getPortfolioModel();
                            if (portfolioModel != null) {
                                String id = portfolioModel.getId();
                                obj2 = "Required value was null.";
                                str3 = id;
                            } else {
                                obj2 = "Required value was null.";
                                str3 = null;
                            }
                            if (str3 != null) {
                                this.L$0 = thematicsRecapViewModel3;
                                ThematicState thematicState5 = thematicState2;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(thematicState5);
                                this.L$2 = portfolioId;
                                this.L$3 = defaultRaise;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                                this.L$7 = defaultRaise2;
                                this.I$0 = i5;
                                this.I$1 = i4;
                                this.I$2 = i7;
                                this.I$3 = i3;
                                this.I$4 = i6;
                                this.label = 4;
                                changePortfolioModel = portfolioRecommendationRepository2.changePortfolioModel(portfolioId, recommendationId2, str3, this);
                                if (changePortfolioModel != coroutine_suspended) {
                                    r8 = thematicState5;
                                    i2 = i5;
                                    thematicsRecapViewModel2 = thematicsRecapViewModel3;
                                    defaultRaise2.bind((Either) changePortfolioModel);
                                    Unit unit = Unit.INSTANCE;
                                    defaultRaise.complete();
                                    left = new Either.Right(unit);
                                    thematicState3 = r8;
                                    i8 = i2;
                                    either = left;
                                    str4 = portfolioId;
                                    thematicState4 = thematicState3;
                                    thematicsRecapViewModel4 = thematicsRecapViewModel2;
                                    if (either.isLeft()) {
                                        MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                                        this.L$0 = thematicsRecapViewModel4;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(thematicState4);
                                        this.L$2 = str4;
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                                        this.L$4 = either;
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(either);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                                        this.L$7 = null;
                                        this.I$0 = i8;
                                        this.I$1 = 0;
                                        this.I$2 = 0;
                                        this.I$3 = 0;
                                        this.label = 5;
                                        emitConfirmModelErrorState = thematicsRecapViewModel4.emitConfirmModelErrorState(mfErrorEntity, this);
                                        break;
                                    }
                                    if (either.isRight()) {
                                        Unit unit2 = (Unit) ((Either.Right) either).getValue();
                                        userDataSource = thematicsRecapViewModel4.userDataSource;
                                        userDataSource.clearPortfolio(str4);
                                        trackers = thematicsRecapViewModel4.trackers;
                                        trackers.trackEvent(new TrackableEvent.ThematicPortfolioConfirmation());
                                        mutableStateFlow4 = thematicsRecapViewModel4.mConfirmStateFlow;
                                        ThematicsRecapViewModel.ConfirmState.Success success2 = ThematicsRecapViewModel.ConfirmState.Success.INSTANCE;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(thematicState4);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                                        this.L$3 = either;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(either);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(unit2);
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.I$0 = i8;
                                        this.I$1 = 0;
                                        this.I$2 = 0;
                                        this.I$3 = 0;
                                        this.label = 6;
                                        break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            } else {
                                throw new IllegalArgumentException(obj2.toString());
                            }
                        }
                        return coroutine_suspended;
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                case 3:
                    int i10 = this.I$4;
                    int i11 = this.I$3;
                    int i12 = this.I$2;
                    int i13 = this.I$1;
                    i5 = this.I$0;
                    ?? r10 = (Raise) this.L$7;
                    String str5 = (String) this.L$6;
                    String str6 = (String) this.L$5;
                    ?? r13 = (Raise) this.L$4;
                    DefaultRaise defaultRaise4 = (DefaultRaise) this.L$3;
                    String str7 = (String) this.L$2;
                    ThematicState thematicState6 = (ThematicState) this.L$1;
                    ThematicsRecapViewModel thematicsRecapViewModel5 = (ThematicsRecapViewModel) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        thematicsRecapViewModel3 = thematicsRecapViewModel5;
                        i3 = i11;
                        defaultRaise = defaultRaise4;
                        defaultRaise3 = r10;
                        defaultRaise2 = r13;
                        str2 = str6;
                        i4 = i13;
                        i7 = i12;
                        portfolioId = str7;
                        str = str5;
                        thematicState2 = thematicState6;
                        i6 = i10;
                        postRecommendationExAnteSuitabilityReportAccept = obj;
                        defaultRaise3.bind((Either) postRecommendationExAnteSuitabilityReportAccept);
                        portfolioRecommendationRepository2 = thematicsRecapViewModel3.recommendationRepository;
                        recommendation = thematicState2.getRecommendation();
                        if (recommendation == null) {
                        }
                        if (recommendationId2 != null) {
                        }
                    } catch (RaiseCancellationException e5) {
                        e = e5;
                        r8 = thematicState6;
                        i2 = i5;
                        defaultRaise = defaultRaise4;
                        portfolioId = str7;
                        thematicsRecapViewModel2 = thematicsRecapViewModel5;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        thematicState3 = r8;
                        i8 = i2;
                        either = left;
                        str4 = portfolioId;
                        thematicState4 = thematicState3;
                        thematicsRecapViewModel4 = thematicsRecapViewModel2;
                        if (either.isLeft()) {
                        }
                        if (either.isRight()) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise4.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    break;
                case 4:
                    i2 = this.I$0;
                    ?? r0 = (Raise) this.L$7;
                    defaultRaise = (DefaultRaise) this.L$3;
                    portfolioId = (String) this.L$2;
                    r8 = (ThematicState) this.L$1;
                    thematicsRecapViewModel2 = (ThematicsRecapViewModel) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        defaultRaise2 = r0;
                        changePortfolioModel = obj;
                        r8 = r8;
                        defaultRaise2.bind((Either) changePortfolioModel);
                        Unit unit3 = Unit.INSTANCE;
                        defaultRaise.complete();
                        left = new Either.Right(unit3);
                        thematicState3 = r8;
                    } catch (RaiseCancellationException e6) {
                        e = e6;
                        defaultRaise.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        thematicState3 = r8;
                        i8 = i2;
                        either = left;
                        str4 = portfolioId;
                        thematicState4 = thematicState3;
                        thematicsRecapViewModel4 = thematicsRecapViewModel2;
                        if (either.isLeft()) {
                        }
                        if (either.isRight()) {
                        }
                        return Unit.INSTANCE;
                    }
                    i8 = i2;
                    either = left;
                    str4 = portfolioId;
                    thematicState4 = thematicState3;
                    thematicsRecapViewModel4 = thematicsRecapViewModel2;
                    if (either.isLeft()) {
                    }
                    if (either.isRight()) {
                    }
                    return Unit.INSTANCE;
                case 5:
                    i8 = this.I$0;
                    either = (Either) this.L$4;
                    str4 = (String) this.L$2;
                    thematicState4 = (ThematicState) this.L$1;
                    thematicsRecapViewModel4 = (ThematicsRecapViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (either.isRight()) {
                    }
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
