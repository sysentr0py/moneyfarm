package com.moneyfarm.sections.account.fundingdetails;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.payment.TransferInType;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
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
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$downloadFile$1", f = "FundingDetailsViewModel.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3}, l = {377, 378, 379, 381, 384}, m = "invokeSuspend", n = {g.h, "$i$a$-let-FundingDetailsViewModel$downloadFile$1$1", g.h, "uri", "$i$a$-let-FundingDetailsViewModel$downloadFile$1$1", "$i$a$-let-FundingDetailsViewModel$downloadFile$1$1$1", g.h, "$i$a$-let-FundingDetailsViewModel$downloadFile$1$1", g.h, "e", "$i$a$-let-FundingDetailsViewModel$downloadFile$1$1"}, s = {"L$1", "I$0", "L$1", "L$2", "I$0", "I$1", "L$1", "I$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$downloadFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$downloadFile$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$downloadFile$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$downloadFile$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$downloadFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(1:(1:(1:(1:8)(2:12|13))(3:14|15|16))(1:17))(1:28)|18|19|20|16) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        r10 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
    
        if (r0.send(r3, r17) == r2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (r0.send(com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsEvent.ErrorException.INSTANCE, r17) == r2) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9 A[Catch: Exception -> 0x00fb, TryCatch #1 {Exception -> 0x00fb, blocks: (B:34:0x00b5, B:36:0x00b9, B:42:0x00e0), top: B:33:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0 A[Catch: Exception -> 0x00fb, TRY_LEAVE, TryCatch #1 {Exception -> 0x00fb, blocks: (B:34:0x00b5, B:36:0x00b9, B:42:0x00e0), top: B:33:0x00b5 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Triple triple;
        Channel channel;
        FundingDetailsViewModel fundingDetailsViewModel;
        Triple triple2;
        DownloadFileUseCase downloadFileUseCase;
        Object execute;
        int i;
        Uri uri;
        Channel channel2;
        FundingDetailsViewModel fundingDetailsViewModel2;
        Channel channel3;
        Channel channel4;
        FundingDetailsViewModel fundingDetailsViewModel3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    i3 = this.I$0;
                } else if (i2 == 3) {
                    i3 = this.I$0;
                } else if (i2 == 4) {
                    fundingDetailsViewModel3 = (FundingDetailsViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    fundingDetailsViewModel2 = fundingDetailsViewModel3;
                    fundingDetailsViewModel2.fileToDownload = null;
                } else {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                triple2 = (Triple) this.L$1;
                fundingDetailsViewModel2 = (FundingDetailsViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                fundingDetailsViewModel2.fileToDownload = null;
            } else {
                int i4 = this.I$0;
                Triple triple3 = (Triple) this.L$1;
                fundingDetailsViewModel = (FundingDetailsViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i = i4;
                    triple2 = triple3;
                    execute = obj;
                    try {
                        uri = (Uri) execute;
                    } catch (Exception e) {
                        e = e;
                        i3 = i;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = i4;
                    triple2 = triple3;
                }
                if (uri == null) {
                    channel3 = fundingDetailsViewModel._event;
                    FundingDetailsEvent.OpenPDF openPDF = new FundingDetailsEvent.OpenPDF(uri);
                    this.L$0 = fundingDetailsViewModel;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(triple2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(uri);
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    if (channel3.send(openPDF, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fundingDetailsViewModel2 = fundingDetailsViewModel;
                    fundingDetailsViewModel2.fileToDownload = null;
                } else {
                    channel2 = fundingDetailsViewModel._event;
                    FundingDetailsEvent.ErrorException errorException = FundingDetailsEvent.ErrorException.INSTANCE;
                    this.L$0 = fundingDetailsViewModel;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(triple2);
                    this.L$2 = null;
                    this.I$0 = i;
                    this.label = 3;
                }
            }
            channel4 = fundingDetailsViewModel._event;
            FundingDetailsEvent.ErrorException errorException2 = FundingDetailsEvent.ErrorException.INSTANCE;
            this.L$0 = fundingDetailsViewModel;
            this.L$1 = SpillingKt.nullOutSpilledVariable(triple2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(e);
            this.I$0 = i3;
            this.label = 4;
            if (channel4.send(errorException2, this) != coroutine_suspended) {
                fundingDetailsViewModel3 = fundingDetailsViewModel;
                fundingDetailsViewModel2 = fundingDetailsViewModel3;
                fundingDetailsViewModel2.fileToDownload = null;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        triple = this.this$0.fileToDownload;
        if (triple != null) {
            FundingDetailsViewModel fundingDetailsViewModel4 = this.this$0;
            try {
                downloadFileUseCase = fundingDetailsViewModel4.downloadFileUseCase;
                DownloadFileUseCase.Input input = new DownloadFileUseCase.Input((String) triple.getSecond(), CommonUtils.INSTANCE.getTransferInPdfFileName((String) triple.getFirst(), (TransferInType) triple.getThird()));
                this.L$0 = fundingDetailsViewModel4;
                this.L$1 = SpillingKt.nullOutSpilledVariable(triple);
                this.I$0 = 0;
                this.label = 1;
                execute = downloadFileUseCase.execute(input, (Continuation<? super Uri>) this);
                if (execute != coroutine_suspended) {
                    fundingDetailsViewModel = fundingDetailsViewModel4;
                    triple2 = triple;
                    i = 0;
                    uri = (Uri) execute;
                    if (uri == null) {
                    }
                }
            } catch (Exception e3) {
                e = e3;
                fundingDetailsViewModel = fundingDetailsViewModel4;
                triple2 = triple;
            }
        } else {
            channel = this.this$0._event;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 5;
        }
        return coroutine_suspended;
        return Unit.INSTANCE;
    }
}
