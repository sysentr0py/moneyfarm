package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.constraintlayout.widget.ConstraintLayout;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SippV2IntroViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$onIntent$7", f = "SippV2IntroViewModel.kt", i = {0, 0, 0}, l = {145}, m = "invokeSuspend", n = {"$this$launch", "collector", "$i$a$-let-SippV2IntroViewModel$onIntent$7$1"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class SippV2IntroViewModel$onIntent$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SippV2IntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippV2IntroViewModel$onIntent$7(SippV2IntroViewModel sippV2IntroViewModel, Continuation<? super SippV2IntroViewModel$onIntent$7> continuation) {
        super(2, continuation);
        this.this$0 = sippV2IntroViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SippV2IntroViewModel$onIntent$7 sippV2IntroViewModel$onIntent$7 = new SippV2IntroViewModel$onIntent$7(this.this$0, continuation);
        sippV2IntroViewModel$onIntent$7.L$0 = obj;
        return sippV2IntroViewModel$onIntent$7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippV2IntroViewModel$onIntent$7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetStaticFeesUseCase getStaticFeesUseCase;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector<FeesUtils.FeesUI> feesCollector = this.this$0.getFeesCollector();
            if (feesCollector != null) {
                SippV2IntroViewModel sippV2IntroViewModel = this.this$0;
                CommonPricing2025StaticFees commonPricing2025StaticFees = CommonPricing2025StaticFees.INSTANCE;
                ProductEntity productEntity = ProductEntity.SIPPDiscretionaryV2;
                PlatformEntity platformEntity = PlatformEntity.GB;
                getStaticFeesUseCase = sippV2IntroViewModel.getStaticFeesUseCase;
                StateFlow<FeesUtils.FeesUI> bottomSheetData = commonPricing2025StaticFees.getBottomSheetData(productEntity, platformEntity, getStaticFeesUseCase, coroutineScope, ProductEntity.SIPPDiscretionaryV2.getKey());
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(feesCollector);
                this.I$0 = 0;
                this.label = 1;
                if (bottomSheetData.collect(feesCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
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
