package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.widget.LinearLayout;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCollapsableHeaderBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSupportBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewSupport.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1", f = "PortfolioPreviewSupport.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PortfolioPreviewSupport$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScreenPortfolioPreviewSupportBinding $binding;
    final /* synthetic */ VMPortfolioRecommendationPreview $component;
    final /* synthetic */ LifecycleOwner $viewLifecycleOwner;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewSupport$init$1(LifecycleOwner lifecycleOwner, VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewSupportBinding screenPortfolioPreviewSupportBinding, Continuation<? super PortfolioPreviewSupport$init$1> continuation) {
        super(2, continuation);
        this.$viewLifecycleOwner = lifecycleOwner;
        this.$component = vMPortfolioRecommendationPreview;
        this.$binding = screenPortfolioPreviewSupportBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioPreviewSupport$init$1(this.$viewLifecycleOwner, this.$component, this.$binding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioPreviewSupport$init$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioPreviewSupport.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1", f = "PortfolioPreviewSupport.kt", i = {0}, l = {26}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"})
    /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScreenPortfolioPreviewSupportBinding $binding;
        final /* synthetic */ VMPortfolioRecommendationPreview $component;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewSupportBinding screenPortfolioPreviewSupportBinding, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$component = vMPortfolioRecommendationPreview;
            this.$binding = screenPortfolioPreviewSupportBinding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$component, this.$binding, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PortfolioPreviewSupport.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1$1", f = "PortfolioPreviewSupport.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03301 extends SuspendLambda implements Function2<ActionCardRow, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$repeatOnLifecycle;
            final /* synthetic */ ScreenPortfolioPreviewSupportBinding $binding;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03301(CoroutineScope coroutineScope, ScreenPortfolioPreviewSupportBinding screenPortfolioPreviewSupportBinding, Continuation<? super C03301> continuation) {
                super(2, continuation);
                this.$$this$repeatOnLifecycle = coroutineScope;
                this.$binding = screenPortfolioPreviewSupportBinding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03301 c03301 = new C03301(this.$$this$repeatOnLifecycle, this.$binding, continuation);
                c03301.L$0 = obj;
                return c03301;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ActionCardRow actionCardRow, Continuation<? super Unit> continuation) {
                return ((C03301) create(actionCardRow, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final ActionCardRow actionCardRow = (ActionCardRow) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (actionCardRow == null) {
                    LinearLayout root = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    root.setVisibility(8);
                    return Unit.INSTANCE;
                }
                LinearLayout root2 = this.$binding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                root2.setVisibility(0);
                ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = this.$binding.supportHeader;
                screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17929getWizardComponentPortfolioPreviewSupportTitleJxLJQgU(), new MfSParam[0]));
                LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
                Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
                portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
                this.$binding.supportContainer.setContent(ComposableLambdaKt.composableLambdaInstance(-2130486662, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit invokeSuspend$lambda$4;
                        invokeSuspend$lambda$4 = PortfolioPreviewSupport$init$1.AnonymousClass1.C03301.invokeSuspend$lambda$4(ActionCardRow.this, (Composer) obj2, ((Integer) obj3).intValue());
                        return invokeSuspend$lambda$4;
                    }
                }));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$4(final ActionCardRow actionCardRow, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C37@1768L625,37@1753L640:PortfolioPreviewSupport.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2130486662, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport.init.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewSupport.kt:37)");
                    }
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1992708222, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport$init$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invokeSuspend$lambda$4$lambda$3;
                            invokeSuspend$lambda$4$lambda$3 = PortfolioPreviewSupport$init$1.AnonymousClass1.C03301.invokeSuspend$lambda$4$lambda$3(ActionCardRow.this, (Composer) obj, ((Integer) obj2).intValue());
                            return invokeSuspend$lambda$4$lambda$3;
                        }
                    }, composer, 54), composer, 24576, 15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$4$lambda$3(ActionCardRow actionCardRow, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C*39@1844L493:PortfolioPreviewSupport.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1992708222, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport.init.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewSupport.kt:38)");
                    }
                    ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), actionCardRow.getInteraction(), actionCardRow.getImage(), actionCardRow.getTitle(), actionCardRow.getBody(), actionCardRow.getTags(), actionCardRow.getListItems(), actionCardRow.getCaption(), null, composer, 6, 256);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (FlowKt.collectLatest(this.$component.getSupportStateFlow(), new C03301(coroutineScope, this.$binding, null), this) == coroutine_suspended) {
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
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.$viewLifecycleOwner, Lifecycle.State.STARTED, new AnonymousClass1(this.$component, this.$binding, null), this) == coroutine_suspended) {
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
