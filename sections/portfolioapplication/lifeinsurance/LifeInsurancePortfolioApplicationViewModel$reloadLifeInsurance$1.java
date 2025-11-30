package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
/* compiled from: LifeInsurancePortfolioApplicationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1", f = "LifeInsurancePortfolioApplicationViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {85, 89, 93, 95}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1$1", "$i$a$-let-LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1$1$lifeInsurance$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    int label;
    final /* synthetic */ LifeInsurancePortfolioApplicationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1(LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel, Continuation<? super LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsurancePortfolioApplicationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsurancePortfolioApplicationViewModel$reloadLifeInsurance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b5 A[Catch: all -> 0x0034, RaiseCancellationException -> 0x0037, TryCatch #8 {RaiseCancellationException -> 0x0037, all -> 0x0034, blocks: (B:9:0x002c, B:11:0x01e0, B:12:0x01e9, B:36:0x01a3, B:38:0x01b5, B:54:0x0164, B:56:0x016e, B:58:0x017f), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016e A[Catch: all -> 0x0034, RaiseCancellationException -> 0x0037, TryCatch #8 {RaiseCancellationException -> 0x0037, all -> 0x0034, blocks: (B:9:0x002c, B:11:0x01e0, B:12:0x01e9, B:36:0x01a3, B:38:0x01b5, B:54:0x0164, B:56:0x016e, B:58:0x017f), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017f A[Catch: all -> 0x0034, RaiseCancellationException -> 0x0037, TryCatch #8 {RaiseCancellationException -> 0x0037, all -> 0x0034, blocks: (B:9:0x002c, B:11:0x01e0, B:12:0x01e9, B:36:0x01a3, B:38:0x01b5, B:54:0x0164, B:56:0x016e, B:58:0x017f), top: B:2:0x000e }] */
    /* JADX WARN: Type inference failed for: r13v8, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.moneyfarm.domain.entities.LiveDataResult] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        LiveDataResult.Failure failure;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel;
        LifeInsurancePortfolioApplicationViewModel.Companion companion;
        UserDataSource userDataSource;
        Object requiredActions;
        DefaultRaise defaultRaise;
        int i;
        int i2;
        int i3;
        DefaultRaise defaultRaise2;
        Raise raise;
        LifeInsurancePortfolioApplicationViewModel.Companion companion2;
        int i4;
        boolean amlRequired;
        Object verifyIdDocumentStatus;
        LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel2;
        int i5;
        Raise raise2;
        DefaultRaise defaultRaise3;
        MutableStateFlow mutableStateFlow4;
        LifeInsurancePortfolioApplicationViewModel.ParentUIError parentUIError;
        UserDataSource userDataSource2;
        Object portfolioApplication;
        int i6;
        int i7;
        Raise raise3;
        MutableStateFlow mutableStateFlow5;
        PortfolioApplicationEntity portfolioApplicationEntity;
        String lifeInsuranceId;
        LifeInsuranceRepository lifeInsuranceRepository;
        Object lifeInsurance;
        Raise raise4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        ?? r3 = 4;
        ?? r32 = 4;
        LifeInsuranceEntity lifeInsuranceEntity = null;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow2 = this.this$0._uiStateFlow;
            if (!(mutableStateFlow2.getValue() instanceof LiveDataResult.Loading)) {
                mutableStateFlow3 = this.this$0._uiStateFlow;
                mutableStateFlow3.tryEmit(new LiveDataResult.Loading(false, null, 3, null));
                lifeInsurancePortfolioApplicationViewModel = this.this$0;
                DefaultRaise defaultRaise4 = new DefaultRaise(false);
                try {
                    DefaultRaise defaultRaise5 = defaultRaise4;
                    companion = LifeInsurancePortfolioApplicationViewModel.Companion;
                    userDataSource = lifeInsurancePortfolioApplicationViewModel.userDataSource;
                    this.L$0 = lifeInsurancePortfolioApplicationViewModel;
                    this.L$1 = defaultRaise4;
                    this.L$2 = defaultRaise5;
                    this.L$3 = defaultRaise5;
                    this.L$4 = companion;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    requiredActions = userDataSource.getRequiredActions(this);
                    if (requiredActions != coroutine_suspended) {
                        defaultRaise = defaultRaise4;
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                        defaultRaise2 = defaultRaise5;
                        raise = defaultRaise2;
                        companion2 = companion;
                        i4 = 0;
                    }
                    return coroutine_suspended;
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    r32 = defaultRaise4;
                    r32.complete();
                    obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r32));
                    if (obj2 instanceof Either.Right) {
                    }
                    mutableStateFlow = this.this$0._uiStateFlow;
                    mutableStateFlow.tryEmit(failure);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = defaultRaise4;
                    r3.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            return Unit.INSTANCE;
        }
        if (i8 != 1) {
            if (i8 == 2) {
                i = this.I$3;
                int i9 = this.I$2;
                i5 = this.I$1;
                int i10 = this.I$0;
                raise2 = (Raise) this.L$3;
                Raise raise5 = (Raise) this.L$2;
                DefaultRaise defaultRaise6 = (DefaultRaise) this.L$1;
                LifeInsurancePortfolioApplicationViewModel lifeInsurancePortfolioApplicationViewModel3 = (LifeInsurancePortfolioApplicationViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    defaultRaise3 = defaultRaise6;
                    lifeInsurancePortfolioApplicationViewModel2 = lifeInsurancePortfolioApplicationViewModel3;
                    raise = raise5;
                    i4 = i10;
                    i2 = i9;
                    verifyIdDocumentStatus = obj;
                    parentUIError = (LifeInsurancePortfolioApplicationViewModel.ParentUIError) raise2.bind((Either) verifyIdDocumentStatus);
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    r32 = defaultRaise6;
                    r32.complete();
                    obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r32));
                    if (obj2 instanceof Either.Right) {
                    }
                    mutableStateFlow = this.this$0._uiStateFlow;
                    mutableStateFlow.tryEmit(failure);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    r3 = defaultRaise6;
                    r3.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                if (parentUIError == null) {
                    mutableStateFlow5 = lifeInsurancePortfolioApplicationViewModel2._uiStateFlow;
                    mutableStateFlow5.tryEmit(new LiveDataResult.ErrorException(parentUIError));
                    return Unit.INSTANCE;
                }
                userDataSource2 = lifeInsurancePortfolioApplicationViewModel2.userDataSource;
                String applicationId = lifeInsurancePortfolioApplicationViewModel2.getApplicationId();
                this.L$0 = lifeInsurancePortfolioApplicationViewModel2;
                this.L$1 = defaultRaise3;
                this.L$2 = raise;
                this.L$3 = raise;
                this.I$0 = i4;
                this.I$1 = i5;
                this.I$2 = i2;
                this.I$3 = i;
                this.label = 3;
                portfolioApplication = userDataSource2.getPortfolioApplication(applicationId, this);
                if (portfolioApplication == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i6 = i5;
                i7 = i4;
                raise3 = raise;
                portfolioApplicationEntity = (PortfolioApplicationEntity) raise3.bind((Either) portfolioApplication);
                lifeInsuranceId = portfolioApplicationEntity.getProduct().getLifeInsuranceId();
                if (lifeInsuranceId != null) {
                }
                Pair pair = new Pair(portfolioApplicationEntity, lifeInsuranceEntity);
                defaultRaise3.complete();
                obj2 = new Either.Right(pair);
                if (obj2 instanceof Either.Right) {
                }
                mutableStateFlow = this.this$0._uiStateFlow;
                mutableStateFlow.tryEmit(failure);
                return Unit.INSTANCE;
            }
            if (i8 != 3) {
                if (i8 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                raise4 = (Raise) this.L$4;
                PortfolioApplicationEntity portfolioApplicationEntity2 = (PortfolioApplicationEntity) this.L$2;
                defaultRaise3 = (DefaultRaise) this.L$0;
                ResultKt.throwOnFailure(obj);
                portfolioApplicationEntity = portfolioApplicationEntity2;
                lifeInsurance = obj;
                lifeInsuranceEntity = (LifeInsuranceEntity) raise4.bind((Either) lifeInsurance);
                Pair pair2 = new Pair(portfolioApplicationEntity, lifeInsuranceEntity);
                defaultRaise3.complete();
                obj2 = new Either.Right(pair2);
                if (obj2 instanceof Either.Right) {
                    Pair pair3 = (Pair) ((Either.Right) obj2).getValue();
                    PortfolioApplicationEntity portfolioApplicationEntity3 = (PortfolioApplicationEntity) pair3.component1();
                    LifeInsuranceEntity lifeInsuranceEntity2 = (LifeInsuranceEntity) pair3.component2();
                    failure = new LiveDataResult.Success(new LifeInsurancePortfolioApplicationViewModel.ParentUIState(portfolioApplicationEntity3, lifeInsuranceEntity2, lifeInsuranceEntity2 != null && lifeInsuranceEntity2.getStatus().compareTo(LifeInsuranceEntity.Status.ProposalFilled) >= 0));
                } else if (obj2 instanceof Either.Left) {
                    failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) obj2).getValue());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                mutableStateFlow = this.this$0._uiStateFlow;
                mutableStateFlow.tryEmit(failure);
                return Unit.INSTANCE;
            }
            i = this.I$3;
            int i11 = this.I$2;
            i6 = this.I$1;
            i7 = this.I$0;
            Raise raise6 = (Raise) this.L$3;
            Raise raise7 = (Raise) this.L$2;
            DefaultRaise defaultRaise7 = (DefaultRaise) this.L$1;
            lifeInsurancePortfolioApplicationViewModel2 = (LifeInsurancePortfolioApplicationViewModel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                raise3 = raise6;
                raise = raise7;
                defaultRaise3 = defaultRaise7;
                i2 = i11;
                portfolioApplication = obj;
                portfolioApplicationEntity = (PortfolioApplicationEntity) raise3.bind((Either) portfolioApplication);
                lifeInsuranceId = portfolioApplicationEntity.getProduct().getLifeInsuranceId();
                if (lifeInsuranceId != null) {
                    lifeInsuranceRepository = lifeInsurancePortfolioApplicationViewModel2.lifeInsuranceRepository;
                    this.L$0 = defaultRaise3;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(raise);
                    this.L$2 = portfolioApplicationEntity;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(lifeInsuranceId);
                    this.L$4 = raise;
                    this.I$0 = i7;
                    this.I$1 = i6;
                    this.I$2 = i2;
                    this.I$3 = i;
                    this.I$4 = 0;
                    this.label = 4;
                    lifeInsurance = lifeInsuranceRepository.getLifeInsurance(lifeInsuranceId, this);
                    if (lifeInsurance != coroutine_suspended) {
                        raise4 = raise;
                        lifeInsuranceEntity = (LifeInsuranceEntity) raise4.bind((Either) lifeInsurance);
                    }
                    return coroutine_suspended;
                }
                Pair pair22 = new Pair(portfolioApplicationEntity, lifeInsuranceEntity);
                defaultRaise3.complete();
                obj2 = new Either.Right(pair22);
            } catch (RaiseCancellationException e4) {
                e = e4;
                r32 = defaultRaise7;
                r32.complete();
                obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r32));
                if (obj2 instanceof Either.Right) {
                }
                mutableStateFlow = this.this$0._uiStateFlow;
                mutableStateFlow.tryEmit(failure);
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                r3 = defaultRaise7;
                r3.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            if (obj2 instanceof Either.Right) {
            }
            mutableStateFlow = this.this$0._uiStateFlow;
            mutableStateFlow.tryEmit(failure);
            return Unit.INSTANCE;
        }
        i = this.I$3;
        int i12 = this.I$2;
        int i13 = this.I$1;
        int i14 = this.I$0;
        LifeInsurancePortfolioApplicationViewModel.Companion companion3 = (LifeInsurancePortfolioApplicationViewModel.Companion) this.L$4;
        ?? r13 = (Raise) this.L$3;
        raise = (Raise) this.L$2;
        defaultRaise = (DefaultRaise) this.L$1;
        lifeInsurancePortfolioApplicationViewModel = (LifeInsurancePortfolioApplicationViewModel) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            defaultRaise2 = r13;
            companion2 = companion3;
            i4 = i14;
            i3 = i13;
            i2 = i12;
            requiredActions = obj;
        } catch (RaiseCancellationException e5) {
            e = e5;
            r32 = defaultRaise;
            r32.complete();
            obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r32));
            if (obj2 instanceof Either.Right) {
            }
            mutableStateFlow = this.this$0._uiStateFlow;
            mutableStateFlow.tryEmit(failure);
            return Unit.INSTANCE;
        } catch (Throwable th5) {
            th = th5;
            r3 = defaultRaise;
            r3.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        amlRequired = companion2.getAmlRequired((List) defaultRaise2.bind((Either) requiredActions));
        if (amlRequired) {
            mutableStateFlow4 = lifeInsurancePortfolioApplicationViewModel._uiStateFlow;
            mutableStateFlow4.tryEmit(new LiveDataResult.ErrorException(new LifeInsurancePortfolioApplicationViewModel.ParentUIError.AmlError()));
            return Unit.INSTANCE;
        }
        this.L$0 = lifeInsurancePortfolioApplicationViewModel;
        this.L$1 = defaultRaise;
        this.L$2 = raise;
        this.L$3 = raise;
        this.L$4 = null;
        this.I$0 = i4;
        this.I$1 = i3;
        this.I$2 = i2;
        this.I$3 = i;
        this.label = 2;
        verifyIdDocumentStatus = lifeInsurancePortfolioApplicationViewModel.verifyIdDocumentStatus(this);
        if (verifyIdDocumentStatus != coroutine_suspended) {
            lifeInsurancePortfolioApplicationViewModel2 = lifeInsurancePortfolioApplicationViewModel;
            i5 = i3;
            raise2 = raise;
            defaultRaise3 = defaultRaise;
            parentUIError = (LifeInsurancePortfolioApplicationViewModel.ParentUIError) raise2.bind((Either) verifyIdDocumentStatus);
            if (parentUIError == null) {
            }
        }
        return coroutine_suspended;
    }
}
