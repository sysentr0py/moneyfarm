package com.moneyfarm.sections.certificates.buy.report;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.repository.ReportRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.report.models.ProductReportState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductReportViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel$onClickConfirm$2", f = "ProductReportViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductReportViewModel$onClickConfirm$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $docId;
    int label;
    final /* synthetic */ ProductReportViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReportViewModel$onClickConfirm$2(ProductReportViewModel productReportViewModel, String str, Continuation<? super ProductReportViewModel$onClickConfirm$2> continuation) {
        super(2, continuation);
        this.this$0 = productReportViewModel;
        this.$docId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductReportViewModel$onClickConfirm$2(this.this$0, this.$docId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductReportViewModel$onClickConfirm$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ReportRepository reportRepository;
        MutableStateFlow mutableStateFlow;
        Object value;
        NavigationFlow navigationFlow;
        ProductReportState state;
        ProductReportState state2;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            reportRepository = this.this$0.reportRepository;
            this.label = 1;
            obj = reportRepository.acceptExAnteReport(this.$docId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mutableStateFlow2 = this.this$0._productReportStateFlow;
            final ProductReportViewModel productReportViewModel = this.this$0;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, ProductReportState.copy$default((ProductReportState) value2, null, null, new ProductReportState.PdfState.Failed(new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel$onClickConfirm$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$1$lambda$0;
                    invokeSuspend$lambda$1$lambda$0 = ProductReportViewModel$onClickConfirm$2.invokeSuspend$lambda$1$lambda$0(ProductReportViewModel.this);
                    return invokeSuspend$lambda$1$lambda$0;
                }
            }), null, null, false, 59, null)));
        } else if (either instanceof Either.Right) {
            mutableStateFlow = this.this$0._productReportStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductReportState.copy$default((ProductReportState) value, null, null, ProductReportState.PdfState.Ready.INSTANCE, null, null, false, 59, null)));
            navigationFlow = this.this$0.navigationFlow;
            state = this.this$0.getState();
            String orderId = state.getOrderId();
            state2 = this.this$0.getState();
            NavigationFlow.goToRoute$default(navigationFlow, new GsRoute.ProductOrderExecution(state2.getInstrumentDetail(), orderId, GsRoute.ProductOrderExecution.Side.BUY), null, 2, null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(ProductReportViewModel productReportViewModel) {
        productReportViewModel.onClickConfirm();
        return Unit.INSTANCE;
    }
}
