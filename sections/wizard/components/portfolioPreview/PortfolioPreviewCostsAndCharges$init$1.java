package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCostsAndChargesBinding;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.ActionCardSkeletonKt;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioPreviewCostsAndCharges.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1", f = "PortfolioPreviewCostsAndCharges.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PortfolioPreviewCostsAndCharges$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScreenPortfolioPreviewCostsAndChargesBinding $binding;
    final /* synthetic */ VMPortfolioRecommendationPreview $component;
    final /* synthetic */ LifecycleOwner $viewLifecycleOwner;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewCostsAndCharges$init$1(LifecycleOwner lifecycleOwner, VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewCostsAndChargesBinding screenPortfolioPreviewCostsAndChargesBinding, Continuation<? super PortfolioPreviewCostsAndCharges$init$1> continuation) {
        super(2, continuation);
        this.$viewLifecycleOwner = lifecycleOwner;
        this.$component = vMPortfolioRecommendationPreview;
        this.$binding = screenPortfolioPreviewCostsAndChargesBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioPreviewCostsAndCharges$init$1(this.$viewLifecycleOwner, this.$component, this.$binding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioPreviewCostsAndCharges$init$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortfolioPreviewCostsAndCharges.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1", f = "PortfolioPreviewCostsAndCharges.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScreenPortfolioPreviewCostsAndChargesBinding $binding;
        final /* synthetic */ VMPortfolioRecommendationPreview $component;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewCostsAndChargesBinding screenPortfolioPreviewCostsAndChargesBinding, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$component = vMPortfolioRecommendationPreview;
            this.$binding = screenPortfolioPreviewCostsAndChargesBinding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$component, this.$binding, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PortfolioPreviewCostsAndCharges.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1", f = "PortfolioPreviewCostsAndCharges.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03281 extends SuspendLambda implements Function2<CostsAndChargesUiState, Continuation<? super Unit>, Object> {
            final /* synthetic */ ScreenPortfolioPreviewCostsAndChargesBinding $binding;
            final /* synthetic */ VMPortfolioRecommendationPreview $component;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03281(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, ScreenPortfolioPreviewCostsAndChargesBinding screenPortfolioPreviewCostsAndChargesBinding, Continuation<? super C03281> continuation) {
                super(2, continuation);
                this.$component = vMPortfolioRecommendationPreview;
                this.$binding = screenPortfolioPreviewCostsAndChargesBinding;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03281 c03281 = new C03281(this.$component, this.$binding, continuation);
                c03281.L$0 = obj;
                return c03281;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CostsAndChargesUiState costsAndChargesUiState, Continuation<? super Unit> continuation) {
                return ((C03281) create(costsAndChargesUiState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                final CostsAndChargesUiState costsAndChargesUiState = (CostsAndChargesUiState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (costsAndChargesUiState == null) {
                    this.$component.fetchCostsAndCharges();
                } else if (Intrinsics.areEqual(costsAndChargesUiState, CostsAndChargesUiState.Hidden.INSTANCE)) {
                    LinearLayout root = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    root.setVisibility(8);
                } else if (costsAndChargesUiState instanceof CostsAndChargesUiState.Loading) {
                    LinearLayout root2 = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                    root2.setVisibility(0);
                    this.$binding.costsAndChargesHeader.portfolioPreviewCollapsableHeader.setText(((CostsAndChargesUiState.Loading) costsAndChargesUiState).getHeadingTitle());
                    this.$binding.costsAndChargesContent.setContent(ComposableLambdaKt.composableLambdaInstance(169088492, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit invokeSuspend$lambda$1;
                            invokeSuspend$lambda$1 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$1(CostsAndChargesUiState.this, (Composer) obj2, ((Integer) obj3).intValue());
                            return invokeSuspend$lambda$1;
                        }
                    }));
                } else if (costsAndChargesUiState instanceof CostsAndChargesUiState.Error) {
                    LinearLayout root3 = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                    root3.setVisibility(0);
                    this.$binding.costsAndChargesHeader.portfolioPreviewCollapsableHeader.setText(((CostsAndChargesUiState.Error) costsAndChargesUiState).getHeadingTitle());
                    this.$binding.costsAndChargesContent.setContent(ComposableLambdaKt.composableLambdaInstance(-272394387, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit invokeSuspend$lambda$3;
                            invokeSuspend$lambda$3 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$3(CostsAndChargesUiState.this, (Composer) obj2, ((Integer) obj3).intValue());
                            return invokeSuspend$lambda$3;
                        }
                    }));
                } else {
                    if (!(costsAndChargesUiState instanceof CostsAndChargesUiState.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinearLayout root4 = this.$binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                    root4.setVisibility(0);
                    this.$binding.costsAndChargesHeader.portfolioPreviewCollapsableHeader.setText(((CostsAndChargesUiState.Success) costsAndChargesUiState).getHeadingTitle());
                    ComposeView composeView = this.$binding.costsAndChargesContent;
                    final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.$component;
                    composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-713877266, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            Unit invokeSuspend$lambda$7;
                            invokeSuspend$lambda$7 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$7(VMPortfolioRecommendationPreview.this, costsAndChargesUiState, (Composer) obj2, ((Integer) obj3).intValue());
                            return invokeSuspend$lambda$7;
                        }
                    }));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(final CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C57@2786L562,57@2771L577:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(169088492, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:57)");
                    }
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1094129816, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invokeSuspend$lambda$1$lambda$0;
                            invokeSuspend$lambda$1$lambda$0 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$1$lambda$0(CostsAndChargesUiState.this, (Composer) obj, ((Integer) obj2).intValue());
                            return invokeSuspend$lambda$1$lambda$0;
                        }
                    }, composer, 54), composer, 24576, 15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1$lambda$0(CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C58@2824L490:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1094129816, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:58)");
                    }
                    CostsAndChargesUiState.Loading loading = (CostsAndChargesUiState.Loading) costsAndChargesUiState;
                    ActionCardSkeletonKt.ActionCardSkeleton(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), new ActionCardTitle.Medium(loading.getSkeletonTitle(), false, 2, null), loading.getSkeletonSubtitle(), RoundedCornerShapeKt.getCircleShape(), null, composer, 0, 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3(final CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C74@3762L570,74@3747L585:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-272394387, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:74)");
                    }
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1535612695, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invokeSuspend$lambda$3$lambda$2;
                            invokeSuspend$lambda$3$lambda$2 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$3$lambda$2(CostsAndChargesUiState.this, (Composer) obj, ((Integer) obj2).intValue());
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
            public static final Unit invokeSuspend$lambda$3$lambda$2(CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C75@3800L498:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1535612695, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:75)");
                    }
                    CostsAndChargesUiState.Error error = (CostsAndChargesUiState.Error) costsAndChargesUiState;
                    AlertKt.Alert(null, error.getErrorLabel(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), error.getAlertStyle(), error.getRetryCta(), false, composer, (AlertCta.$stable << 12) | 6, 32);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$7(final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, final CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C92@4760L7,94@4816L897,94@4801L912:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-713877266, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:92)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    final Context context = (Context) consume;
                    MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1977095574, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invokeSuspend$lambda$7$lambda$6;
                            invokeSuspend$lambda$7$lambda$6 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$7$lambda$6(VMPortfolioRecommendationPreview.this, context, costsAndChargesUiState, (Composer) obj, ((Integer) obj2).intValue());
                            return invokeSuspend$lambda$7$lambda$6;
                        }
                    }, composer, 54), composer, 24576, 15);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$7$lambda$6(final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, final Context context, final CostsAndChargesUiState costsAndChargesUiState, Composer composer, int i) {
                ComposerKt.sourceInformation(composer, "C99@5155L237,95@4854L825:PortfolioPreviewCostsAndCharges.kt#j503hs");
                if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1977095574, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges.init.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewCostsAndCharges.kt:95)");
                    }
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -1613290697, "CC(remember):PortfolioPreviewCostsAndCharges.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(vMPortfolioRecommendationPreview) | composer.changedInstance(context) | composer.changedInstance(costsAndChargesUiState);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges$init$1$1$1$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invokeSuspend$lambda$7$lambda$6$lambda$5$lambda$4;
                                invokeSuspend$lambda$7$lambda$6$lambda$5$lambda$4 = PortfolioPreviewCostsAndCharges$init$1.AnonymousClass1.C03281.invokeSuspend$lambda$7$lambda$6$lambda$5$lambda$4(VMPortfolioRecommendationPreview.this, context, costsAndChargesUiState);
                                return invokeSuspend$lambda$7$lambda$6$lambda$5$lambda$4;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CostsAndChargesUiState.Success success = (CostsAndChargesUiState.Success) costsAndChargesUiState;
                    ActionCardKt.ActionCard(m1223paddingVpY3zN4$default, new ActionCardInteraction.Chevron((Function0) rememberedValue), new ActionCardImage.Left(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(success.getIcon())), false, 2, null), new ActionCardTitle.Medium(success.getTitle(), false, 2, null), success.getSubtitle(), null, null, null, null, composer, 0, 480);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$7$lambda$6$lambda$5$lambda$4(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Context context, CostsAndChargesUiState costsAndChargesUiState) {
                vMPortfolioRecommendationPreview.trackCostsAndCharges();
                PortfolioPreviewExAnteBreakdownActivity.INSTANCE.launch(context, ((CostsAndChargesUiState.Success) costsAndChargesUiState).getBreakdown());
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
                if (FlowKt.collectLatest(this.$component.getCostsAndChargesUiDataFlow(), new C03281(this.$component, this.$binding, null), this) == coroutine_suspended) {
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
