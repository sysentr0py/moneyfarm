package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigation.NavBackStackEntry;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: Merge.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1", f = "CorporateActionDetailsActivity.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", g.h}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, NavBackStackEntry, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, NavBackStackEntry navBackStackEntry, Continuation<? super Unit> continuation) {
        CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1 corporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1 = new CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1(continuation);
        corporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1.L$0 = flowCollector;
        corporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1.L$1 = navBackStackEntry;
        return corporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            StateFlow<Boolean> showContactUsFlow = CorporateActionDetailsUICommon.INSTANCE.showContactUsFlow((NavBackStackEntry) obj2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, showContactUsFlow, this) == coroutine_suspended) {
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
