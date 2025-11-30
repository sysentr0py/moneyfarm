package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceContractIntroViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractIntroViewModel$verifyConsent$1", f = "LifeInsuranceContractIntroViewModel.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 4, 5}, l = {38, 41, 42, ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE, 56, 57}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsuranceContractIntroViewModel$verifyConsent$1$routeResult$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-LifeInsuranceContractIntroViewModel$verifyConsent$1$routeResult$1", "brokerageMandateSigned", "routeResult", "routeResult", "routeResult"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "Z$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceContractIntroViewModel$verifyConsent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ LifeInsuranceContractIntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractIntroViewModel$verifyConsent$1(LifeInsuranceContractIntroViewModel lifeInsuranceContractIntroViewModel, Continuation<? super LifeInsuranceContractIntroViewModel$verifyConsent$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceContractIntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceContractIntroViewModel$verifyConsent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceContractIntroViewModel$verifyConsent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x018a, code lost:
    
        if (r13.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure((com.moneyfarm.domain.entities.error.MfErrorEntity) ((arrow.core.Either.Left) r1).getValue()), r12) == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01b0, code lost:
    
        if (r13.emit(new com.moneyfarm.domain.entities.LiveDataResult.Success(kotlin.Unit.INSTANCE), r12) == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0097, code lost:
    
        if (r13.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r12) == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x01d7, code lost:
    
        if (r13.send(new com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute((com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute) ((arrow.core.Either.Right) r1).getValue()), r12) == r0) goto L64;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0117 A[Catch: all -> 0x0039, RaiseCancellationException -> 0x003c, TryCatch #3 {RaiseCancellationException -> 0x003c, all -> 0x0039, blocks: (B:15:0x0034, B:16:0x0107, B:18:0x0117, B:21:0x0121, B:22:0x012e, B:33:0x0126, B:34:0x0139, B:35:0x0143, B:53:0x00b2), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0139 A[Catch: all -> 0x0039, RaiseCancellationException -> 0x003c, TryCatch #3 {RaiseCancellationException -> 0x003c, all -> 0x0039, blocks: (B:15:0x0034, B:16:0x0107, B:18:0x0117, B:21:0x0121, B:22:0x012e, B:33:0x0126, B:34:0x0139, B:35:0x0143, B:53:0x00b2), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101  */
    /* JADX WARN: Type inference failed for: r7v4, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v4, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Either.Left left;
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        Channel commonSideEffectChannel;
        MutableStateFlow protectedUiStateFlow3;
        MutableStateFlow protectedUiStateFlow4;
        Trackers trackers;
        LifeInsuranceContractIntroViewModel lifeInsuranceContractIntroViewModel;
        DefaultRaise defaultRaise;
        int i;
        int i2;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        int i3;
        LifeInsuranceRepository lifeInsuranceRepository;
        Object lifeInsuranceLegalRequirements;
        boolean z;
        Raise raise;
        Raise raise2;
        DefaultRaise defaultRaise4;
        boolean preRequiredConsentGranted;
        boolean contractConsentGranted;
        LifeInsurancePortfolioApplicationRoute.Contract.Consent consent;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = 0;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                if (!(protectedUiStateFlow3.getValue() instanceof LiveDataResult.Loading)) {
                    protectedUiStateFlow4 = this.this$0.getProtectedUiStateFlow();
                    this.label = 1;
                    break;
                } else {
                    return Unit.INSTANCE;
                }
            case 1:
                ResultKt.throwOnFailure(obj);
                trackers = this.this$0.trackers;
                trackers.trackEvent(new TrackableEvent.InsuranceSignatureStarted());
                lifeInsuranceContractIntroViewModel = this.this$0;
                DefaultRaise defaultRaise5 = new DefaultRaise(false);
                defaultRaise = defaultRaise5;
                this.L$0 = lifeInsuranceContractIntroViewModel;
                this.L$1 = defaultRaise5;
                this.L$2 = defaultRaise;
                this.L$3 = defaultRaise;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 2;
                obj = lifeInsuranceContractIntroViewModel.isBrokerageMandateSigned(this);
                if (obj != coroutine_suspended) {
                    i = 0;
                    i2 = 0;
                    defaultRaise2 = defaultRaise5;
                    defaultRaise3 = defaultRaise;
                    i3 = 0;
                    boolean booleanValue = ((Boolean) defaultRaise3.bind((Either) obj)).booleanValue();
                    lifeInsuranceRepository = lifeInsuranceContractIntroViewModel.lifeInsuranceRepository;
                    this.L$0 = defaultRaise2;
                    this.L$1 = defaultRaise;
                    this.L$2 = defaultRaise;
                    this.L$3 = null;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i;
                    this.I$3 = i2;
                    this.Z$0 = booleanValue;
                    this.label = 3;
                    lifeInsuranceLegalRequirements = lifeInsuranceRepository.getLifeInsuranceLegalRequirements(this);
                    if (lifeInsuranceLegalRequirements != coroutine_suspended) {
                        z = booleanValue;
                        obj = lifeInsuranceLegalRequirements;
                        raise = defaultRaise;
                        raise2 = raise;
                        defaultRaise4 = defaultRaise2;
                        LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity = (LifeInsuranceLegalRequirementsEntity) raise.bind((Either) obj);
                        preRequiredConsentGranted = LifeInsuranceContractIntroViewModel.INSTANCE.getPreRequiredConsentGranted(lifeInsuranceLegalRequirementsEntity);
                        if (preRequiredConsentGranted) {
                            raise2.raise(MfErrorEntity.EmptyError.INSTANCE);
                            throw new KotlinNothingValueException();
                        }
                        contractConsentGranted = LifeInsuranceContractIntroViewModel.INSTANCE.getContractConsentGranted(lifeInsuranceLegalRequirementsEntity);
                        if (contractConsentGranted && z) {
                            consent = LifeInsurancePortfolioApplicationRoute.Contract.Sign.INSTANCE;
                        } else {
                            consent = new LifeInsurancePortfolioApplicationRoute.Contract.Consent(lifeInsuranceLegalRequirementsEntity, z);
                        }
                        defaultRaise4.complete();
                        left = new Either.Right(consent);
                        if (!(left instanceof Either.Left)) {
                            protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(left);
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            break;
                        } else if (left instanceof Either.Right) {
                            protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
                            this.L$0 = left;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 5;
                            break;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                int i5 = this.I$3;
                i = this.I$2;
                i3 = this.I$1;
                int i6 = this.I$0;
                ?? r7 = (Raise) this.L$3;
                ?? r8 = (Raise) this.L$2;
                defaultRaise2 = (DefaultRaise) this.L$1;
                lifeInsuranceContractIntroViewModel = (LifeInsuranceContractIntroViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i2 = i5;
                    i4 = i6;
                    defaultRaise3 = r7;
                    defaultRaise = r8;
                    boolean booleanValue2 = ((Boolean) defaultRaise3.bind((Either) obj)).booleanValue();
                    lifeInsuranceRepository = lifeInsuranceContractIntroViewModel.lifeInsuranceRepository;
                    this.L$0 = defaultRaise2;
                    this.L$1 = defaultRaise;
                    this.L$2 = defaultRaise;
                    this.L$3 = null;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i;
                    this.I$3 = i2;
                    this.Z$0 = booleanValue2;
                    this.label = 3;
                    lifeInsuranceLegalRequirements = lifeInsuranceRepository.getLifeInsuranceLegalRequirements(this);
                    if (lifeInsuranceLegalRequirements != coroutine_suspended) {
                    }
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    DefaultRaise defaultRaise6 = defaultRaise2;
                    defaultRaise6.complete();
                    left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise6));
                    if (!(left instanceof Either.Left)) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    DefaultRaise defaultRaise7 = defaultRaise2;
                    defaultRaise7.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                return coroutine_suspended;
            case 3:
                z = this.Z$0;
                raise = (Raise) this.L$2;
                raise2 = (Raise) this.L$1;
                defaultRaise4 = (DefaultRaise) this.L$0;
                ResultKt.throwOnFailure(obj);
                LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity2 = (LifeInsuranceLegalRequirementsEntity) raise.bind((Either) obj);
                preRequiredConsentGranted = LifeInsuranceContractIntroViewModel.INSTANCE.getPreRequiredConsentGranted(lifeInsuranceLegalRequirementsEntity2);
                if (preRequiredConsentGranted) {
                }
                break;
            case 4:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                left = (Either) this.L$0;
                ResultKt.throwOnFailure(obj);
                commonSideEffectChannel = this.this$0.getCommonSideEffectChannel();
                this.L$0 = SpillingKt.nullOutSpilledVariable(left);
                this.label = 6;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
