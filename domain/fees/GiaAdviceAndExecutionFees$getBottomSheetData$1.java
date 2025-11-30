package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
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
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GiaAdviceAndExecutionFees.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.fees.GiaAdviceAndExecutionFees$getBottomSheetData$1", f = "GiaAdviceAndExecutionFees.kt", i = {0, 1}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE, 49}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes9.dex */
public final class GiaAdviceAndExecutionFees$getBottomSheetData$1 extends SuspendLambda implements Function2<FlowCollector<? super FeesUtils.FeesUI>, Continuation<? super Unit>, Object> {
    final /* synthetic */ GetStaticFeesUseCase $getStaticFeesUseCase;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiaAdviceAndExecutionFees$getBottomSheetData$1(GetStaticFeesUseCase getStaticFeesUseCase, Continuation<? super GiaAdviceAndExecutionFees$getBottomSheetData$1> continuation) {
        super(2, continuation);
        this.$getStaticFeesUseCase = getStaticFeesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GiaAdviceAndExecutionFees$getBottomSheetData$1 giaAdviceAndExecutionFees$getBottomSheetData$1 = new GiaAdviceAndExecutionFees$getBottomSheetData$1(this.$getStaticFeesUseCase, continuation);
        giaAdviceAndExecutionFees$getBottomSheetData$1.L$0 = obj;
        return giaAdviceAndExecutionFees$getBottomSheetData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeesUtils.FeesUI> flowCollector, Continuation<? super Unit> continuation) {
        return ((GiaAdviceAndExecutionFees$getBottomSheetData$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r6.$getStaticFeesUseCase.getState().collect(new com.moneyfarm.domain.fees.GiaAdviceAndExecutionFees$getBottomSheetData$1.AnonymousClass1<>(), r6) == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r6.$getStaticFeesUseCase.invoke(com.moneyfarm.domain.entities.PlatformEntity.IT, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = flowCollector;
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
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
        this.label = 2;
    }
}
