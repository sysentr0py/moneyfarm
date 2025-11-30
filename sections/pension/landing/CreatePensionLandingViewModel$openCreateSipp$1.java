package com.moneyfarm.sections.pension.landing;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CreatePensionLandingViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.landing.CreatePensionLandingViewModel", f = "CreatePensionLandingViewModel.kt", i = {2, 3, 4}, l = {68, AppRoute.RouteToRecurringOrderDetails.REQUEST_CODE, 70, 71, 72}, m = "openCreateSipp", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class CreatePensionLandingViewModel$openCreateSipp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreatePensionLandingViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatePensionLandingViewModel$openCreateSipp$1(CreatePensionLandingViewModel createPensionLandingViewModel, Continuation<? super CreatePensionLandingViewModel$openCreateSipp$1> continuation) {
        super(continuation);
        this.this$0 = createPensionLandingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object openCreateSipp;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        openCreateSipp = this.this$0.openCreateSipp(this);
        return openCreateSipp;
    }
}
