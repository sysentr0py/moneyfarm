package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Request;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ResponseBody;

/* compiled from: LifeInsuranceContractConsentViewModel.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 52\u00020\u0001:\u0003345B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001b0(H\u0082@¢\u0006\u0002\u0010*J\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020,J\u000e\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u001bJ\u0016\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "arguments", "Landroid/os/Bundle;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "downloadFileUseCase", "Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$SideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "showBrokerageMandate", "", "getShowBrokerageMandate", "()Z", "_brokerageMandateHtmlFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "brokerageMandateHtmlFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getBrokerageMandateHtmlFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "_consentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$UIModel;", "consentsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getConsentsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "getBrokerageMandateHtml", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleBiometricDataUsageAgreementConsent", "", "toggleTermsAndConditionsAgreementConsent", "updateConsent", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "downloadFile", "url", "fileName", "SideEffect", "UIModel", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConsentViewModel extends AbsLifeInsuranceStepViewModel {
    public static final String BROKERAGE_MANDATE_CONTRACT_HTML = "brokerageMandates/signatureDocument/html";
    private final MutableSharedFlow<String> _brokerageMandateHtmlFlow;
    private final MutableStateFlow<UIModel> _consentsFlow;
    private final Datamanager datamanager;
    private final DownloadFileUseCase downloadFileUseCase;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final boolean showBrokerageMandate;
    private final Channel<SideEffect> sideEffectChannel;
    private final Trackers trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceContractConsentViewModel(Bundle bundle, LifeInsuranceRepository lifeInsuranceRepository, DownloadFileUseCase downloadFileUseCase, Datamanager datamanager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(downloadFileUseCase, "downloadFileUseCase");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.downloadFileUseCase = downloadFileUseCase;
        this.datamanager = datamanager;
        this.trackers = trackers;
        this.sideEffectChannel = ChannelKt.Channel$default(-2, null, null, 6, null);
        boolean z = false;
        boolean z2 = bundle != null && bundle.getBoolean(LifeInsurancePortfolioApplicationRoute.BROKERAGE_MANDATE_SIGNED);
        this.showBrokerageMandate = !z2;
        this._brokerageMandateHtmlFlow = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        boolean z3 = bundle != null && bundle.getBoolean(LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT);
        if (bundle != null && bundle.getBoolean(LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT)) {
            z = true;
        }
        this._consentsFlow = StateFlowKt.MutableStateFlow(new UIModel(z3, z));
        if (z2) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final Flow<SideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final boolean getShowBrokerageMandate() {
        return this.showBrokerageMandate;
    }

    public final SharedFlow<String> getBrokerageMandateHtmlFlow() {
        return FlowKt.asSharedFlow(this._brokerageMandateHtmlFlow);
    }

    public final StateFlow<UIModel> getConsentsFlow() {
        return FlowKt.asStateFlow(this._consentsFlow);
    }

    /* compiled from: LifeInsuranceContractConsentViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel$1", f = "LifeInsuranceContractConsentViewModel.kt", i = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, l = {65, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT, 72, 73, 68, AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE}, m = "invokeSuspend", n = {"this_$iv", g.h, "$i$f$fold", "$i$a$-fold-LifeInsuranceContractConsentViewModel$1$2", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-LifeInsuranceContractConsentViewModel$1$2", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-LifeInsuranceContractConsentViewModel$1$1", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-LifeInsuranceContractConsentViewModel$1$1"}, s = {"L$0", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0134, code lost:
        
            if (r1.emit(r5, r8) != r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00df, code lost:
        
            if (r1.emit(r5, r8) != r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        
            if (r9 == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
        
            if (r8.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r8) == r0) goto L36;
         */
        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Either either;
            LifeInsuranceContractConsentViewModel lifeInsuranceContractConsentViewModel;
            MfErrorEntity mfErrorEntity;
            int i;
            String str;
            int i2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = 0;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    this.label = 2;
                    obj = LifeInsuranceContractConsentViewModel.this.getBrokerageMandateHtml(this);
                    break;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    either = (Either) obj;
                    lifeInsuranceContractConsentViewModel = LifeInsuranceContractConsentViewModel.this;
                    if (either instanceof Either.Right) {
                        String str2 = (String) ((Either.Right) either).getValue();
                        MutableSharedFlow mutableSharedFlow = lifeInsuranceContractConsentViewModel._brokerageMandateHtmlFlow;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = lifeInsuranceContractConsentViewModel;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 3;
                        if (mutableSharedFlow.emit(str2, this) != coroutine_suspended) {
                            str = str2;
                            i2 = 0;
                            MutableStateFlow protectedUiStateFlow = lifeInsuranceContractConsentViewModel.getProtectedUiStateFlow();
                            LiveDataResult.Success success = new LiveDataResult.Success(Unit.INSTANCE);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$2 = null;
                            this.I$0 = i3;
                            this.I$1 = i2;
                            this.label = 4;
                            break;
                        }
                    } else if (either instanceof Either.Left) {
                        mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                        Channel commonSideEffectChannel = lifeInsuranceContractConsentViewModel.getCommonSideEffectChannel();
                        AbsLifeInsuranceStepViewModel.SideEffect.GoToError goToError = new AbsLifeInsuranceStepViewModel.SideEffect.GoToError(mfErrorEntity);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = lifeInsuranceContractConsentViewModel;
                        this.L$2 = mfErrorEntity;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 5;
                        if (commonSideEffectChannel.send(goToError, this) != coroutine_suspended) {
                            i = 0;
                            MutableStateFlow protectedUiStateFlow2 = lifeInsuranceContractConsentViewModel.getProtectedUiStateFlow();
                            LiveDataResult.Failure failure = new LiveDataResult.Failure(mfErrorEntity);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                            this.L$2 = null;
                            this.I$0 = i3;
                            this.I$1 = i;
                            this.label = 6;
                            break;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return coroutine_suspended;
                case 3:
                    int i4 = this.I$1;
                    int i5 = this.I$0;
                    str = (String) this.L$2;
                    lifeInsuranceContractConsentViewModel = (LifeInsuranceContractConsentViewModel) this.L$1;
                    either = (Either) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i4;
                    i3 = i5;
                    MutableStateFlow protectedUiStateFlow3 = lifeInsuranceContractConsentViewModel.getProtectedUiStateFlow();
                    LiveDataResult.Success success2 = new LiveDataResult.Success(Unit.INSTANCE);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$2 = null;
                    this.I$0 = i3;
                    this.I$1 = i2;
                    this.label = 4;
                    break;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 5:
                    int i6 = this.I$1;
                    int i7 = this.I$0;
                    mfErrorEntity = (MfErrorEntity) this.L$2;
                    lifeInsuranceContractConsentViewModel = (LifeInsuranceContractConsentViewModel) this.L$1;
                    either = (Either) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i = i6;
                    i3 = i7;
                    MutableStateFlow protectedUiStateFlow22 = lifeInsuranceContractConsentViewModel.getProtectedUiStateFlow();
                    LiveDataResult.Failure failure2 = new LiveDataResult.Failure(mfErrorEntity);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.L$2 = null;
                    this.I$0 = i3;
                    this.I$1 = i;
                    this.label = 6;
                    break;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #1 {Exception -> 0x002b, blocks: (B:10:0x0027, B:11:0x004a, B:13:0x004e, B:17:0x0058, B:19:0x005d, B:29:0x0069, B:30:0x006c, B:31:0x006d, B:36:0x0039, B:15:0x0050, B:26:0x0067), top: B:7:0x0023, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getBrokerageMandateHtml(Continuation<? super Either<? extends MfErrorEntity, String>> continuation) {
        LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1;
        int i;
        ResponseBody responseBody;
        try {
            if (continuation instanceof LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1) {
                lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 = (LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1) continuation;
                if ((lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1.label & Integer.MIN_VALUE) != 0) {
                    lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1.label -= Integer.MIN_VALUE;
                    LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$12 = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1;
                    Object obj = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$12.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$12.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Datamanager datamanager = this.datamanager;
                        lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$12.label = 1;
                        obj = Datamanager.genericGET$default(datamanager, (Activity) null, (Map) null, BROKERAGE_MANDATE_CONTRACT_HTML, lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$12, 2, (Object) null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    responseBody = (ResponseBody) obj;
                    if (responseBody != null) {
                        ResponseBody responseBody2 = responseBody;
                        try {
                            String string = responseBody2.string();
                            CloseableKt.closeFinally(responseBody2, null);
                            if (string != null) {
                                return new Either.Right(string);
                            }
                        } finally {
                        }
                    }
                    return new Either.Left(MfErrorEntity.EmptyError.INSTANCE);
                }
            }
            if (i != 0) {
            }
            responseBody = (ResponseBody) obj;
            if (responseBody != null) {
            }
            return new Either.Left(MfErrorEntity.EmptyError.INSTANCE);
        } catch (Exception e) {
            return new Either.Left(new MfErrorEntity.Undefined(e));
        }
        lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 = new LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1(this, continuation);
        LifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1 lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$122 = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$1;
        Object obj2 = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = lifeInsuranceContractConsentViewModel$getBrokerageMandateHtml$122.label;
    }

    public final void toggleBiometricDataUsageAgreementConsent() {
        UIModel value;
        MutableStateFlow<UIModel> mutableStateFlow = this._consentsFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, UIModel.copy$default(value, !r2.getBiometricDataUsageAgreement(), false, 2, null)));
    }

    public final void toggleTermsAndConditionsAgreementConsent() {
        UIModel value;
        MutableStateFlow<UIModel> mutableStateFlow = this._consentsFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, UIModel.copy$default(value, false, !r2.getTermsAndConditionsAgreement(), 1, null)));
    }

    public final void updateConsent(String lifeInsuranceId) {
        Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceContractConsentViewModel$updateConsent$1(this, null), 3, null);
    }

    public final void downloadFile(String url, String fileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceContractConsentViewModel$downloadFile$1(this, url, fileName, null), 3, null);
    }

    /* compiled from: LifeInsuranceContractConsentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$SideEffect;", "", "FileDownloaded", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$SideEffect$FileDownloaded;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SideEffect {

        /* compiled from: LifeInsuranceContractConsentViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$SideEffect$FileDownloaded;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$SideEffect;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class FileDownloaded implements SideEffect {
            public static final int $stable = 8;
            private final Uri uri;

            public static /* synthetic */ FileDownloaded copy$default(FileDownloaded fileDownloaded, Uri uri, int i, Object obj) {
                if ((i & 1) != 0) {
                    uri = fileDownloaded.uri;
                }
                return fileDownloaded.copy(uri);
            }

            /* renamed from: component1, reason: from getter */
            public final Uri getUri() {
                return this.uri;
            }

            public final FileDownloaded copy(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return new FileDownloaded(uri);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FileDownloaded) && Intrinsics.areEqual(this.uri, ((FileDownloaded) other).uri);
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            public String toString() {
                return "FileDownloaded(uri=" + this.uri + ")";
            }

            public FileDownloaded(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.uri = uri;
            }

            public final Uri getUri() {
                return this.uri;
            }
        }
    }

    /* compiled from: LifeInsuranceContractConsentViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$UIModel;", "", LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, "", LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, "<init>", "(ZZ)V", "getBiometricDataUsageAgreement", "()Z", "getTermsAndConditionsAgreement", "allChecked", "getAllChecked", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UIModel {
        public static final int $stable = 0;
        private final boolean allChecked;
        private final boolean biometricDataUsageAgreement;
        private final boolean termsAndConditionsAgreement;

        public static /* synthetic */ UIModel copy$default(UIModel uIModel, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = uIModel.biometricDataUsageAgreement;
            }
            if ((i & 2) != 0) {
                z2 = uIModel.termsAndConditionsAgreement;
            }
            return uIModel.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getBiometricDataUsageAgreement() {
            return this.biometricDataUsageAgreement;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getTermsAndConditionsAgreement() {
            return this.termsAndConditionsAgreement;
        }

        public final UIModel copy(boolean biometricDataUsageAgreement, boolean termsAndConditionsAgreement) {
            return new UIModel(biometricDataUsageAgreement, termsAndConditionsAgreement);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIModel)) {
                return false;
            }
            UIModel uIModel = (UIModel) other;
            return this.biometricDataUsageAgreement == uIModel.biometricDataUsageAgreement && this.termsAndConditionsAgreement == uIModel.termsAndConditionsAgreement;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.biometricDataUsageAgreement) * 31) + Boolean.hashCode(this.termsAndConditionsAgreement);
        }

        public String toString() {
            return "UIModel(biometricDataUsageAgreement=" + this.biometricDataUsageAgreement + ", termsAndConditionsAgreement=" + this.termsAndConditionsAgreement + ")";
        }

        public UIModel(boolean z, boolean z2) {
            this.biometricDataUsageAgreement = z;
            this.termsAndConditionsAgreement = z2;
            this.allChecked = z && z2;
        }

        public final boolean getBiometricDataUsageAgreement() {
            return this.biometricDataUsageAgreement;
        }

        public final boolean getTermsAndConditionsAgreement() {
            return this.termsAndConditionsAgreement;
        }

        public final boolean getAllChecked() {
            return this.allChecked;
        }
    }

    /* compiled from: LifeInsuranceContractConsentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$Companion;", "", "<init>", "()V", "BROKERAGE_MANDATE_CONTRACT_HTML", "", "getBROKERAGE_MANDATE_CONTRACT_HTML$annotations", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getBROKERAGE_MANDATE_CONTRACT_HTML$annotations() {
        }

        private Companion() {
        }
    }
}
