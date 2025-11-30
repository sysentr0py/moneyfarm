package com.moneyfarm.sections.transferin.sipp;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.payment.TransferInType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SippTransferInViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$downloadTransferInPdf$1$1", f = "SippTransferInViewModel.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SippTransferInViewModel$downloadTransferInPdf$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $pdfUrl;
    int label;
    final /* synthetic */ SippTransferInViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippTransferInViewModel$downloadTransferInPdf$1$1(SippTransferInViewModel sippTransferInViewModel, String str, String str2, Continuation<? super SippTransferInViewModel$downloadTransferInPdf$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sippTransferInViewModel;
        this.$pdfUrl = str;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SippTransferInViewModel$downloadTransferInPdf$1$1(this.this$0, this.$pdfUrl, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippTransferInViewModel$downloadTransferInPdf$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        DownloadFileUseCase downloadFileUseCase;
        LiveEvent liveEvent2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                downloadFileUseCase = this.this$0.downloadFileUseCase;
                this.label = 1;
                obj = downloadFileUseCase.execute(new DownloadFileUseCase.Input(this.$pdfUrl, CommonUtils.INSTANCE.getTransferInPdfFileName(this.$id, TransferInType.SIPP)), (Continuation<? super Uri>) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            liveEvent2 = this.this$0.mOpenPdfUriLiveEvent;
            liveEvent2.postValue(new LiveDataResult.Success((Uri) obj));
        } catch (Exception e) {
            liveEvent = this.this$0.mOpenPdfUriLiveEvent;
            liveEvent.postValue(new LiveDataResult.ErrorException(e));
        }
        return Unit.INSTANCE;
    }
}
