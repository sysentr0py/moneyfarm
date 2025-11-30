package com.moneyfarm.sections.newproductintro.detail.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.CommonPricing2025StaticFees;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroGia.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$get$1$1", f = "ProductIntroGia.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductIntroGia$get$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Observer<FeesUtils.FeesUI> $feesObserver;
    final /* synthetic */ GetStaticFeesUseCase $getStaticFeesUseCase;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ PlatformEntity $platform;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroGia$get$1$1(PlatformEntity platformEntity, GetStaticFeesUseCase getStaticFeesUseCase, LifecycleOwner lifecycleOwner, Observer<FeesUtils.FeesUI> observer, Continuation<? super ProductIntroGia$get$1$1> continuation) {
        super(2, continuation);
        this.$platform = platformEntity;
        this.$getStaticFeesUseCase = getStaticFeesUseCase;
        this.$lifecycleOwner = lifecycleOwner;
        this.$feesObserver = observer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroGia$get$1$1(this.$platform, this.$getStaticFeesUseCase, this.$lifecycleOwner, this.$feesObserver, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroGia$get$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow bottomSheetData$default = CommonPricing2025StaticFees.getBottomSheetData$default(CommonPricing2025StaticFees.INSTANCE, ProductEntity.GiaDiscretionary, this.$platform, this.$getStaticFeesUseCase, LifecycleOwnerKt.getLifecycleScope(this.$lifecycleOwner), null, 16, null);
            final Observer<FeesUtils.FeesUI> observer = this.$feesObserver;
            this.label = 1;
            if (bottomSheetData$default.collect(new FlowCollector() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$get$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((FeesUtils.FeesUI) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(FeesUtils.FeesUI feesUI, Continuation<? super Unit> continuation) {
                    observer.onChanged(feesUI);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
