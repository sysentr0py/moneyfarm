package com.moneyfarm.sections.packages.composables;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PackagesContent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.packages.composables.PackagesContentKt$HorizontalPagerWithIndicators$3$1", f = "PackagesContent.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PackagesContentKt$HorizontalPagerWithIndicators$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ int $selectedPage;
    final /* synthetic */ MutableState<Dp> $width$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesContentKt$HorizontalPagerWithIndicators$3$1(PagerState pagerState, int i, MutableState<Dp> mutableState, Continuation<? super PackagesContentKt$HorizontalPagerWithIndicators$3$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$selectedPage = i;
        this.$width$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesContentKt$HorizontalPagerWithIndicators$3$1(this.$pagerState, this.$selectedPage, this.$width$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PackagesContentKt$HorizontalPagerWithIndicators$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float HorizontalPagerWithIndicators$lambda$5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HorizontalPagerWithIndicators$lambda$5 = PackagesContentKt.HorizontalPagerWithIndicators$lambda$5(this.$width$delegate);
            if (Dp.m8847compareTo0680j_4(HorizontalPagerWithIndicators$lambda$5, Dp.m8848constructorimpl(0)) > 0) {
                int currentPage = this.$pagerState.getCurrentPage();
                int i2 = this.$selectedPage;
                if (currentPage != i2) {
                    this.label = 1;
                    if (PagerState.scrollToPage$default(this.$pagerState, i2, 0.0f, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
