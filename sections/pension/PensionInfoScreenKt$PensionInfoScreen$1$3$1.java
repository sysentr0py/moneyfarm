package com.moneyfarm.sections.pension;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.pension.PensionInfoEvent;
import com.moneyfarm.sections.pension.PensionInfoScreenKt$PensionInfoScreen$1$3$1;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInfoScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.PensionInfoScreenKt$PensionInfoScreen$1$3$1", f = "PensionInfoScreen.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PensionInfoScreenKt$PensionInfoScreen$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentActivity $activity;
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Function1<String, Unit> $hideBottomSheet;
    final /* synthetic */ Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> $showBottomSheet;
    final /* synthetic */ SmithersContext $sm;
    final /* synthetic */ PensionViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PensionInfoScreenKt$PensionInfoScreen$1$3$1(PensionViewModel pensionViewModel, Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> function2, ComponentActivity componentActivity, AppRouter appRouter, SmithersContext smithersContext, Function1<? super String, Unit> function1, Continuation<? super PensionInfoScreenKt$PensionInfoScreen$1$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = pensionViewModel;
        this.$showBottomSheet = function2;
        this.$activity = componentActivity;
        this.$appRouter = appRouter;
        this.$sm = smithersContext;
        this.$hideBottomSheet = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInfoScreenKt$PensionInfoScreen$1$3$1(this.$viewModel, this.$showBottomSheet, this.$activity, this.$appRouter, this.$sm, this.$hideBottomSheet, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInfoScreenKt$PensionInfoScreen$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PensionInfoScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.pension.PensionInfoScreenKt$PensionInfoScreen$1$3$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ ComponentActivity $activity;
        final /* synthetic */ AppRouter $appRouter;
        final /* synthetic */ Function1<String, Unit> $hideBottomSheet;
        final /* synthetic */ Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> $showBottomSheet;
        final /* synthetic */ SmithersContext $sm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> function2, ComponentActivity componentActivity, AppRouter appRouter, SmithersContext smithersContext, Function1<? super String, Unit> function1) {
            this.$showBottomSheet = function2;
            this.$activity = componentActivity;
            this.$appRouter = appRouter;
            this.$sm = smithersContext;
            this.$hideBottomSheet = function1;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((PensionInfoEvent) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(PensionInfoEvent pensionInfoEvent, Continuation<? super Unit> continuation) {
            if (Intrinsics.areEqual(pensionInfoEvent, PensionInfoEvent.GoToFCTWeb.INSTANCE)) {
                Function2<String, Function2<? super Composer, ? super Integer, Unit>, Unit> function2 = this.$showBottomSheet;
                final ComponentActivity componentActivity = this.$activity;
                final SmithersContext smithersContext = this.$sm;
                final Function1<String, Unit> function1 = this.$hideBottomSheet;
                function2.invoke("WebRedirect", ComposableLambdaKt.composableLambdaInstance(-1740534872, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$PensionInfoScreen$1$3$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit emit$lambda$2;
                        emit$lambda$2 = PensionInfoScreenKt$PensionInfoScreen$1$3$1.AnonymousClass1.emit$lambda$2(ComponentActivity.this, smithersContext, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return emit$lambda$2;
                    }
                }));
            } else if (Intrinsics.areEqual(pensionInfoEvent, PensionInfoEvent.GoToFCTJourney.INSTANCE)) {
                this.$activity.startActivity(new Intent(this.$activity, (Class<?>) AddPensionActivity.class));
                this.$activity.finish();
            } else if (pensionInfoEvent instanceof PensionInfoEvent.GoToSiPPIntro) {
                if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                    PensionInfoEvent.GoToSiPPIntro goToSiPPIntro = (PensionInfoEvent.GoToSiPPIntro) pensionInfoEvent;
                    if (goToSiPPIntro.getApplicationId() != null) {
                        AppRouter.navigateTo$default(this.$appRouter, this.$activity, new AppRoute.RouteToCreateSipp("?applicationId=" + goToSiPPIntro.getApplicationId()), false, 4, null);
                        this.$activity.finish();
                    } else {
                        AppRouter.navigateTo$default(this.$appRouter, this.$activity, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPPv2, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null), false, 4, null);
                        this.$activity.finish();
                    }
                } else {
                    PensionInfoEvent.GoToSiPPIntro goToSiPPIntro2 = (PensionInfoEvent.GoToSiPPIntro) pensionInfoEvent;
                    if (goToSiPPIntro2.getApplicationId() != null) {
                        AppRouter.navigateTo$default(this.$appRouter, this.$activity, new AppRoute.RouteToOnBoardingCallback("?applicationId=" + goToSiPPIntro2.getApplicationId()), false, 4, null);
                        this.$activity.finish();
                    } else {
                        AppRouter.navigateTo$default(this.$appRouter, this.$activity, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer, null, null, 12, null), false, 4, null);
                        this.$activity.finish();
                    }
                }
            } else {
                if (!Intrinsics.areEqual(pensionInfoEvent, PensionInfoEvent.GoToTransferOnly.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                AppRouter.navigateTo$default(this.$appRouter, this.$activity, new AppRoute.RouteToTransferOnly(), false, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit emit$lambda$2(final ComponentActivity componentActivity, final SmithersContext smithersContext, final Function1 function1, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C167@7837L269,167@7808L298:PensionInfoScreen.kt#dl26el");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1740534872, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PensionInfoScreen.kt:167)");
                }
                ComposerKt.sourceInformationMarkerStart(composer, -1911731691, "CC(remember):PensionInfoScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(componentActivity) | composer.changedInstance(smithersContext) | composer.changed(function1);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$PensionInfoScreen$1$3$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit emit$lambda$2$lambda$1$lambda$0;
                            emit$lambda$2$lambda$1$lambda$0 = PensionInfoScreenKt$PensionInfoScreen$1$3$1.AnonymousClass1.emit$lambda$2$lambda$1$lambda$0(ComponentActivity.this, smithersContext, function1);
                            return emit$lambda$2$lambda$1$lambda$0;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                PensionInfoScreenKt.PensionGetStartedBottomSheet((Function0) rememberedValue, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit emit$lambda$2$lambda$1$lambda$0(ComponentActivity componentActivity, SmithersContext smithersContext, Function1 function1) {
            CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, componentActivity, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14746x991e291(), new MfSParam[0]), false, false, false, 0L, 60, null);
            function1.invoke("WebRedirect");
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
            if (this.$viewModel.getEvent().collect(new AnonymousClass1(this.$showBottomSheet, this.$activity, this.$appRouter, this.$sm, this.$hideBottomSheet), this) == coroutine_suspended) {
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
