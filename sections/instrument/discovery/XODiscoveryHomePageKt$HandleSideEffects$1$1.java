package com.moneyfarm.sections.instrument.discovery;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeSideEffect;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import defpackage.isNotAttached;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryHomePage.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$HandleSideEffects$1$1", f = "XODiscoveryHomePage.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class XODiscoveryHomePageKt$HandleSideEffects$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Context $context;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ NavController $navController;
    final /* synthetic */ XODiscoveryParentViewModel $parentViewModel;
    final /* synthetic */ XODiscoveryHomePageViewModel $this_HandleSideEffects;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryHomePageKt$HandleSideEffects$1$1(XODiscoveryHomePageViewModel xODiscoveryHomePageViewModel, Lifecycle lifecycle, NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AppRouter appRouter, Context context, Continuation<? super XODiscoveryHomePageKt$HandleSideEffects$1$1> continuation) {
        super(2, continuation);
        this.$this_HandleSideEffects = xODiscoveryHomePageViewModel;
        this.$lifecycle = lifecycle;
        this.$navController = navController;
        this.$parentViewModel = xODiscoveryParentViewModel;
        this.$appRouter = appRouter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XODiscoveryHomePageKt$HandleSideEffects$1$1(this.$this_HandleSideEffects, this.$lifecycle, this.$navController, this.$parentViewModel, this.$appRouter, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((XODiscoveryHomePageKt$HandleSideEffects$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XODiscoveryHomePage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "effect", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeSideEffect;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$HandleSideEffects$1$1$1", f = "XODiscoveryHomePage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XODiscoveryHomePageKt$HandleSideEffects$1$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<XODiscoveryHomeSideEffect, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppRouter $appRouter;
        final /* synthetic */ Context $context;
        final /* synthetic */ NavController $navController;
        final /* synthetic */ XODiscoveryParentViewModel $parentViewModel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NavController navController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AppRouter appRouter, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navController = navController;
            this.$parentViewModel = xODiscoveryParentViewModel;
            this.$appRouter = appRouter;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$navController, this.$parentViewModel, this.$appRouter, this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(XODiscoveryHomeSideEffect xODiscoveryHomeSideEffect, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(xODiscoveryHomeSideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            XODiscoveryHomeSideEffect xODiscoveryHomeSideEffect = (XODiscoveryHomeSideEffect) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (xODiscoveryHomeSideEffect instanceof XODiscoveryHomeSideEffect.OpenCollection) {
                XODiscoveryHomeSideEffect.OpenCollection openCollection = (XODiscoveryHomeSideEffect.OpenCollection) xODiscoveryHomeSideEffect;
                NavController.navigate$default(this.$navController, new XODiscoveryRoute.AllAssets(null, openCollection.getCollectionId(), openCollection.getCollectionTitle()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            } else if (xODiscoveryHomeSideEffect instanceof XODiscoveryHomeSideEffect.OpenInstrument) {
                AppRoute instrumentRoute = XOPageViewModelCommon.INSTANCE.getInstrumentRoute(this.$parentViewModel, ((XODiscoveryHomeSideEffect.OpenInstrument) xODiscoveryHomeSideEffect).getInstrumentId());
                if (instrumentRoute != null) {
                    AppRouter.navigateTo$default(this.$appRouter, this.$context, instrumentRoute, false, 4, null);
                }
            } else {
                if (!Intrinsics.areEqual(xODiscoveryHomeSideEffect, XODiscoveryHomeSideEffect.OpenSearch.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                NavController.navigate$default(this.$navController, new XODiscoveryRoute.Search(null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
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
            if (isNotAttached.collectLatestLifecycleAware(this.$this_HandleSideEffects.getSideEffectFlow(), this.$lifecycle, new AnonymousClass1(this.$navController, this.$parentViewModel, this.$appRouter, this.$context, null), this) == coroutine_suspended) {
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
