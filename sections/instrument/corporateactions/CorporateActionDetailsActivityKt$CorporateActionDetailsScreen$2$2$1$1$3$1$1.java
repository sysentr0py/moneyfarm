package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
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
/* compiled from: CorporateActionDetailsActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1", f = "CorporateActionDetailsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavBackStackEntry $it;
    final /* synthetic */ CorporateActionDetailsRoute.ElectResult.ArgsWrapper $route;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1(CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, NavBackStackEntry navBackStackEntry, Continuation<? super CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1> continuation) {
        super(2, continuation);
        this.$route = argsWrapper;
        this.$it = navBackStackEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1(this.$route, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (CorporateActionDetailsRoute.ElectResult.m19120getQuantityimpl(this.$route) == null) {
            CorporateActionDetailsUICommon.INSTANCE.setShowContactUs(this.$it);
        }
        return Unit.INSTANCE;
    }
}
