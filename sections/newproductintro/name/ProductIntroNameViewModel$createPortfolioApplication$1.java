package com.moneyfarm.sections.newproductintro.name;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroNameViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.name.ProductIntroNameViewModel$createPortfolioApplication$1", f = "ProductIntroNameViewModel.kt", i = {}, l = {b.o}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductIntroNameViewModel$createPortfolioApplication$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProductIntroNameViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroNameViewModel$createPortfolioApplication$1(ProductIntroNameViewModel productIntroNameViewModel, Continuation<? super ProductIntroNameViewModel$createPortfolioApplication$1> continuation) {
        super(2, continuation);
        this.this$0 = productIntroNameViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroNameViewModel$createPortfolioApplication$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroNameViewModel$createPortfolioApplication$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductIntroType productIntroType;
        Boolean bool;
        Boolean bool2;
        String str;
        Boolean bool3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            productIntroType = this.this$0.productIntroType;
            String obj2 = StringsKt.trim((CharSequence) this.this$0.getProductNameFlow().getValue().getName()).toString();
            bool = this.this$0.isTransfer;
            bool2 = this.this$0.isFindCheckTransfer;
            str = this.this$0.instrumentId;
            PortfolioApplicationEntity.TargetType targetType = PortfolioApplicationEntity.TargetType.Instrument;
            bool3 = this.this$0.isRecurring;
            PortfolioApplicationEntity.OrderType orderType = bool3 != null ? bool3.booleanValue() ? PortfolioApplicationEntity.OrderType.Recurring : PortfolioApplicationEntity.OrderType.OneOff : null;
            this.label = 1;
            if (AbsProductIntroViewModel.createPortfolioApplication$default(this.this$0, productIntroType, obj2, bool, bool2, str, false, orderType, targetType, this, 32, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
