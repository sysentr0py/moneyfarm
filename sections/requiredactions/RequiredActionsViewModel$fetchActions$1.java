package com.moneyfarm.sections.requiredactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.requiredactions.RequiredActionsUseCase;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.requiredactions.RequiredActionsViewModel;
import java.util.List;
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
/* compiled from: RequiredActionsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.requiredactions.RequiredActionsViewModel$fetchActions$1", f = "RequiredActionsViewModel.kt", i = {2}, l = {36, 38, 40}, m = "invokeSuspend", n = {"requiredActions"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class RequiredActionsViewModel$fetchActions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RequiredActionsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequiredActionsViewModel$fetchActions$1(RequiredActionsViewModel requiredActionsViewModel, Continuation<? super RequiredActionsViewModel$fetchActions$1> continuation) {
        super(2, continuation);
        this.this$0 = requiredActionsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RequiredActionsViewModel$fetchActions$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RequiredActionsViewModel$fetchActions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0092, code lost:
    
        if (r1.emit(r3, r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r9 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003e, code lost:
    
        if (r9.emit(com.moneyfarm.sections.requiredactions.RequiredActionsViewModel.UiState.Loading.INSTANCE, r8) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        RequiredActionsUseCase requiredActionsUseCase;
        LiveEvent<AppRoute.RouteTo> mAppRouterNavigationLiveEvent;
        LiveEvent<MfViewModel.SelectionDetailedBottomSheetUI> mShowBottomSheetWithOptionsLiveEvent;
        LiveEvent<MfViewModel.ActivityEvent> mActivityEventLiveEvent;
        MutableStateFlow mutableStateFlow2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._actionsFlow;
            this.label = 1;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) obj;
            mutableStateFlow2 = this.this$0._actionsFlow;
            Object obj2 = list.isEmpty() ? (RequiredActionsViewModel.UiState) new RequiredActionsViewModel.UiState.Empty(null, 1, null) : (RequiredActionsViewModel.UiState) new RequiredActionsViewModel.UiState.Success(list);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 3;
        }
        requiredActionsUseCase = this.this$0.requiredActionsUseCase;
        mAppRouterNavigationLiveEvent = this.this$0.getMAppRouterNavigationLiveEvent();
        mShowBottomSheetWithOptionsLiveEvent = this.this$0.getMShowBottomSheetWithOptionsLiveEvent();
        mActivityEventLiveEvent = this.this$0.getMActivityEventLiveEvent();
        this.label = 2;
        obj = requiredActionsUseCase.invoke(mAppRouterNavigationLiveEvent, mShowBottomSheetWithOptionsLiveEvent, mActivityEventLiveEvent, this);
    }
}
