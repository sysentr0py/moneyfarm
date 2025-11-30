package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import net.zetetic.database.DatabaseUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommonPricing2025StaticFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.fees.CommonPricing2025StaticFees$getBottomSheetData$1$1", f = "CommonPricing2025StaticFees.kt", i = {}, l = {98, DatabaseUtils.STATEMENT_OTHER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CommonPricing2025StaticFees$getBottomSheetData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GetStaticFeesUseCase $getStaticFeesUseCase;
    final /* synthetic */ boolean $isSippV2;
    final /* synthetic */ PlatformEntity $platform;
    final /* synthetic */ ProductEntity $product;
    final /* synthetic */ MutableStateFlow<FeesUtils.FeesUI> $this_apply;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonPricing2025StaticFees$getBottomSheetData$1$1(GetStaticFeesUseCase getStaticFeesUseCase, PlatformEntity platformEntity, MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow, boolean z, ProductEntity productEntity, Continuation<? super CommonPricing2025StaticFees$getBottomSheetData$1$1> continuation) {
        super(2, continuation);
        this.$getStaticFeesUseCase = getStaticFeesUseCase;
        this.$platform = platformEntity;
        this.$this_apply = mutableStateFlow;
        this.$isSippV2 = z;
        this.$product = productEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonPricing2025StaticFees$getBottomSheetData$1$1(this.$getStaticFeesUseCase, this.$platform, this.$this_apply, this.$isSippV2, this.$product, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommonPricing2025StaticFees$getBottomSheetData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r7.collect(new com.moneyfarm.domain.fees.CommonPricing2025StaticFees$getBottomSheetData$1$1.AnonymousClass1<>(), r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r6.$getStaticFeesUseCase.invoke(r6.$platform, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
        }
        StateFlow<GetStaticFeesUseCase.State> state = this.$getStaticFeesUseCase.getState();
        final MutableStateFlow<FeesUtils.FeesUI> mutableStateFlow = this.$this_apply;
        final boolean z = this.$isSippV2;
        final ProductEntity productEntity = this.$product;
        this.label = 2;
    }
}
