package com.moneyfarm.ds.composables;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnimatedNavigationContent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ds.composables.AnimatedNavigationContentKt$AnimatedNavigationContent$1$1", f = "AnimatedNavigationContent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AnimatedNavigationContentKt$AnimatedNavigationContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ T $currentState;
    final /* synthetic */ List<KClass<? extends T>> $fadeStateTypes;
    final /* synthetic */ List<T> $history;
    final /* synthetic */ MutableState<AnimationType> $navigationDirection$delegate;
    final /* synthetic */ MutableState<T> $previousState$delegate;
    final /* synthetic */ List<KClass<? extends T>> $skipBackStackStateTypes;
    final /* synthetic */ MutableState<T> $state$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedNavigationContentKt$AnimatedNavigationContent$1$1(T t, List<T> list, MutableState<T> mutableState, MutableState<T> mutableState2, MutableState<AnimationType> mutableState3, List<? extends KClass<? extends T>> list2, List<? extends KClass<? extends T>> list3, Continuation<? super AnimatedNavigationContentKt$AnimatedNavigationContent$1$1> continuation) {
        super(2, continuation);
        this.$currentState = t;
        this.$history = list;
        this.$previousState$delegate = mutableState;
        this.$state$delegate = mutableState2;
        this.$navigationDirection$delegate = mutableState3;
        this.$fadeStateTypes = list2;
        this.$skipBackStackStateTypes = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimatedNavigationContentKt$AnimatedNavigationContent$1$1(this.$currentState, this.$history, this.$previousState$delegate, this.$state$delegate, this.$navigationDirection$delegate, this.$fadeStateTypes, this.$skipBackStackStateTypes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AnimatedNavigationContentKt$AnimatedNavigationContent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
    
        r4 = com.moneyfarm.ds.composables.AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$4(r3.$previousState$delegate);
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object AnimatedNavigationContent$lambda$4;
        Object AnimatedNavigationContent$lambda$42;
        boolean AnimatedNavigationContent$isInFadeStates;
        AnimationType animationType;
        Object AnimatedNavigationContent$lambda$43;
        boolean AnimatedNavigationContent$isInSkipBackStackStates;
        Object AnimatedNavigationContent$lambda$44;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AnimatedNavigationContent$lambda$4 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$4(this.$previousState$delegate);
            boolean AnimatedNavigationContent$classMatch = AnimatedNavigationContent$lambda$4 != null ? AnimatedNavigationContentKt.AnimatedNavigationContent$classMatch(AnimatedNavigationContent$lambda$4, this.$currentState) : false;
            this.$state$delegate.setValue(this.$currentState);
            AnimatedNavigationContent$lambda$42 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$4(this.$previousState$delegate);
            if (AnimatedNavigationContent$lambda$42 != null) {
                if (!this.$history.contains(this.$currentState)) {
                    MutableState<AnimationType> mutableState = this.$navigationDirection$delegate;
                    if (!AnimatedNavigationContent$classMatch) {
                        AnimatedNavigationContent$isInFadeStates = AnimatedNavigationContentKt.AnimatedNavigationContent$isInFadeStates(this.$fadeStateTypes, this.$currentState);
                        if (!AnimatedNavigationContent$isInFadeStates) {
                            AnimatedNavigationContent$lambda$43 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$4(this.$previousState$delegate);
                            if (!Intrinsics.areEqual(AnimatedNavigationContent$lambda$43, this.$currentState)) {
                                animationType = AnimationType.Forward;
                            }
                        }
                        animationType = AnimationType.Fade;
                    } else {
                        animationType = AnimationType.None;
                    }
                    mutableState.setValue(animationType);
                    AnimatedNavigationContent$isInSkipBackStackStates = AnimatedNavigationContentKt.AnimatedNavigationContent$isInSkipBackStackStates(this.$skipBackStackStateTypes, this.$currentState);
                    if (!AnimatedNavigationContent$isInSkipBackStackStates && !AnimatedNavigationContent$classMatch && AnimatedNavigationContent$lambda$44 != null) {
                        Boxing.boxBoolean(this.$history.add(AnimatedNavigationContent$lambda$44));
                    }
                } else {
                    this.$navigationDirection$delegate.setValue(AnimationType.Backward);
                    this.$history.remove(r4.size() - 1);
                }
            }
            this.$previousState$delegate.setValue(this.$currentState);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
