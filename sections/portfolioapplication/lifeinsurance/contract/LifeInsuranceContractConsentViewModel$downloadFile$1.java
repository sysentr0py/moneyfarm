package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceContractConsentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel$downloadFile$1", f = "LifeInsuranceContractConsentViewModel.kt", i = {2, 2, 3}, l = {141, 142, 143, 146}, m = "invokeSuspend", n = {g.h, "$i$a$-let-LifeInsuranceContractConsentViewModel$downloadFile$1$result$1", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "I$0", "L$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConsentViewModel$downloadFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $url;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ LifeInsuranceContractConsentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractConsentViewModel$downloadFile$1(LifeInsuranceContractConsentViewModel lifeInsuranceContractConsentViewModel, String str, String str2, Continuation<? super LifeInsuranceContractConsentViewModel$downloadFile$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceContractConsentViewModel;
        this.$url = str;
        this.$fileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceContractConsentViewModel$downloadFile$1(this.this$0, this.$url, this.$fileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceContractConsentViewModel$downloadFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c8, code lost:
    
        if (r8.this$0.getProtectedUiStateFlow().emit(r9, r8) != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ca, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009b, code lost:
    
        if (r1.send(r4, r8) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r9 == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r8.this$0.getProtectedUiStateFlow().emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r8) == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DownloadFileUseCase downloadFileUseCase;
        LiveDataResult.Failure failure;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getProtectedUiStateFlow().getValue() instanceof LiveDataResult.Loading) {
                return Unit.INSTANCE;
            }
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            Uri uri = (Uri) obj;
            if (uri != null) {
                channel = this.this$0.sideEffectChannel;
                LifeInsuranceContractConsentViewModel.SideEffect.FileDownloaded fileDownloaded = new LifeInsuranceContractConsentViewModel.SideEffect.FileDownloaded(uri);
                this.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                this.I$0 = 0;
                this.label = 3;
            } else {
                failure = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
                this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
                this.label = 4;
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            failure = new LiveDataResult.Success(Unit.INSTANCE);
            this.L$0 = SpillingKt.nullOutSpilledVariable(failure);
            this.label = 4;
        }
        downloadFileUseCase = this.this$0.downloadFileUseCase;
        this.label = 2;
        obj = downloadFileUseCase.execute(new DownloadFileUseCase.Input(this.$url, this.$fileName), (Continuation<? super Uri>) this);
    }
}
