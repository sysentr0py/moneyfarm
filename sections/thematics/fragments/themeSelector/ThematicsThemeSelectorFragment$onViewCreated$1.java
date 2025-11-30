package com.moneyfarm.sections.thematics.fragments.themeSelector;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.models.UIThemeDetailed;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.StickyCTAs;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: ThematicsThemeSelectorFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$onViewCreated$1", f = "ThematicsThemeSelectorFragment.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicsThemeSelectorFragment$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicsThemeSelectorFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsThemeSelectorFragment$onViewCreated$1(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, Continuation<? super ThematicsThemeSelectorFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = thematicsThemeSelectorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsThemeSelectorFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsThemeSelectorFragment$onViewCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicsThemeSelectorFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$onViewCreated$1$1", f = "ThematicsThemeSelectorFragment.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$onViewCreated$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicsThemeSelectorFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicsThemeSelectorFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ThematicsThemeSelectorFragment.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/thematics/models/UIThemeDetailed;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$onViewCreated$1$1$1", f = "ThematicsThemeSelectorFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.thematics.fragments.themeSelector.ThematicsThemeSelectorFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03231 extends SuspendLambda implements Function2<LiveDataResult<List<? extends UIThemeDetailed>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ThematicsThemeSelectorFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03231(ThematicsThemeSelectorFragment thematicsThemeSelectorFragment, Continuation<? super C03231> continuation) {
                super(2, continuation);
                this.this$0 = thematicsThemeSelectorFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03231 c03231 = new C03231(this.this$0, continuation);
                c03231.L$0 = obj;
                return c03231;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(LiveDataResult<List<UIThemeDetailed>> liveDataResult, Continuation<? super Unit> continuation) {
                return ((C03231) create(liveDataResult, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(LiveDataResult<List<? extends UIThemeDetailed>> liveDataResult, Continuation<? super Unit> continuation) {
                return invoke2((LiveDataResult<List<UIThemeDetailed>>) liveDataResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ThemeSelectorAdapter themeSelectorAdapter;
                ThemeSelectorViewModel mViewModel;
                LiveDataResult liveDataResult = (LiveDataResult) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setToolbarTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17435getThematicsPageSelectThemesTitleJxLJQgU(), new MfSParam[0]));
                    FullScreenErrorState errorState = this.this$0.getBinding().errorState;
                    Intrinsics.checkNotNullExpressionValue(errorState, "errorState");
                    boolean z = liveDataResult instanceof LiveDataResult.ErrorException;
                    errorState.setVisibility(z || (liveDataResult instanceof LiveDataResult.Failure) ? 0 : 8);
                    if (liveDataResult instanceof LiveDataResult.Success) {
                        this.this$0.showLoading(false);
                        FullScreenErrorState errorState2 = this.this$0.getBinding().errorState;
                        Intrinsics.checkNotNullExpressionValue(errorState2, "errorState");
                        errorState2.setVisibility(8);
                        StickyCTAs stickyCTAs = this.this$0.getBinding().stickyCTAs;
                        Intrinsics.checkNotNullExpressionValue(stickyCTAs, "stickyCTAs");
                        stickyCTAs.setVisibility(0);
                        ConstraintLayout constraintLayout = this.this$0.getBinding().constraintLayout;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout, "constraintLayout");
                        constraintLayout.setVisibility(0);
                        themeSelectorAdapter = this.this$0.themeSelectorAdapter;
                        themeSelectorAdapter.updateThemes((List) ((LiveDataResult.Success) liveDataResult).getData());
                        StickyCTAs stickyCTAs2 = this.this$0.getBinding().stickyCTAs;
                        mViewModel = this.this$0.getMViewModel();
                        stickyCTAs2.enableComponent(mViewModel.isAnyThemeSelected());
                    } else if (z || (liveDataResult instanceof LiveDataResult.Failure)) {
                        this.this$0.showLoading(false);
                        FullScreenErrorState errorState3 = this.this$0.getBinding().errorState;
                        Intrinsics.checkNotNullExpressionValue(errorState3, "errorState");
                        errorState3.setVisibility(0);
                        StickyCTAs stickyCTAs3 = this.this$0.getBinding().stickyCTAs;
                        Intrinsics.checkNotNullExpressionValue(stickyCTAs3, "stickyCTAs");
                        stickyCTAs3.setVisibility(8);
                        ConstraintLayout constraintLayout2 = this.this$0.getBinding().constraintLayout;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "constraintLayout");
                        constraintLayout2.setVisibility(8);
                    } else if (liveDataResult instanceof LiveDataResult.Loading) {
                        this.this$0.showLoading(((LiveDataResult.Loading) liveDataResult).getLoading());
                        FullScreenErrorState errorState4 = this.this$0.getBinding().errorState;
                        Intrinsics.checkNotNullExpressionValue(errorState4, "errorState");
                        errorState4.setVisibility(8);
                        StickyCTAs stickyCTAs4 = this.this$0.getBinding().stickyCTAs;
                        Intrinsics.checkNotNullExpressionValue(stickyCTAs4, "stickyCTAs");
                        stickyCTAs4.setVisibility(8);
                        ConstraintLayout constraintLayout3 = this.this$0.getBinding().constraintLayout;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "constraintLayout");
                        constraintLayout3.setVisibility(0);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThemeSelectorViewModel mViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mViewModel = this.this$0.getMViewModel();
                this.label = 1;
                if (FlowKt.collectLatest(mViewModel.getThemesFlow(), new C03231(this.this$0, null), this) == coroutine_suspended) {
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
