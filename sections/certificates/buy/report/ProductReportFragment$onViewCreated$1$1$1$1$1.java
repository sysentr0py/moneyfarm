package com.moneyfarm.sections.certificates.buy.report;

import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.buy.report.models.ProductReportState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductReportFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$onViewCreated$1$1$1$1$1", f = "ProductReportFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductReportFragment$onViewCreated$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ProductReportState> $state$delegate;
    int label;
    final /* synthetic */ ProductReportFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductReportFragment$onViewCreated$1$1$1$1$1(ProductReportFragment productReportFragment, State<ProductReportState> state, Continuation<? super ProductReportFragment$onViewCreated$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = productReportFragment;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductReportFragment$onViewCreated$1$1$1$1$1(this.this$0, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductReportFragment$onViewCreated$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductReportState onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2;
        ProductReportViewModel productReportViewModel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2 = ProductReportFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(this.$state$delegate);
            if (Intrinsics.areEqual(onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2.getPdfState(), ProductReportState.PdfState.None.INSTANCE)) {
                productReportViewModel = this.this$0.getProductReportViewModel();
                productReportViewModel.generatePdf();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
