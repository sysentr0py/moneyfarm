package com.moneyfarm.domain.fees;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.fees.FeesUtils;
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

/* compiled from: GiaXoFees.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.fees.GiaXoFees$getBottomSheetData$1", f = "GiaXoFees.kt", i = {0}, l = {77}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class GiaXoFees$getBottomSheetData$1 extends SuspendLambda implements Function2<FlowCollector<? super FeesUtils.FeesUI.Success>, Continuation<? super Unit>, Object> {
    final /* synthetic */ PlatformEntity $platform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiaXoFees$getBottomSheetData$1(PlatformEntity platformEntity, Continuation<? super GiaXoFees$getBottomSheetData$1> continuation) {
        super(2, continuation);
        this.$platform = platformEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GiaXoFees$getBottomSheetData$1 giaXoFees$getBottomSheetData$1 = new GiaXoFees$getBottomSheetData$1(this.$platform, continuation);
        giaXoFees$getBottomSheetData$1.L$0 = obj;
        return giaXoFees$getBottomSheetData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeesUtils.FeesUI.Success> flowCollector, Continuation<? super Unit> continuation) {
        return ((GiaXoFees$getBottomSheetData$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flowCollector.emit(new FeesUtils.FeesUI.Success(GiaXoFees.INSTANCE.getBottomSheetDataSync(this.$platform)), this) == coroutine_suspended) {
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
