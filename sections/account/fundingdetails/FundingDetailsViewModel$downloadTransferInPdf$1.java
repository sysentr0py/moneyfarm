package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.TransferInType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$downloadTransferInPdf$1", f = "FundingDetailsViewModel.kt", i = {}, l = {360, 361}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$downloadTransferInPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $pdfUrl;
    final /* synthetic */ TransferInType $transferInType;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$downloadTransferInPdf$1(FundingDetailsViewModel fundingDetailsViewModel, String str, String str2, TransferInType transferInType, Continuation<? super FundingDetailsViewModel$downloadTransferInPdf$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
        this.$id = str;
        this.$pdfUrl = str2;
        this.$transferInType = transferInType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$downloadTransferInPdf$1(this.this$0, this.$id, this.$pdfUrl, this.$transferInType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$downloadTransferInPdf$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        if (r8.send(com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.CheckPermission.INSTANCE, r7) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r8.send(com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.Loading.INSTANCE, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Channel channel2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.fileToDownload = new Triple(this.$id, this.$pdfUrl, this.$transferInType);
            channel = this.this$0._event;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        channel2 = this.this$0._event;
        this.label = 2;
    }
}
