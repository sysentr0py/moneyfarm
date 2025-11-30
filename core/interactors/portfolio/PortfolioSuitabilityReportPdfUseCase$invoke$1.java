package com.moneyfarm.core.interactors.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.ResponseBody;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioSuitabilityReportPdfUseCase.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/recommendationReview/models/SuitabilityReportPdfState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase$invoke$1", f = "PortfolioSuitabilityReportPdfUseCase.kt", i = {0, 1, 2, 2, 2}, l = {16, 18, 41}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", OnfidoLauncher.KEY_RESULT, "$i$a$-let-PortfolioSuitabilityReportPdfUseCase$invoke$1$2"}, s = {"L$0", "L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes9.dex */
public final class PortfolioSuitabilityReportPdfUseCase$invoke$1 extends SuspendLambda implements Function2<FlowCollector<? super SuitabilityReportPdfState>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $documentId;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PortfolioSuitabilityReportPdfUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioSuitabilityReportPdfUseCase$invoke$1(PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase, String str, Continuation<? super PortfolioSuitabilityReportPdfUseCase$invoke$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioSuitabilityReportPdfUseCase;
        this.$documentId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PortfolioSuitabilityReportPdfUseCase$invoke$1 portfolioSuitabilityReportPdfUseCase$invoke$1 = new PortfolioSuitabilityReportPdfUseCase$invoke$1(this.this$0, this.$documentId, continuation);
        portfolioSuitabilityReportPdfUseCase$invoke$1.L$0 = obj;
        return portfolioSuitabilityReportPdfUseCase$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super SuitabilityReportPdfState> flowCollector, Continuation<? super Unit> continuation) {
        return ((PortfolioSuitabilityReportPdfUseCase$invoke$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x009c, code lost:
    
        if (r0.emit(r10, r9) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
    
        if (r10 == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r0.emit(com.moneyfarm.sections.recommendationReview.models.SuitabilityReportPdfState.Loading.INSTANCE, r9) == r1) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Datamanager datamanager;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = flowCollector;
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SuitabilityReportPdfState suitabilityReportPdfState = (SuitabilityReportPdfState) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(suitabilityReportPdfState);
            this.L$2 = null;
            this.I$0 = 0;
            this.label = 3;
        }
        PortfolioSuitabilityReportPdfUseCase portfolioSuitabilityReportPdfUseCase = this.this$0;
        final String str = this.$documentId;
        this.L$0 = flowCollector;
        this.L$1 = portfolioSuitabilityReportPdfUseCase;
        this.L$2 = str;
        this.label = 2;
        PortfolioSuitabilityReportPdfUseCase$invoke$1 portfolioSuitabilityReportPdfUseCase$invoke$1 = this;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(portfolioSuitabilityReportPdfUseCase$invoke$1));
        final SafeContinuation safeContinuation2 = safeContinuation;
        datamanager = portfolioSuitabilityReportPdfUseCase.datamanager;
        datamanager.getDocumentFileById(null, str, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.core.interactors.portfolio.PortfolioSuitabilityReportPdfUseCase$invoke$1$1$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                if (response != null) {
                    Continuation<SuitabilityReportPdfState> continuation = safeContinuation2;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m22924constructorimpl(new SuitabilityReportPdfState.Success(str + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION, response)));
                    return;
                }
                onFailure(null);
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                Continuation<SuitabilityReportPdfState> continuation = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m22924constructorimpl(SuitabilityReportPdfState.Error.INSTANCE));
            }
        });
        obj = safeContinuation.getOrThrow();
        if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(portfolioSuitabilityReportPdfUseCase$invoke$1);
        }
    }
}
