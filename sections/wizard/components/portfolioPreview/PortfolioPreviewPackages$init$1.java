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
import com.moneyfarm.databinding.ScreenPortfolioPreviewPackagesBinding;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1;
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
/* compiled from: PortfolioPreviewPackages.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1", f = "PortfolioPreviewPackages.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PortfolioPreviewPackages$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScreenPortfolioPreviewPackagesBinding $binding;
    final /* synthetic */ VMPortfolioRecommendationPreview $component;
    final /* synthetic */ LifecycleOwner $viewLifecycleOwner;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewPackages$init$1(LifecycleOwner lifecycleOwner, VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewPackagesBinding screenPortfolioPreviewPackagesBinding, Continuation<? super PortfolioPreviewPackages$init$1> continuation) {
        super(2, continuation);
        this.$viewLifecycleOwner = lifecycleOwner;
        this.$component = vMPortfolioRecommendationPreview;
        this.$binding = screenPortfolioPreviewPackagesBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioPreviewPackages$init$1(this.$viewLifecycleOwner, this.$component, this.$binding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioPreviewPackages$init$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioPreviewPackages.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1", f = "PortfolioPreviewPackages.kt", i = {0}, l = {28}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"})
    /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScreenPortfolioPreviewPackagesBinding $binding;
        final /* synthetic */ VMPortfolioRecommendationPreview $component;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewPackagesBinding screenPortfolioPreviewPackagesBinding, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$component = vMPortfolioRecommendationPreview;
            this.$binding = screenPortfolioPreviewPackagesBinding;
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
        /* compiled from: PortfolioPreviewPackages.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview$PackagesUiState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1$1", f = "PortfolioPreviewPackages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03291 extends SuspendLambda implements Function2<VMPortfolioRecommendationPreview.PackagesUiState, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$repeatOnLifecycle;
            final /* synthetic */ ScreenPortfolioPreviewPackagesBinding $binding;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03291(CoroutineScope coroutineScope, ScreenPortfolioPreviewPackagesBinding screenPortfolioPreviewPackagesBinding, Continuation<? super C03291> continuation) {
                super(2, continuation);
                this.$$this$repeatOnLifecycle = coroutineScope;
                this.$binding = screenPortfolioPreviewPackagesBinding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03291 c03291 = new C03291(this.$$this$repeatOnLifecycle, this.$binding, continuation);
                c03291.L$0 = obj;
                return c03291;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VMPortfolioRecommendationPreview.PackagesUiState packagesUiState, Continuation<? super Unit> continuation) {
                return ((C03291) create(packagesUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final VMPortfolioRecommendationPreview.PackagesUiState packagesUiState = (VMPortfolioRecommendationPreview.PackagesUiState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (packagesUiState == null) {
                    LinearLayout root = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    root.setVisibility(8);
                    return Unit.INSTANCE;
                }
                LinearLayout root2 = this.$binding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                root2.setVisibility(0);
                this.$binding.packagesHeader.portfolioPreviewCollapsableHeader.setText(packagesUiState.getSectionTitle());
                this.$binding.packagesContainer.setContent(ComposableLambdaKt.composableLambdaInstance(-578698242, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit invokeSuspend$lambda$3;
                        invokeSuspend$lambda$3 = PortfolioPreviewPackages$init$1.AnonymousClass1.C03291.invokeSuspend$lambda$3(VMPortfolioRecommendationPreview.PackagesUiState.this, (Composer) obj2, ((Integer) obj3).intValue());
                        return invokeSuspend$lambda$3;
                    }
                }));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3(final VMPortfolioRecommendationPreview.PackagesUiState packagesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C36@1756L630,36@1741L645:PortfolioPreviewPackages.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-578698242, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages.init.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewPackages.kt:36)");
                    }
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-266118, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages$init$1$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invokeSuspend$lambda$3$lambda$2;
                            invokeSuspend$lambda$3$lambda$2 = PortfolioPreviewPackages$init$1.AnonymousClass1.C03291.invokeSuspend$lambda$3$lambda$2(VMPortfolioRecommendationPreview.PackagesUiState.this, (Composer) obj, ((Integer) obj2).intValue());
                            return invokeSuspend$lambda$3$lambda$2;
                        }
                    }, composer, 54), composer, 24576, 15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3$lambda$2(VMPortfolioRecommendationPreview.PackagesUiState packagesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C*38@1832L498:PortfolioPreviewPackages.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-266118, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages.init.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewPackages.kt:37)");
                    }
                    ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardInteraction.Chevron(packagesUiState.getOnClick()), new ActionCardImage.Left(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(packagesUiState.getIconRes())), false, 2, null), new ActionCardTitle.Medium(packagesUiState.getTitle(), false, 2, null), packagesUiState.getSubtitle(), null, null, null, null, composer, 6, 480);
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
                if (FlowKt.collectLatest(this.$component.getPackagesUiStateFlow(), new C03291(coroutineScope, this.$binding, null), this) == coroutine_suspended) {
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
