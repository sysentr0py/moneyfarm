package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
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
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductPurchaseViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$updateAdvisoryFees$1", f = "ProductPurchaseViewModel.kt", i = {1, 1, 1, 1, 1}, l = {213, 216}, m = "invokeSuspend", n = {"$this$update$iv", "prevValue$iv", g.h, "$i$f$update", "$i$a$-update-ProductPurchaseViewModel$updateAdvisoryFees$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ProductPurchaseViewModel$updateAdvisoryFees$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $debounce;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ProductPurchaseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductPurchaseViewModel$updateAdvisoryFees$1(ProductPurchaseViewModel productPurchaseViewModel, boolean z, Continuation<? super ProductPurchaseViewModel$updateAdvisoryFees$1> continuation) {
        super(2, continuation);
        this.this$0 = productPurchaseViewModel;
        this.$debounce = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductPurchaseViewModel$updateAdvisoryFees$1(this.this$0, this.$debounce, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductPurchaseViewModel$updateAdvisoryFees$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(250, r25) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00c3 -> B:6:0x0035). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        int i;
        ProductPurchaseViewModel productPurchaseViewModel;
        Object value2;
        ProductPurchaseState productPurchaseState;
        Object advisoryFees;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 2;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.mPurchaseStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductPurchaseState.copy$default((ProductPurchaseState) value, null, null, null, null, null, null, 0, null, null, null, false, false, new LiveDataResult.Loading(false, null, 3, null), 4095, null)));
            if (this.$debounce) {
                this.label = 1;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = this.I$4;
                int i5 = this.I$3;
                int i6 = this.I$2;
                int i7 = this.I$0;
                productPurchaseState = (ProductPurchaseState) this.L$4;
                value2 = this.L$2;
                productPurchaseViewModel = (ProductPurchaseViewModel) this.L$1;
                MutableStateFlow mutableStateFlow3 = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
                int i8 = i7;
                MutableStateFlow mutableStateFlow4 = mutableStateFlow3;
                int i9 = i4;
                advisoryFees = obj;
                ProductPurchaseViewModel productPurchaseViewModel2 = productPurchaseViewModel;
                LiveDataResult liveDataResult = (LiveDataResult) advisoryFees;
                mutableStateFlow2 = mutableStateFlow4;
                if (!mutableStateFlow2.compareAndSet(value2, ProductPurchaseState.copy$default(productPurchaseState, null, null, null, null, null, null, i9, null, null, null, i5 == 0, i6 == 0, liveDataResult, 4095, null))) {
                    this.this$0.updateAdvisoryFeesJob = null;
                    return Unit.INSTANCE;
                }
                i = i8;
                productPurchaseViewModel = productPurchaseViewModel2;
                i3 = 2;
                MutableStateFlow mutableStateFlow5 = mutableStateFlow2;
                value2 = mutableStateFlow5.getValue();
                productPurchaseState = (ProductPurchaseState) value2;
                this.L$0 = mutableStateFlow5;
                this.L$1 = productPurchaseViewModel;
                this.L$2 = value2;
                this.L$3 = SpillingKt.nullOutSpilledVariable(productPurchaseState);
                this.L$4 = productPurchaseState;
                this.I$0 = i;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.I$4 = 0;
                this.label = i3;
                advisoryFees = productPurchaseViewModel.getAdvisoryFees(productPurchaseState, this);
                if (advisoryFees != coroutine_suspended) {
                    i5 = 0;
                    i6 = 0;
                    i8 = i;
                    mutableStateFlow4 = mutableStateFlow5;
                    i9 = 0;
                    ProductPurchaseViewModel productPurchaseViewModel22 = productPurchaseViewModel;
                    LiveDataResult liveDataResult2 = (LiveDataResult) advisoryFees;
                    mutableStateFlow2 = mutableStateFlow4;
                    if (!mutableStateFlow2.compareAndSet(value2, ProductPurchaseState.copy$default(productPurchaseState, null, null, null, null, null, null, i9, null, null, null, i5 == 0, i6 == 0, liveDataResult2, 4095, null))) {
                    }
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableStateFlow2 = this.this$0.mPurchaseStateFlow;
        i = 0;
        productPurchaseViewModel = this.this$0;
        MutableStateFlow mutableStateFlow52 = mutableStateFlow2;
        value2 = mutableStateFlow52.getValue();
        productPurchaseState = (ProductPurchaseState) value2;
        this.L$0 = mutableStateFlow52;
        this.L$1 = productPurchaseViewModel;
        this.L$2 = value2;
        this.L$3 = SpillingKt.nullOutSpilledVariable(productPurchaseState);
        this.L$4 = productPurchaseState;
        this.I$0 = i;
        this.I$1 = 0;
        this.I$2 = 0;
        this.I$3 = 0;
        this.I$4 = 0;
        this.label = i3;
        advisoryFees = productPurchaseViewModel.getAdvisoryFees(productPurchaseState, this);
        if (advisoryFees != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
