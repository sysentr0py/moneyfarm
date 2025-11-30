package com.moneyfarm.sections.thematics.flow;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.thematics.ThematicsRoute;
import com.moneyfarm.sections.thematics.flow.ThematicsAction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsFlowIntentFactory.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.flow.ThematicsFlowIntentFactory$buildConfirmThemesIntent$1", f = "ThematicsFlowIntentFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ThematicsFlowIntentFactory$buildConfirmThemesIntent$1 extends SuspendLambda implements Function2<ThematicState, Continuation<? super ThematicState>, Object> {
    final /* synthetic */ ThematicsAction.ConfirmThemes $action;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ThematicsFlowIntentFactory this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsFlowIntentFactory$buildConfirmThemesIntent$1(ThematicsFlowIntentFactory thematicsFlowIntentFactory, ThematicsAction.ConfirmThemes confirmThemes, Continuation<? super ThematicsFlowIntentFactory$buildConfirmThemesIntent$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsFlowIntentFactory;
        this.$action = confirmThemes;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ThematicsFlowIntentFactory$buildConfirmThemesIntent$1 thematicsFlowIntentFactory$buildConfirmThemesIntent$1 = new ThematicsFlowIntentFactory$buildConfirmThemesIntent$1(this.this$0, this.$action, continuation);
        thematicsFlowIntentFactory$buildConfirmThemesIntent$1.L$0 = obj;
        return thematicsFlowIntentFactory$buildConfirmThemesIntent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ThematicState thematicState, Continuation<? super ThematicState> continuation) {
        return ((ThematicsFlowIntentFactory$buildConfirmThemesIntent$1) create(thematicState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NavigationFlow navigationFlow;
        ThematicState thematicState = (ThematicState) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            navigationFlow = this.this$0.navigationFlow;
            NavigationFlow.goToRoute$default(navigationFlow, new ThematicsRoute.PortfoliosSelector(this.$action.getPortfolioId()), null, 2, null);
            return ThematicState.copy$default(thematicState, this.$action.getThemesList(), null, null, null, null, null, null, null, null, this.$action.getThematicThreshold(), TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
