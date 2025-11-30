package com.moneyfarm.sections.thematics.fragments.investAmount;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ThematicAmountFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$3", f = "ThematicAmountFragment.kt", i = {}, l = {b.o}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicAmountFragment$onViewCreated$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicAmountFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicAmountFragment$onViewCreated$3(ThematicAmountFragment thematicAmountFragment, Continuation<? super ThematicAmountFragment$onViewCreated$3> continuation) {
        super(2, continuation);
        this.this$0 = thematicAmountFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicAmountFragment$onViewCreated$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicAmountFragment$onViewCreated$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicAmountFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$3$1", f = "ThematicAmountFragment.kt", i = {}, l = {b.p}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$3$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicAmountFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicAmountFragment thematicAmountFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicAmountFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThematicAmountViewModel mViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mViewModel = this.this$0.getMViewModel();
                StateFlow<ThematicAmountViewModel.UIState> amountFlow = mViewModel.getAmountFlow();
                final ThematicAmountFragment thematicAmountFragment = this.this$0;
                this.label = 1;
                if (amountFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment.onViewCreated.3.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ThematicAmountViewModel.UIState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ThematicAmountViewModel.UIState uIState, Continuation<? super Unit> continuation) {
                        ThematicAmountFragment.this.setAlertText(uIState, uIState.getAmountToAdd());
                        if (uIState instanceof ThematicAmountViewModel.UIState.MarketValueOverThreshold) {
                            ThematicAmountFragment.this.setAmountHint(null);
                            ThematicAmountFragment.this.setButtonEnabled(true);
                            ThematicAmountFragment.this.setInputError(false);
                        } else if (uIState instanceof ThematicAmountViewModel.UIState.MarketValueUnderThreshold.Default) {
                            ThematicAmountFragment.this.setAmountHint(Boxing.boxDouble(uIState.getAmountToAdd()));
                            ThematicAmountFragment.this.setButtonEnabled(false);
                            ThematicAmountFragment.this.setInputError(false);
                        } else if (uIState instanceof ThematicAmountViewModel.UIState.MarketValueUnderThreshold.Ok) {
                            ThematicAmountFragment.this.setAmountHint(Boxing.boxDouble(uIState.getAmountToAdd()));
                            ThematicAmountFragment.this.setButtonEnabled(true);
                            ThematicAmountFragment.this.setInputError(false);
                        } else if (uIState instanceof ThematicAmountViewModel.UIState.MarketValueUnderThreshold.Error) {
                            ThematicAmountFragment.this.setAmountHint(Boxing.boxDouble(uIState.getAmountToAdd()));
                            ThematicAmountFragment.this.setButtonEnabled(false);
                            ThematicAmountFragment.this.setInputError(true);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.RESUMED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
