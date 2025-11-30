package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: ThematicsFlowIntentFactory.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.flow.ThematicsFlowIntentFactory$buildOverrideStateIntent$1", f = "ThematicsFlowIntentFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicsFlowIntentFactory$buildOverrideStateIntent$1 extends SuspendLambda implements Function2<ThematicState, Continuation<? super ThematicState>, Object> {
    final /* synthetic */ ThematicsAction.OverrideState $action;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsFlowIntentFactory$buildOverrideStateIntent$1(ThematicsAction.OverrideState overrideState, Continuation<? super ThematicsFlowIntentFactory$buildOverrideStateIntent$1> continuation) {
        super(2, continuation);
        this.$action = overrideState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsFlowIntentFactory$buildOverrideStateIntent$1(this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ThematicState thematicState, Continuation<? super ThematicState> continuation) {
        return ((ThematicsFlowIntentFactory$buildOverrideStateIntent$1) create(thematicState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$action.getThematicState();
    }
}
